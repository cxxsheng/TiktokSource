package com.dragon.reader.lib.util;

import android.graphics.Rect;
import android.graphics.RectF;

/* loaded from: classes12.dex */
public final class RectKt {
    public static final Rect toRect(RectF rectF) {
        return new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }
}
