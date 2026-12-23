#pragma once
#include <cstdint>
#include <vector>

struct Cell { char piece; };

struct BoardDetector {
    int bx = 60, by = 420, size = 960;
    int cell() const { return size / 8; }

    char classify(const uint8_t* pix, int w, int h, int stride, int cx, int cy) const {
        // TODO: эталоны 12 фигур / мини-CNN
        return '.';
    }

    std::vector<Cell> read(const uint8_t* pix, int w, int h, int stride) const {
        std::vector<Cell> out(64, {'.'});
        int cs = cell();
        for (int r = 0; r < 8; ++r)
            for (int c = 0; c < 8; ++c) {
                int cx = bx + c * cs + cs / 2, cy = by + r * cs + cs / 2;
                out[r * 8 + c].piece = classify(pix, w, h, stride, cx, cy);
            }
        return out;
    }
};
