package com.ss.android.ugc.aweme.poi.model.feed;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ScoreModule implements Serializable {

    @SerializedName("brand_jump_img")
    public final UrlModel brandJumpImg;

    @SerializedName("brand_schema")
    public final String brandSchema;

    @SerializedName("brand_schema_content")
    public final String brandSchemaContent;

    @SerializedName("dynamic_switch")
    public final DynamicSwitch dynamicSwitch;

    @SerializedName("left_placeholder_img")
    public final UrlModel leftPlaceholderImg;

    @SerializedName("scale")
    public final Integer scale;

    @SerializedName("score_ab_param")
    public final Integer scoreABParam;

    @SerializedName("score_background_img")
    public final UrlModel scoreBackgroundImg;

    @SerializedName("score_content")
    public final String scoreContent;

    @SerializedName("score_level_img")
    public final ScoreLevelImg scoreLevelImg;

    @SerializedName("score_level_split_img")
    public final UrlModel scoreLevelSplitImg;

    @SerializedName("score_value")
    public String scoreValue;

    @SerializedName("ui_type")
    public final int uiType;

    public final ScoreModule copy(String str, int i, ScoreLevelImg scoreLevelImg, UrlModel urlModel, UrlModel urlModel2, DynamicSwitch dynamicSwitch, String str2, String str3, Integer num, UrlModel urlModel3, Integer num2, UrlModel urlModel4, String str4) {
        return new ScoreModule(str, i, scoreLevelImg, urlModel, urlModel2, dynamicSwitch, str2, str3, num, urlModel3, num2, urlModel4, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScoreModule)) {
            return false;
        }
        ScoreModule scoreModule = (ScoreModule) obj;
        return Intrinsics.areEqual(this.scoreValue, scoreModule.scoreValue) && this.uiType == scoreModule.uiType && Intrinsics.areEqual(this.scoreLevelImg, scoreModule.scoreLevelImg) && Intrinsics.areEqual(this.scoreBackgroundImg, scoreModule.scoreBackgroundImg) && Intrinsics.areEqual(this.scoreLevelSplitImg, scoreModule.scoreLevelSplitImg) && Intrinsics.areEqual(this.dynamicSwitch, scoreModule.dynamicSwitch) && Intrinsics.areEqual(this.scoreContent, scoreModule.scoreContent) && Intrinsics.areEqual(this.brandSchema, scoreModule.brandSchema) && Intrinsics.areEqual(this.scoreABParam, scoreModule.scoreABParam) && Intrinsics.areEqual(this.leftPlaceholderImg, scoreModule.leftPlaceholderImg) && Intrinsics.areEqual(this.scale, scoreModule.scale) && Intrinsics.areEqual(this.brandJumpImg, scoreModule.brandJumpImg) && Intrinsics.areEqual(this.brandSchemaContent, scoreModule.brandSchemaContent);
    }

    public int hashCode() {
        String str = this.scoreValue;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.uiType) * 31;
        ScoreLevelImg scoreLevelImg = this.scoreLevelImg;
        int iHashCode2 = (iHashCode + (scoreLevelImg == null ? 0 : scoreLevelImg.hashCode())) * 31;
        UrlModel urlModel = this.scoreBackgroundImg;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.scoreLevelSplitImg;
        int iHashCode4 = (iHashCode3 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        DynamicSwitch dynamicSwitch = this.dynamicSwitch;
        int iHashCode5 = (iHashCode4 + (dynamicSwitch == null ? 0 : dynamicSwitch.hashCode())) * 31;
        String str2 = this.scoreContent;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.brandSchema;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.scoreABParam;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        UrlModel urlModel3 = this.leftPlaceholderImg;
        int iHashCode9 = (iHashCode8 + (urlModel3 == null ? 0 : urlModel3.hashCode())) * 31;
        Integer num2 = this.scale;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        UrlModel urlModel4 = this.brandJumpImg;
        int iHashCode11 = (iHashCode10 + (urlModel4 == null ? 0 : urlModel4.hashCode())) * 31;
        String str4 = this.brandSchemaContent;
        return iHashCode11 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "ScoreModule(scoreValue=" + this.scoreValue + ", uiType=" + this.uiType + ", scoreLevelImg=" + this.scoreLevelImg + ", scoreBackgroundImg=" + this.scoreBackgroundImg + ", scoreLevelSplitImg=" + this.scoreLevelSplitImg + ", dynamicSwitch=" + this.dynamicSwitch + ", scoreContent=" + this.scoreContent + ", brandSchema=" + this.brandSchema + ", scoreABParam=" + this.scoreABParam + ", leftPlaceholderImg=" + this.leftPlaceholderImg + ", scale=" + this.scale + ", brandJumpImg=" + this.brandJumpImg + ", brandSchemaContent=" + this.brandSchemaContent + ')';
    }

    public final UrlModel getBrandJumpImg() {
        return this.brandJumpImg;
    }

    public final String getBrandSchema() {
        return this.brandSchema;
    }

    public final String getBrandSchemaContent() {
        return this.brandSchemaContent;
    }

    public final DynamicSwitch getDynamicSwitch() {
        return this.dynamicSwitch;
    }

    public final UrlModel getLeftPlaceholderImg() {
        return this.leftPlaceholderImg;
    }

    public final Integer getScale() {
        return this.scale;
    }

    public final Integer getScoreABParam() {
        return this.scoreABParam;
    }

    public final UrlModel getScoreBackgroundImg() {
        return this.scoreBackgroundImg;
    }

    public final String getScoreContent() {
        return this.scoreContent;
    }

    public final ScoreLevelImg getScoreLevelImg() {
        return this.scoreLevelImg;
    }

    public final UrlModel getScoreLevelSplitImg() {
        return this.scoreLevelSplitImg;
    }

    public final String getScoreValue() {
        return this.scoreValue;
    }

    public final int getUiType() {
        return this.uiType;
    }

    public ScoreModule() {
        this(null, 0, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setScoreValue(String str) {
        this.scoreValue = str;
    }

    public ScoreModule(String str, int i, ScoreLevelImg scoreLevelImg, UrlModel urlModel, UrlModel urlModel2, DynamicSwitch dynamicSwitch, String str2, String str3, Integer num, UrlModel urlModel3, Integer num2, UrlModel urlModel4, String str4) {
        this.scoreValue = str;
        this.uiType = i;
        this.scoreLevelImg = scoreLevelImg;
        this.scoreBackgroundImg = urlModel;
        this.scoreLevelSplitImg = urlModel2;
        this.dynamicSwitch = dynamicSwitch;
        this.scoreContent = str2;
        this.brandSchema = str3;
        this.scoreABParam = num;
        this.leftPlaceholderImg = urlModel3;
        this.scale = num2;
        this.brandJumpImg = urlModel4;
        this.brandSchemaContent = str4;
    }
}
