package com.bytedance.common.jato.gfx;

/* loaded from: classes49.dex */
public class PositionUpdateProxy {
    public static PositionUpdateListener globalPositionUpdateListener;

    public interface PositionUpdateListener {
        boolean positionChanged(Object obj, long j, int i, int i2, int i3, int i4);

        boolean positionLost(Object obj, long j);
    }

    public static void setGlobalPositionUpdateListener(PositionUpdateListener positionUpdateListener) {
        globalPositionUpdateListener = positionUpdateListener;
    }

    public static boolean positionLost(Object obj, long j) {
        PositionUpdateListener positionUpdateListener = globalPositionUpdateListener;
        if (positionUpdateListener == null) {
            return false;
        }
        return positionUpdateListener.positionLost(obj, j);
    }

    public static boolean positionChanged(Object obj, long j, int i, int i2, int i3, int i4) {
        PositionUpdateListener positionUpdateListener = globalPositionUpdateListener;
        if (positionUpdateListener == null) {
            return false;
        }
        return positionUpdateListener.positionChanged(obj, j, i, i2, i3, i4);
    }
}
