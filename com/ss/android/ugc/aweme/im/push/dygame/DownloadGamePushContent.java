package com.ss.android.ugc.aweme.im.push.dygame;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DownloadGamePushContent extends BannerInfo {
    public final String desc;
    public final String gameIcon;
    public InnerPushMessage innerPushMessage;
    public final String openUrl;
    public final String title;

    public final DownloadGamePushContent copy(String str, String str2, String str3, String str4, InnerPushMessage innerPushMessage) {
        return new DownloadGamePushContent(str, str2, str3, str4, innerPushMessage);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadGamePushContent)) {
            return false;
        }
        DownloadGamePushContent downloadGamePushContent = (DownloadGamePushContent) obj;
        return Intrinsics.areEqual(this.title, downloadGamePushContent.title) && Intrinsics.areEqual(this.gameIcon, downloadGamePushContent.gameIcon) && Intrinsics.areEqual(this.desc, downloadGamePushContent.desc) && Intrinsics.areEqual(this.openUrl, downloadGamePushContent.openUrl) && Intrinsics.areEqual(this.innerPushMessage, downloadGamePushContent.innerPushMessage);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.gameIcon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.desc;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.openUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        InnerPushMessage innerPushMessage = this.innerPushMessage;
        return iHashCode4 + (innerPushMessage != null ? innerPushMessage.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadGamePushContent(title=");
        sb.append(this.title);
        sb.append(", gameIcon=");
        sb.append(this.gameIcon);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", openUrl=");
        sb.append(this.openUrl);
        sb.append(", innerPushMessage=");
        sb.append(this.innerPushMessage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getGameIcon() {
        return this.gameIcon;
    }

    public final InnerPushMessage getInnerPushMessage() {
        return this.innerPushMessage;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public DownloadGamePushContent() {
        this(null, null, null, null, null);
    }

    public final void setInnerPushMessage(InnerPushMessage innerPushMessage) {
        this.innerPushMessage = innerPushMessage;
    }

    public DownloadGamePushContent(String str, String str2, String str3, String str4, InnerPushMessage innerPushMessage) {
        this.title = str;
        this.gameIcon = str2;
        this.desc = str3;
        this.openUrl = str4;
        this.innerPushMessage = innerPushMessage;
    }
}
