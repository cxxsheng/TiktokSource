package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage;

import X.C05I4;
import X.C0MS7;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class BasicPunishFoldState extends C05I4 {
    public final BaseContent content;
    public final Message message;
    public final C0MS7 prePictureData;
    public final SessionInfo sessionInfo;

    public final BasicPunishFoldState copy(BaseContent baseContent, Message message, SessionInfo sessionInfo, C0MS7 c0ms7) {
        return new BasicPunishFoldState(baseContent, message, sessionInfo, c0ms7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BasicPunishFoldState)) {
            return false;
        }
        BasicPunishFoldState basicPunishFoldState = (BasicPunishFoldState) obj;
        return Intrinsics.areEqual(this.content, basicPunishFoldState.content) && Intrinsics.areEqual(this.message, basicPunishFoldState.message) && Intrinsics.areEqual(this.sessionInfo, basicPunishFoldState.sessionInfo) && Intrinsics.areEqual(this.prePictureData, basicPunishFoldState.prePictureData);
    }

    public int hashCode() {
        BaseContent baseContent = this.content;
        int iHashCode = (baseContent == null ? 0 : baseContent.hashCode()) * 31;
        Message message = this.message;
        int iHashCode2 = (iHashCode + (message == null ? 0 : message.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        int iHashCode3 = (iHashCode2 + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31;
        C0MS7 c0ms7 = this.prePictureData;
        return iHashCode3 + (c0ms7 != null ? c0ms7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BasicPunishFoldState(content=");
        sb.append(this.content);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(", prePictureData=");
        sb.append(this.prePictureData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BaseContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final C0MS7 getPrePictureData() {
        return this.prePictureData;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public BasicPunishFoldState() {
        this(null, null, null, null);
    }

    public BasicPunishFoldState(BaseContent baseContent, Message message, SessionInfo sessionInfo, C0MS7 c0ms7) {
        this.content = baseContent;
        this.message = message;
        this.sessionInfo = sessionInfo;
        this.prePictureData = c0ms7;
    }
}
