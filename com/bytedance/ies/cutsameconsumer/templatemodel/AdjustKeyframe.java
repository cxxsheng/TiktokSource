package com.bytedance.ies.cutsameconsumer.templatemodel;

/* loaded from: classes50.dex */
public class AdjustKeyframe extends Keyframe {
    public long LIZJ;
    public boolean LIZLLL;

    public static native double getBrightnessValueNative(long j);

    public static native double getContrastValueNative(long j);

    public static native double getFadeValueNative(long j);

    public static native double getHighlightValueNative(long j);

    public static native double getLightSensationValueNative(long j);

    public static native double getParticleValueNative(long j);

    public static native double getSaturationValueNative(long j);

    public static native double getShadowValueNative(long j);

    public static native double getSharpenValueNative(long j);

    public static native double getTemperatureValueNative(long j);

    public static native double getToneValueNative(long j);

    public static native double getVignettingValueNative(long j);

    public static native AdjustKeyframe[] listFromJson(String str);

    public static native String listToJson(AdjustKeyframe[] adjustKeyframeArr);

    public static native long nativeCopyHandler(long j);

    public static native long nativeCreate();

    public static native void nativeRelease(long j);

    public static native void setBrightnessValueNative(long j, double d);

    public static native void setContrastValueNative(long j, double d);

    public static native void setFadeValueNative(long j, double d);

    public static native void setHighlightValueNative(long j, double d);

    public static native void setLightSensationValueNative(long j, double d);

    public static native void setParticleValueNative(long j, double d);

    public static native void setSaturationValueNative(long j, double d);

    public static native void setShadowValueNative(long j, double d);

    public static native void setSharpenValueNative(long j, double d);

    public static native void setTemperatureValueNative(long j, double d);

    public static native void setToneValueNative(long j, double d);

    public static native void setVignettingValueNative(long j, double d);

    @Override // com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe
    public native void fromJson(long j, String str);

    @Override // com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe
    public native String toJson(long j);

    @Override // com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe
    public long getHandler() {
        return this.LIZJ;
    }

    public AdjustKeyframe() {
        super(0L);
        long jNativeCreate = nativeCreate();
        this.LIZJ = jNativeCreate;
        this.LIZ = nativeCopyHandler(jNativeCreate);
    }

    @Override // com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe
    public final void LIZ() {
        if (!this.LIZLLL && this.LIZJ != 0) {
        } else {
            throw new IllegalStateException("AdjustKeyframe is dead object");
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

    public AdjustKeyframe(long j) {
        super(j);
        if (j <= 0) {
            return;
        }
        this.LIZJ = nativeCopyHandler(j);
    }
}
