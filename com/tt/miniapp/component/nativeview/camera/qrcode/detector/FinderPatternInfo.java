package com.tt.miniapp.component.nativeview.camera.qrcode.detector;

/* loaded from: classes30.dex */
public final class FinderPatternInfo {
    public final FinderPattern bottomLeft;
    public final FinderPattern topLeft;
    public final FinderPattern topRight;

    public FinderPattern getBottomLeft() {
        return this.bottomLeft;
    }

    public FinderPattern getTopLeft() {
        return this.topLeft;
    }

    public FinderPattern getTopRight() {
        return this.topRight;
    }

    public FinderPatternInfo(FinderPattern[] finderPatternArr) {
        this.bottomLeft = finderPatternArr[0];
        this.topLeft = finderPatternArr[1];
        this.topRight = finderPatternArr[2];
    }
}
