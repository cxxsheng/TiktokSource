package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.resource.BaseInteractionMessageConf;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EmojiReplyState extends C05I4 {
    public final Integer commonBgRes;
    public final EmojiContent content;
    public final boolean isDanmuEmojiReply;
    public final boolean isGifReplyMsg;
    public final boolean isLightDirectReply;
    public final boolean isMorningPunchReply;
    public final BaseInteractionMessageConf lightDirectReplyConf;
    public final Message message;
    public final GifRecomReplyApi replyApi;
    public final SessionInfo sessionInfo;
    public final boolean show;
    public final Integer wallPaperBgRes;

    public final EmojiReplyState copy(Message message, SessionInfo sessionInfo, EmojiContent emojiContent, boolean z, boolean z2, boolean z3, BaseInteractionMessageConf baseInteractionMessageConf, boolean z4, Integer num, Integer num2, boolean z5, GifRecomReplyApi gifRecomReplyApi) {
        return new EmojiReplyState(message, sessionInfo, emojiContent, z, z2, z3, baseInteractionMessageConf, z4, num, num2, z5, gifRecomReplyApi);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmojiReplyState)) {
            return false;
        }
        EmojiReplyState emojiReplyState = (EmojiReplyState) obj;
        return Intrinsics.areEqual(this.message, emojiReplyState.message) && Intrinsics.areEqual(this.sessionInfo, emojiReplyState.sessionInfo) && Intrinsics.areEqual(this.content, emojiReplyState.content) && this.isGifReplyMsg == emojiReplyState.isGifReplyMsg && this.isLightDirectReply == emojiReplyState.isLightDirectReply && this.isDanmuEmojiReply == emojiReplyState.isDanmuEmojiReply && Intrinsics.areEqual(this.lightDirectReplyConf, emojiReplyState.lightDirectReplyConf) && this.isMorningPunchReply == emojiReplyState.isMorningPunchReply && Intrinsics.areEqual(this.wallPaperBgRes, emojiReplyState.wallPaperBgRes) && Intrinsics.areEqual(this.commonBgRes, emojiReplyState.commonBgRes) && this.show == emojiReplyState.show && Intrinsics.areEqual(this.replyApi, emojiReplyState.replyApi);
    }

    public int hashCode() {
        Message message = this.message;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        int iHashCode2 = (iHashCode + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31;
        EmojiContent emojiContent = this.content;
        int iHashCode3 = (((((((iHashCode2 + (emojiContent == null ? 0 : emojiContent.hashCode())) * 31) + (this.isGifReplyMsg ? 1231 : 1237)) * 31) + (this.isLightDirectReply ? 1231 : 1237)) * 31) + (this.isDanmuEmojiReply ? 1231 : 1237)) * 31;
        BaseInteractionMessageConf baseInteractionMessageConf = this.lightDirectReplyConf;
        int iHashCode4 = (((iHashCode3 + (baseInteractionMessageConf == null ? 0 : baseInteractionMessageConf.hashCode())) * 31) + (this.isMorningPunchReply ? 1231 : 1237)) * 31;
        Integer num = this.wallPaperBgRes;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.commonBgRes;
        int iHashCode6 = (((iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.show ? 1231 : 1237)) * 31;
        GifRecomReplyApi gifRecomReplyApi = this.replyApi;
        return iHashCode6 + (gifRecomReplyApi != null ? gifRecomReplyApi.hashCode() : 0);
    }

    public String toString() {
        return "EmojiReplyState(message=" + this.message + ", sessionInfo=" + this.sessionInfo + ", content=" + this.content + ", isGifReplyMsg=" + this.isGifReplyMsg + ", isLightDirectReply=" + this.isLightDirectReply + ", isDanmuEmojiReply=" + this.isDanmuEmojiReply + ", lightDirectReplyConf=" + this.lightDirectReplyConf + ", isMorningPunchReply=" + this.isMorningPunchReply + ", wallPaperBgRes=" + this.wallPaperBgRes + ", commonBgRes=" + this.commonBgRes + ", show=" + this.show + ", replyApi=" + this.replyApi + ')';
    }

    public final Integer getCommonBgRes() {
        return this.commonBgRes;
    }

    public final EmojiContent getContent() {
        return this.content;
    }

    public final BaseInteractionMessageConf getLightDirectReplyConf() {
        return this.lightDirectReplyConf;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final GifRecomReplyApi getReplyApi() {
        return this.replyApi;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final Integer getWallPaperBgRes() {
        return this.wallPaperBgRes;
    }

    public final boolean isDanmuEmojiReply() {
        return this.isDanmuEmojiReply;
    }

    public final boolean isGifReplyMsg() {
        return this.isGifReplyMsg;
    }

    public final boolean isLightDirectReply() {
        return this.isLightDirectReply;
    }

    public final boolean isMorningPunchReply() {
        return this.isMorningPunchReply;
    }

    public EmojiReplyState() {
        this(null, null, null, false, false, false, null, false, null, null, false, null);
    }

    public EmojiReplyState(Message message, SessionInfo sessionInfo, EmojiContent emojiContent, boolean z, boolean z2, boolean z3, BaseInteractionMessageConf baseInteractionMessageConf, boolean z4, Integer num, Integer num2, boolean z5, GifRecomReplyApi gifRecomReplyApi) {
        this.message = message;
        this.sessionInfo = sessionInfo;
        this.content = emojiContent;
        this.isGifReplyMsg = z;
        this.isLightDirectReply = z2;
        this.isDanmuEmojiReply = z3;
        this.lightDirectReplyConf = baseInteractionMessageConf;
        this.isMorningPunchReply = z4;
        this.wallPaperBgRes = num;
        this.commonBgRes = num2;
        this.show = z5;
        this.replyApi = gifRecomReplyApi;
    }
}
