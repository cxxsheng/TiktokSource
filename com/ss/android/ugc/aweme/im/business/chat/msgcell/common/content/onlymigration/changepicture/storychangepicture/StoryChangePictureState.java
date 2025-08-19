package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storychangepicture;

import X.C05I4;
import X.C0MS4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangePictureContent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryChangePictureState extends C05I4 {
    public final ExchangePictureContent content;
    public final boolean isSender;
    public final C0MS4 itemData;
    public final Message msg;
    public final Function0<Unit> resendListener;
    public final SessionInfo sessionInfo;

    public final StoryChangePictureState copy(C0MS4 c0ms4, Message message, boolean z, ExchangePictureContent exchangePictureContent, SessionInfo sessionInfo, Function0<Unit> function0) {
        return new StoryChangePictureState(c0ms4, message, z, exchangePictureContent, sessionInfo, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoryChangePictureState)) {
            return false;
        }
        StoryChangePictureState storyChangePictureState = (StoryChangePictureState) obj;
        return Intrinsics.areEqual(this.itemData, storyChangePictureState.itemData) && Intrinsics.areEqual(this.msg, storyChangePictureState.msg) && this.isSender == storyChangePictureState.isSender && Intrinsics.areEqual(this.content, storyChangePictureState.content) && Intrinsics.areEqual(this.sessionInfo, storyChangePictureState.sessionInfo) && Intrinsics.areEqual(this.resendListener, storyChangePictureState.resendListener);
    }

    public int hashCode() {
        C0MS4 c0ms4 = this.itemData;
        int iHashCode = (c0ms4 == null ? 0 : c0ms4.hashCode()) * 31;
        Message message = this.msg;
        int iHashCode2 = (((iHashCode + (message == null ? 0 : message.hashCode())) * 31) + (this.isSender ? 1231 : 1237)) * 31;
        ExchangePictureContent exchangePictureContent = this.content;
        int iHashCode3 = (iHashCode2 + (exchangePictureContent == null ? 0 : exchangePictureContent.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        int iHashCode4 = (iHashCode3 + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31;
        Function0<Unit> function0 = this.resendListener;
        return iHashCode4 + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryChangePictureState(itemData=");
        sb.append(this.itemData);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", isSender=");
        sb.append(this.isSender);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(", resendListener=");
        sb.append(this.resendListener);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ExchangePictureContent getContent() {
        return this.content;
    }

    public final C0MS4 getItemData() {
        return this.itemData;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final Function0<Unit> getResendListener() {
        return this.resendListener;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final boolean isSender() {
        return this.isSender;
    }

    public StoryChangePictureState() {
        this(null, null, false, null, null, null);
    }

    public StoryChangePictureState(C0MS4 c0ms4, Message message, boolean z, ExchangePictureContent exchangePictureContent, SessionInfo sessionInfo, Function0<Unit> function0) {
        this.itemData = c0ms4;
        this.msg = message;
        this.isSender = z;
        this.content = exchangePictureContent;
        this.sessionInfo = sessionInfo;
        this.resendListener = function0;
    }
}
