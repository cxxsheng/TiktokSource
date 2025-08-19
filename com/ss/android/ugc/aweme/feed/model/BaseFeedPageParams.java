package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.param.FeedParam;

/* loaded from: classes28.dex */
public class BaseFeedPageParams {
    public int awemeFromPage;
    public String cid;
    public String eventType;
    public boolean isFromPostList;
    public boolean isMyProfile;
    public int pageType;
    public boolean showVote;
    public long optionId = -1;
    public FeedParam param = new FeedParam();

    public final int LIZ() {
        return this.awemeFromPage;
    }

    public final String LIZIZ() {
        return this.eventType;
    }

    public final long LIZJ() {
        return this.optionId;
    }

    public final int LIZLLL() {
        return this.pageType;
    }

    public final FeedParam LJ() {
        return this.param;
    }

    public final boolean LJII() {
        return this.isFromPostList;
    }

    public final boolean LJIIIIZZ() {
        return this.isMyProfile;
    }

    public final boolean LJIIIZ() {
        return this.showVote;
    }

    public final String LJFF() {
        FeedParam feedParam = this.param;
        if (feedParam != null) {
            return feedParam.getPoiTabType();
        }
        return null;
    }

    public final String LJI() {
        FeedParam feedParam = this.param;
        if (feedParam != null) {
            return feedParam.getPreviousPage();
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseFeedPageParams{awemeFromPage=");
        sb.append(this.awemeFromPage);
        sb.append(", eventType='");
        sb.append(this.eventType);
        sb.append('\'');
        sb.append(", isMyProfile=");
        sb.append(this.isMyProfile);
        sb.append(", isFromPostList=");
        sb.append(this.isFromPostList);
        sb.append(", pageType=");
        sb.append(this.pageType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LJIIJ(int i) {
        this.awemeFromPage = i;
    }

    public final void LJIIJJI(String str) {
        this.cid = str;
    }

    public final void LJIIL(String str) {
        this.eventType = str;
    }

    public final void LJIILIIL(boolean z) {
        this.isFromPostList = z;
    }

    public final void LJIILJJIL(boolean z) {
        this.isMyProfile = z;
    }

    public final void LJIILL(long j) {
        this.optionId = j;
    }

    public final void LJIILLIIL(int i) {
        this.pageType = i;
    }

    public final void LJIIZILJ(FeedParam feedParam) {
        this.param = feedParam;
    }

    public final void LJIJ(boolean z) {
        this.showVote = z;
    }
}
