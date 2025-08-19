package com.ss.android.ugc.aweme.editSticker.text.bean;

import android.graphics.Paint;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextGradientOrientation;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextGradientType;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextCoverConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextShadowConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextStrokeConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class InnerEffectTextCoverConfig implements Parcelable {
    public static final Parcelable.Creator<InnerEffectTextCoverConfig> CREATOR = new Parcelable.Creator<InnerEffectTextCoverConfig>() { // from class: X.0vof
        @Override // android.os.Parcelable.Creator
        public final InnerEffectTextCoverConfig[] newArray(int i) {
            return new InnerEffectTextCoverConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InnerEffectTextCoverConfig createFromParcel(Parcel parcel) {
            InnerEffectTextShadowConfig innerEffectTextShadowConfigCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            EffectTextGradientType effectTextGradientTypeValueOf = EffectTextGradientType.valueOf(parcel.readString());
            EffectTextGradientOrientation effectTextGradientOrientationValueOf = EffectTextGradientOrientation.valueOf(parcel.readString());
            Paint.Style styleValueOf = Paint.Style.valueOf(parcel.readString());
            float f = parcel.readFloat();
            float f2 = parcel.readFloat();
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(InnerEffectTextStrokeConfig.CREATOR.createFromParcel(parcel));
            }
            if (parcel.readInt() == 0) {
                innerEffectTextShadowConfigCreateFromParcel = null;
            } else {
                innerEffectTextShadowConfigCreateFromParcel = InnerEffectTextShadowConfig.CREATOR.createFromParcel(parcel);
            }
            return new InnerEffectTextCoverConfig(i, i2, effectTextGradientTypeValueOf, effectTextGradientOrientationValueOf, styleValueOf, f, f2, arrayList, innerEffectTextShadowConfigCreateFromParcel);
        }
    };
    public final EffectTextGradientOrientation gradientOrientation;
    public final EffectTextGradientType gradientType;
    public final float offsetX;
    public final float offsetY;
    public final Paint.Style paintStyle;
    public final InnerEffectTextShadowConfig shadowConfig;
    public final List<InnerEffectTextStrokeConfig> strokeConfigs;
    public final int textColorEnd;
    public final int textColorStart;

    public final InnerEffectTextCoverConfig copy(int i, int i2, EffectTextGradientType gradientType, EffectTextGradientOrientation gradientOrientation, Paint.Style paintStyle, float f, float f2, List<InnerEffectTextStrokeConfig> strokeConfigs, InnerEffectTextShadowConfig innerEffectTextShadowConfig) {
        Intrinsics.checkNotNullParameter(gradientType, "gradientType");
        Intrinsics.checkNotNullParameter(gradientOrientation, "gradientOrientation");
        Intrinsics.checkNotNullParameter(paintStyle, "paintStyle");
        Intrinsics.checkNotNullParameter(strokeConfigs, "strokeConfigs");
        return new InnerEffectTextCoverConfig(i, i2, gradientType, gradientOrientation, paintStyle, f, f2, strokeConfigs, innerEffectTextShadowConfig);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InnerEffectTextCoverConfig)) {
            return false;
        }
        InnerEffectTextCoverConfig innerEffectTextCoverConfig = (InnerEffectTextCoverConfig) obj;
        return this.textColorStart == innerEffectTextCoverConfig.textColorStart && this.textColorEnd == innerEffectTextCoverConfig.textColorEnd && this.gradientType == innerEffectTextCoverConfig.gradientType && this.gradientOrientation == innerEffectTextCoverConfig.gradientOrientation && this.paintStyle == innerEffectTextCoverConfig.paintStyle && Float.compare(this.offsetX, innerEffectTextCoverConfig.offsetX) == 0 && Float.compare(this.offsetY, innerEffectTextCoverConfig.offsetY) == 0 && Intrinsics.areEqual(this.strokeConfigs, innerEffectTextCoverConfig.strokeConfigs) && Intrinsics.areEqual(this.shadowConfig, innerEffectTextCoverConfig.shadowConfig);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.textColorStart * 31) + this.textColorEnd) * 31) + this.gradientType.hashCode()) * 31) + this.gradientOrientation.hashCode()) * 31) + this.paintStyle.hashCode()) * 31) + Float.floatToIntBits(this.offsetX)) * 31) + Float.floatToIntBits(this.offsetY)) * 31) + this.strokeConfigs.hashCode()) * 31;
        InnerEffectTextShadowConfig innerEffectTextShadowConfig = this.shadowConfig;
        return iHashCode + (innerEffectTextShadowConfig == null ? 0 : innerEffectTextShadowConfig.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InnerEffectTextCoverConfig(textColorStart=");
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
        dest.writeInt(this.textColorStart);
        dest.writeInt(this.textColorEnd);
        dest.writeString(this.gradientType.name());
        dest.writeString(this.gradientOrientation.name());
        dest.writeString(this.paintStyle.name());
        dest.writeFloat(this.offsetX);
        dest.writeFloat(this.offsetY);
        List<InnerEffectTextStrokeConfig> list = this.strokeConfigs;
        dest.writeInt(list.size());
        Iterator<InnerEffectTextStrokeConfig> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
        InnerEffectTextShadowConfig innerEffectTextShadowConfig = this.shadowConfig;
        if (innerEffectTextShadowConfig == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            innerEffectTextShadowConfig.writeToParcel(dest, i);
        }
    }

    public final EffectTextGradientOrientation getGradientOrientation() {
        return this.gradientOrientation;
    }

    public final EffectTextGradientType getGradientType() {
        return this.gradientType;
    }

    public final float getOffsetX() {
        return this.offsetX;
    }

    public final float getOffsetY() {
        return this.offsetY;
    }

    public final Paint.Style getPaintStyle() {
        return this.paintStyle;
    }

    public final InnerEffectTextShadowConfig getShadowConfig() {
        return this.shadowConfig;
    }

    public final List<InnerEffectTextStrokeConfig> getStrokeConfigs() {
        return this.strokeConfigs;
    }

    public final int getTextColorEnd() {
        return this.textColorEnd;
    }

    public final int getTextColorStart() {
        return this.textColorStart;
    }

    public InnerEffectTextCoverConfig() {
        this(-65536, -16776961, EffectTextGradientType.NONE, EffectTextGradientOrientation.VERTICAL, Paint.Style.STROKE, 0.0f, 0.0f, new ArrayList(), null);
    }

    public InnerEffectTextCoverConfig(int i, int i2, EffectTextGradientType gradientType, EffectTextGradientOrientation gradientOrientation, Paint.Style paintStyle, float f, float f2, List<InnerEffectTextStrokeConfig> strokeConfigs, InnerEffectTextShadowConfig innerEffectTextShadowConfig) {
        Intrinsics.checkNotNullParameter(gradientType, "gradientType");
        Intrinsics.checkNotNullParameter(gradientOrientation, "gradientOrientation");
        Intrinsics.checkNotNullParameter(paintStyle, "paintStyle");
        Intrinsics.checkNotNullParameter(strokeConfigs, "strokeConfigs");
        this.textColorStart = i;
        this.textColorEnd = i2;
        this.gradientType = gradientType;
        this.gradientOrientation = gradientOrientation;
        this.paintStyle = paintStyle;
        this.offsetX = f;
        this.offsetY = f2;
        this.strokeConfigs = strokeConfigs;
        this.shadowConfig = innerEffectTextShadowConfig;
    }
}
