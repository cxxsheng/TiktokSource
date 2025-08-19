package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.PageType;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class EnterAiDoubleListPageParams implements Serializable {
    public final String conversationId;
    public final PageType currentPage;
    public final HashMap<String, String> ext;

    public final EnterAiDoubleListPageParams copy(String conversationId, PageType currentPage, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(currentPage, "currentPage");
        return new EnterAiDoubleListPageParams(conversationId, currentPage, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterAiDoubleListPageParams)) {
            return false;
        }
        EnterAiDoubleListPageParams enterAiDoubleListPageParams = (EnterAiDoubleListPageParams) obj;
        return Intrinsics.areEqual(this.conversationId, enterAiDoubleListPageParams.conversationId) && this.currentPage == enterAiDoubleListPageParams.currentPage && Intrinsics.areEqual(this.ext, enterAiDoubleListPageParams.ext);
    }

    public int hashCode() {
        int iHashCode = ((this.conversationId.hashCode() * 31) + this.currentPage.hashCode()) * 31;
        HashMap<String, String> map = this.ext;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterAiDoubleListPageParams(conversationId=");
        sb.append(this.conversationId);
        sb.append(", currentPage=");
        sb.append(this.currentPage);
        sb.append(", ext=");
        sb.append(this.ext);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final PageType getCurrentPage() {
        return this.currentPage;
    }

    public final HashMap<String, String> getExt() {
        return this.ext;
    }

    public EnterAiDoubleListPageParams(String conversationId, PageType currentPage, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(currentPage, "currentPage");
        this.conversationId = conversationId;
        this.currentPage = currentPage;
        this.ext = map;
    }
}
