package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharechallenge;

import X.C05I4;
import X.C1746200vQt;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareChallengeContent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareChallengeState extends C05I4 {
    public final ShareChallengeContent content;
    public final Message message;
    public final List<C1746200vQt> preloadPicData;

    public final ShareChallengeState copy(ShareChallengeContent shareChallengeContent, Message message, List<C1746200vQt> list) {
        return new ShareChallengeState(shareChallengeContent, message, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareChallengeState)) {
            return false;
        }
        ShareChallengeState shareChallengeState = (ShareChallengeState) obj;
        return Intrinsics.areEqual(this.content, shareChallengeState.content) && Intrinsics.areEqual(this.message, shareChallengeState.message) && Intrinsics.areEqual(this.preloadPicData, shareChallengeState.preloadPicData);
    }

    public int hashCode() {
        ShareChallengeContent shareChallengeContent = this.content;
        int iHashCode = (shareChallengeContent == null ? 0 : shareChallengeContent.hashCode()) * 31;
        Message message = this.message;
        int iHashCode2 = (iHashCode + (message == null ? 0 : message.hashCode())) * 31;
        List<C1746200vQt> list = this.preloadPicData;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareChallengeState(content=");
        sb.append(this.content);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", preloadPicData=");
        sb.append(this.preloadPicData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareChallengeContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final List<C1746200vQt> getPreloadPicData() {
        return this.preloadPicData;
    }

    public ShareChallengeState() {
        this(null, null, null);
    }

    public ShareChallengeState(ShareChallengeContent shareChallengeContent, Message message, List<C1746200vQt> list) {
        this.content = shareChallengeContent;
        this.message = message;
        this.preloadPicData = list;
    }
}
