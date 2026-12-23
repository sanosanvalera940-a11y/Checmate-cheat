# Снимает скриншот партии, просит кликнуть ЛКМ верхний-левый и нижний-правый угол доски,
# пишет bx, by, size в console.
import cv2
img = cv2.imread("board.png")
pts = []
def cb(e, x, y, flags, _):
    if e == cv2.EVENT_LBUTTONDOWN: pts.append((x, y))
cv2.imshow("calib", img); cv2.setMouseCallback("calib", cb)
while len(pts) < 2: cv2.waitKey(10)
(x1, y1), (x2, y2) = pts
print(f"bx={x1}, by={y1}, size={x2 - x1}")
cv2.destroyAllWindows()
