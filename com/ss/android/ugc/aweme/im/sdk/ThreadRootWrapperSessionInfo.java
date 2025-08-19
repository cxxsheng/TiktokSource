package com.ss.android.ugc.aweme.im.sdk;

import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ThreadRootWrapperSessionInfo extends GroupSessionInfo {
    public final ThreadSessionInfo attachSessionInfo;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo
    public boolean isThreadRoot() {
        return true;
    }

    public final ThreadSessionInfo getAttachSessionInfo() {
        return this.attachSessionInfo;
    }

    public ThreadRootWrapperSessionInfo(ThreadSessionInfo attachSessionInfo) {
        Intrinsics.checkNotNullParameter(attachSessionInfo, "attachSessionInfo");
        this.attachSessionInfo = attachSessionInfo;
    }
}
