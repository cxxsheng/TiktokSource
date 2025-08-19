package com.ss.ttm.utils;

import X.AbstractC469300ILt;
import com.ss.ttm.player.TTPlayer;

/* loaded from: classes4.dex */
public class ConfigImpl extends AbstractC469300ILt {
    public long LIZ;

    public static native long _nativeCopy(long j);

    public static native long _nativeCreate(long j);

    public static native int _nativeGetInt(long j, int i, int i2);

    public static native void _nativeRelease(long j);

    public static native void _nativeSetInt(long j, int i, int i2);

    static {
        int i = TTPlayer.LJFF;
    }

    @Override // X.AbstractC469300ILt
    public final long LIZIZ() {
        return this.LIZ;
    }

    @Override // X.AbstractC469300ILt
    public final void LIZJ() {
        long j = this.LIZ;
        if (j != 0) {
            this.LIZ = 0L;
            _nativeRelease(j);
        }
    }

    public static AbstractC469300ILt create(long j, int i) {
        return new ConfigImpl(j, i);
    }

    @Override // X.AbstractC469300ILt
    public final int LIZ(int i, int i2) {
        long j = this.LIZ;
        if (j != 0) {
            return _nativeGetInt(j, i, i2);
        }
        return i2;
    }

    @Override // X.AbstractC469300ILt
    public final void LIZLLL(int i, int i2) {
        long j = this.LIZ;
        if (j != 0) {
            _nativeSetInt(j, i, i2);
        }
    }

    public ConfigImpl(long j, int i) {
        if (i == 0) {
            this.LIZ = _nativeCreate(j);
        } else {
            if (i != 1) {
                return;
            }
            this.LIZ = _nativeCopy(j);
        }
    }
}
