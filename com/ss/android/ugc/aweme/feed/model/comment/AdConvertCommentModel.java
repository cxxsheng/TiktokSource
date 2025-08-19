package com.ss.android.ugc.aweme.feed.model.comment;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class AdConvertCommentModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdConvertCommentModel> CREATOR = new C445510HSg(AdConvertCommentModel.class);

    @SerializedName("nps_comment_tab_opt")
    public boolean commentTabOpt;

    @SerializedName("convert_feedback_count")
    public long convertFeedbackCount;

    @SerializedName("convert_feedback_detail")
    public final ConvertFeedbackDetailModel convertFeedbackDetailModel;

    @SerializedName("convert_feedback_tag_name")
    public String convertFeedbackTagName;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public AdConvertCommentExtra extra;

    @SerializedName("from_kol_id")
    public String fromKolId;

    @SerializedName("landing_page_show")
    public boolean landingPageShow;

    @SerializedName("product_id")
    public long productId;

    @SerializedName("show_convert_feedback_tag")
    public boolean showConvertFeedbackTag;

    @SerializedName("show_notice_seconds")
    public int showNoticeSeconds;

    @SerializedName("type")
    public int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.showConvertFeedbackTag ? (byte) 1 : (byte) 0);
        parcel.writeString(this.convertFeedbackTagName);
        parcel.writeInt(this.type);
        parcel.writeLong(this.productId);
        parcel.writeString(this.fromKolId);
        parcel.writeLong(this.convertFeedbackCount);
        parcel.writeParcelable(this.convertFeedbackDetailModel, i);
        parcel.writeByte(this.commentTabOpt ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.showNoticeSeconds);
        parcel.writeByte(this.landingPageShow ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.extra, i);
    }

    public AdConvertCommentModel() {
    }

    public final boolean getCommentTabOpt() {
        return this.commentTabOpt;
    }

    public final long getConvertFeedbackCount() {
        return this.convertFeedbackCount;
    }

    public final ConvertFeedbackDetailModel getConvertFeedbackDetailModel() {
        return this.convertFeedbackDetailModel;
    }

    public final String getConvertFeedbackTagName() {
        return this.convertFeedbackTagName;
    }

    public final AdConvertCommentExtra getExtra() {
        return this.extra;
    }

    public final String getFromKolId() {
        return this.fromKolId;
    }

    public final boolean getLandingPageShow() {
        return this.landingPageShow;
    }

    public final long getProductId() {
        return this.productId;
    }

    public final boolean getShowConvertFeedbackTag() {
        return this.showConvertFeedbackTag;
    }

    public final int getShowNoticeSeconds() {
        return this.showNoticeSeconds;
    }

    public final int getType() {
        return this.type;
    }

    public final void setCommentTabOpt(boolean z) {
        this.commentTabOpt = z;
    }

    public final void setConvertFeedbackCount(long j) {
        this.convertFeedbackCount = j;
    }

    public final void setConvertFeedbackTagName(String str) {
        this.convertFeedbackTagName = str;
    }

    public final void setExtra(AdConvertCommentExtra adConvertCommentExtra) {
        this.extra = adConvertCommentExtra;
    }

    public final void setFromKolId(String str) {
        this.fromKolId = str;
    }

    public final void setLandingPageShow(boolean z) {
        this.landingPageShow = z;
    }

    public final void setProductId(long j) {
        this.productId = j;
    }

    public final void setShowConvertFeedbackTag(boolean z) {
        this.showConvertFeedbackTag = z;
    }

    public final void setShowNoticeSeconds(int i) {
        this.showNoticeSeconds = i;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public AdConvertCommentModel(Parcel parcel) {
        boolean z;
        boolean z2;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.showConvertFeedbackTag = z;
        this.convertFeedbackTagName = parcel.readString();
        this.type = parcel.readInt();
        this.productId = parcel.readLong();
        this.fromKolId = parcel.readString();
        this.convertFeedbackCount = parcel.readLong();
        this.convertFeedbackDetailModel = (ConvertFeedbackDetailModel) parcel.readParcelable(ConvertFeedbackDetailModel.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.commentTabOpt = z2;
        this.showNoticeSeconds = parcel.readInt();
        this.landingPageShow = parcel.readByte() != 0;
        this.extra = (AdConvertCommentExtra) parcel.readParcelable(AdConvertCommentExtra.class.getClassLoader());
    }
}
