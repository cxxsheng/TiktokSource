package com.lynx.tasm.utils;

import X.C2292391EhO;
import X.InterfaceC2292051Egq;
import android.graphics.PointF;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.mapbuffer.ReadableMapBuffer;
import java.util.Iterator;

/* loaded from: classes46.dex */
public class GradientUtils {
    public static native ReadableMapBuffer nativeGetGradientArray(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8);

    public static native float[] nativeGetRadialRadius(int i, int i2, float f, float f2, float f3, float f4);

    public static PointF getRadius(int i, int i2, float f, float f2, float f3, float f4) {
        float[] fArrNativeGetRadialRadius = nativeGetRadialRadius(i, i2, f, f2, f3, f4);
        return new PointF(fArrNativeGetRadialRadius[0], fArrNativeGetRadialRadius[1]);
    }

    public static ReadableArray getGradientArray(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        ReadableMapBuffer readableMapBufferNativeGetGradientArray = nativeGetGradientArray(str, f, f2, f3, f4, f5, f6, f7, f8);
        if (readableMapBufferNativeGetGradientArray == null) {
            return null;
        }
        Iterator<InterfaceC2292051Egq> it = readableMapBufferNativeGetGradientArray.iterator();
        if (!it.hasNext()) {
            return null;
        }
        return new C2292391EhO(it.next().LIZLLL());
    }
}
