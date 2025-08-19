package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.AIGCSyncModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class AIGCSyncModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AIGCSyncModel> CREATOR = new Parcelable.Creator<AIGCSyncModel>() { // from class: X.03UY
        @Override // android.os.Parcelable.Creator
        public final AIGCSyncModel[] newArray(int i) {
            return new AIGCSyncModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIGCSyncModel createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Boolean boolValueOf;
            boolean z3;
            Boolean boolValueOf2;
            boolean z4;
            Boolean boolValueOf3;
            Integer numValueOf;
            Integer numValueOf2;
            Integer numValueOf3;
            Integer numValueOf4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf = Boolean.valueOf(z2);
            }
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf2 = Boolean.valueOf(z3);
            }
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(AIGCSyncModel.class.getClassLoader()));
            }
            String string14 = parcel.readString();
            String string15 = parcel.readString();
            String string16 = parcel.readString();
            String string17 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolValueOf3 = Boolean.valueOf(z4);
            }
            ArrayList<String> arrayListCreateStringArrayList4 = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList5 = parcel.createStringArrayList();
            String string18 = parcel.readString();
            String string19 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            String string20 = parcel.readString();
            String string21 = parcel.readString();
            String string22 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf4 = null;
            } else {
                numValueOf4 = Integer.valueOf(parcel.readInt());
            }
            return new AIGCSyncModel(z, string, string2, string3, arrayListCreateStringArrayList, string4, string5, string6, string7, string8, string9, string10, boolValueOf, string11, string12, string13, boolValueOf2, arrayList, string14, string15, string16, string17, arrayListCreateStringArrayList2, arrayListCreateStringArrayList3, boolValueOf3, arrayListCreateStringArrayList4, arrayListCreateStringArrayList5, string18, string19, numValueOf, numValueOf2, numValueOf3, string20, string21, string22, numValueOf4);
        }
    };

    @SerializedName("ai_creation_max_count")
    public Integer aiCreationMaxCount;

    @SerializedName("ai_creation_preload_count")
    public Integer aiCreationPreloadCount;

    @SerializedName("ai_suite_categoryKey")
    public String aiSuiteCategorykey;

    @SerializedName("ai_suite_challengeIDs")
    public List<String> aiSuiteChallengeids;

    @SerializedName("ai_suite_commonInfo")
    public List<String> aiSuiteCommoninfo;

    @SerializedName("ai_suite_effectnames")
    public List<String> aiSuiteEffectnames;

    @SerializedName("ai_suite_musicids")
    public List<String> aiSuiteMusicids;

    @SerializedName("ai_suite_panelKey")
    public String aiSuitePanelkey;

    @SerializedName("ai_suite_real_effect")
    public String aiSuiteRealEffect;

    @SerializedName("ai_suite_real_effectid")
    public String aiSuiteRealEffectid;

    @SerializedName("ai_suite_type")
    public String aiSuiteType;

    @SerializedName("ai_type")
    public String aiType;

    @SerializedName("aigc_originalimage_path")
    public String aigcOriginalimagePath;

    @SerializedName("asyncqueue_mark_current_projectuuid")
    public String asyncqueueMarkCurrentProjectuuid;

    @SerializedName("asyncqueue_renderimage_downloadpath")
    public String asyncqueueRenderimageDownloadpath;

    @SerializedName("asyncqueue_renderimage_localpath")
    public String asyncqueueRenderimageLocalpath;

    @SerializedName("asyncqueue_status")
    public Integer asyncqueueStatus;

    @SerializedName("create_way")
    public String createWay;

    @SerializedName("current_prop_identifier")
    public String currentPropIdentifier;

    @SerializedName("effect")
    public String effect;

    @SerializedName("from_music_id")
    public String fromMusicId;

    @SerializedName("from_prop_id")
    public String fromPropId;

    @SerializedName("is_ai_suite")
    public Boolean isAiSuite;

    @SerializedName("is_editPage_selectOriginal_publish")
    public Boolean isEditpageSelectoriginalPublish;

    @SerializedName("is_sync")
    public boolean isSync;

    @SerializedName("is_sync_from")
    public String isSyncFrom;

    @SerializedName("keywords")
    public List<String> keywords;

    @SerializedName("original_image_path")
    public String originalImagePath;

    @SerializedName("prop_cover_path")
    public String propCoverPath;

    @SerializedName("prop_icon_path")
    public String propIconPath;

    @SerializedName("prop_path")
    public String propPath;

    @SerializedName("render_image_path")
    public String renderImagePath;

    @SerializedName("save_local_video")
    public Boolean saveLocalVideo;

    @SerializedName("select_aigc_effect_source")
    public Integer selectAigcEffectSource;

    @SerializedName("slotStatus")
    public List<AIGCLoadStatusModel> slotstatus;

    @SerializedName("track_aigcsync_enterFrom")
    public String trackAigcsyncEnterfrom;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isSync ? 1 : 0);
        dest.writeString(this.propPath);
        dest.writeString(this.propIconPath);
        dest.writeString(this.propCoverPath);
        dest.writeStringList(this.keywords);
        dest.writeString(this.currentPropIdentifier);
        dest.writeString(this.isSyncFrom);
        dest.writeString(this.fromPropId);
        dest.writeString(this.createWay);
        dest.writeString(this.fromMusicId);
        dest.writeString(this.effect);
        dest.writeString(this.originalImagePath);
        Boolean bool = this.isEditpageSelectoriginalPublish;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.renderImagePath);
        dest.writeString(this.aigcOriginalimagePath);
        dest.writeString(this.trackAigcsyncEnterfrom);
        Boolean bool2 = this.saveLocalVideo;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        List<AIGCLoadStatusModel> list = this.slotstatus;
        dest.writeInt(list.size());
        Iterator<AIGCLoadStatusModel> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeString(this.aiType);
        dest.writeString(this.aiSuiteType);
        dest.writeString(this.aiSuitePanelkey);
        dest.writeString(this.aiSuiteCategorykey);
        dest.writeStringList(this.aiSuiteMusicids);
        dest.writeStringList(this.aiSuiteChallengeids);
        Boolean bool3 = this.isAiSuite;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeStringList(this.aiSuiteCommoninfo);
        dest.writeStringList(this.aiSuiteEffectnames);
        dest.writeString(this.aiSuiteRealEffectid);
        dest.writeString(this.aiSuiteRealEffect);
        Integer num = this.aiCreationMaxCount;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.aiCreationPreloadCount;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.selectAigcEffectSource;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        dest.writeString(this.asyncqueueRenderimageLocalpath);
        dest.writeString(this.asyncqueueRenderimageDownloadpath);
        dest.writeString(this.asyncqueueMarkCurrentProjectuuid);
        Integer num4 = this.asyncqueueStatus;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
    }

    public final Integer getAiCreationMaxCount() {
        return this.aiCreationMaxCount;
    }

    public final Integer getAiCreationPreloadCount() {
        return this.aiCreationPreloadCount;
    }

    public final String getAiSuiteCategorykey() {
        return this.aiSuiteCategorykey;
    }

    public final List<String> getAiSuiteChallengeids() {
        return this.aiSuiteChallengeids;
    }

    public final List<String> getAiSuiteCommoninfo() {
        return this.aiSuiteCommoninfo;
    }

    public final List<String> getAiSuiteEffectnames() {
        return this.aiSuiteEffectnames;
    }

    public final List<String> getAiSuiteMusicids() {
        return this.aiSuiteMusicids;
    }

    public final String getAiSuitePanelkey() {
        return this.aiSuitePanelkey;
    }

    public final String getAiSuiteRealEffect() {
        return this.aiSuiteRealEffect;
    }

    public final String getAiSuiteRealEffectid() {
        return this.aiSuiteRealEffectid;
    }

    public final String getAiSuiteType() {
        return this.aiSuiteType;
    }

    public final String getAiType() {
        return this.aiType;
    }

    public final String getAigcOriginalimagePath() {
        return this.aigcOriginalimagePath;
    }

    public final String getAsyncqueueMarkCurrentProjectuuid() {
        return this.asyncqueueMarkCurrentProjectuuid;
    }

    public final String getAsyncqueueRenderimageDownloadpath() {
        return this.asyncqueueRenderimageDownloadpath;
    }

    public final String getAsyncqueueRenderimageLocalpath() {
        return this.asyncqueueRenderimageLocalpath;
    }

    public final Integer getAsyncqueueStatus() {
        return this.asyncqueueStatus;
    }

    public final String getCreateWay() {
        return this.createWay;
    }

    public final String getCurrentPropIdentifier() {
        return this.currentPropIdentifier;
    }

    public final String getEffect() {
        return this.effect;
    }

    public final String getFromMusicId() {
        return this.fromMusicId;
    }

    public final String getFromPropId() {
        return this.fromPropId;
    }

    public final List<String> getKeywords() {
        return this.keywords;
    }

    public final String getOriginalImagePath() {
        return this.originalImagePath;
    }

    public final String getPropCoverPath() {
        return this.propCoverPath;
    }

    public final String getPropIconPath() {
        return this.propIconPath;
    }

    public final String getPropPath() {
        return this.propPath;
    }

    public final String getRenderImagePath() {
        return this.renderImagePath;
    }

    public final Boolean getSaveLocalVideo() {
        return this.saveLocalVideo;
    }

    public final Integer getSelectAigcEffectSource() {
        return this.selectAigcEffectSource;
    }

    public final List<AIGCLoadStatusModel> getSlotstatus() {
        return this.slotstatus;
    }

    public final String getTrackAigcsyncEnterfrom() {
        return this.trackAigcsyncEnterfrom;
    }

    public final Boolean isAiSuite() {
        return this.isAiSuite;
    }

    public final Boolean isEditpageSelectoriginalPublish() {
        return this.isEditpageSelectoriginalPublish;
    }

    public final boolean isSync() {
        return this.isSync;
    }

    public final String isSyncFrom() {
        return this.isSyncFrom;
    }

    public AIGCSyncModel() {
        this(false, "", "", "", new ArrayList(), "", null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), null, null, null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), new ArrayList(), null, null, null, null, null, null, null, null, null);
    }

    public final void setAiCreationMaxCount(Integer num) {
        this.aiCreationMaxCount = num;
    }

    public final void setAiCreationPreloadCount(Integer num) {
        this.aiCreationPreloadCount = num;
    }

    public final void setAiSuite(Boolean bool) {
        this.isAiSuite = bool;
    }

    public final void setAiSuiteCategorykey(String str) {
        this.aiSuiteCategorykey = str;
    }

    public final void setAiSuitePanelkey(String str) {
        this.aiSuitePanelkey = str;
    }

    public final void setAiSuiteRealEffect(String str) {
        this.aiSuiteRealEffect = str;
    }

    public final void setAiSuiteRealEffectid(String str) {
        this.aiSuiteRealEffectid = str;
    }

    public final void setAiSuiteType(String str) {
        this.aiSuiteType = str;
    }

    public final void setAiType(String str) {
        this.aiType = str;
    }

    public final void setAigcOriginalimagePath(String str) {
        this.aigcOriginalimagePath = str;
    }

    public final void setAsyncqueueMarkCurrentProjectuuid(String str) {
        this.asyncqueueMarkCurrentProjectuuid = str;
    }

    public final void setAsyncqueueRenderimageDownloadpath(String str) {
        this.asyncqueueRenderimageDownloadpath = str;
    }

    public final void setAsyncqueueRenderimageLocalpath(String str) {
        this.asyncqueueRenderimageLocalpath = str;
    }

    public final void setAsyncqueueStatus(Integer num) {
        this.asyncqueueStatus = num;
    }

    public final void setCreateWay(String str) {
        this.createWay = str;
    }

    public final void setEditpageSelectoriginalPublish(Boolean bool) {
        this.isEditpageSelectoriginalPublish = bool;
    }

    public final void setEffect(String str) {
        this.effect = str;
    }

    public final void setFromMusicId(String str) {
        this.fromMusicId = str;
    }

    public final void setFromPropId(String str) {
        this.fromPropId = str;
    }

    public final void setOriginalImagePath(String str) {
        this.originalImagePath = str;
    }

    public final void setRenderImagePath(String str) {
        this.renderImagePath = str;
    }

    public final void setSaveLocalVideo(Boolean bool) {
        this.saveLocalVideo = bool;
    }

    public final void setSelectAigcEffectSource(Integer num) {
        this.selectAigcEffectSource = num;
    }

    public final void setSync(boolean z) {
        this.isSync = z;
    }

    public final void setSyncFrom(String str) {
        this.isSyncFrom = str;
    }

    public final void setTrackAigcsyncEnterfrom(String str) {
        this.trackAigcsyncEnterfrom = str;
    }

    public final void setAiSuiteChallengeids(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.aiSuiteChallengeids = list;
    }

    public final void setAiSuiteCommoninfo(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.aiSuiteCommoninfo = list;
    }

    public final void setAiSuiteEffectnames(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.aiSuiteEffectnames = list;
    }

    public final void setAiSuiteMusicids(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.aiSuiteMusicids = list;
    }

    public final void setCurrentPropIdentifier(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currentPropIdentifier = str;
    }

    public final void setKeywords(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.keywords = list;
    }

    public final void setPropCoverPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.propCoverPath = str;
    }

    public final void setPropIconPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.propIconPath = str;
    }

    public final void setPropPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.propPath = str;
    }

    public final void setSlotstatus(List<AIGCLoadStatusModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.slotstatus = list;
    }

    public AIGCSyncModel(boolean z, String propPath, String propIconPath, String propCoverPath, List<String> keywords, String currentPropIdentifier, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, String str7, String str8, String str9, Boolean bool2, List<AIGCLoadStatusModel> slotstatus, String str10, String str11, String str12, String str13, List<String> aiSuiteMusicids, List<String> aiSuiteChallengeids, Boolean bool3, List<String> aiSuiteCommoninfo, List<String> aiSuiteEffectnames, String str14, String str15, Integer num, Integer num2, Integer num3, String str16, String str17, String str18, Integer num4) {
        Intrinsics.checkNotNullParameter(propPath, "propPath");
        Intrinsics.checkNotNullParameter(propIconPath, "propIconPath");
        Intrinsics.checkNotNullParameter(propCoverPath, "propCoverPath");
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        Intrinsics.checkNotNullParameter(currentPropIdentifier, "currentPropIdentifier");
        Intrinsics.checkNotNullParameter(slotstatus, "slotstatus");
        Intrinsics.checkNotNullParameter(aiSuiteMusicids, "aiSuiteMusicids");
        Intrinsics.checkNotNullParameter(aiSuiteChallengeids, "aiSuiteChallengeids");
        Intrinsics.checkNotNullParameter(aiSuiteCommoninfo, "aiSuiteCommoninfo");
        Intrinsics.checkNotNullParameter(aiSuiteEffectnames, "aiSuiteEffectnames");
        this.isSync = z;
        this.propPath = propPath;
        this.propIconPath = propIconPath;
        this.propCoverPath = propCoverPath;
        this.keywords = keywords;
        this.currentPropIdentifier = currentPropIdentifier;
        this.isSyncFrom = str;
        this.fromPropId = str2;
        this.createWay = str3;
        this.fromMusicId = str4;
        this.effect = str5;
        this.originalImagePath = str6;
        this.isEditpageSelectoriginalPublish = bool;
        this.renderImagePath = str7;
        this.aigcOriginalimagePath = str8;
        this.trackAigcsyncEnterfrom = str9;
        this.saveLocalVideo = bool2;
        this.slotstatus = slotstatus;
        this.aiType = str10;
        this.aiSuiteType = str11;
        this.aiSuitePanelkey = str12;
        this.aiSuiteCategorykey = str13;
        this.aiSuiteMusicids = aiSuiteMusicids;
        this.aiSuiteChallengeids = aiSuiteChallengeids;
        this.isAiSuite = bool3;
        this.aiSuiteCommoninfo = aiSuiteCommoninfo;
        this.aiSuiteEffectnames = aiSuiteEffectnames;
        this.aiSuiteRealEffectid = str14;
        this.aiSuiteRealEffect = str15;
        this.aiCreationMaxCount = num;
        this.aiCreationPreloadCount = num2;
        this.selectAigcEffectSource = num3;
        this.asyncqueueRenderimageLocalpath = str16;
        this.asyncqueueRenderimageDownloadpath = str17;
        this.asyncqueueMarkCurrentProjectuuid = str18;
        this.asyncqueueStatus = num4;
    }
}
