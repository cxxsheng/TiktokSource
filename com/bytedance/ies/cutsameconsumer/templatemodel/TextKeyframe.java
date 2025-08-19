package com.bytedance.ies.cutsameconsumer.templatemodel;

/* loaded from: classes50.dex */
public class TextKeyframe extends Keyframe {
    public long LIZJ;
    public boolean LIZLLL;

    public static native double getBackgroundAlphaNative(long j);

    public static native String getBackgroundColorNative(long j);

    public static native String getBorderColorNative(long j);

    public static native double getBorderWidthNative(long j);

    public static native Point getPositionNative(long j);

    public static native double getRotationNative(long j);

    public static native Point getScaleNative(long j);

    public static native double getShadowAlphaNative(long j);

    public static native double getShadowAngleNative(long j);

    public static native String getShadowColorNative(long j);

    public static native Point getShadowPointNative(long j);

    public static native double getShadowSmoothingNative(long j);

    public static native double getTextAlphaNative(long j);

    public static native String getTextColorNative(long j);

    public static native TextKeyframe[] listFromJson(String str);

    public static native String listToJson(TextKeyframe[] textKeyframeArr);

    public static native long nativeCopyHandler(long j);

    public static native long nativeCreate();

    public static native void nativeRelease(long j);

    public static native void setBackgroundAlphaNative(long j, double d);

    public static native void setBackgroundColorNative(long j, String str);

    public static native void setBorderColorNative(long j, String str);

    public static native void setBorderWidthNative(long j, double d);

    public static native void setPositionNative(long j, Point point);

    public static native void setRotationNative(long j, double d);

    public static native void setScaleNative(long j, Point point);

    public static native void setShadowAlphaNative(long j, double d);

    public static native void setShadowAngleNative(long j, double d);

    public static native void setShadowColorNative(long j, String str);

    public static native void setShadowPointNative(long j, Point point);

    public static native void setShadowSmoothingNative(long j, double d);

    public static native void setTextAlphaNative(long j, double d);

    public static native void setTextColorNative(long j, String str);

    @Override // com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe
    public native void fromJson(long j, String str);

    @Override // com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe
    public native String toJson(long j);

    @Override // com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe
    public long getHandler() {
        return this.LIZJ;
    }

    public TextKeyframe() {
        super(0L);
        long jNativeCreate = nativeCreate();
        this.LIZJ = jNativeCreate;
        this.LIZ = nativeCopyHandler(jNativeCreate);
    }

    @Override // com.bytedance.ies.cutsameconsumer.templatemodel.Keyframe
    public final void LIZ() {
        if (!this.LIZLLL && this.LIZJ != 0) {
        } else {
            throw new IllegalStateException("TextKeyframe is dead object");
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

    public TextKeyframe(long j) {
        super(j);
        if (j <= 0) {
            return;
        }
        this.LIZJ = nativeCopyHandler(j);
    }
}
