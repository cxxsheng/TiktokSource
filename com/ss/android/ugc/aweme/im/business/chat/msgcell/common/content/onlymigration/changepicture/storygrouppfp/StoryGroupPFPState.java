package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp;

import X.C05I4;
import X.C0MS5;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangePictureContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryGroupPFPState extends C05I4 {
    public final ExchangePictureContent content;
    public final boolean isSender;
    public final C0MS5 itemData;
    public final Message msg;
    public final SessionInfo sessionInfo;

    public final StoryGroupPFPState copy(C0MS5 c0ms5, Message message, boolean z, ExchangePictureContent exchangePictureContent, SessionInfo sessionInfo) {
        return new StoryGroupPFPState(c0ms5, message, z, exchangePictureContent, sessionInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoryGroupPFPState)) {
            return false;
        }
        StoryGroupPFPState storyGroupPFPState = (StoryGroupPFPState) obj;
        return Intrinsics.areEqual(this.itemData, storyGroupPFPState.itemData) && Intrinsics.areEqual(this.msg, storyGroupPFPState.msg) && this.isSender == storyGroupPFPState.isSender && Intrinsics.areEqual(this.content, storyGroupPFPState.content) && Intrinsics.areEqual(this.sessionInfo, storyGroupPFPState.sessionInfo);
    }

    public int hashCode() {
        C0MS5 c0ms5 = this.itemData;
        int iHashCode = (c0ms5 == null ? 0 : c0ms5.hashCode()) * 31;
        Message message = this.msg;
        int iHashCode2 = (((iHashCode + (message == null ? 0 : message.hashCode())) * 31) + (this.isSender ? 1231 : 1237)) * 31;
        ExchangePictureContent exchangePictureContent = this.content;
        int iHashCode3 = (iHashCode2 + (exchangePictureContent == null ? 0 : exchangePictureContent.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        return iHashCode3 + (sessionInfo != null ? sessionInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryGroupPFPState(itemData=");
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

    public final ExchangePictureContent getContent() {
        return this.content;
    }

    public final C0MS5 getItemData() {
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

    public StoryGroupPFPState() {
        this(null, null, false, null, null);
    }

    public StoryGroupPFPState(C0MS5 c0ms5, Message message, boolean z, ExchangePictureContent exchangePictureContent, SessionInfo sessionInfo) {
        this.itemData = c0ms5;
        this.msg = message;
        this.isSender = z;
        this.content = exchangePictureContent;
        this.sessionInfo = sessionInfo;
    }
}
