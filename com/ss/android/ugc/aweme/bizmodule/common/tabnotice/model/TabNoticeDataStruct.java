package com.ss.android.ugc.aweme.bizmodule.common.tabnotice.model;

import X.C973600bKl;
import X.InterfaceC972330bIi;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.common.tabnotice.topguide.GrouponFeedInsertCards;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class TabNoticeDataStruct implements InterfaceC972330bIi {
    public final GrouponFeedInsertCards grouponFeedInsertCards;
    public final boolean isSuc;
    public C973600bKl refreshEvent;

    public final TabNoticeDataStruct copy(boolean z, GrouponFeedInsertCards grouponFeedInsertCards) {
        return new TabNoticeDataStruct(z, grouponFeedInsertCards);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TabNoticeDataStruct)) {
            return false;
        }
        TabNoticeDataStruct tabNoticeDataStruct = (TabNoticeDataStruct) obj;
        return this.isSuc == tabNoticeDataStruct.isSuc && Intrinsics.areEqual(this.grouponFeedInsertCards, tabNoticeDataStruct.grouponFeedInsertCards);
    }

    public int hashCode() {
        int i = (this.isSuc ? 1231 : 1237) * 31;
        GrouponFeedInsertCards grouponFeedInsertCards = this.grouponFeedInsertCards;
        return i + (grouponFeedInsertCards == null ? 0 : grouponFeedInsertCards.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabNoticeDataStruct(isSuc=");
        sb.append(this.isSuc);
        sb.append(", grouponFeedInsertCards=");
        sb.append(this.grouponFeedInsertCards);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GrouponFeedInsertCards getGrouponFeedInsertCards() {
        return this.grouponFeedInsertCards;
    }

    public C973600bKl getRefreshEvent() {
        return this.refreshEvent;
    }

    @Override // X.InterfaceC972330bIi
    public boolean isSuc() {
        return this.isSuc;
    }

    @Override // X.InterfaceC972330bIi
    public void setRefreshEvent(C973600bKl c973600bKl) {
        this.refreshEvent = c973600bKl;
    }

    public TabNoticeDataStruct(boolean z, GrouponFeedInsertCards grouponFeedInsertCards) {
        this.isSuc = z;
        this.grouponFeedInsertCards = grouponFeedInsertCards;
    }
}
