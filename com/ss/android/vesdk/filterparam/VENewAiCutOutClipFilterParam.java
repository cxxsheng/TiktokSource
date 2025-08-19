package com.ss.android.vesdk.filterparam;

/* loaded from: classes19.dex */
public class VENewAiCutOutClipFilterParam extends VEBaseFilterParam {
    public long archer_strategy;
    public VEMattingTypeParam baseType;
    public VEMattingTypeParam curType;
    public boolean disableDownSampleForBach;
    public boolean disableSaveCacheInCompile;
    public VEMattingFollowParam followParam;
    public String rgba;
    public String strokeParamJson;
    public VEMattingBlendMode blendMode = VEMattingBlendMode.MATTING_BLEND_MODE_NORMAL;
    public String blendBackGroundColor = "#FF000000";

    /* loaded from: classes4.dex */
    public enum VEMattingBlendMode {
        MATTING_BLEND_MODE_NORMAL,
        MATTING_BLEND_MODE_PREVIEW,
        MATTING_BLEND_MODE_NORMAL_WITH_BACKGROUND
    }

    public int getMattingBlendModeByNative() {
        return this.blendMode.ordinal();
    }

    public VENewAiCutOutClipFilterParam() {
        this.filterName = "video matting filter name";
        this.filterType = 62;
        this.filterDurationType = 1;
    }
}
