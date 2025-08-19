package com.ss.android.ugc.aweme.im.push.dygame;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class InstallFailPushContent extends BannerInfo {
    public final String btnStr;
    public final String claim_status;
    public final String copyWriting;
    public final String desc;
    public final String gameIcon;
    public final String gameId;
    public final String gameName;
    public InnerPushMessage innerPushMessage;
    public int pushType;
    public final String title;

    public final InstallFailPushContent copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, InnerPushMessage innerPushMessage, int i) {
        return new InstallFailPushContent(str, str2, str3, str4, str5, str6, str7, str8, innerPushMessage, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InstallFailPushContent)) {
            return false;
        }
        InstallFailPushContent installFailPushContent = (InstallFailPushContent) obj;
        return Intrinsics.areEqual(this.title, installFailPushContent.title) && Intrinsics.areEqual(this.gameIcon, installFailPushContent.gameIcon) && Intrinsics.areEqual(this.desc, installFailPushContent.desc) && Intrinsics.areEqual(this.btnStr, installFailPushContent.btnStr) && Intrinsics.areEqual(this.gameId, installFailPushContent.gameId) && Intrinsics.areEqual(this.gameName, installFailPushContent.gameName) && Intrinsics.areEqual(this.copyWriting, installFailPushContent.copyWriting) && Intrinsics.areEqual(this.claim_status, installFailPushContent.claim_status) && Intrinsics.areEqual(this.innerPushMessage, installFailPushContent.innerPushMessage) && this.pushType == installFailPushContent.pushType;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.gameIcon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.desc;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.btnStr;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.gameId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.gameName;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.copyWriting;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.claim_status;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        InnerPushMessage innerPushMessage = this.innerPushMessage;
        return ((iHashCode8 + (innerPushMessage != null ? innerPushMessage.hashCode() : 0)) * 31) + this.pushType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InstallFailPushContent(title=");
        sb.append(this.title);
        sb.append(", gameIcon=");
        sb.append(this.gameIcon);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", btnStr=");
        sb.append(this.btnStr);
        sb.append(", gameId=");
        sb.append(this.gameId);
        sb.append(", gameName=");
        sb.append(this.gameName);
        sb.append(", copyWriting=");
        sb.append(this.copyWriting);
        sb.append(", claim_status=");
        sb.append(this.claim_status);
        sb.append(", innerPushMessage=");
        sb.append(this.innerPushMessage);
        sb.append(", pushType=");
        sb.append(this.pushType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBtnStr() {
        return this.btnStr;
    }

    public final String getClaim_status() {
        return this.claim_status;
    }

    public final String getCopyWriting() {
        return this.copyWriting;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getGameIcon() {
        return this.gameIcon;
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final String getGameName() {
        return this.gameName;
    }

    public final InnerPushMessage getInnerPushMessage() {
        return this.innerPushMessage;
    }

    public final int getPushType() {
        return this.pushType;
    }

    public final String getTitle() {
        return this.title;
    }

    public InstallFailPushContent() {
        this(null, null, null, null, null, null, null, null, null, 0);
    }

    public final void setInnerPushMessage(InnerPushMessage innerPushMessage) {
        this.innerPushMessage = innerPushMessage;
    }

    public final void setPushType(int i) {
        this.pushType = i;
    }

    public InstallFailPushContent(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, InnerPushMessage innerPushMessage, int i) {
        this.title = str;
        this.gameIcon = str2;
        this.desc = str3;
        this.btnStr = str4;
        this.gameId = str5;
        this.gameName = str6;
        this.copyWriting = str7;
        this.claim_status = str8;
        this.innerPushMessage = innerPushMessage;
        this.pushType = i;
    }
}
