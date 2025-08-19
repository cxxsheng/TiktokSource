package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent;

import X.C1077940e33;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.data.HotSearchCommentDataSource;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class HotSearchCommentParam extends DetailFeedParam {
    public static final C1077940e33 Companion = new Object() { // from class: X.0e33
    };
    public String backTo;
    public Long bigEventId;
    public HotSearchCommentDataSource dataSource;
    public Long discussingPv;
    public String groupId;
    public Boolean hasViewPoint;
    public String hotspotDesc;
    public String insertId;
    public String insertReplyCid;
    public String isGray;
    public Boolean landViewPoint;
    public String landViewPointId;
    public String noticeId;
    public String sentence;
    public String sentenceId;
    public String title;
    public Integer viewPointCount;
    public Integer voteStyle;
    public String voteTag;
    public ArrayList<String> expandCids = new ArrayList<>();
    public HashMap<String, String> logData = new HashMap<>();

    public final String getBackTo() {
        return this.backTo;
    }

    public final Long getBigEventId() {
        return this.bigEventId;
    }

    public final HotSearchCommentDataSource getDataSource() {
        return this.dataSource;
    }

    public final Long getDiscussingPv() {
        return this.discussingPv;
    }

    public final ArrayList<String> getExpandCids() {
        return this.expandCids;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final Boolean getHasViewPoint() {
        return this.hasViewPoint;
    }

    public final String getHotspotDesc() {
        return this.hotspotDesc;
    }

    public final String getInsertId() {
        return this.insertId;
    }

    public final String getInsertReplyCid() {
        return this.insertReplyCid;
    }

    public final Boolean getLandViewPoint() {
        return this.landViewPoint;
    }

    public final String getLandViewPointId() {
        return this.landViewPointId;
    }

    public final HashMap<String, String> getLogData() {
        return this.logData;
    }

    public final String getNoticeId() {
        return this.noticeId;
    }

    public final String getSentence() {
        return this.sentence;
    }

    public final String getSentenceId() {
        return this.sentenceId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getViewPointCount() {
        return this.viewPointCount;
    }

    public final Integer getVoteStyle() {
        return this.voteStyle;
    }

    public final String getVoteTag() {
        return this.voteTag;
    }

    public final String isGray() {
        return this.isGray;
    }

    public final String getHotspotParam() {
        return this.logData.get("hotspot_params");
    }

    public final String getSearchParam() {
        return this.logData.get("search_params");
    }

    public final void setBackTo(String str) {
        this.backTo = str;
    }

    public final void setBigEventId(Long l) {
        this.bigEventId = l;
    }

    public final void setDataSource(HotSearchCommentDataSource hotSearchCommentDataSource) {
        this.dataSource = hotSearchCommentDataSource;
    }

    public final void setDiscussingPv(Long l) {
        this.discussingPv = l;
    }

    public final void setGray(String str) {
        this.isGray = str;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setHasViewPoint(Boolean bool) {
        this.hasViewPoint = bool;
    }

    public final void setHotspotDesc(String str) {
        this.hotspotDesc = str;
    }

    public final void setInsertId(String str) {
        this.insertId = str;
    }

    public final void setInsertReplyCid(String str) {
        this.insertReplyCid = str;
    }

    public final void setLandViewPoint(Boolean bool) {
        this.landViewPoint = bool;
    }

    public final void setLandViewPointId(String str) {
        this.landViewPointId = str;
    }

    public final void setNoticeId(String str) {
        this.noticeId = str;
    }

    public final void setSentence(String str) {
        this.sentence = str;
    }

    public final void setSentenceId(String str) {
        this.sentenceId = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setViewPointCount(Integer num) {
        this.viewPointCount = num;
    }

    public final void setVoteStyle(Integer num) {
        this.voteStyle = num;
    }

    public final void setVoteTag(String str) {
        this.voteTag = str;
    }

    public final void setExpandCids(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.expandCids = arrayList;
    }

    public final void setLogData(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.logData = map;
    }
}
