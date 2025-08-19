package com.ss.android.ugc.aweme.feed.model.nearby;

import X.C09E0;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyLifeCardStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<NearbyLifeCardStruct> CREATOR = new C445510HSg(NearbyLifeCardStruct.class);

    @SerializedName("bg_img")
    public final UrlModel bgImg;

    @SerializedName("bg_img_list")
    public final List<UrlModel> bgImgList;
    public Map<NearbyLifeCardType, Serializable> cardDataMap;
    public Long cardInsertTime;

    @SerializedName("card_detail")
    public final String cardJson;

    @SerializedName("card_put_type")
    public final NearbyLifeCardExpType cardPutType;

    @SerializedName("card_style")
    public final Integer cardStyle;

    @SerializedName("card_type")
    public final int cardType;

    @SerializedName("index_on_force_insert")
    public final int insertIndex;

    @SerializedName("music_url")
    public final UrlModel musicUrl;

    @SerializedName("related_aweme_id")
    public final String relatedId;

    @SerializedName("report_values")
    public final List<NearbyNameValuePair> reports;

    @SerializedName("req_id")
    public String reqId;

    public final NearbyLifeCardStruct copy(int i, String str, String str2, int i2, UrlModel urlModel, UrlModel urlModel2, List<NearbyNameValuePair> list, Integer num, NearbyLifeCardExpType nearbyLifeCardExpType, List<? extends UrlModel> list2, String str3) {
        return new NearbyLifeCardStruct(i, str, str2, i2, urlModel, urlModel2, list, num, nearbyLifeCardExpType, list2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyLifeCardStruct)) {
            return false;
        }
        NearbyLifeCardStruct nearbyLifeCardStruct = (NearbyLifeCardStruct) obj;
        return this.cardType == nearbyLifeCardStruct.cardType && Intrinsics.areEqual(this.relatedId, nearbyLifeCardStruct.relatedId) && Intrinsics.areEqual(this.cardJson, nearbyLifeCardStruct.cardJson) && this.insertIndex == nearbyLifeCardStruct.insertIndex && Intrinsics.areEqual(this.musicUrl, nearbyLifeCardStruct.musicUrl) && Intrinsics.areEqual(this.bgImg, nearbyLifeCardStruct.bgImg) && Intrinsics.areEqual(this.reports, nearbyLifeCardStruct.reports) && Intrinsics.areEqual(this.cardStyle, nearbyLifeCardStruct.cardStyle) && this.cardPutType == nearbyLifeCardStruct.cardPutType && Intrinsics.areEqual(this.bgImgList, nearbyLifeCardStruct.bgImgList) && Intrinsics.areEqual(this.reqId, nearbyLifeCardStruct.reqId);
    }

    public int hashCode() {
        int i = this.cardType * 31;
        String str = this.relatedId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cardJson;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.insertIndex) * 31;
        UrlModel urlModel = this.musicUrl;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.bgImg;
        int iHashCode4 = (iHashCode3 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        List<NearbyNameValuePair> list = this.reports;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.cardStyle;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        NearbyLifeCardExpType nearbyLifeCardExpType = this.cardPutType;
        int iHashCode7 = (iHashCode6 + (nearbyLifeCardExpType == null ? 0 : nearbyLifeCardExpType.hashCode())) * 31;
        List<UrlModel> list2 = this.bgImgList;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.reqId;
        return iHashCode8 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "NearbyLifeCardStruct(cardType=" + this.cardType + ", relatedId=" + this.relatedId + ", cardJson=" + this.cardJson + ", insertIndex=" + this.insertIndex + ", musicUrl=" + this.musicUrl + ", bgImg=" + this.bgImg + ", reports=" + this.reports + ", cardStyle=" + this.cardStyle + ", cardPutType=" + this.cardPutType + ", bgImgList=" + this.bgImgList + ", reqId=" + this.reqId + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.cardType);
        parcel.writeString(this.relatedId);
        parcel.writeString(this.cardJson);
        parcel.writeInt(this.insertIndex);
        parcel.writeParcelable(this.musicUrl, i);
        parcel.writeParcelable(this.bgImg, i);
        parcel.writeTypedList(this.reports);
        if (this.cardStyle == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.cardStyle.intValue());
        }
        parcel.writeParcelable(this.cardPutType, i);
        parcel.writeTypedList(this.bgImgList);
        parcel.writeString(this.reqId);
        parcel.writeMap(this.cardDataMap);
        if (this.cardInsertTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.cardInsertTime.longValue());
        }
    }

    public final UrlModel getBgImg() {
        return this.bgImg;
    }

    public final List<UrlModel> getBgImgList() {
        return this.bgImgList;
    }

    public final Map<NearbyLifeCardType, Serializable> getCardDataMap() {
        return this.cardDataMap;
    }

    public final Long getCardInsertTime() {
        return this.cardInsertTime;
    }

    public final String getCardJson() {
        return this.cardJson;
    }

    public final NearbyLifeCardExpType getCardPutType() {
        return this.cardPutType;
    }

    public final Integer getCardStyle() {
        return this.cardStyle;
    }

    public final int getCardType() {
        return this.cardType;
    }

    public final int getInsertIndex() {
        return this.insertIndex;
    }

    public final UrlModel getMusicUrl() {
        return this.musicUrl;
    }

    public final String getRelatedId() {
        return this.relatedId;
    }

    public final List<NearbyNameValuePair> getReports() {
        return this.reports;
    }

    public final String getReqId() {
        return this.reqId;
    }

    public NearbyLifeCardStruct() {
        this(NearbyLifeCardType.NOTHING.getType(), "", "", 0, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ <T extends Serializable> T getNearbyCardDetail() {
        Object obj;
        NearbyLifeCardType nearbyLifeCardType;
        Object objCreateFailure;
        boolean z;
        NearbyLifeCardType[] nearbyLifeCardTypeArrValues = NearbyLifeCardType.values();
        int length = nearbyLifeCardTypeArrValues.length;
        boolean z2 = false;
        int i = 0;
        while (true) {
            obj = null;
            if (i < length) {
                nearbyLifeCardType = nearbyLifeCardTypeArrValues[i];
                if (nearbyLifeCardType.getType() == getCardType()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    break;
                }
                i++;
            } else {
                nearbyLifeCardType = null;
                break;
            }
        }
        if (nearbyLifeCardType == null || nearbyLifeCardType == NearbyLifeCardType.NOTHING) {
            return null;
        }
        String cardJson = getCardJson();
        if (cardJson == null || cardJson.length() == 0) {
            z2 = true;
        }
        if (z2) {
            return null;
        }
        T t2 = (T) getCardDataMap().get(nearbyLifeCardType);
        if (t2 != null) {
            Intrinsics.reifiedOperationMarker(2, "T");
            return t2;
        }
        try {
            Gson gsonLIZ = C09E0.LIZ();
            String cardJson2 = getCardJson();
            Intrinsics.reifiedOperationMarker(4, "T");
            objCreateFailure = (Serializable) gsonLIZ.fromJson(cardJson2, Serializable.class);
            if (objCreateFailure != null) {
                getCardDataMap().put(nearbyLifeCardType, objCreateFailure);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.nea.nea147", "gneacardet", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (T) obj;
    }

    public final void setCardInsertTime(Long l) {
        this.cardInsertTime = l;
    }

    public final void setReqId(String str) {
        this.reqId = str;
    }

    public final void setCardDataMap(Map<NearbyLifeCardType, Serializable> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.cardDataMap = map;
    }

    public NearbyLifeCardStruct(Parcel parcel) {
        this(NearbyLifeCardType.NOTHING.getType(), "", "", 0, null, null, null, null, null, null, null);
        this.cardType = parcel.readInt();
        this.relatedId = parcel.readString();
        this.cardJson = parcel.readString();
        this.insertIndex = parcel.readInt();
        this.musicUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.bgImg = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.reports = parcel.createTypedArrayList(NearbyNameValuePair.CREATOR);
        if (parcel.readByte() == 0) {
            this.cardStyle = null;
        } else {
            this.cardStyle = Integer.valueOf(parcel.readInt());
        }
        this.cardPutType = (NearbyLifeCardExpType) parcel.readParcelable(NearbyLifeCardExpType.class.getClassLoader());
        this.bgImgList = parcel.createTypedArrayList(UrlModel.CREATOR);
        this.reqId = parcel.readString();
        this.cardDataMap = parcel.readHashMap(NearbyLifeCardStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.cardInsertTime = null;
        } else {
            this.cardInsertTime = Long.valueOf(parcel.readLong());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NearbyLifeCardStruct(int i, String str, String str2, int i2, UrlModel urlModel, UrlModel urlModel2, List<NearbyNameValuePair> list, Integer num, NearbyLifeCardExpType nearbyLifeCardExpType, List<? extends UrlModel> list2, String str3) {
        this.cardType = i;
        this.relatedId = str;
        this.cardJson = str2;
        this.insertIndex = i2;
        this.musicUrl = urlModel;
        this.bgImg = urlModel2;
        this.reports = list;
        this.cardStyle = num;
        this.cardPutType = nearbyLifeCardExpType;
        this.bgImgList = list2;
        this.reqId = str3;
        this.cardDataMap = new LinkedHashMap();
    }
}
