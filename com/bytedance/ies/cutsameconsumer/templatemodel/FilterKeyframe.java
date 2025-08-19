package com.bytedance.ies.cutsameconsumer.templatemodel;

/* loaded from: classes50.dex */
public class FilterKeyframe extends Keyframe {
    public long LIZJ;
    public boolean LIZLLL;

    public static native double getValueNative(long j);

    public static native FilterKeyframe[] listFromJson(String str);

    public static native String listToJson(FilterKeyframe[] filterKeyframeArr);

    public static native long nativeCopyHandler(long j);

    public static native long nativeCreate();

    public static native void nativeRelease(long j);

    public static native void setValueNative(long j, double d);

    @Override // com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe
    public native void fromJson(long j, String str);

    @Override // com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe
    public native String toJson(long j);

    @Override // com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe
    public long getHandler() {
        return this.LIZJ;
    }

    public FilterKeyframe() {
        super(0L);
        long jNativeCreate = nativeCreate();
        this.LIZJ = jNativeCreate;
        this.LIZ = nativeCopyHandler(jNativeCreate);
    }

    @Override // com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe
    public final void LIZ() {
        if (!this.LIZLLL && this.LIZJ != 0) {
        } else {
            throw new IllegalStateException("FilterKeyframe is dead object");
        }
    }

    @Override // com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe
    public final void finalize() throws Throwable {
        if (!this.LIZLLL) {
            long j = this.LIZJ;
            if (j != 0) {
                nativeRelease(j);
            }
        }
        this.LIZLLL = true;
        this.LIZJ = 0L;
        super.finalize();
    }

    public FilterKeyframe(long j) {
        super(j);
        if (j <= 0) {
            return;
        }
        this.LIZJ = nativeCopyHandler(j);
    }
}
