package com.minigame.merge.miniapp.cloudminigame.util;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class XPlayConfigInfo {

    @SerializedName("auto_back_game_timeout")
    public int backScGameTimeOut;

    @SerializedName("enable_use_cloud")
    public boolean enableUseCloud;

    @SerializedName("force_cloud_channel")
    public String forceCloudChannelList;

    @SerializedName("game_id")
    public String gameId;

    @SerializedName("is_cloud_game")
    public boolean isCloudGame;

    @SerializedName("is_not_check_new_user")
    public boolean isNotCheckNewUser;

    @SerializedName("only_cloud")
    public boolean onlyCloud;

    public final XPlayConfigInfo copy(boolean z, String str, boolean z2, int i, boolean z3, String str2, boolean z4) {
        return new XPlayConfigInfo(z, str, z2, i, z3, str2, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XPlayConfigInfo)) {
            return false;
        }
        XPlayConfigInfo xPlayConfigInfo = (XPlayConfigInfo) obj;
        return this.enableUseCloud == xPlayConfigInfo.enableUseCloud && Intrinsics.areEqual(this.gameId, xPlayConfigInfo.gameId) && this.isNotCheckNewUser == xPlayConfigInfo.isNotCheckNewUser && this.backScGameTimeOut == xPlayConfigInfo.backScGameTimeOut && this.onlyCloud == xPlayConfigInfo.onlyCloud && Intrinsics.areEqual(this.forceCloudChannelList, xPlayConfigInfo.forceCloudChannelList) && this.isCloudGame == xPlayConfigInfo.isCloudGame;
    }

    public int hashCode() {
        int i = (this.enableUseCloud ? 1231 : 1237) * 31;
        String str = this.gameId;
        int iHashCode = (((((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.isNotCheckNewUser ? 1231 : 1237)) * 31) + this.backScGameTimeOut) * 31) + (this.onlyCloud ? 1231 : 1237)) * 31;
        String str2 = this.forceCloudChannelList;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.isCloudGame ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XPlayConfigInfo(enableUseCloud=");
        sb.append(this.enableUseCloud);
        sb.append(", gameId=");
        sb.append(this.gameId);
        sb.append(", isNotCheckNewUser=");
        sb.append(this.isNotCheckNewUser);
        sb.append(", backScGameTimeOut=");
        sb.append(this.backScGameTimeOut);
        sb.append(", onlyCloud=");
        sb.append(this.onlyCloud);
        sb.append(", forceCloudChannelList=");
        sb.append(this.forceCloudChannelList);
        sb.append(", isCloudGame=");
        sb.append(this.isCloudGame);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getBackScGameTimeOut() {
        return this.backScGameTimeOut;
    }

    public final boolean getEnableUseCloud() {
        return this.enableUseCloud;
    }

    public final String getForceCloudChannelList() {
        return this.forceCloudChannelList;
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final boolean getOnlyCloud() {
        return this.onlyCloud;
    }

    public final boolean isCloudGame() {
        return this.isCloudGame;
    }

    public final boolean isNotCheckNewUser() {
        return this.isNotCheckNewUser;
    }

    public XPlayConfigInfo() {
        this(false, "", false, -1, false, "", false);
    }

    public final void setBackScGameTimeOut(int i) {
        this.backScGameTimeOut = i;
    }

    public final void setCloudGame(boolean z) {
        this.isCloudGame = z;
    }

    public final void setEnableUseCloud(boolean z) {
        this.enableUseCloud = z;
    }

    public final void setForceCloudChannelList(String str) {
        this.forceCloudChannelList = str;
    }

    public final void setGameId(String str) {
        this.gameId = str;
    }

    public final void setNotCheckNewUser(boolean z) {
        this.isNotCheckNewUser = z;
    }

    public final void setOnlyCloud(boolean z) {
        this.onlyCloud = z;
    }

    public XPlayConfigInfo(boolean z, String str, boolean z2, int i, boolean z3, String str2, boolean z4) {
        this.enableUseCloud = z;
        this.gameId = str;
        this.isNotCheckNewUser = z2;
        this.backScGameTimeOut = i;
        this.onlyCloud = z3;
        this.forceCloudChannelList = str2;
        this.isCloudGame = z4;
    }
}
