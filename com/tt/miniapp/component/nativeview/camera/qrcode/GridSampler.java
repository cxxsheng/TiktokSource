package com.tt.miniapp.component.nativeview.camera.qrcode;

/* loaded from: classes30.dex */
public abstract class GridSampler {
    public static GridSampler gridSampler = new DefaultGridSampler();

    public abstract BitMatrix sampleGrid(BitMatrix bitMatrix, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16);

    public abstract BitMatrix sampleGrid(BitMatrix bitMatrix, int i, int i2, PerspectiveTransform perspectiveTransform);

    public static GridSampler getInstance() {
        return gridSampler;
    }

    public static void setGridSampler(GridSampler gridSampler2) {
        gridSampler = gridSampler2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void checkAndNudgePoints(com.tt.miniapp.component.nativeview.camera.qrcode.BitMatrix r8, float[] r9) throws com.tt.miniapp.component.nativeview.camera.qrcode.NotFoundException {
        /*
            int r7 = r8.getWidth()
            int r6 = r8.getHeight()
            r3 = 1
            r4 = 0
        La:
            int r0 = r9.length
            r8 = 0
            r5 = -1
            if (r4 >= r0) goto L45
            if (r3 == 0) goto L45
            r0 = r9[r4]
            int r3 = (int) r0
            int r2 = r4 + 1
            r0 = r9[r2]
            int r1 = (int) r0
            if (r3 < r5) goto L40
            if (r3 > r7) goto L40
            if (r1 < r5) goto L40
            if (r1 > r6) goto L40
            if (r3 != r5) goto L36
            r9[r4] = r8
        L25:
            r3 = 1
        L26:
            if (r1 != r5) goto L2e
            r9[r2] = r8
        L2a:
            r3 = 1
        L2b:
            int r4 = r4 + 2
            goto La
        L2e:
            if (r1 != r6) goto L2b
            int r0 = r6 + (-1)
            float r0 = (float) r0
            r9[r2] = r0
            goto L2a
        L36:
            if (r3 != r7) goto L3e
            int r0 = r7 + (-1)
            float r0 = (float) r0
            r9[r4] = r0
            goto L25
        L3e:
            r3 = 0
            goto L26
        L40:
            com.tt.miniapp.component.nativeview.camera.qrcode.NotFoundException r0 = com.tt.miniapp.component.nativeview.camera.qrcode.NotFoundException.getNotFoundInstance()
            throw r0
        L45:
            int r0 = r9.length
            int r4 = r0 + (-2)
            r0 = 1
        L49:
            if (r4 < 0) goto L81
            if (r0 == 0) goto L81
            r0 = r9[r4]
            int r3 = (int) r0
            int r2 = r4 + 1
            r0 = r9[r2]
            int r1 = (int) r0
            if (r3 < r5) goto L7c
            if (r3 > r7) goto L7c
            if (r1 < r5) goto L7c
            if (r1 > r6) goto L7c
            if (r3 != r5) goto L72
            r9[r4] = r8
        L61:
            r0 = 1
        L62:
            if (r1 != r5) goto L6a
            r9[r2] = r8
        L66:
            r0 = 1
        L67:
            int r4 = r4 + (-2)
            goto L49
        L6a:
            if (r1 != r6) goto L67
            int r0 = r6 + (-1)
            float r0 = (float) r0
            r9[r2] = r0
            goto L66
        L72:
            if (r3 != r7) goto L7a
            int r0 = r7 + (-1)
            float r0 = (float) r0
            r9[r4] = r0
            goto L61
        L7a:
            r0 = 0
            goto L62
        L7c:
            com.tt.miniapp.component.nativeview.camera.qrcode.NotFoundException r0 = com.tt.miniapp.component.nativeview.camera.qrcode.NotFoundException.getNotFoundInstance()
            throw r0
        L81:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.component.nativeview.camera.qrcode.GridSampler.checkAndNudgePoints(com.tt.miniapp.component.nativeview.camera.qrcode.BitMatrix, float[]):void");
    }
}
