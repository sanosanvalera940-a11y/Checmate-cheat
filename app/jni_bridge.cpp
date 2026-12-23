#include <jni.h>
#include <string>
#include "board_detect.hpp"
#include "fen.hpp"
#include "uci_bridge.hpp"

static BoardDetector g_det;
static std::string g_best;

extern "C" JNIEXPORT void JNICALL
Java_com_donix_chessmate_NativeBridge_onFrame(JNIEnv* env, jclass, jobject buf, jint w, jint h, jint stride) {
    void* p = env->GetDirectBufferAddress(buf);
    if (!p) return;
    auto cells = g_det.read(static_cast<const uint8_t*>(p), w, h, stride);
    std::string fen = to_fen(cells, true);
    g_best = uci::best_move(fen, 250);
}

extern "C" JNIEXPORT jstring JNICALL
Java_com_donix_chessmate_NativeBridge_bestMove(JNIEnv* env, jclass) {
    return env->NewStringUTF(g_best.c_str());
}
