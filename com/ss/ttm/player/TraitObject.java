package com.ss.ttm.player;

import X.InterfaceC1267050iy4;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.vcbkit.UnExpected;

/* loaded from: classes21.dex */
public class TraitObject {
    public long mNativeObj;
    public long mRecycleObj;
    public InterfaceC1267050iy4 mReleaseFunc;
    public final int mType;
    public final int mVersion;

    public static native void _nativeRelease(long j);

    public static native void _nativeUnref(long j);

    public final void setReleaseFunc(InterfaceC1267050iy4 interfaceC1267050iy4) {
    }

    private long getRecycleObj() {
        return this.mRecycleObj;
    }

    public void finalize() {
        release();
    }

    public final int type() {
        return this.mType;
    }

    public final int version() {
        return this.mVersion;
    }

    private long takeNativeObj() {
        long j = this.mNativeObj;
        this.mNativeObj = 0L;
        return j;
    }

    private void releaseRecycleObj() {
        long j = this.mRecycleObj;
        this.mRecycleObj = 0L;
        if (j != 0) {
            _nativeUnref(j);
        }
    }

    public final void release() {
        long jTakeNativeObj = takeNativeObj();
        if (jTakeNativeObj != 0) {
            try {
                _nativeRelease(jTakeNativeObj);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.TraitObject", "rel", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                Throwable th = new Throwable("MemLeak");
                if (UnExpected.LIZ) {
                    Ensure.ensureNotReachHere(th, "NativeTrait");
                }
            }
        }
        releaseRecycleObj();
    }

    private void setRecycleObj(long j) {
        releaseRecycleObj();
        this.mRecycleObj = j;
    }

    public boolean sameAs(TraitObject traitObject) {
        if (traitObject == null) {
            return false;
        }
        return equals(traitObject);
    }

    public TraitObject(int i, long j) {
        this.mType = i;
        this.mVersion = -1;
        this.mNativeObj = j;
    }

    public TraitObject(int i, int i2, long j) {
        this.mType = i;
        this.mVersion = i2;
    }
}
