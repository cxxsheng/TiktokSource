package com.ss.android.ugc.aweme.game;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class GameListInfo {

    @SerializedName("publishBackToGame")
    public final boolean backToGame;

    @SerializedName("game_id")
    public final String gameId;

    @SerializedName("icon")
    public final String iconUrl;

    @SerializedName("name")
    public final String name;

    @SerializedName("order")
    public final int order;

    @SerializedName("picture")
    public final String pictureUrl;

    @SerializedName("visible")
    public final boolean visibility;

    public final GameListInfo copy(String str, String str2, String str3, String str4, boolean z, int i, boolean z2) {
        return new GameListInfo(str, str2, str3, str4, z, i, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameListInfo)) {
            return false;
        }
        GameListInfo gameListInfo = (GameListInfo) obj;
        return Intrinsics.areEqual(this.gameId, gameListInfo.gameId) && Intrinsics.areEqual(this.name, gameListInfo.name) && Intrinsics.areEqual(this.iconUrl, gameListInfo.iconUrl) && Intrinsics.areEqual(this.pictureUrl, gameListInfo.pictureUrl) && this.visibility == gameListInfo.visibility && this.order == gameListInfo.order && this.backToGame == gameListInfo.backToGame;
    }

    public int hashCode() {
        String str = this.gameId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.iconUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pictureUrl;
        return ((((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.visibility ? 1231 : 1237)) * 31) + this.order) * 31) + (this.backToGame ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameListInfo(gameId=");
        sb.append(this.gameId);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", pictureUrl=");
        sb.append(this.pictureUrl);
        sb.append(", visibility=");
        sb.append(this.visibility);
        sb.append(", order=");
        sb.append(this.order);
        sb.append(", backToGame=");
        sb.append(this.backToGame);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getBackToGame() {
        return this.backToGame;
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final int getOrder() {
        return this.order;
    }

    public final String getPictureUrl() {
        return this.pictureUrl;
    }

    public final boolean getVisibility() {
        return this.visibility;
    }

    public GameListInfo() {
        this(null, null, null, null, false, 0, false);
    }

    public GameListInfo(String str, String str2, String str3, String str4, boolean z, int i, boolean z2) {
        this.gameId = str;
        this.name = str2;
        this.iconUrl = str3;
        this.pictureUrl = str4;
        this.visibility = z;
        this.order = i;
        this.backToGame = z2;
    }
}
