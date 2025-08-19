package com.ss.android.ugc.aweme.im.business.sharemergepage;

import X.C1727250uwK;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ShareMergeSession extends SessionInfo {
    public static final C1727250uwK Companion = new Object() { // from class: X.0uwK
    };
    public ShareMergeOpenPath openPath;
    public String originConversationId = "";
    public Message originMsg;

    public final ShareMergeOpenPath getOpenPath() {
        return this.openPath;
    }

    public final String getOriginConversationId() {
        return this.originConversationId;
    }

    public final Message getOriginMsg() {
        return this.originMsg;
    }

    public final void setOpenPath(ShareMergeOpenPath shareMergeOpenPath) {
        this.openPath = shareMergeOpenPath;
    }

    public final void setOriginMsg(Message message) {
        this.originMsg = message;
    }

    public final void setOriginConversationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.originConversationId = str;
    }
}
