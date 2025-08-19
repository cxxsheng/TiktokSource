package com.ss.ugc.aweme.commerce;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.Mission;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import com.ss.ugc.aweme.poi.PoiTaskModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class CommerceModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<CommerceModel> CREATOR = new Parcelable.Creator<CommerceModel>() { // from class: X.0Gnr
        @Override // android.os.Parcelable.Creator
        public final CommerceModel[] newArray(int i) {
            return new CommerceModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CommerceModel createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            ArrayList arrayList;
            boolean z3;
            boolean z4;
            boolean z5;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Anchor anchor = (Anchor) parcel.readParcelable(CommerceModel.class.getClassLoader());
            Mission mission = (Mission) parcel.readParcelable(CommerceModel.class.getClassLoader());
            String string = parcel.readString();
            String string2 = parcel.readString();
            long j = parcel.readLong();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            String string14 = parcel.readString();
            String string15 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string16 = parcel.readString();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            String string17 = parcel.readString();
            String string18 = parcel.readString();
            PoiTaskModel poiTaskModel = (PoiTaskModel) parcel.readParcelable(CommerceModel.class.getClassLoader());
            Long lValueOf = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(CoCreatorModel.CREATOR.createFromParcel(parcel));
                }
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
            String string19 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolValueOf = Boolean.valueOf(z5);
            }
            if (parcel.readInt() != 0) {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            return new CommerceModel(anchor, mission, string, string2, j, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, z, string16, z2, string17, string18, poiTaskModel, arrayList, z3, z4, string19, boolValueOf, lValueOf, parcel.readString());
        }
    };

    @SerializedName("anchor")
    public Anchor anchor;

    @SerializedName("anchor_type")
    public String anchorType;

    @SerializedName("avatar_decoration_id")
    public String avatarDecorationId;

    @SerializedName("co_creator_model")
    public List<CoCreatorModel> coCreatorModel;

    @SerializedName("commerce_challenge_with_national_task")
    public boolean commerceChallengeWithNationalTask;

    @SerializedName("commerce_data")
    public String commerceData;

    @SerializedName("data_type")
    public String dataType;

    @SerializedName("douplus_draft_id")
    public String douplusDraftId;

    @SerializedName("e_marketing_tool")
    public String eMarketingTool;

    @SerializedName("enterprise_marketing_tools_data")
    public String enterpriseMarketingToolsData;

    @SerializedName("has_poi_anchor")
    public Boolean hasPoiAnchor;

    @SerializedName("has_user_operate_anchor")
    public boolean hasUserOperateAnchor;

    @SerializedName("is_add_anchor")
    public boolean isAddAnchor;

    @SerializedName("is_star_atlas")
    public boolean isStarAtlas;

    @SerializedName("mission")
    public Mission mission;

    @SerializedName("national_task_enter_from")
    public String nationalTaskEnterFrom;

    @SerializedName("outer_star_atlas")
    public String outerStarAtlas;

    @SerializedName("poi_publish_task")
    public PoiTaskModel poiPublishTask;

    @SerializedName("recommend_anchor")
    public String recommendAnchor;

    @SerializedName("refer_seed_id")
    public String referSeedId;

    @SerializedName("refer_seed_name")
    public String referSeedName;

    @SerializedName("related_hot_sentence")
    public String relatedHotSentence;

    @SerializedName("seed_id")
    public String seedId;

    @SerializedName("seed_name")
    public String seedName;

    @SerializedName("sentence_id")
    public String sentenceId;

    @SerializedName("star_atlas_channel")
    public Long starAtlasChannel;

    @SerializedName("star_atlas_content")
    public String starAtlasContent;

    @SerializedName("star_atlas_extra")
    public String starAtlasExtra;

    @SerializedName("star_atlas_order_id")
    public long starAtlasOrderId;

    @SerializedName("task_id")
    public String taskId;

    @SerializedName("zip_uri")
    public String zipUri;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.anchor, i);
        dest.writeParcelable(this.mission, i);
        dest.writeString(this.nationalTaskEnterFrom);
        dest.writeString(this.taskId);
        dest.writeLong(this.starAtlasOrderId);
        dest.writeString(this.outerStarAtlas);
        dest.writeString(this.relatedHotSentence);
        dest.writeString(this.sentenceId);
        dest.writeString(this.zipUri);
        dest.writeString(this.avatarDecorationId);
        dest.writeString(this.enterpriseMarketingToolsData);
        dest.writeString(this.eMarketingTool);
        dest.writeString(this.commerceData);
        dest.writeString(this.seedId);
        dest.writeString(this.seedName);
        dest.writeString(this.referSeedId);
        dest.writeString(this.referSeedName);
        dest.writeString(this.dataType);
        dest.writeInt(this.commerceChallengeWithNationalTask ? 1 : 0);
        dest.writeString(this.starAtlasExtra);
        dest.writeInt(this.isStarAtlas ? 1 : 0);
        dest.writeString(this.starAtlasContent);
        dest.writeString(this.recommendAnchor);
        dest.writeParcelable(this.poiPublishTask, i);
        List<CoCreatorModel> list = this.coCreatorModel;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<CoCreatorModel> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        dest.writeInt(this.hasUserOperateAnchor ? 1 : 0);
        dest.writeInt(this.isAddAnchor ? 1 : 0);
        dest.writeString(this.anchorType);
        Boolean bool = this.hasPoiAnchor;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Long l = this.starAtlasChannel;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeString(this.douplusDraftId);
    }

    public final Anchor getAnchor() {
        return this.anchor;
    }

    public final String getAnchorType() {
        return this.anchorType;
    }

    public final String getAvatarDecorationId() {
        return this.avatarDecorationId;
    }

    public final List<CoCreatorModel> getCoCreatorModel() {
        return this.coCreatorModel;
    }

    public final boolean getCommerceChallengeWithNationalTask() {
        return this.commerceChallengeWithNationalTask;
    }

    public final String getCommerceData() {
        return this.commerceData;
    }

    public final String getDataType() {
        return this.dataType;
    }

    public final String getDouplusDraftId() {
        return this.douplusDraftId;
    }

    public final String getEMarketingTool() {
        return this.eMarketingTool;
    }

    public final String getEnterpriseMarketingToolsData() {
        return this.enterpriseMarketingToolsData;
    }

    public final Boolean getHasPoiAnchor() {
        return this.hasPoiAnchor;
    }

    public final boolean getHasUserOperateAnchor() {
        return this.hasUserOperateAnchor;
    }

    public final Mission getMission() {
        return this.mission;
    }

    public final String getNationalTaskEnterFrom() {
        return this.nationalTaskEnterFrom;
    }

    public final String getOuterStarAtlas() {
        return this.outerStarAtlas;
    }

    public final PoiTaskModel getPoiPublishTask() {
        return this.poiPublishTask;
    }

    public final String getRecommendAnchor() {
        return this.recommendAnchor;
    }

    public final String getReferSeedId() {
        return this.referSeedId;
    }

    public final String getReferSeedName() {
        return this.referSeedName;
    }

    public final String getRelatedHotSentence() {
        return this.relatedHotSentence;
    }

    public final String getSeedId() {
        return this.seedId;
    }

    public final String getSeedName() {
        return this.seedName;
    }

    public final String getSentenceId() {
        return this.sentenceId;
    }

    public final Long getStarAtlasChannel() {
        return this.starAtlasChannel;
    }

    public final String getStarAtlasContent() {
        return this.starAtlasContent;
    }

    public final String getStarAtlasExtra() {
        return this.starAtlasExtra;
    }

    public final long getStarAtlasOrderId() {
        return this.starAtlasOrderId;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getZipUri() {
        return this.zipUri;
    }

    public final boolean isAddAnchor() {
        return this.isAddAnchor;
    }

    public final boolean isStarAtlas() {
        return this.isStarAtlas;
    }

    public CommerceModel() {
        this(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
    }

    public final void setAddAnchor(boolean z) {
        this.isAddAnchor = z;
    }

    public final void setAnchor(Anchor anchor) {
        this.anchor = anchor;
    }

    public final void setAnchorType(String str) {
        this.anchorType = str;
    }

    public final void setAvatarDecorationId(String str) {
        this.avatarDecorationId = str;
    }

    public final void setCoCreatorModel(List<CoCreatorModel> list) {
        this.coCreatorModel = list;
    }

    public final void setCommerceChallengeWithNationalTask(boolean z) {
        this.commerceChallengeWithNationalTask = z;
    }

    public final void setCommerceData(String str) {
        this.commerceData = str;
    }

    public final void setDataType(String str) {
        this.dataType = str;
    }

    public final void setDouplusDraftId(String str) {
        this.douplusDraftId = str;
    }

    public final void setEMarketingTool(String str) {
        this.eMarketingTool = str;
    }

    public final void setEnterpriseMarketingToolsData(String str) {
        this.enterpriseMarketingToolsData = str;
    }

    public final void setHasPoiAnchor(Boolean bool) {
        this.hasPoiAnchor = bool;
    }

    public final void setHasUserOperateAnchor(boolean z) {
        this.hasUserOperateAnchor = z;
    }

    public final void setMission(Mission mission) {
        this.mission = mission;
    }

    public final void setNationalTaskEnterFrom(String str) {
        this.nationalTaskEnterFrom = str;
    }

    public final void setOuterStarAtlas(String str) {
        this.outerStarAtlas = str;
    }

    public final void setPoiPublishTask(PoiTaskModel poiTaskModel) {
        this.poiPublishTask = poiTaskModel;
    }

    public final void setRecommendAnchor(String str) {
        this.recommendAnchor = str;
    }

    public final void setReferSeedId(String str) {
        this.referSeedId = str;
    }

    public final void setReferSeedName(String str) {
        this.referSeedName = str;
    }

    public final void setRelatedHotSentence(String str) {
        this.relatedHotSentence = str;
    }

    public final void setSeedId(String str) {
        this.seedId = str;
    }

    public final void setSeedName(String str) {
        this.seedName = str;
    }

    public final void setSentenceId(String str) {
        this.sentenceId = str;
    }

    public final void setStarAtlas(boolean z) {
        this.isStarAtlas = z;
    }

    public final void setStarAtlasChannel(Long l) {
        this.starAtlasChannel = l;
    }

    public final void setStarAtlasContent(String str) {
        this.starAtlasContent = str;
    }

    public final void setStarAtlasExtra(String str) {
        this.starAtlasExtra = str;
    }

    public final void setStarAtlasOrderId(long j) {
        this.starAtlasOrderId = j;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setZipUri(String str) {
        this.zipUri = str;
    }

    public CommerceModel(Anchor anchor, Mission mission, String str, String str2, long j, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, boolean z, String str16, boolean z2, String str17, String str18, PoiTaskModel poiTaskModel, List<CoCreatorModel> list, boolean z3, boolean z4, String str19, Boolean bool, Long l, String str20) {
        this.anchor = anchor;
        this.mission = mission;
        this.nationalTaskEnterFrom = str;
        this.taskId = str2;
        this.starAtlasOrderId = j;
        this.outerStarAtlas = str3;
        this.relatedHotSentence = str4;
        this.sentenceId = str5;
        this.zipUri = str6;
        this.avatarDecorationId = str7;
        this.enterpriseMarketingToolsData = str8;
        this.eMarketingTool = str9;
        this.commerceData = str10;
        this.seedId = str11;
        this.seedName = str12;
        this.referSeedId = str13;
        this.referSeedName = str14;
        this.dataType = str15;
        this.commerceChallengeWithNationalTask = z;
        this.starAtlasExtra = str16;
        this.isStarAtlas = z2;
        this.starAtlasContent = str17;
        this.recommendAnchor = str18;
        this.poiPublishTask = poiTaskModel;
        this.coCreatorModel = list;
        this.hasUserOperateAnchor = z3;
        this.isAddAnchor = z4;
        this.anchorType = str19;
        this.hasPoiAnchor = bool;
        this.starAtlasChannel = l;
        this.douplusDraftId = str20;
    }
}
