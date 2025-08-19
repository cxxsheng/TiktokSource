package com.ss.ugc.aweme.pixelplastic;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.pixelplastic.AiPortraitTemplateEditInfo;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticAigcInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PixelPlasticAigcInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<PixelPlasticAigcInfo> CREATOR = new Parcelable.Creator<PixelPlasticAigcInfo>() { // from class: X.0GbR
        @Override // android.os.Parcelable.Creator
        public final PixelPlasticAigcInfo[] newArray(int i) {
            return new PixelPlasticAigcInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PixelPlasticAigcInfo createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Long lValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ArrayList arrayList = null;
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() != 0) {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(AiPortraitTemplateEditInfo.CREATOR.createFromParcel(parcel));
                }
            }
            return new PixelPlasticAigcInfo(string, z, z2, lValueOf, arrayList);
        }
    };

    @SerializedName("ai_portrait_template_infos")
    public List<AiPortraitTemplateEditInfo> aiPortraitTemplateInfos;

    @SerializedName("aigc_blocking_ui")
    public boolean aigcBlockingUI;

    @SerializedName("portrait_aigc_template")
    public boolean aigcPortraitTemplate;

    @SerializedName("template_consume_duration_ms")
    public Long templateConsumeDuration;

    @SerializedName("template_id")
    public String templateId;

    public final PixelPlasticAigcInfo copy(String str, boolean z, boolean z2, Long l, List<AiPortraitTemplateEditInfo> list) {
        return new PixelPlasticAigcInfo(str, z, z2, l, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PixelPlasticAigcInfo)) {
            return false;
        }
        PixelPlasticAigcInfo pixelPlasticAigcInfo = (PixelPlasticAigcInfo) obj;
        return Intrinsics.areEqual(this.templateId, pixelPlasticAigcInfo.templateId) && this.aigcBlockingUI == pixelPlasticAigcInfo.aigcBlockingUI && this.aigcPortraitTemplate == pixelPlasticAigcInfo.aigcPortraitTemplate && Intrinsics.areEqual(this.templateConsumeDuration, pixelPlasticAigcInfo.templateConsumeDuration) && Intrinsics.areEqual(this.aiPortraitTemplateInfos, pixelPlasticAigcInfo.aiPortraitTemplateInfos);
    }

    public int hashCode() {
        String str = this.templateId;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + (this.aigcBlockingUI ? 1231 : 1237)) * 31) + (this.aigcPortraitTemplate ? 1231 : 1237)) * 31;
        Long l = this.templateConsumeDuration;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        List<AiPortraitTemplateEditInfo> list = this.aiPortraitTemplateInfos;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PixelPlasticAigcInfo(templateId=");
        sb.append(this.templateId);
        sb.append(", aigcBlockingUI=");
        sb.append(this.aigcBlockingUI);
        sb.append(", aigcPortraitTemplate=");
        sb.append(this.aigcPortraitTemplate);
        sb.append(", templateConsumeDuration=");
        sb.append(this.templateConsumeDuration);
        sb.append(", aiPortraitTemplateInfos=");
        sb.append(this.aiPortraitTemplateInfos);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.templateId);
        dest.writeInt(this.aigcBlockingUI ? 1 : 0);
        dest.writeInt(this.aigcPortraitTemplate ? 1 : 0);
        Long l = this.templateConsumeDuration;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        List<AiPortraitTemplateEditInfo> list = this.aiPortraitTemplateInfos;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<AiPortraitTemplateEditInfo> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
    }

    public final List<AiPortraitTemplateEditInfo> getAiPortraitTemplateInfos() {
        return this.aiPortraitTemplateInfos;
    }

    public final boolean getAigcBlockingUI() {
        return this.aigcBlockingUI;
    }

    public final boolean getAigcPortraitTemplate() {
        return this.aigcPortraitTemplate;
    }

    public final Long getTemplateConsumeDuration() {
        return this.templateConsumeDuration;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public PixelPlasticAigcInfo() {
        this(null, false, false, null, null);
    }

    public final void setAiPortraitTemplateInfos(List<AiPortraitTemplateEditInfo> list) {
        this.aiPortraitTemplateInfos = list;
    }

    public final void setAigcBlockingUI(boolean z) {
        this.aigcBlockingUI = z;
    }

    public final void setAigcPortraitTemplate(boolean z) {
        this.aigcPortraitTemplate = z;
    }

    public final void setTemplateConsumeDuration(Long l) {
        this.templateConsumeDuration = l;
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public PixelPlasticAigcInfo(String str, boolean z, boolean z2, Long l, List<AiPortraitTemplateEditInfo> list) {
        this.templateId = str;
        this.aigcBlockingUI = z;
        this.aigcPortraitTemplate = z2;
        this.templateConsumeDuration = l;
        this.aiPortraitTemplateInfos = list;
    }
}
