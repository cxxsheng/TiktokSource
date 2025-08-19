package com.ss.android.ugc.aweme.editSticker.text.bean;

import android.graphics.Paint;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.editSticker.text.bean.OuterEffectTextCoverConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.OuterEffectTextShadowConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.OuterEffectTextStrokeConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OuterEffectTextCoverConfig implements Parcelable {
    public static final Parcelable.Creator<OuterEffectTextCoverConfig> CREATOR = new Parcelable.Creator<OuterEffectTextCoverConfig>() { // from class: X.0voS
        @Override // android.os.Parcelable.Creator
        public final OuterEffectTextCoverConfig[] newArray(int i) {
            return new OuterEffectTextCoverConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final OuterEffectTextCoverConfig createFromParcel(Parcel parcel) {
            OuterEffectTextShadowConfig outerEffectTextShadowConfigCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            float f = parcel.readFloat();
            float f2 = parcel.readFloat();
            int i4 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i4);
            for (int i5 = 0; i5 != i4; i5++) {
                arrayList.add(OuterEffectTextStrokeConfig.CREATOR.createFromParcel(parcel));
            }
            if (parcel.readInt() == 0) {
                outerEffectTextShadowConfigCreateFromParcel = null;
            } else {
                outerEffectTextShadowConfigCreateFromParcel = OuterEffectTextShadowConfig.CREATOR.createFromParcel(parcel);
            }
            return new OuterEffectTextCoverConfig(string, string2, i, i2, i3, f, f2, arrayList, outerEffectTextShadowConfigCreateFromParcel);
        }
    };

    @SerializedName("gradient_orientation")
    public final int gradientOrientation;

    @SerializedName("gradient_type")
    public final int gradientType;

    @SerializedName("offsetX")
    public final float offsetX;

    @SerializedName("offsetY")
    public final float offsetY;

    @SerializedName("paint_style")
    public final int paintStyle;

    @SerializedName("shadow_config")
    public final OuterEffectTextShadowConfig shadowConfig;

    @SerializedName("stroke_configs")
    public final List<OuterEffectTextStrokeConfig> strokeConfigs;

    @SerializedName("text_color_end")
    public final String textColorEnd;

    @SerializedName("text_color_start")
    public final String textColorStart;

    public final OuterEffectTextCoverConfig copy(String textColorStart, String textColorEnd, int i, int i2, int i3, float f, float f2, List<OuterEffectTextStrokeConfig> strokeConfigs, OuterEffectTextShadowConfig outerEffectTextShadowConfig) {
        Intrinsics.checkNotNullParameter(textColorStart, "textColorStart");
        Intrinsics.checkNotNullParameter(textColorEnd, "textColorEnd");
        Intrinsics.checkNotNullParameter(strokeConfigs, "strokeConfigs");
        return new OuterEffectTextCoverConfig(textColorStart, textColorEnd, i, i2, i3, f, f2, strokeConfigs, outerEffectTextShadowConfig);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OuterEffectTextCoverConfig)) {
            return false;
        }
        OuterEffectTextCoverConfig outerEffectTextCoverConfig = (OuterEffectTextCoverConfig) obj;
        return Intrinsics.areEqual(this.textColorStart, outerEffectTextCoverConfig.textColorStart) && Intrinsics.areEqual(this.textColorEnd, outerEffectTextCoverConfig.textColorEnd) && this.gradientType == outerEffectTextCoverConfig.gradientType && this.gradientOrientation == outerEffectTextCoverConfig.gradientOrientation && this.paintStyle == outerEffectTextCoverConfig.paintStyle && Float.compare(this.offsetX, outerEffectTextCoverConfig.offsetX) == 0 && Float.compare(this.offsetY, outerEffectTextCoverConfig.offsetY) == 0 && Intrinsics.areEqual(this.strokeConfigs, outerEffectTextCoverConfig.strokeConfigs) && Intrinsics.areEqual(this.shadowConfig, outerEffectTextCoverConfig.shadowConfig);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.textColorStart.hashCode() * 31) + this.textColorEnd.hashCode()) * 31) + this.gradientType) * 31) + this.gradientOrientation) * 31) + this.paintStyle) * 31) + Float.floatToIntBits(this.offsetX)) * 31) + Float.floatToIntBits(this.offsetY)) * 31) + this.strokeConfigs.hashCode()) * 31;
        OuterEffectTextShadowConfig outerEffectTextShadowConfig = this.shadowConfig;
        return iHashCode + (outerEffectTextShadowConfig == null ? 0 : outerEffectTextShadowConfig.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OuterEffectTextCoverConfig(textColorStart=");
        sb.append(this.textColorStart);
        sb.append(", textColorEnd=");
        sb.append(this.textColorEnd);
        sb.append(", gradientType=");
        sb.append(this.gradientType);
        sb.append(", gradientOrientation=");
        sb.append(this.gradientOrientation);
        sb.append(", paintStyle=");
        sb.append(this.paintStyle);
        sb.append(", offsetX=");
        sb.append(this.offsetX);
        sb.append(", offsetY=");
        sb.append(this.offsetY);
        sb.append(", strokeConfigs=");
        sb.append(this.strokeConfigs);
        sb.append(", shadowConfig=");
        sb.append(this.shadowConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.textColorStart);
        dest.writeString(this.textColorEnd);
        dest.writeInt(this.gradientType);
        dest.writeInt(this.gradientOrientation);
        dest.writeInt(this.paintStyle);
        dest.writeFloat(this.offsetX);
        dest.writeFloat(this.offsetY);
        List<OuterEffectTextStrokeConfig> list = this.strokeConfigs;
        dest.writeInt(list.size());
        Iterator<OuterEffectTextStrokeConfig> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
        OuterEffectTextShadowConfig outerEffectTextShadowConfig = this.shadowConfig;
        if (outerEffectTextShadowConfig == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            outerEffectTextShadowConfig.writeToParcel(dest, i);
        }
    }

    public final int getGradientOrientation() {
        return this.gradientOrientation;
    }

    public final int getGradientType() {
        return this.gradientType;
    }

    public final float getOffsetX() {
        return this.offsetX;
    }

    public final float getOffsetY() {
        return this.offsetY;
    }

    public final int getPaintStyle() {
        return this.paintStyle;
    }

    public final OuterEffectTextShadowConfig getShadowConfig() {
        return this.shadowConfig;
    }

    public final List<OuterEffectTextStrokeConfig> getStrokeConfigs() {
        return this.strokeConfigs;
    }

    public final String getTextColorEnd() {
        return this.textColorEnd;
    }

    public final String getTextColorStart() {
        return this.textColorStart;
    }

    public OuterEffectTextCoverConfig() {
        this("#ffff0000", "#ff0000ff", EffectTextGradientType.NONE.getType(), EffectTextGradientOrientation.VERTICAL.getOrientation(), Paint.Style.STROKE.ordinal(), 0.0f, 0.0f, new ArrayList(), null);
    }

    public OuterEffectTextCoverConfig(String textColorStart, String textColorEnd, int i, int i2, int i3, float f, float f2, List<OuterEffectTextStrokeConfig> strokeConfigs, OuterEffectTextShadowConfig outerEffectTextShadowConfig) {
        Intrinsics.checkNotNullParameter(textColorStart, "textColorStart");
        Intrinsics.checkNotNullParameter(textColorEnd, "textColorEnd");
        Intrinsics.checkNotNullParameter(strokeConfigs, "strokeConfigs");
        this.textColorStart = textColorStart;
        this.textColorEnd = textColorEnd;
        this.gradientType = i;
        this.gradientOrientation = i2;
        this.paintStyle = i3;
        this.offsetX = f;
        this.offsetY = f2;
        this.strokeConfigs = strokeConfigs;
        this.shadowConfig = outerEffectTextShadowConfig;
    }
}
