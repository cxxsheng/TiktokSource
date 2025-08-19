package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.NewCoverMobParams;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class NewCoverMobParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<NewCoverMobParams> CREATOR = new Parcelable.Creator<NewCoverMobParams>() { // from class: X.0T8l
        @Override // android.os.Parcelable.Creator
        public final NewCoverMobParams[] newArray(int i) {
            return new NewCoverMobParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NewCoverMobParams createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            Integer numValueOf;
            Boolean boolValueOf;
            Integer numValueOf2;
            Integer numValueOf3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z5 = true;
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
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            Integer numValueOf4 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() == 0) {
                    z5 = false;
                }
                boolValueOf = Boolean.valueOf(z5);
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            ArrayList<String> arrayListCreateStringArrayList4 = parcel.createStringArrayList();
            if (parcel.readInt() != 0) {
                numValueOf4 = Integer.valueOf(parcel.readInt());
            }
            return new NewCoverMobParams(z, z2, z3, z4, numValueOf, string, string2, boolValueOf, numValueOf2, arrayListCreateStringArrayList, string3, string4, arrayListCreateStringArrayList2, arrayListCreateStringArrayList3, numValueOf3, arrayListCreateStringArrayList4, numValueOf4);
        }
    };

    @SerializedName("cover_tab_name")
    public String coverTabName;

    @SerializedName("cover_template_id")
    public String coverTemplateId;

    @SerializedName("cover_timestamp")
    public String coverTimestamp;

    @SerializedName("is_cover_template")
    public boolean isCoverTemplate;

    @SerializedName("is_drag_cover")
    public Integer isDragCover;

    @SerializedName("is_new_text")
    public Boolean isNewText;

    @SerializedName("is_pic_adjust")
    public boolean isPicAdjust;

    @SerializedName("is_recommend_text")
    public Integer isRecommendText;

    @SerializedName("is_text")
    public boolean isText;

    @SerializedName("is_text_template")
    public boolean isTextTemplate;

    @SerializedName("recommend_cover_index")
    public Integer recommendCoverIndex;

    @SerializedName("recommend_cover_timestamp")
    public String recommendCoverTimestamp;

    @SerializedName("recommend_text_content")
    public List<String> recommendTextContent;

    @SerializedName("text_content")
    public List<String> textContent;

    @SerializedName("text_num")
    public Integer textNum;

    @SerializedName("text_template_content")
    public List<String> textTemplateContent;

    @SerializedName("text_template_id")
    public List<String> textTemplateId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isText ? 1 : 0);
        dest.writeInt(this.isCoverTemplate ? 1 : 0);
        dest.writeInt(this.isTextTemplate ? 1 : 0);
        dest.writeInt(this.isPicAdjust ? 1 : 0);
        Integer num = this.recommendCoverIndex;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.coverTimestamp);
        dest.writeString(this.recommendCoverTimestamp);
        Boolean bool = this.isNewText;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Integer num2 = this.textNum;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeStringList(this.textContent);
        dest.writeString(this.coverTemplateId);
        dest.writeString(this.coverTabName);
        dest.writeStringList(this.textTemplateId);
        dest.writeStringList(this.textTemplateContent);
        Integer num3 = this.isRecommendText;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        dest.writeStringList(this.recommendTextContent);
        Integer num4 = this.isDragCover;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
    }

    public final String getCoverTabName() {
        return this.coverTabName;
    }

    public final String getCoverTemplateId() {
        return this.coverTemplateId;
    }

    public final String getCoverTimestamp() {
        return this.coverTimestamp;
    }

    public final Integer getRecommendCoverIndex() {
        return this.recommendCoverIndex;
    }

    public final String getRecommendCoverTimestamp() {
        return this.recommendCoverTimestamp;
    }

    public final List<String> getRecommendTextContent() {
        return this.recommendTextContent;
    }

    public final List<String> getTextContent() {
        return this.textContent;
    }

    public final Integer getTextNum() {
        return this.textNum;
    }

    public final List<String> getTextTemplateContent() {
        return this.textTemplateContent;
    }

    public final List<String> getTextTemplateId() {
        return this.textTemplateId;
    }

    public final boolean isCoverTemplate() {
        return this.isCoverTemplate;
    }

    public final Integer isDragCover() {
        return this.isDragCover;
    }

    public final Boolean isNewText() {
        return this.isNewText;
    }

    public final boolean isPicAdjust() {
        return this.isPicAdjust;
    }

    public final Integer isRecommendText() {
        return this.isRecommendText;
    }

    public final boolean isText() {
        return this.isText;
    }

    public final boolean isTextTemplate() {
        return this.isTextTemplate;
    }

    public NewCoverMobParams() {
        this(false, false, false, false, null, null, null, null, null, new ArrayList(), null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), null);
    }

    public final void setCoverTabName(String str) {
        this.coverTabName = str;
    }

    public final void setCoverTemplate(boolean z) {
        this.isCoverTemplate = z;
    }

    public final void setCoverTemplateId(String str) {
        this.coverTemplateId = str;
    }

    public final void setCoverTimestamp(String str) {
        this.coverTimestamp = str;
    }

    public final void setDragCover(Integer num) {
        this.isDragCover = num;
    }

    public final void setNewText(Boolean bool) {
        this.isNewText = bool;
    }

    public final void setPicAdjust(boolean z) {
        this.isPicAdjust = z;
    }

    public final void setRecommendCoverIndex(Integer num) {
        this.recommendCoverIndex = num;
    }

    public final void setRecommendCoverTimestamp(String str) {
        this.recommendCoverTimestamp = str;
    }

    public final void setRecommendText(Integer num) {
        this.isRecommendText = num;
    }

    public final void setText(boolean z) {
        this.isText = z;
    }

    public final void setTextNum(Integer num) {
        this.textNum = num;
    }

    public final void setTextTemplate(boolean z) {
        this.isTextTemplate = z;
    }

    public final void setRecommendTextContent(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.recommendTextContent = list;
    }

    public final void setTextContent(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textContent = list;
    }

    public final void setTextTemplateContent(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textTemplateContent = list;
    }

    public final void setTextTemplateId(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textTemplateId = list;
    }

    public NewCoverMobParams(boolean z, boolean z2, boolean z3, boolean z4, Integer num, String str, String str2, Boolean bool, Integer num2, List<String> textContent, String str3, String str4, List<String> textTemplateId, List<String> textTemplateContent, Integer num3, List<String> recommendTextContent, Integer num4) {
        Intrinsics.checkNotNullParameter(textContent, "textContent");
        Intrinsics.checkNotNullParameter(textTemplateId, "textTemplateId");
        Intrinsics.checkNotNullParameter(textTemplateContent, "textTemplateContent");
        Intrinsics.checkNotNullParameter(recommendTextContent, "recommendTextContent");
        this.isText = z;
        this.isCoverTemplate = z2;
        this.isTextTemplate = z3;
        this.isPicAdjust = z4;
        this.recommendCoverIndex = num;
        this.coverTimestamp = str;
        this.recommendCoverTimestamp = str2;
        this.isNewText = bool;
        this.textNum = num2;
        this.textContent = textContent;
        this.coverTemplateId = str3;
        this.coverTabName = str4;
        this.textTemplateId = textTemplateId;
        this.textTemplateContent = textTemplateContent;
        this.isRecommendText = num3;
        this.recommendTextContent = recommendTextContent;
        this.isDragCover = num4;
    }
}
