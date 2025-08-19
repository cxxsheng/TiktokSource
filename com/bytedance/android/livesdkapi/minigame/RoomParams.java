package com.bytedance.android.livesdkapi.minigame;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RoomParams implements Serializable {

    @SerializedName("live_cover")
    public String cover;

    @SerializedName("game_id")
    public String gameId;

    @SerializedName("game_name")
    public String gameName;

    @SerializedName("live_agreement")
    public Boolean liveAgreement;

    @SerializedName("live_title")
    public String title;

    public final RoomParams copy(String title, String str, String gameId, String str2, Boolean bool) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        return new RoomParams(title, str, gameId, str2, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoomParams)) {
            return false;
        }
        RoomParams roomParams = (RoomParams) obj;
        return Intrinsics.areEqual(this.title, roomParams.title) && Intrinsics.areEqual(this.cover, roomParams.cover) && Intrinsics.areEqual(this.gameId, roomParams.gameId) && Intrinsics.areEqual(this.gameName, roomParams.gameName) && Intrinsics.areEqual(this.liveAgreement, roomParams.liveAgreement);
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.cover;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.gameId.hashCode()) * 31;
        String str2 = this.gameName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.liveAgreement;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomParams(title=");
        sb.append(this.title);
        sb.append(", cover=");
        sb.append(this.cover);
        sb.append(", gameId=");
        sb.append(this.gameId);
        sb.append(", gameName=");
        sb.append(this.gameName);
        sb.append(", liveAgreement=");
        sb.append(this.liveAgreement);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final String getGameName() {
        return this.gameName;
    }

    public final Boolean getLiveAgreement() {
        return this.liveAgreement;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setCover(String str) {
        this.cover = str;
    }

    public final void setGameName(String str) {
        this.gameName = str;
    }

    public final void setLiveAgreement(Boolean bool) {
        this.liveAgreement = bool;
    }

    public final void setGameId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gameId = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public RoomParams(String title, String str, String gameId, String str2, Boolean bool) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        this.title = title;
        this.cover = str;
        this.gameId = gameId;
        this.gameName = str2;
        this.liveAgreement = bool;
    }
}
