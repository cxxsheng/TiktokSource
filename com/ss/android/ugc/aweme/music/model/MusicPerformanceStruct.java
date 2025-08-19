package com.ss.android.ugc.aweme.music.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MusicPerformanceStruct {

    @SerializedName("performance_id")
    public final String id;

    @SerializedName("poster_url")
    public final String posterUrl;

    @SerializedName("schema_url")
    public final String schemaUrl;

    @SerializedName("show_time")
    public final String showTime;

    @SerializedName("performance_name")
    public final String title;

    @SerializedName("venue_name")
    public final String venueName;

    public final MusicPerformanceStruct copy(String str, String str2, String str3, String str4, String str5, String str6) {
        return new MusicPerformanceStruct(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicPerformanceStruct)) {
            return false;
        }
        MusicPerformanceStruct musicPerformanceStruct = (MusicPerformanceStruct) obj;
        return Intrinsics.areEqual(this.id, musicPerformanceStruct.id) && Intrinsics.areEqual(this.showTime, musicPerformanceStruct.showTime) && Intrinsics.areEqual(this.title, musicPerformanceStruct.title) && Intrinsics.areEqual(this.venueName, musicPerformanceStruct.venueName) && Intrinsics.areEqual(this.posterUrl, musicPerformanceStruct.posterUrl) && Intrinsics.areEqual(this.schemaUrl, musicPerformanceStruct.schemaUrl);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.showTime;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.venueName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.posterUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.schemaUrl;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicPerformanceStruct(id=");
        sb.append(this.id);
        sb.append(", showTime=");
        sb.append(this.showTime);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", venueName=");
        sb.append(this.venueName);
        sb.append(", posterUrl=");
        sb.append(this.posterUrl);
        sb.append(", schemaUrl=");
        sb.append(this.schemaUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final String getPosterUrl() {
        return this.posterUrl;
    }

    public final String getSchemaUrl() {
        return this.schemaUrl;
    }

    public final String getShowTime() {
        return this.showTime;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVenueName() {
        return this.venueName;
    }

    public MusicPerformanceStruct() {
        this(null, null, null, null, null, null);
    }

    public MusicPerformanceStruct(String str, String str2, String str3, String str4, String str5, String str6) {
        this.id = str;
        this.showTime = str2;
        this.title = str3;
        this.venueName = str4;
        this.posterUrl = str5;
        this.schemaUrl = str6;
    }
}
