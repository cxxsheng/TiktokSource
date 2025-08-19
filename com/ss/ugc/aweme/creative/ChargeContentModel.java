package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.ChargeContentModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ChargeContentModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<ChargeContentModel> CREATOR = new Parcelable.Creator<ChargeContentModel>() { // from class: X.03VO
        @Override // android.os.Parcelable.Creator
        public final ChargeContentModel[] newArray(int i) {
            return new ChargeContentModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ChargeContentModel createFromParcel(Parcel parcel) {
            Long lValueOf;
            Integer numValueOf;
            Integer numValueOf2;
            Long lValueOf2;
            boolean z;
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Long lValueOf3;
            Long lValueOf4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j = parcel.readLong();
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                lValueOf2 = null;
            } else {
                lValueOf2 = Long.valueOf(parcel.readLong());
            }
            boolean z2 = true;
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
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() == 0) {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (parcel.readInt() == 0) {
                lValueOf3 = null;
            } else {
                lValueOf3 = Long.valueOf(parcel.readLong());
            }
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(parcel.readParcelable(ChargeContentModel.class.getClassLoader()));
            }
            if (parcel.readInt() == 0) {
                lValueOf4 = null;
            } else {
                lValueOf4 = Long.valueOf(parcel.readLong());
            }
            return new ChargeContentModel(j, string, string2, lValueOf, numValueOf, string3, string4, linkedHashMap, numValueOf2, lValueOf2, boolValueOf, boolValueOf2, lValueOf3, arrayList, lValueOf4);
        }
    };

    @SerializedName("anchor_infos")
    public List<ChargeInfoAnchorInfoStruct> anchorInfos;

    @SerializedName("cover_local_path")
    public String coverLocalPath;

    @SerializedName("cover_uri")
    public String coverUri;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("from_re_edit")
    public Boolean fromReEdit;

    @SerializedName("is_subscribe_content")
    public Integer isSubscribeContent;

    @SerializedName("isManuallyChoosePaidType")
    public Boolean ismanuallychoosepaidtype;

    @SerializedName("music_check_result")
    public String musicCheckResult;

    @SerializedName("paid_type")
    public Long paidType;

    @SerializedName("price")
    public long price;

    @SerializedName("product_title")
    public String productTitle;

    @SerializedName("subscribe_member_free_tag")
    public Long subscribeMemberFreeTag;

    @SerializedName("trial_start_time")
    public Long trialStartTime;

    @SerializedName("trial_time")
    public Long trialTime;

    @SerializedName("trial_time_type")
    public Integer trialTimeType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.price);
        dest.writeString(this.productTitle);
        dest.writeString(this.coverUri);
        Long l = this.trialTime;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Integer num = this.trialTimeType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.coverLocalPath);
        dest.writeString(this.musicCheckResult);
        Map<String, String> map = this.extra;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        Integer num2 = this.isSubscribeContent;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Long l2 = this.paidType;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        Boolean bool = this.ismanuallychoosepaidtype;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.fromReEdit;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Long l3 = this.trialStartTime;
        if (l3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l3.longValue());
        }
        List<ChargeInfoAnchorInfoStruct> list = this.anchorInfos;
        dest.writeInt(list.size());
        Iterator<ChargeInfoAnchorInfoStruct> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        Long l4 = this.subscribeMemberFreeTag;
        if (l4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l4.longValue());
        }
    }

    public final List<ChargeInfoAnchorInfoStruct> getAnchorInfos() {
        return this.anchorInfos;
    }

    public final String getCoverLocalPath() {
        return this.coverLocalPath;
    }

    public final String getCoverUri() {
        return this.coverUri;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final Boolean getFromReEdit() {
        return this.fromReEdit;
    }

    public final Boolean getIsmanuallychoosepaidtype() {
        return this.ismanuallychoosepaidtype;
    }

    public final String getMusicCheckResult() {
        return this.musicCheckResult;
    }

    public final Long getPaidType() {
        return this.paidType;
    }

    public final long getPrice() {
        return this.price;
    }

    public final String getProductTitle() {
        return this.productTitle;
    }

    public final Long getSubscribeMemberFreeTag() {
        return this.subscribeMemberFreeTag;
    }

    public final Long getTrialStartTime() {
        return this.trialStartTime;
    }

    public final Long getTrialTime() {
        return this.trialTime;
    }

    public final Integer getTrialTimeType() {
        return this.trialTimeType;
    }

    public final Integer isSubscribeContent() {
        return this.isSubscribeContent;
    }

    public ChargeContentModel() {
        this(0L, "", "", null, null, null, null, new LinkedHashMap(), null, null, null, null, null, new ArrayList(), null);
    }

    public final void setCoverLocalPath(String str) {
        this.coverLocalPath = str;
    }

    public final void setFromReEdit(Boolean bool) {
        this.fromReEdit = bool;
    }

    public final void setIsmanuallychoosepaidtype(Boolean bool) {
        this.ismanuallychoosepaidtype = bool;
    }

    public final void setMusicCheckResult(String str) {
        this.musicCheckResult = str;
    }

    public final void setPaidType(Long l) {
        this.paidType = l;
    }

    public final void setPrice(long j) {
        this.price = j;
    }

    public final void setSubscribeContent(Integer num) {
        this.isSubscribeContent = num;
    }

    public final void setSubscribeMemberFreeTag(Long l) {
        this.subscribeMemberFreeTag = l;
    }

    public final void setTrialStartTime(Long l) {
        this.trialStartTime = l;
    }

    public final void setTrialTime(Long l) {
        this.trialTime = l;
    }

    public final void setTrialTimeType(Integer num) {
        this.trialTimeType = num;
    }

    public final void setAnchorInfos(List<ChargeInfoAnchorInfoStruct> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.anchorInfos = list;
    }

    public final void setCoverUri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coverUri = str;
    }

    public final void setExtra(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extra = map;
    }

    public final void setProductTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.productTitle = str;
    }

    public ChargeContentModel(long j, String productTitle, String coverUri, Long l, Integer num, String str, String str2, Map<String, String> extra, Integer num2, Long l2, Boolean bool, Boolean bool2, Long l3, List<ChargeInfoAnchorInfoStruct> anchorInfos, Long l4) {
        Intrinsics.checkNotNullParameter(productTitle, "productTitle");
        Intrinsics.checkNotNullParameter(coverUri, "coverUri");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(anchorInfos, "anchorInfos");
        this.price = j;
        this.productTitle = productTitle;
        this.coverUri = coverUri;
        this.trialTime = l;
        this.trialTimeType = num;
        this.coverLocalPath = str;
        this.musicCheckResult = str2;
        this.extra = extra;
        this.isSubscribeContent = num2;
        this.paidType = l2;
        this.ismanuallychoosepaidtype = bool;
        this.fromReEdit = bool2;
        this.trialStartTime = l3;
        this.anchorInfos = anchorInfos;
        this.subscribeMemberFreeTag = l4;
    }
}
