package com.ss.android.ugc.aweme.article;

import X.C1068840doN;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes18.dex */
public final class ArticleDetailParams implements Serializable {
    public static final C1068840doN Companion = new Object() { // from class: X.0doN
    };
    public final int animType;
    public Float articleInitProgress;
    public final String awemeId;
    public final String enterFrom;
    public final boolean fromDual;
    public final String fromPage;
    public final String highlightCommentId;
    public long pageStartTime;
    public String searchParams;
    public final Map<String, Object> trackParams;

    public ArticleDetailParams() {
        throw null;
    }

    public final int getAnimType() {
        return this.animType;
    }

    public final Float getArticleInitProgress() {
        return this.articleInitProgress;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final boolean getFromDual() {
        return this.fromDual;
    }

    public final String getFromPage() {
        return this.fromPage;
    }

    public final String getHighlightCommentId() {
        return this.highlightCommentId;
    }

    public final long getPageStartTime() {
        return this.pageStartTime;
    }

    public final String getSearchParams() {
        return this.searchParams;
    }

    public final Map<String, Object> getTrackParams() {
        return this.trackParams;
    }

    public final void setArticleInitProgress(Float f) {
        this.articleInitProgress = f;
    }

    public final void setPageStartTime(long j) {
        this.pageStartTime = j;
    }

    public final void setSearchParams(String str) {
        this.searchParams = str;
    }

    public ArticleDetailParams(String str, String str2, String str3, Map map, boolean z, int i, String str4, Float f, long j, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        z = (i2 & 16) != 0 ? false : z;
        i = (i2 & 32) != 0 ? 0 : i;
        str4 = (i2 & 64) != 0 ? null : str4;
        f = (i2 & 128) != 0 ? Float.valueOf(0.0f) : f;
        j = (i2 & 256) != 0 ? 0L : j;
        str5 = (i2 & 512) != 0 ? null : str5;
        this.awemeId = str;
        this.enterFrom = str2;
        this.fromPage = str3;
        this.trackParams = map;
        this.fromDual = z;
        this.animType = i;
        this.highlightCommentId = str4;
        this.articleInitProgress = f;
        this.pageStartTime = j;
        this.searchParams = str5;
    }
}
