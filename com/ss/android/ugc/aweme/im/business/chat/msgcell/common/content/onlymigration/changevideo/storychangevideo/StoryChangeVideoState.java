package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changevideo.storychangevideo;

import X.C05I4;
import X.C572990MSo;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeVideoContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryChangeVideoState extends C05I4 {
    public final ExchangeVideoContent content;
    public final boolean isSender;
    public final C572990MSo itemData;
    public final Message msg;
    public final SessionInfo sessionInfo;

    public final StoryChangeVideoState copy(C572990MSo c572990MSo, Message message, boolean z, ExchangeVideoContent exchangeVideoContent, SessionInfo sessionInfo) {
        return new StoryChangeVideoState(c572990MSo, message, z, exchangeVideoContent, sessionInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoryChangeVideoState)) {
            return false;
        }
        StoryChangeVideoState storyChangeVideoState = (StoryChangeVideoState) obj;
        return Intrinsics.areEqual(this.itemData, storyChangeVideoState.itemData) && Intrinsics.areEqual(this.msg, storyChangeVideoState.msg) && this.isSender == storyChangeVideoState.isSender && Intrinsics.areEqual(this.content, storyChangeVideoState.content) && Intrinsics.areEqual(this.sessionInfo, storyChangeVideoState.sessionInfo);
    }

    public int hashCode() {
        C572990MSo c572990MSo = this.itemData;
        int iHashCode = (c572990MSo == null ? 0 : c572990MSo.hashCode()) * 31;
        Message message = this.msg;
        int iHashCode2 = (((iHashCode + (message == null ? 0 : message.hashCode())) * 31) + (this.isSender ? 1231 : 1237)) * 31;
        ExchangeVideoContent exchangeVideoContent = this.content;
        int iHashCode3 = (iHashCode2 + (exchangeVideoContent == null ? 0 : exchangeVideoContent.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        return iHashCode3 + (sessionInfo != null ? sessionInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryChangeVideoState(itemData=");
        sb.append(this.itemData);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", isSender=");
        sb.append(this.isSender);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ExchangeVideoContent getContent() {
        return this.content;
    }

    public final C572990MSo getItemData() {
        return this.itemData;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final boolean isSender() {
        return this.isSender;
    }

    public StoryChangeVideoState() {
        this(null, null, false, null, null);
    }

    public StoryChangeVideoState(C572990MSo c572990MSo, Message message, boolean z, ExchangeVideoContent exchangeVideoContent, SessionInfo sessionInfo) {
        this.itemData = c572990MSo;
        this.msg = message;
        this.isSender = z;
        this.content = exchangeVideoContent;
        this.sessionInfo = sessionInfo;
    }
}
