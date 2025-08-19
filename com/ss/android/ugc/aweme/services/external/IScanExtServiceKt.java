package com.ss.android.ugc.aweme.services.external;

import android.graphics.PointF;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class IScanExtServiceKt {
    public static final ScanCenter toScanCenter(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "<this>");
        return new ScanCenter(pointF.x, pointF.y);
    }

    public static final PointF toPointF(ScanCenter scanCenter) {
        Intrinsics.checkNotNullParameter(scanCenter, "<this>");
        return new PointF(scanCenter.getX(), scanCenter.getY());
    }

    public static final RectF toRectF(ScanBox scanBox) {
        Intrinsics.checkNotNullParameter(scanBox, "<this>");
        return new RectF(scanBox.getLeft(), scanBox.getTop(), scanBox.getRight(), scanBox.getBottom());
    }

    public static final ScanBox toScanBox(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<this>");
        return new ScanBox(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
