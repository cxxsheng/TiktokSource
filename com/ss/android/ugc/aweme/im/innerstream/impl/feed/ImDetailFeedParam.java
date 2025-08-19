package com.ss.android.ugc.aweme.im.innerstream.impl.feed;

import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.im.service.model.ThreadInfo;

/* loaded from: classes29.dex */
public final class ImDetailFeedParam extends DetailFeedParam {
    public String imPreviousPage;
    public ThreadInfo threadInfo;
    public int chatType = -1;
    public String singleChatUid = "";
    public String singleChatSecUid = "";

    public static /* synthetic */ void getChatType$annotations() {
    }

    public final int getChatType() {
        return this.chatType;
    }

    public final String getImPreviousPage() {
        return this.imPreviousPage;
    }

    public final String getSingleChatSecUid() {
        return this.singleChatSecUid;
    }

    public final String getSingleChatUid() {
        return this.singleChatUid;
    }

    public final ThreadInfo getThreadInfo() {
        return this.threadInfo;
    }

    public final void setChatType(int i) {
        this.chatType = i;
    }

    public final void setImPreviousPage(String str) {
        this.imPreviousPage = str;
    }

    public final void setSingleChatSecUid(String str) {
        this.singleChatSecUid = str;
    }

    public final void setSingleChatUid(String str) {
        this.singleChatUid = str;
    }

    public final void setThreadInfo(ThreadInfo threadInfo) {
        this.threadInfo = threadInfo;
    }
}
