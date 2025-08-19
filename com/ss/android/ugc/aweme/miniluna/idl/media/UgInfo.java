package com.ss.android.ugc.aweme.miniluna.idl.media;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class UgInfo {
    public Map<String, String> extra;
    public Long insertTimeMs;
    public String interestingTrackId;
    public Integer isNeedInsert;
    public String sceneName;
    public String subSceneName;

    public final UgInfo copy(String str, Integer num, Long l, String str2, String str3, Map<String, String> map) {
        return new UgInfo(str, num, l, str2, str3, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UgInfo)) {
            return false;
        }
        UgInfo ugInfo = (UgInfo) obj;
        return Intrinsics.areEqual(this.interestingTrackId, ugInfo.interestingTrackId) && Intrinsics.areEqual(this.isNeedInsert, ugInfo.isNeedInsert) && Intrinsics.areEqual(this.insertTimeMs, ugInfo.insertTimeMs) && Intrinsics.areEqual(this.sceneName, ugInfo.sceneName) && Intrinsics.areEqual(this.subSceneName, ugInfo.subSceneName) && Intrinsics.areEqual(this.extra, ugInfo.extra);
    }

    public int hashCode() {
        String str = this.interestingTrackId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.isNeedInsert;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.insertTimeMs;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.sceneName;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subSceneName;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, String> map = this.extra;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UgInfo(interestingTrackId=");
        sb.append(this.interestingTrackId);
        sb.append(", isNeedInsert=");
        sb.append(this.isNeedInsert);
        sb.append(", insertTimeMs=");
        sb.append(this.insertTimeMs);
        sb.append(", sceneName=");
        sb.append(this.sceneName);
        sb.append(", subSceneName=");
        sb.append(this.subSceneName);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final Long getInsertTimeMs() {
        return this.insertTimeMs;
    }

    public final String getInterestingTrackId() {
        return this.interestingTrackId;
    }

    public final String getSceneName() {
        return this.sceneName;
    }

    public final String getSubSceneName() {
        return this.subSceneName;
    }

    public final Integer isNeedInsert() {
        return this.isNeedInsert;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setInsertTimeMs(Long l) {
        this.insertTimeMs = l;
    }

    public final void setInterestingTrackId(String str) {
        this.interestingTrackId = str;
    }

    public final void setNeedInsert(Integer num) {
        this.isNeedInsert = num;
    }

    public final void setSceneName(String str) {
        this.sceneName = str;
    }

    public final void setSubSceneName(String str) {
        this.subSceneName = str;
    }

    public UgInfo(String str, Integer num, Long l, String str2, String str3, Map<String, String> map) {
        this.interestingTrackId = str;
        this.isNeedInsert = num;
        this.insertTimeMs = l;
        this.sceneName = str2;
        this.subSceneName = str3;
        this.extra = map;
    }
}
