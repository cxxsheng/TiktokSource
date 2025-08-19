package com.ss.android.ugc.aweme.music.model.template;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicTemplateResponse implements Serializable {

    @SerializedName("aweme_list")
    public List<Aweme> awemeList;

    @SerializedName("aweme_template")
    public final List<UlikeMergedTemplateStruct> awemeTemplates;

    @SerializedName("collection_tab")
    public final Integer collectTab;

    @SerializedName("cover_type")
    public final Integer coverType;

    @SerializedName("next_cursor")
    public String cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("lv_template")
    public final List<MaterialStruct> lvTemplates;

    @SerializedName("status_code")
    public final Integer statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("tag_name")
    public final String tagName;

    @SerializedName("video_min_limit")
    public final Integer videoMinLimit;

    public final MusicTemplateResponse copy(Integer num, String str, List<MaterialStruct> list, List<UlikeMergedTemplateStruct> list2, Integer num2, Integer num3, String str2, Integer num4, List<Aweme> list3, String str3, boolean z) {
        return new MusicTemplateResponse(num, str, list, list2, num2, num3, str2, num4, list3, str3, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicTemplateResponse)) {
            return false;
        }
        MusicTemplateResponse musicTemplateResponse = (MusicTemplateResponse) obj;
        return Intrinsics.areEqual(this.statusCode, musicTemplateResponse.statusCode) && Intrinsics.areEqual(this.statusMsg, musicTemplateResponse.statusMsg) && Intrinsics.areEqual(this.lvTemplates, musicTemplateResponse.lvTemplates) && Intrinsics.areEqual(this.awemeTemplates, musicTemplateResponse.awemeTemplates) && Intrinsics.areEqual(this.collectTab, musicTemplateResponse.collectTab) && Intrinsics.areEqual(this.coverType, musicTemplateResponse.coverType) && Intrinsics.areEqual(this.tagName, musicTemplateResponse.tagName) && Intrinsics.areEqual(this.videoMinLimit, musicTemplateResponse.videoMinLimit) && Intrinsics.areEqual(this.awemeList, musicTemplateResponse.awemeList) && Intrinsics.areEqual(this.cursor, musicTemplateResponse.cursor) && this.hasMore == musicTemplateResponse.hasMore;
    }

    public int hashCode() {
        Integer num = this.statusCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.statusMsg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<MaterialStruct> list = this.lvTemplates;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<UlikeMergedTemplateStruct> list2 = this.awemeTemplates;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num2 = this.collectTab;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.coverType;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.tagName;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num4 = this.videoMinLimit;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        List<Aweme> list3 = this.awemeList;
        int iHashCode9 = (iHashCode8 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str3 = this.cursor;
        return ((iHashCode9 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.hasMore ? 1231 : 1237);
    }

    public String toString() {
        return "MusicTemplateResponse(statusCode=" + this.statusCode + ", statusMsg=" + this.statusMsg + ", lvTemplates=" + this.lvTemplates + ", awemeTemplates=" + this.awemeTemplates + ", collectTab=" + this.collectTab + ", coverType=" + this.coverType + ", tagName=" + this.tagName + ", videoMinLimit=" + this.videoMinLimit + ", awemeList=" + this.awemeList + ", cursor=" + this.cursor + ", hasMore=" + this.hasMore + ')';
    }

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final List<UlikeMergedTemplateStruct> getAwemeTemplates() {
        return this.awemeTemplates;
    }

    public final Integer getCollectTab() {
        return this.collectTab;
    }

    public final Integer getCoverType() {
        return this.coverType;
    }

    public final String getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List<MaterialStruct> getLvTemplates() {
        return this.lvTemplates;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final String getTagName() {
        return this.tagName;
    }

    public final Integer getVideoMinLimit() {
        return this.videoMinLimit;
    }

    public MusicTemplateResponse() {
        this(-1, "", null, null, 1, 0, "", 0, null, null, false);
    }

    public final void setAwemeList(List<Aweme> list) {
        this.awemeList = list;
    }

    public final void setCursor(String str) {
        this.cursor = str;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public MusicTemplateResponse(Integer num, String str, List<MaterialStruct> list, List<UlikeMergedTemplateStruct> list2, Integer num2, Integer num3, String str2, Integer num4, List<Aweme> list3, String str3, boolean z) {
        this.statusCode = num;
        this.statusMsg = str;
        this.lvTemplates = list;
        this.awemeTemplates = list2;
        this.collectTab = num2;
        this.coverType = num3;
        this.tagName = str2;
        this.videoMinLimit = num4;
        this.awemeList = list3;
        this.cursor = str3;
        this.hasMore = z;
    }
}
