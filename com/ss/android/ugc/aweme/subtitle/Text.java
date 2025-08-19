package com.ss.android.ugc.aweme.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes24.dex */
public final class Text implements Serializable {

    @SerializedName("batchModifySelectTextParam")
    public final List<BatchModifySelectTextParam> batchModifySelectTextParam;

    @SerializedName("borderColor")
    public final String borderColor;

    @SerializedName("borderWidth")
    public final Double borderWidth;

    @SerializedName("color")
    public final String color;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("fontKey")
    public final String fontKey;

    @SerializedName("fontName")
    public final String fontName;

    @SerializedName("fontSize")
    public final int fontSize;

    @SerializedName("hasShadow")
    public final Boolean hasShadow;

    @SerializedName("materialInfo")
    public final MaterialInfo materialInfo;

    @SerializedName("scale")
    public final Float scale;

    @SerializedName("shadowAlpha")
    public final Float shadowAlpha;

    @SerializedName("shadowAngle")
    public final Integer shadowAngle;

    @SerializedName("shadowColor")
    public final String shadowColor;

    @SerializedName("shadowDistance")
    public final Integer shadowDistance;

    @SerializedName("textAnimations")
    public final List<TextAnimation> textAnimations;

    @SerializedName("textEffect")
    public final TextEffect textEffect;

    @SerializedName("timerange")
    public final Timerange timerange;

    @SerializedName("transform")
    public final Position transform;

    @SerializedName("trigger_words")
    public final List<TriggerWord> trigger_words;

    @SerializedName("type")
    public final int type;

    @SerializedName("typeSetting")
    public final int typeSetting;

    private Object[] getObjects() {
        return new Object[]{this.batchModifySelectTextParam, this.borderColor, this.borderWidth, this.color, this.content, this.fontKey, this.fontName, Integer.valueOf(this.fontSize), this.materialInfo, this.scale, this.textAnimations, this.textEffect, this.timerange, this.transform, this.trigger_words, Integer.valueOf(this.type), Integer.valueOf(this.typeSetting), this.hasShadow, this.shadowColor, this.shadowAlpha, this.shadowAngle, this.shadowDistance};
    }

    public final Text copy(List<BatchModifySelectTextParam> list, String str, Double d, String str2, String str3, String str4, String str5, int i, MaterialInfo materialInfo, Float f, List<TextAnimation> list2, TextEffect textEffect, Timerange timerange, Position position, List<TriggerWord> list3, int i2, int i3, Boolean bool, String str6, Float f2, Integer num, Integer num2) {
        return new Text(list, str, d, str2, str3, str4, str5, i, materialInfo, f, list2, textEffect, timerange, position, list3, i2, i3, bool, str6, f2, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Text) {
            return CheckNpe.checkEqual(((Text) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Text:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final List<BatchModifySelectTextParam> getBatchModifySelectTextParam() {
        return this.batchModifySelectTextParam;
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final Double getBorderWidth() {
        return this.borderWidth;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getFontKey() {
        return this.fontKey;
    }

    public final String getFontName() {
        return this.fontName;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    public final Boolean getHasShadow() {
        return this.hasShadow;
    }

    public final MaterialInfo getMaterialInfo() {
        return this.materialInfo;
    }

    public final Float getScale() {
        return this.scale;
    }

    public final Float getShadowAlpha() {
        return this.shadowAlpha;
    }

    public final Integer getShadowAngle() {
        return this.shadowAngle;
    }

    public final String getShadowColor() {
        return this.shadowColor;
    }

    public final Integer getShadowDistance() {
        return this.shadowDistance;
    }

    public final List<TextAnimation> getTextAnimations() {
        return this.textAnimations;
    }

    public final TextEffect getTextEffect() {
        return this.textEffect;
    }

    public final Timerange getTimerange() {
        return this.timerange;
    }

    public final Position getTransform() {
        return this.transform;
    }

    public final List<TriggerWord> getTrigger_words() {
        return this.trigger_words;
    }

    public final int getType() {
        return this.type;
    }

    public final int getTypeSetting() {
        return this.typeSetting;
    }

    public Text(List<BatchModifySelectTextParam> list, String str, Double d, String str2, String str3, String str4, String str5, int i, MaterialInfo materialInfo, Float f, List<TextAnimation> list2, TextEffect textEffect, Timerange timerange, Position position, List<TriggerWord> list3, int i2, int i3, Boolean bool, String str6, Float f2, Integer num, Integer num2) {
        this.batchModifySelectTextParam = list;
        this.borderColor = str;
        this.borderWidth = d;
        this.color = str2;
        this.content = str3;
        this.fontKey = str4;
        this.fontName = str5;
        this.fontSize = i;
        this.materialInfo = materialInfo;
        this.scale = f;
        this.textAnimations = list2;
        this.textEffect = textEffect;
        this.timerange = timerange;
        this.transform = position;
        this.trigger_words = list3;
        this.type = i2;
        this.typeSetting = i3;
        this.hasShadow = bool;
        this.shadowColor = str6;
        this.shadowAlpha = f2;
        this.shadowAngle = num;
        this.shadowDistance = num2;
    }
}
