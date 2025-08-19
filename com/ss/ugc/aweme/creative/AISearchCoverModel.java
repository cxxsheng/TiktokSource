package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.AISearchCoverLocalModel;
import com.ss.ugc.aweme.creative.AISearchCoverModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class AISearchCoverModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AISearchCoverModel> CREATOR = new Parcelable.Creator<AISearchCoverModel>() { // from class: X.0FtP
        @Override // android.os.Parcelable.Creator
        public final AISearchCoverModel[] newArray(int i) {
            return new AISearchCoverModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AISearchCoverModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Long lValueOf;
            Long lValueOf2;
            boolean z2;
            Boolean boolValueOf2;
            boolean z3;
            Boolean boolValueOf3;
            Float fValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            AISearchCoverLocalModel aISearchCoverLocalModel = (AISearchCoverLocalModel) parcel.readParcelable(AISearchCoverModel.class.getClassLoader());
            AISearchCoverLocalModel aISearchCoverLocalModel2 = (AISearchCoverLocalModel) parcel.readParcelable(AISearchCoverModel.class.getClassLoader());
            boolean z4 = true;
            Boolean boolValueOf4 = null;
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
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                lValueOf2 = null;
            } else {
                lValueOf2 = Long.valueOf(parcel.readLong());
            }
            String string5 = parcel.readString();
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
            if (parcel.readInt() == 0) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z4 = false;
                }
                boolValueOf4 = Boolean.valueOf(z4);
            }
            return new AISearchCoverModel(string, string2, string3, string4, aISearchCoverLocalModel, aISearchCoverLocalModel2, boolValueOf, lValueOf, lValueOf2, string5, boolValueOf2, boolValueOf3, fValueOf, string6, boolValueOf4, parcel.readString());
        }
    };

    @SerializedName("ai_search_background")
    public String aiSearchBackground;

    @SerializedName("ai_search_background_local")
    public AISearchCoverLocalModel aiSearchBackgroundLocal;

    @SerializedName("ai_search_cover")
    public String aiSearchCover;

    @SerializedName("ai_search_cover_local")
    public AISearchCoverLocalModel aiSearchCoverLocal;

    @SerializedName("download_time")
    public Long downloadTime;

    @SerializedName("effect_id")
    public String effectId;

    @SerializedName("err_msg")
    public String errMsg;

    @SerializedName("fetch_time")
    public Long fetchTime;

    @SerializedName("has_all_resources")
    public Boolean hasAllResources;

    @SerializedName("has_edit_bg")
    public Boolean hasEditBg;

    @SerializedName("has_edit_cover")
    public Boolean hasEditCover;

    @SerializedName("has_enter_post_page")
    public Boolean hasEnterPostPage;

    @SerializedName("pre_id")
    public String preId;

    @SerializedName("server_gen_cost")
    public Float serverGenCost;

    @SerializedName("template_id")
    public String templateId;

    @SerializedName("text")
    public String text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.aiSearchCover);
        dest.writeString(this.aiSearchBackground);
        dest.writeString(this.effectId);
        dest.writeString(this.text);
        dest.writeParcelable(this.aiSearchCoverLocal, i);
        dest.writeParcelable(this.aiSearchBackgroundLocal, i);
        Boolean bool = this.hasAllResources;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Long l = this.fetchTime;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Long l2 = this.downloadTime;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        dest.writeString(this.errMsg);
        Boolean bool2 = this.hasEditCover;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.hasEditBg;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Float f = this.serverGenCost;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        dest.writeString(this.templateId);
        Boolean bool4 = this.hasEnterPostPage;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.preId);
    }

    public final String getAiSearchBackground() {
        return this.aiSearchBackground;
    }

    public final AISearchCoverLocalModel getAiSearchBackgroundLocal() {
        return this.aiSearchBackgroundLocal;
    }

    public final String getAiSearchCover() {
        return this.aiSearchCover;
    }

    public final AISearchCoverLocalModel getAiSearchCoverLocal() {
        return this.aiSearchCoverLocal;
    }

    public final Long getDownloadTime() {
        return this.downloadTime;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final Long getFetchTime() {
        return this.fetchTime;
    }

    public final Boolean getHasAllResources() {
        return this.hasAllResources;
    }

    public final Boolean getHasEditBg() {
        return this.hasEditBg;
    }

    public final Boolean getHasEditCover() {
        return this.hasEditCover;
    }

    public final Boolean getHasEnterPostPage() {
        return this.hasEnterPostPage;
    }

    public final String getPreId() {
        return this.preId;
    }

    public final Float getServerGenCost() {
        return this.serverGenCost;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final String getText() {
        return this.text;
    }

    public AISearchCoverModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAiSearchBackground(String str) {
        this.aiSearchBackground = str;
    }

    public final void setAiSearchBackgroundLocal(AISearchCoverLocalModel aISearchCoverLocalModel) {
        this.aiSearchBackgroundLocal = aISearchCoverLocalModel;
    }

    public final void setAiSearchCover(String str) {
        this.aiSearchCover = str;
    }

    public final void setAiSearchCoverLocal(AISearchCoverLocalModel aISearchCoverLocalModel) {
        this.aiSearchCoverLocal = aISearchCoverLocalModel;
    }

    public final void setDownloadTime(Long l) {
        this.downloadTime = l;
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setErrMsg(String str) {
        this.errMsg = str;
    }

    public final void setFetchTime(Long l) {
        this.fetchTime = l;
    }

    public final void setHasAllResources(Boolean bool) {
        this.hasAllResources = bool;
    }

    public final void setHasEditBg(Boolean bool) {
        this.hasEditBg = bool;
    }

    public final void setHasEditCover(Boolean bool) {
        this.hasEditCover = bool;
    }

    public final void setHasEnterPostPage(Boolean bool) {
        this.hasEnterPostPage = bool;
    }

    public final void setPreId(String str) {
        this.preId = str;
    }

    public final void setServerGenCost(Float f) {
        this.serverGenCost = f;
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public AISearchCoverModel(String str, String str2, String str3, String str4, AISearchCoverLocalModel aISearchCoverLocalModel, AISearchCoverLocalModel aISearchCoverLocalModel2, Boolean bool, Long l, Long l2, String str5, Boolean bool2, Boolean bool3, Float f, String str6, Boolean bool4, String str7) {
        this.aiSearchCover = str;
        this.aiSearchBackground = str2;
        this.effectId = str3;
        this.text = str4;
        this.aiSearchCoverLocal = aISearchCoverLocalModel;
        this.aiSearchBackgroundLocal = aISearchCoverLocalModel2;
        this.hasAllResources = bool;
        this.fetchTime = l;
        this.downloadTime = l2;
        this.errMsg = str5;
        this.hasEditCover = bool2;
        this.hasEditBg = bool3;
        this.serverGenCost = f;
        this.templateId = str6;
        this.hasEnterPostPage = bool4;
        this.preId = str7;
    }
}
