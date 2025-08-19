package com.ss.android.vesdk.filterparam;

/* loaded from: classes13.dex */
public class VEMattingTypeParam {
    public String algorithmConfigPath;
    public String extInfoJson;
    public String extMaskPath;
    public VEMattingType mattingType = VEMattingType.MATTING_TYPE_NONE;
    public String workSpace;

    public enum VEMattingType {
        MATTING_TYPE_NONE,
        MATTING_TYPE_PORTRAIT,
        MATTING_TYPE_HEAD,
        MATTING_TYPE_INTERACTIVE,
        MATTING_TYPE_FOLLOW,
        MATTING_TYPE_COMBINE,
        MATTING_TYPE_EXTRA,
        MATTING_TYPE_FACE,
        MATTING_TYPE_SALIENCY
    }

    public int getMattingTypeByNative() {
        return this.mattingType.ordinal();
    }
}
