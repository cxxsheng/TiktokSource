package com.ss.ugc.aweme.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.sticker.BasicConfig;
import com.ss.ugc.aweme.sticker.QuickFlashStickerConfig;
import com.ss.ugc.aweme.sticker.QuickFlashStickerEditType;
import com.ss.ugc.aweme.sticker.QuickFlashStickerStyleType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class QuickFlashStickerConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<QuickFlashStickerConfig> CREATOR = new Parcelable.Creator<QuickFlashStickerConfig>() { // from class: X.0LEb
        @Override // android.os.Parcelable.Creator
        public final QuickFlashStickerConfig[] newArray(int i) {
            return new QuickFlashStickerConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final QuickFlashStickerConfig createFromParcel(Parcel parcel) {
            Long lValueOf;
            QuickFlashStickerStyleType quickFlashStickerStyleTypeValueOf;
            QuickFlashStickerEditType quickFlashStickerEditTypeValueOf;
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            boolean z3;
            Boolean boolValueOf3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            Boolean boolValueOf4 = null;
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            boolean z4 = false;
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(QuickFlashStickerConfig.class.getClassLoader()));
            }
            BasicConfig basicConfig = (BasicConfig) parcel.readParcelable(QuickFlashStickerConfig.class.getClassLoader());
            if (parcel.readInt() == 0) {
                quickFlashStickerStyleTypeValueOf = null;
            } else {
                quickFlashStickerStyleTypeValueOf = QuickFlashStickerStyleType.valueOf(parcel.readString());
            }
            if (parcel.readInt() == 0) {
                quickFlashStickerEditTypeValueOf = null;
            } else {
                quickFlashStickerEditTypeValueOf = QuickFlashStickerEditType.valueOf(parcel.readString());
            }
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z4 = true;
                }
                boolValueOf4 = Boolean.valueOf(z4);
            }
            return new QuickFlashStickerConfig(string, string2, lValueOf, arrayList, basicConfig, quickFlashStickerStyleTypeValueOf, quickFlashStickerEditTypeValueOf, boolValueOf, string3, boolValueOf2, boolValueOf3, boolValueOf4);
        }
    };

    @SerializedName("auto_edit")
    public Boolean autoEdit;

    @SerializedName("auto_merge")
    public Boolean autoMerge;

    @SerializedName("basic")
    public BasicConfig basic;

    @SerializedName("creator_uid")
    public Long creatorUid;

    @SerializedName("flash_edit_type")
    public QuickFlashStickerEditType flashEditType;

    @SerializedName("flash_style_type")
    public QuickFlashStickerStyleType flashStyleType;

    @SerializedName("is_use_music")
    public Boolean isUseMusic;

    @SerializedName("move_to_auto_place")
    public Boolean moveToAutoPlace;

    @SerializedName("speak_id")
    public String speakId;

    @SerializedName("sticker_id")
    public String stickerId;

    @SerializedName("text_info")
    public String textInfo;

    @SerializedName("user_infos")
    public List<QuickFlashStickerUri> userInfos;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.stickerId);
        dest.writeString(this.textInfo);
        Long l = this.creatorUid;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        List<QuickFlashStickerUri> list = this.userInfos;
        dest.writeInt(list.size());
        Iterator<QuickFlashStickerUri> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeParcelable(this.basic, i);
        QuickFlashStickerStyleType quickFlashStickerStyleType = this.flashStyleType;
        if (quickFlashStickerStyleType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(quickFlashStickerStyleType.name());
        }
        QuickFlashStickerEditType quickFlashStickerEditType = this.flashEditType;
        if (quickFlashStickerEditType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(quickFlashStickerEditType.name());
        }
        Boolean bool = this.isUseMusic;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.speakId);
        Boolean bool2 = this.autoEdit;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.autoMerge;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.moveToAutoPlace;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
    }

    public final Boolean getAutoEdit() {
        return this.autoEdit;
    }

    public final Boolean getAutoMerge() {
        return this.autoMerge;
    }

    public final BasicConfig getBasic() {
        return this.basic;
    }

    public final Long getCreatorUid() {
        return this.creatorUid;
    }

    public final QuickFlashStickerEditType getFlashEditType() {
        return this.flashEditType;
    }

    public final QuickFlashStickerStyleType getFlashStyleType() {
        return this.flashStyleType;
    }

    public final Boolean getMoveToAutoPlace() {
        return this.moveToAutoPlace;
    }

    public final String getSpeakId() {
        return this.speakId;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final String getTextInfo() {
        return this.textInfo;
    }

    public final List<QuickFlashStickerUri> getUserInfos() {
        return this.userInfos;
    }

    public final Boolean isUseMusic() {
        return this.isUseMusic;
    }

    public QuickFlashStickerConfig() {
        this(null, null, null, new ArrayList(), null, null, QuickFlashStickerEditType.QUICKFLASHSTICKEREDITTYPE_DEFAULT, null, null, null, null, null);
    }

    public final void setAutoEdit(Boolean bool) {
        this.autoEdit = bool;
    }

    public final void setAutoMerge(Boolean bool) {
        this.autoMerge = bool;
    }

    public final void setBasic(BasicConfig basicConfig) {
        this.basic = basicConfig;
    }

    public final void setCreatorUid(Long l) {
        this.creatorUid = l;
    }

    public final void setFlashEditType(QuickFlashStickerEditType quickFlashStickerEditType) {
        this.flashEditType = quickFlashStickerEditType;
    }

    public final void setFlashStyleType(QuickFlashStickerStyleType quickFlashStickerStyleType) {
        this.flashStyleType = quickFlashStickerStyleType;
    }

    public final void setMoveToAutoPlace(Boolean bool) {
        this.moveToAutoPlace = bool;
    }

    public final void setSpeakId(String str) {
        this.speakId = str;
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }

    public final void setTextInfo(String str) {
        this.textInfo = str;
    }

    public final void setUseMusic(Boolean bool) {
        this.isUseMusic = bool;
    }

    public final void setUserInfos(List<QuickFlashStickerUri> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.userInfos = list;
    }

    public QuickFlashStickerConfig(String str, String str2, Long l, List<QuickFlashStickerUri> userInfos, BasicConfig basicConfig, QuickFlashStickerStyleType quickFlashStickerStyleType, QuickFlashStickerEditType quickFlashStickerEditType, Boolean bool, String str3, Boolean bool2, Boolean bool3, Boolean bool4) {
        Intrinsics.checkNotNullParameter(userInfos, "userInfos");
        this.stickerId = str;
        this.textInfo = str2;
        this.creatorUid = l;
        this.userInfos = userInfos;
        this.basic = basicConfig;
        this.flashStyleType = quickFlashStickerStyleType;
        this.flashEditType = quickFlashStickerEditType;
        this.isUseMusic = bool;
        this.speakId = str3;
        this.autoEdit = bool2;
        this.autoMerge = bool3;
        this.moveToAutoPlace = bool4;
    }
}
