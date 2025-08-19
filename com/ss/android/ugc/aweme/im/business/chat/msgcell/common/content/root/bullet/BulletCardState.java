package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet;

import X.C05I4;
import X.C1745790vQE;
import X.C1745870vQM;
import X.C1745880vQN;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class BulletCardState extends C05I4 {
    public final C1745790vQE bulletMsgDelegate;
    public final C1745870vQM bulletParams;
    public final String bundle;
    public final int cacheViewHeight;
    public final int cacheViewWidth;
    public final String channel;
    public final String chatSessionId;
    public final ImBulletViewContent content;
    public final C1745880vQN imBulletParams;
    public final boolean isTransparentBg;
    public final Message message;
    public final boolean supportLightLoad;
    public final int width;

    public final BulletCardState copy(Message message, String str, ImBulletViewContent imBulletViewContent, String str2, String str3, int i, C1745870vQM c1745870vQM, C1745880vQN c1745880vQN, C1745790vQE c1745790vQE, int i2, int i3, boolean z, boolean z2) {
        return new BulletCardState(message, str, imBulletViewContent, str2, str3, i, c1745870vQM, c1745880vQN, c1745790vQE, i2, i3, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BulletCardState)) {
            return false;
        }
        BulletCardState bulletCardState = (BulletCardState) obj;
        return Intrinsics.areEqual(this.message, bulletCardState.message) && Intrinsics.areEqual(this.chatSessionId, bulletCardState.chatSessionId) && Intrinsics.areEqual(this.content, bulletCardState.content) && Intrinsics.areEqual(this.channel, bulletCardState.channel) && Intrinsics.areEqual(this.bundle, bulletCardState.bundle) && this.width == bulletCardState.width && Intrinsics.areEqual(this.bulletParams, bulletCardState.bulletParams) && Intrinsics.areEqual(this.imBulletParams, bulletCardState.imBulletParams) && Intrinsics.areEqual(this.bulletMsgDelegate, bulletCardState.bulletMsgDelegate) && this.cacheViewWidth == bulletCardState.cacheViewWidth && this.cacheViewHeight == bulletCardState.cacheViewHeight && this.isTransparentBg == bulletCardState.isTransparentBg && this.supportLightLoad == bulletCardState.supportLightLoad;
    }

    public int hashCode() {
        Message message = this.message;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        String str = this.chatSessionId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ImBulletViewContent imBulletViewContent = this.content;
        int iHashCode3 = (iHashCode2 + (imBulletViewContent == null ? 0 : imBulletViewContent.hashCode())) * 31;
        String str2 = this.channel;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bundle;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.width) * 31;
        C1745870vQM c1745870vQM = this.bulletParams;
        int iHashCode6 = (iHashCode5 + (c1745870vQM == null ? 0 : c1745870vQM.hashCode())) * 31;
        C1745880vQN c1745880vQN = this.imBulletParams;
        int iHashCode7 = (iHashCode6 + (c1745880vQN == null ? 0 : c1745880vQN.hashCode())) * 31;
        C1745790vQE c1745790vQE = this.bulletMsgDelegate;
        return ((((((((iHashCode7 + (c1745790vQE != null ? c1745790vQE.hashCode() : 0)) * 31) + this.cacheViewWidth) * 31) + this.cacheViewHeight) * 31) + (this.isTransparentBg ? 1231 : 1237)) * 31) + (this.supportLightLoad ? 1231 : 1237);
    }

    public String toString() {
        return "BulletCardState(message=" + this.message + ", chatSessionId=" + this.chatSessionId + ", content=" + this.content + ", channel=" + this.channel + ", bundle=" + this.bundle + ", width=" + this.width + ", bulletParams=" + this.bulletParams + ", imBulletParams=" + this.imBulletParams + ", bulletMsgDelegate=" + this.bulletMsgDelegate + ", cacheViewWidth=" + this.cacheViewWidth + ", cacheViewHeight=" + this.cacheViewHeight + ", isTransparentBg=" + this.isTransparentBg + ", supportLightLoad=" + this.supportLightLoad + ')';
    }

    public final C1745790vQE getBulletMsgDelegate() {
        return this.bulletMsgDelegate;
    }

    public final C1745870vQM getBulletParams() {
        return this.bulletParams;
    }

    public final String getBundle() {
        return this.bundle;
    }

    public final int getCacheViewHeight() {
        return this.cacheViewHeight;
    }

    public final int getCacheViewWidth() {
        return this.cacheViewWidth;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final String getChatSessionId() {
        return this.chatSessionId;
    }

    public final ImBulletViewContent getContent() {
        return this.content;
    }

    public final C1745880vQN getImBulletParams() {
        return this.imBulletParams;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final boolean getSupportLightLoad() {
        return this.supportLightLoad;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isTransparentBg() {
        return this.isTransparentBg;
    }

    public BulletCardState() {
        this(null, null, null, null, null, 0, null, null, null, 0, 0, false, false);
    }

    public BulletCardState(Message message, String str, ImBulletViewContent imBulletViewContent, String str2, String str3, int i, C1745870vQM c1745870vQM, C1745880vQN c1745880vQN, C1745790vQE c1745790vQE, int i2, int i3, boolean z, boolean z2) {
        this.message = message;
        this.chatSessionId = str;
        this.content = imBulletViewContent;
        this.channel = str2;
        this.bundle = str3;
        this.width = i;
        this.bulletParams = c1745870vQM;
        this.imBulletParams = c1745880vQN;
        this.bulletMsgDelegate = c1745790vQE;
        this.cacheViewWidth = i2;
        this.cacheViewHeight = i3;
        this.isTransparentBg = z;
        this.supportLightLoad = z2;
    }
}
