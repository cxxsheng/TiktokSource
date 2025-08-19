package com.ss.android.ugc.aweme.im.sdk.chat.playpanel;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FeaturePanelConf implements Serializable, Parcelable {
    public static final Parcelable.Creator<FeaturePanelConf> CREATOR = new C445510HSg(FeaturePanelConf.class);

    @SerializedName("background_color_light")
    public String backgroundColor;

    @SerializedName("background_color_dark")
    public String backgroundColorDark;

    @SerializedName("badge")
    public FeaturePanelItemBadge badge;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("description_params")
    public List<PlayPanelMatchParam> descriptionParams;

    @SerializedName("dynamic")
    public DynamicConfig dynamicConfig;

    @SerializedName("feature")
    public ConfigFeature feature;

    @SerializedName("icon")
    public String icon;

    @SerializedName("icon_dark")
    public String iconDark;

    @SerializedName("icon_ring")
    public IconRing iconRing;

    @SerializedName("key")
    public String key;

    @SerializedName("mob_ext")
    public Map<String, String> mobExt;

    @SerializedName("operation")
    public Integer operation;

    @SerializedName("priority")
    public Float priority;

    @SerializedName("sub_title_text_color_light")
    public String subTitleColor;

    @SerializedName("sub_title_text_color_dark")
    public String subTitleColorDark;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("title_text_color_light")
    public String titleColor;

    @SerializedName("title_text_color_dark")
    public String titleColorDark;

    @SerializedName("title_params")
    public List<PlayPanelMatchParam> titleParams;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.key);
        if (this.operation == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.operation.intValue());
        }
        parcel.writeString(this.title);
        parcel.writeTypedList(this.titleParams);
        parcel.writeString(this.description);
        parcel.writeTypedList(this.descriptionParams);
        parcel.writeString(this.icon);
        parcel.writeString(this.iconDark);
        if (this.priority == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.priority.floatValue());
        }
        parcel.writeString(this.titleColor);
        parcel.writeString(this.titleColorDark);
        parcel.writeString(this.subTitleColor);
        parcel.writeString(this.subTitleColorDark);
        parcel.writeString(this.backgroundColor);
        parcel.writeString(this.backgroundColorDark);
        parcel.writeMap(this.mobExt);
        parcel.writeParcelable(this.iconRing, i);
        parcel.writeParcelable(this.feature, i);
        parcel.writeParcelable(this.dynamicConfig, i);
        parcel.writeParcelable(this.badge, i);
    }

    public FeaturePanelConf() {
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getBackgroundColorDark() {
        return this.backgroundColorDark;
    }

    public final FeaturePanelItemBadge getBadge() {
        return this.badge;
    }

    public final String getDescription() {
        return this.description;
    }

    public final List<PlayPanelMatchParam> getDescriptionParams() {
        return this.descriptionParams;
    }

    public final DynamicConfig getDynamicConfig() {
        return this.dynamicConfig;
    }

    public final ConfigFeature getFeature() {
        return this.feature;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getIconDark() {
        return this.iconDark;
    }

    public final IconRing getIconRing() {
        return this.iconRing;
    }

    public final String getKey() {
        return this.key;
    }

    public final Map<String, String> getMobExt() {
        return this.mobExt;
    }

    public final Integer getOperation() {
        return this.operation;
    }

    public final Float getPriority() {
        return this.priority;
    }

    public final String getSubTitleColor() {
        return this.subTitleColor;
    }

    public final String getSubTitleColorDark() {
        return this.subTitleColorDark;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleColor() {
        return this.titleColor;
    }

    public final String getTitleColorDark() {
        return this.titleColorDark;
    }

    public final List<PlayPanelMatchParam> getTitleParams() {
        return this.titleParams;
    }

    public final FeaturePanelConf cloneUsingGson() {
        FeaturePanelConf featurePanelConf = (FeaturePanelConf) GsonUtil.LJ(FeaturePanelConf.class, GsonUtil.LJIIJJI(this));
        if (featurePanelConf == null) {
            return this;
        }
        return featurePanelConf;
    }

    public final void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public final void setBackgroundColorDark(String str) {
        this.backgroundColorDark = str;
    }

    public final void setBadge(FeaturePanelItemBadge featurePanelItemBadge) {
        this.badge = featurePanelItemBadge;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setDescriptionParams(List<PlayPanelMatchParam> list) {
        this.descriptionParams = list;
    }

    public final void setDynamicConfig(DynamicConfig dynamicConfig) {
        this.dynamicConfig = dynamicConfig;
    }

    public final void setFeature(ConfigFeature configFeature) {
        this.feature = configFeature;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setIconDark(String str) {
        this.iconDark = str;
    }

    public final void setIconRing(IconRing iconRing) {
        this.iconRing = iconRing;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public final void setMobExt(Map<String, String> map) {
        this.mobExt = map;
    }

    public final void setOperation(Integer num) {
        this.operation = num;
    }

    public final void setSubTitleColor(String str) {
        this.subTitleColor = str;
    }

    public final void setSubTitleColorDark(String str) {
        this.subTitleColorDark = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTitleColor(String str) {
        this.titleColor = str;
    }

    public final void setTitleColorDark(String str) {
        this.titleColorDark = str;
    }

    public final void setTitleParams(List<PlayPanelMatchParam> list) {
        this.titleParams = list;
    }

    public final void applyDiff(FeaturePanelConf diffButtonConf) {
        Intrinsics.checkNotNullParameter(diffButtonConf, "diffButtonConf");
        Float f = diffButtonConf.priority;
        if (f != null) {
            this.priority = Float.valueOf(f.floatValue());
        }
        String str = diffButtonConf.title;
        if (str != null) {
            this.title = str;
        }
        List<PlayPanelMatchParam> list = diffButtonConf.titleParams;
        if (list != null) {
            this.titleParams = list;
        }
        String str2 = diffButtonConf.description;
        if (str2 != null) {
            this.description = str2;
        }
        List<PlayPanelMatchParam> list2 = diffButtonConf.descriptionParams;
        if (list2 != null) {
            this.descriptionParams = list2;
        }
        String str3 = diffButtonConf.icon;
        if (str3 != null) {
            this.icon = str3;
        }
        String str4 = diffButtonConf.iconDark;
        if (str4 != null) {
            this.iconDark = str4;
        }
        String str5 = diffButtonConf.titleColor;
        if (str5 != null) {
            this.titleColor = str5;
        }
        String str6 = diffButtonConf.titleColorDark;
        if (str6 != null) {
            this.titleColorDark = str6;
        }
        String str7 = diffButtonConf.subTitleColor;
        if (str7 != null) {
            this.subTitleColor = str7;
        }
        String str8 = diffButtonConf.subTitleColorDark;
        if (str8 != null) {
            this.subTitleColorDark = str8;
        }
        String str9 = diffButtonConf.backgroundColor;
        if (str9 != null) {
            this.backgroundColor = str9;
        }
        String str10 = diffButtonConf.backgroundColorDark;
        if (str10 != null) {
            this.backgroundColorDark = str10;
        }
        IconRing iconRing = diffButtonConf.iconRing;
        if (iconRing != null) {
            this.iconRing = iconRing;
        }
        ConfigFeature configFeature = diffButtonConf.feature;
        if (configFeature != null) {
            this.feature = configFeature;
        }
        Map<String, String> map = diffButtonConf.mobExt;
        if (map != null) {
            this.mobExt = map;
        }
        DynamicConfig dynamicConfig = diffButtonConf.dynamicConfig;
        if (dynamicConfig != null) {
            this.dynamicConfig = dynamicConfig;
        }
        FeaturePanelItemBadge featurePanelItemBadge = diffButtonConf.badge;
        if (featurePanelItemBadge != null) {
            this.badge = featurePanelItemBadge;
        }
    }

    public FeaturePanelConf(Parcel parcel) {
        this.key = parcel.readString();
        if (parcel.readByte() == 0) {
            this.operation = null;
        } else {
            this.operation = Integer.valueOf(parcel.readInt());
        }
        this.title = parcel.readString();
        Parcelable.Creator<PlayPanelMatchParam> creator = PlayPanelMatchParam.CREATOR;
        this.titleParams = parcel.createTypedArrayList(creator);
        this.description = parcel.readString();
        this.descriptionParams = parcel.createTypedArrayList(creator);
        this.icon = parcel.readString();
        this.iconDark = parcel.readString();
        if (parcel.readByte() == 0) {
            this.priority = null;
        } else {
            this.priority = Float.valueOf(parcel.readFloat());
        }
        this.titleColor = parcel.readString();
        this.titleColorDark = parcel.readString();
        this.subTitleColor = parcel.readString();
        this.subTitleColorDark = parcel.readString();
        this.backgroundColor = parcel.readString();
        this.backgroundColorDark = parcel.readString();
        this.mobExt = parcel.readHashMap(FeaturePanelConf.class.getClassLoader());
        this.iconRing = (IconRing) parcel.readParcelable(IconRing.class.getClassLoader());
        this.feature = (ConfigFeature) parcel.readParcelable(ConfigFeature.class.getClassLoader());
        this.dynamicConfig = (DynamicConfig) parcel.readParcelable(DynamicConfig.class.getClassLoader());
        this.badge = (FeaturePanelItemBadge) parcel.readParcelable(FeaturePanelItemBadge.class.getClassLoader());
    }
}
