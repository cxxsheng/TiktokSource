package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changevideo.storygrouppfpvideo;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeVideoContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryGroupPFPVideoState extends C05I4 {
    public final ExchangeVideoContent content;
    public final boolean isSender;
    public final Message msg;
    public final SessionInfo sessionInfo;

    public final StoryGroupPFPVideoState copy(Message message, boolean z, ExchangeVideoContent exchangeVideoContent, SessionInfo sessionInfo) {
        return new StoryGroupPFPVideoState(message, z, exchangeVideoContent, sessionInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoryGroupPFPVideoState)) {
            return false;
        }
        StoryGroupPFPVideoState storyGroupPFPVideoState = (StoryGroupPFPVideoState) obj;
        return Intrinsics.areEqual(this.msg, storyGroupPFPVideoState.msg) && this.isSender == storyGroupPFPVideoState.isSender && Intrinsics.areEqual(this.content, storyGroupPFPVideoState.content) && Intrinsics.areEqual(this.sessionInfo, storyGroupPFPVideoState.sessionInfo);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (((message == null ? 0 : message.hashCode()) * 31) + (this.isSender ? 1231 : 1237)) * 31;
        ExchangeVideoContent exchangeVideoContent = this.content;
        int iHashCode2 = (iHashCode + (exchangeVideoContent == null ? 0 : exchangeVideoContent.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        return iHashCode2 + (sessionInfo != null ? sessionInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryGroupPFPVideoState(msg=");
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

    public final Message getMsg() {
        return this.msg;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final boolean isSender() {
        return this.isSender;
    }

    public StoryGroupPFPVideoState() {
        this(null, false, null, null);
    }

    public StoryGroupPFPVideoState(Message message, boolean z, ExchangeVideoContent exchangeVideoContent, SessionInfo sessionInfo) {
        this.msg = message;
        this.isSender = z;
        this.content = exchangeVideoContent;
        this.sessionInfo = sessionInfo;
    }
}
