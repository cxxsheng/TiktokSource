package com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel;

import X.C445510HSg;
import X.InterfaceC1735810vA8;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PlusPanelStruct implements Serializable, InterfaceC1735810vA8<PlusPanelStruct>, Parcelable {
    public static final Parcelable.Creator<PlusPanelStruct> CREATOR = new C445510HSg(PlusPanelStruct.class);

    @SerializedName("action")
    public String action;

    @SerializedName("action_type")
    public Integer actionType;

    @SerializedName("check_ext")
    public Map<String, String> checkExt;

    @SerializedName("ext")
    public Map<String, String> ext;

    @SerializedName("background_color_dark")
    public String iconBgDark;

    @SerializedName("background_color_light")
    public String iconBgLight;

    @SerializedName("icon_dark")
    public String iconDark;

    @SerializedName("icon_light")
    public String iconLight;

    @SerializedName("index_local")
    public Integer index;

    @SerializedName("need_check_available")
    public Boolean needCheckAvailable;

    @SerializedName("badge")
    public PlusPanelBadge plusPanelBadge;

    @SerializedName("plus_panel_badge")
    public PlusPanelBadgeStrategy plusPanelBadgeStrategy;

    @SerializedName("plus_panel_type")
    public Integer plusPanelType;

    @SerializedName("show_status")
    public Integer showStatus;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.index == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.index.intValue());
        }
        if (this.plusPanelType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.plusPanelType.intValue());
        }
        parcel.writeString(this.title);
        parcel.writeString(this.iconLight);
        parcel.writeString(this.iconDark);
        parcel.writeString(this.iconBgLight);
        parcel.writeString(this.iconBgDark);
        if (this.actionType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.actionType.intValue());
        }
        parcel.writeString(this.action);
        parcel.writeMap(this.ext);
        parcel.writeParcelable(this.plusPanelBadgeStrategy, i);
        if (this.showStatus == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.showStatus.intValue());
        }
        parcel.writeMap(this.checkExt);
        if (this.needCheckAvailable == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.needCheckAvailable.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.plusPanelBadge, i);
    }

    public final String getAction() {
        return this.action;
    }

    public final Integer getActionType() {
        return this.actionType;
    }

    public final Map<String, String> getCheckExt() {
        return this.checkExt;
    }

    public final Map<String, String> getExt() {
        return this.ext;
    }

    public final String getIconBgDark() {
        return this.iconBgDark;
    }

    public final String getIconBgLight() {
        return this.iconBgLight;
    }

    public final String getIconDark() {
        return this.iconDark;
    }

    public final String getIconLight() {
        return this.iconLight;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final Boolean getNeedCheckAvailable() {
        return this.needCheckAvailable;
    }

    public final PlusPanelBadge getPlusPanelBadge() {
        return this.plusPanelBadge;
    }

    public final PlusPanelBadgeStrategy getPlusPanelBadgeStrategy() {
        return this.plusPanelBadgeStrategy;
    }

    public final Integer getPlusPanelType() {
        return this.plusPanelType;
    }

    public final Integer getShowStatus() {
        return this.showStatus;
    }

    public final String getTitle() {
        return this.title;
    }

    public PlusPanelStruct() {
        this.needCheckAvailable = Boolean.FALSE;
    }

    @Override // X.InterfaceC1735810vA8
    public String buildIndex() {
        return String.valueOf(this.plusPanelType);
    }

    /* renamed from: cloneDefault, reason: merged with bridge method [inline-methods] */
    public PlusPanelStruct m909cloneDefault() {
        PlusPanelStruct plusPanelStruct = new PlusPanelStruct();
        LIZ(plusPanelStruct, this);
        return plusPanelStruct;
    }

    public final String getChannelBadgeText() {
        PlusPanelBadgeStrategy plusPanelBadgeStrategy = this.plusPanelBadgeStrategy;
        if (plusPanelBadgeStrategy != null) {
            return plusPanelBadgeStrategy.getTitle();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n[plus_panel_type:");
        sb.append(this.plusPanelType);
        sb.append(", title: ");
        sb.append(this.title);
        sb.append(", iconLight:");
        sb.append(this.iconLight);
        sb.append(", inconDark: ");
        sb.append(this.iconDark);
        sb.append(", show_status:");
        sb.append(this.showStatus);
        sb.append(", action_type:");
        sb.append(this.actionType);
        sb.append(",action: ");
        sb.append(this.action);
        sb.append(",need_check_available: ");
        sb.append(this.needCheckAvailable);
        sb.append(" ]");
        return StringBuilderCache.release(sb);
    }

    public final void setAction(String str) {
        this.action = str;
    }

    public final void setActionType(Integer num) {
        this.actionType = num;
    }

    public final void setCheckExt(Map<String, String> map) {
        this.checkExt = map;
    }

    public final void setExt(Map<String, String> map) {
        this.ext = map;
    }

    public final void setIconBgDark(String str) {
        this.iconBgDark = str;
    }

    public final void setIconBgLight(String str) {
        this.iconBgLight = str;
    }

    public final void setIconDark(String str) {
        this.iconDark = str;
    }

    public final void setIconLight(String str) {
        this.iconLight = str;
    }

    public final void setIndex(Integer num) {
        this.index = num;
    }

    public final void setNeedCheckAvailable(Boolean bool) {
        this.needCheckAvailable = bool;
    }

    public final void setPlusPanelBadge(PlusPanelBadge plusPanelBadge) {
        this.plusPanelBadge = plusPanelBadge;
    }

    public final void setPlusPanelBadgeStrategy(PlusPanelBadgeStrategy plusPanelBadgeStrategy) {
        this.plusPanelBadgeStrategy = plusPanelBadgeStrategy;
    }

    public final void setPlusPanelType(Integer num) {
        this.plusPanelType = num;
    }

    public final void setShowStatus(Integer num) {
        this.showStatus = num;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    @Override // X.InterfaceC1735810vA8
    public void clearWithIndex(int i) {
        LIZ(this, null);
        this.index = Integer.valueOf(i);
    }

    public void fillDataWithIndexNode(PlusPanelStruct indexNode) {
        Intrinsics.checkNotNullParameter(indexNode, "indexNode");
        LIZ(this, indexNode);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.InterfaceC1735810vA8
    public PlusPanelStruct buildIndexNode(int i) {
        PlusPanelStruct plusPanelStructM909cloneDefault = (PlusPanelStruct) GsonUtil.LJII(PlusPanelStruct.class, GsonUtil.LJIIJJI(this));
        if (plusPanelStructM909cloneDefault == null) {
            plusPanelStructM909cloneDefault = m909cloneDefault();
        }
        plusPanelStructM909cloneDefault.index = Integer.valueOf(i);
        return plusPanelStructM909cloneDefault;
    }

    public PlusPanelStruct(Parcel parcel) {
        boolean z;
        this.needCheckAvailable = Boolean.FALSE;
        if (parcel.readByte() == 0) {
            this.index = null;
        } else {
            this.index = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.plusPanelType = null;
        } else {
            this.plusPanelType = Integer.valueOf(parcel.readInt());
        }
        this.title = parcel.readString();
        this.iconLight = parcel.readString();
        this.iconDark = parcel.readString();
        this.iconBgLight = parcel.readString();
        this.iconBgDark = parcel.readString();
        if (parcel.readByte() == 0) {
            this.actionType = null;
        } else {
            this.actionType = Integer.valueOf(parcel.readInt());
        }
        this.action = parcel.readString();
        this.ext = parcel.readHashMap(PlusPanelStruct.class.getClassLoader());
        this.plusPanelBadgeStrategy = (PlusPanelBadgeStrategy) parcel.readParcelable(PlusPanelBadgeStrategy.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.showStatus = null;
        } else {
            this.showStatus = Integer.valueOf(parcel.readInt());
        }
        this.checkExt = parcel.readHashMap(PlusPanelStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.needCheckAvailable = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.needCheckAvailable = Boolean.valueOf(z);
        }
        this.plusPanelBadge = (PlusPanelBadge) parcel.readParcelable(PlusPanelBadge.class.getClassLoader());
    }

    public static void LIZ(PlusPanelStruct plusPanelStruct, PlusPanelStruct plusPanelStruct2) {
        Integer num;
        Integer num2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Integer num3;
        String str6;
        Map<String, String> map;
        PlusPanelBadgeStrategy plusPanelBadgeStrategy;
        Integer num4;
        Map<String, String> map2;
        Boolean bool;
        PlusPanelBadge plusPanelBadge = null;
        if (plusPanelStruct2 != null) {
            num = plusPanelStruct2.index;
        } else {
            num = null;
        }
        plusPanelStruct.index = num;
        if (plusPanelStruct2 != null) {
            num2 = plusPanelStruct2.plusPanelType;
        } else {
            num2 = null;
        }
        plusPanelStruct.plusPanelType = num2;
        if (plusPanelStruct2 != null) {
            str = plusPanelStruct2.title;
        } else {
            str = null;
        }
        plusPanelStruct.title = str;
        if (plusPanelStruct2 != null) {
            str2 = plusPanelStruct2.iconLight;
        } else {
            str2 = null;
        }
        plusPanelStruct.iconLight = str2;
        if (plusPanelStruct2 != null) {
            str3 = plusPanelStruct2.iconDark;
        } else {
            str3 = null;
        }
        plusPanelStruct.iconDark = str3;
        if (plusPanelStruct2 != null) {
            str4 = plusPanelStruct2.iconBgLight;
        } else {
            str4 = null;
        }
        plusPanelStruct.iconBgLight = str4;
        if (plusPanelStruct2 != null) {
            str5 = plusPanelStruct2.iconBgDark;
        } else {
            str5 = null;
        }
        plusPanelStruct.iconBgDark = str5;
        if (plusPanelStruct2 != null) {
            num3 = plusPanelStruct2.actionType;
        } else {
            num3 = null;
        }
        plusPanelStruct.actionType = num3;
        if (plusPanelStruct2 != null) {
            str6 = plusPanelStruct2.action;
        } else {
            str6 = null;
        }
        plusPanelStruct.action = str6;
        if (plusPanelStruct2 != null) {
            map = plusPanelStruct2.ext;
        } else {
            map = null;
        }
        plusPanelStruct.ext = map;
        if (plusPanelStruct2 != null) {
            plusPanelBadgeStrategy = plusPanelStruct2.plusPanelBadgeStrategy;
        } else {
            plusPanelBadgeStrategy = null;
        }
        plusPanelStruct.plusPanelBadgeStrategy = plusPanelBadgeStrategy;
        if (plusPanelStruct2 != null) {
            num4 = plusPanelStruct2.showStatus;
        } else {
            num4 = null;
        }
        plusPanelStruct.showStatus = num4;
        if (plusPanelStruct2 != null) {
            map2 = plusPanelStruct2.checkExt;
        } else {
            map2 = null;
        }
        plusPanelStruct.checkExt = map2;
        if (plusPanelStruct2 != null) {
            bool = plusPanelStruct2.needCheckAvailable;
        } else {
            bool = null;
        }
        plusPanelStruct.needCheckAvailable = bool;
        if (plusPanelStruct2 != null) {
            plusPanelBadge = plusPanelStruct2.plusPanelBadge;
        }
        plusPanelStruct.plusPanelBadge = plusPanelBadge;
    }
}
