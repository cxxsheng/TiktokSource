package com.ss.android.ugc.aweme.im.sdk.game.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class IMGameRoomInfo implements Serializable {

    @SerializedName("game_id")
    public String gameId;
    public String msgId;

    @SerializedName("room_id")
    public String roomId;

    @SerializedName("status")
    public int status = 1;

    public final String getGameId() {
        return this.gameId;
    }

    public final String getMsgId() {
        return this.msgId;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final int getStatus() {
        return this.status;
    }

    public IMGameRoomInfo() {
    }

    public final void setGameId(String str) {
        this.gameId = str;
    }

    public final void setMsgId(String str) {
        this.msgId = str;
    }

    public final void setRoomId(String str) {
        this.roomId = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public IMGameRoomInfo(String str, String str2, String str3) {
        this.msgId = str;
        this.roomId = str2;
        this.gameId = str3;
    }
}
