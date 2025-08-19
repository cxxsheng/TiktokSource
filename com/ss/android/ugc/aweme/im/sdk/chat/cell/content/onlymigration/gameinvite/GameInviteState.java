package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.gameinvite;

import X.C05I4;
import X.C1746200vQt;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteContent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GameInviteState extends C05I4 {
    public final IMGameInviteContent content;
    public final Message message;
    public final List<C1746200vQt> preloadPicRealData;

    public final GameInviteState copy(IMGameInviteContent iMGameInviteContent, Message message, List<C1746200vQt> list) {
        return new GameInviteState(iMGameInviteContent, message, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameInviteState)) {
            return false;
        }
        GameInviteState gameInviteState = (GameInviteState) obj;
        return Intrinsics.areEqual(this.content, gameInviteState.content) && Intrinsics.areEqual(this.message, gameInviteState.message) && Intrinsics.areEqual(this.preloadPicRealData, gameInviteState.preloadPicRealData);
    }

    public int hashCode() {
        IMGameInviteContent iMGameInviteContent = this.content;
        int iHashCode = (iMGameInviteContent == null ? 0 : iMGameInviteContent.hashCode()) * 31;
        Message message = this.message;
        int iHashCode2 = (iHashCode + (message == null ? 0 : message.hashCode())) * 31;
        List<C1746200vQt> list = this.preloadPicRealData;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameInviteState(content=");
        sb.append(this.content);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", preloadPicRealData=");
        sb.append(this.preloadPicRealData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IMGameInviteContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final List<C1746200vQt> getPreloadPicRealData() {
        return this.preloadPicRealData;
    }

    public GameInviteState() {
        this(null, null, null);
    }

    public GameInviteState(IMGameInviteContent iMGameInviteContent, Message message, List<C1746200vQt> list) {
        this.content = iMGameInviteContent;
        this.message = message;
        this.preloadPicRealData = list;
    }
}
