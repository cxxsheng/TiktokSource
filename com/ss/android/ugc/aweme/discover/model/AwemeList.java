package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class AwemeList implements Serializable, IAwemeList {

    @SerializedName("aweme_list")
    public List<Aweme> awemeList;

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("status_code")
    public int statusCode;

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.IAwemeList
    public List<Aweme> getIAwemeList() {
        return this.awemeList;
    }

    public long getICursor() {
        return this.cursor;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.IAwemeList
    public int getIHasMore() {
        return this.hasMore;
    }

    public int getIStatusCode() {
        return this.statusCode;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final void setAwemeList(List<Aweme> list) {
        this.awemeList = list;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setHasMore(int i) {
        this.hasMore = i;
    }

    public void setICursor(long j) {
        this.cursor = j;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.IAwemeList
    public void setIHasMore(int i) {
        this.hasMore = i;
    }

    public void setIStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public void setIAwemeList(List<Aweme> awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        this.awemeList = awemeList;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.IAwemeList
    public void updateData(IAwemeList awemeList) {
        AwemeList awemeList2;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        if ((awemeList instanceof AwemeList) && (awemeList2 = (AwemeList) awemeList) != null) {
            this.hasMore &= awemeList2.hasMore;
            this.cursor = awemeList2.cursor;
            this.statusCode = awemeList2.statusCode;
        }
    }
}
