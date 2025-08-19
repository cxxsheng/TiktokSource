package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharecompilationsimple;

import X.C05I4;
import X.C1746200vQt;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCompilationContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareCompilationSimpleState extends C05I4 {
    public final ShareCompilationContent content;
    public final Message message;
    public final C1746200vQt preloadPicData;

    public final ShareCompilationSimpleState copy(ShareCompilationContent shareCompilationContent, Message message, C1746200vQt c1746200vQt) {
        return new ShareCompilationSimpleState(shareCompilationContent, message, c1746200vQt);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareCompilationSimpleState)) {
            return false;
        }
        ShareCompilationSimpleState shareCompilationSimpleState = (ShareCompilationSimpleState) obj;
        return Intrinsics.areEqual(this.content, shareCompilationSimpleState.content) && Intrinsics.areEqual(this.message, shareCompilationSimpleState.message) && Intrinsics.areEqual(this.preloadPicData, shareCompilationSimpleState.preloadPicData);
    }

    public int hashCode() {
        ShareCompilationContent shareCompilationContent = this.content;
        int iHashCode = (shareCompilationContent == null ? 0 : shareCompilationContent.hashCode()) * 31;
        Message message = this.message;
        int iHashCode2 = (iHashCode + (message == null ? 0 : message.hashCode())) * 31;
        C1746200vQt c1746200vQt = this.preloadPicData;
        return iHashCode2 + (c1746200vQt != null ? c1746200vQt.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareCompilationSimpleState(content=");
        sb.append(this.content);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", preloadPicData=");
        sb.append(this.preloadPicData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareCompilationContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final C1746200vQt getPreloadPicData() {
        return this.preloadPicData;
    }

    public ShareCompilationSimpleState() {
        this(null, null, null);
    }

    public ShareCompilationSimpleState(ShareCompilationContent shareCompilationContent, Message message, C1746200vQt c1746200vQt) {
        this.content = shareCompilationContent;
        this.message = message;
        this.preloadPicData = c1746200vQt;
    }
}
