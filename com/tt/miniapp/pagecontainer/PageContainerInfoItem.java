package com.tt.miniapp.pagecontainer;

/* loaded from: classes4.dex */
public final class PageContainerInfoItem {
    public long hideTs;
    public PageContainerInterceptedReason reason;
    public long showTs;

    public final long getHideTs() {
        return this.hideTs;
    }

    public final PageContainerInterceptedReason getReason() {
        return this.reason;
    }

    public final long getShowTs() {
        return this.showTs;
    }

    public final void setHideTs(long j) {
        this.hideTs = j;
    }

    public final void setReason(PageContainerInterceptedReason pageContainerInterceptedReason) {
        this.reason = pageContainerInterceptedReason;
    }

    public final void setShowTs(long j) {
        this.showTs = j;
    }
}
