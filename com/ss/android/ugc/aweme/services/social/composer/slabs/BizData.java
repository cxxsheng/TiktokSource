package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.common.VideoImageExtractBean;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.external.ScanResultCrop;
import com.ss.ugc.aweme.creation.Activity;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class BizData implements Slab, Serializable {
    public Activity activity;
    public Integer awemeType;
    public Integer categoryDA;
    public com.ss.ugc.aweme.creation.BizData externalBizData;
    public List<String> extraUploadFrames;
    public List<VideoImageExtractBean> extraUploadMedia;
    public Map<Integer, ? extends List<String>> extraUploadText;
    public String groupType;
    public String reactId;
    public Map<Integer, String> relatedReviewContents;
    public List<ScanResultCrop> scanCrops;
    public String shareFrom;
    public Integer storySourceType;
    public int socialExpress = -1;
    public String musicPublishFrom = "";
    public String musicSelectedFrom = "";
    public String scanId = "";
    public String scanTosId = "";

    public final Activity getActivity() {
        return this.activity;
    }

    public final Integer getAwemeType() {
        return this.awemeType;
    }

    public final Integer getCategoryDA() {
        return this.categoryDA;
    }

    public final com.ss.ugc.aweme.creation.BizData getExternalBizData() {
        return this.externalBizData;
    }

    public final List<String> getExtraUploadFrames() {
        return this.extraUploadFrames;
    }

    public final List<VideoImageExtractBean> getExtraUploadMedia() {
        return this.extraUploadMedia;
    }

    public final Map<Integer, List<String>> getExtraUploadText() {
        return this.extraUploadText;
    }

    public final String getGroupType() {
        return this.groupType;
    }

    public final String getMusicPublishFrom() {
        return this.musicPublishFrom;
    }

    public final String getMusicSelectedFrom() {
        return this.musicSelectedFrom;
    }

    public final String getReactId() {
        return this.reactId;
    }

    public final Map<Integer, String> getRelatedReviewContents() {
        return this.relatedReviewContents;
    }

    public final List<ScanResultCrop> getScanCrops() {
        return this.scanCrops;
    }

    public final String getScanId() {
        return this.scanId;
    }

    public final String getScanTosId() {
        return this.scanTosId;
    }

    public final String getShareFrom() {
        return this.shareFrom;
    }

    public final int getSocialExpress() {
        return this.socialExpress;
    }

    public final Integer getStorySourceType() {
        return this.storySourceType;
    }

    public final void setActivity(Activity activity) {
        this.activity = activity;
    }

    public final void setAwemeType(Integer num) {
        this.awemeType = num;
    }

    public final void setCategoryDA(Integer num) {
        this.categoryDA = num;
    }

    public final void setExternalBizData(com.ss.ugc.aweme.creation.BizData bizData) {
        this.externalBizData = bizData;
    }

    public final void setExtraUploadFrames(List<String> list) {
        this.extraUploadFrames = list;
    }

    public final void setExtraUploadMedia(List<VideoImageExtractBean> list) {
        this.extraUploadMedia = list;
    }

    public final void setExtraUploadText(Map<Integer, ? extends List<String>> map) {
        this.extraUploadText = map;
    }

    public final void setGroupType(String str) {
        this.groupType = str;
    }

    public final void setReactId(String str) {
        this.reactId = str;
    }

    public final void setRelatedReviewContents(Map<Integer, String> map) {
        this.relatedReviewContents = map;
    }

    public final void setScanCrops(List<ScanResultCrop> list) {
        this.scanCrops = list;
    }

    public final void setShareFrom(String str) {
        this.shareFrom = str;
    }

    public final void setSocialExpress(int i) {
        this.socialExpress = i;
    }

    public final void setStorySourceType(Integer num) {
        this.storySourceType = num;
    }

    public final void setMusicPublishFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.musicPublishFrom = str;
    }

    public final void setMusicSelectedFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.musicSelectedFrom = str;
    }

    public final void setScanId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scanId = str;
    }

    public final void setScanTosId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scanTosId = str;
    }

    public final Activity activity(Function1<? super Activity, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Activity activity = new Activity(null, null, null, null);
        init.invoke(activity);
        this.activity = activity;
        return activity;
    }

    public final void convertFromDTO(com.ss.ugc.aweme.creation.BizData bizData) {
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        this.categoryDA = bizData.getCategoryDa();
        this.activity = bizData.getActivity();
    }
}
