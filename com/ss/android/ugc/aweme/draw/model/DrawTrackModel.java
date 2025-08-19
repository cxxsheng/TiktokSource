package com.ss.android.ugc.aweme.draw.model;

import X.C21562119Jw;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DrawTrackModel implements Serializable {
    public static final C21562119Jw Companion = new Object() { // from class: X.19Jw
    };

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName("page_name")
    public final String pageName;

    @SerializedName("start_time")
    public long startTime;

    public final DrawTrackModel copy(String str, String str2) {
        return new DrawTrackModel(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrawTrackModel)) {
            return false;
        }
        DrawTrackModel drawTrackModel = (DrawTrackModel) obj;
        return Intrinsics.areEqual(this.pageName, drawTrackModel.pageName) && Intrinsics.areEqual(this.enterFrom, drawTrackModel.enterFrom);
    }

    public int hashCode() {
        String str = this.pageName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.enterFrom;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DrawTrackModel(pageName=");
        sb.append(this.pageName);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public DrawTrackModel() {
        this(null, null);
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public DrawTrackModel(String str, String str2) {
        this.pageName = str;
        this.enterFrom = str2;
    }
}
