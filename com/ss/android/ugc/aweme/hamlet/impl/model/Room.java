package com.ss.android.ugc.aweme.hamlet.impl.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;

/* loaded from: classes3.dex */
public class Room {

    @SerializedName("game_svr_id")
    public final String gameServerId;

    @SerializedName("is_create_room")
    public final Boolean isCreateRoom;

    @SerializedName("room_id")
    public final String roomId;

    @SerializedName("token")
    public final String token;

    @SerializedName("token_expired")
    public final Long tokenExpired;

    @SerializedName("token_scene")
    public final Long tokenScene;

    public final String getGameServerId() {
        return this.gameServerId;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getToken() {
        return this.token;
    }

    public final Long getTokenExpired() {
        return this.tokenExpired;
    }

    public final Long getTokenScene() {
        return this.tokenScene;
    }

    public final Boolean isCreateRoom() {
        return this.isCreateRoom;
    }

    public final Long roomIdLong() {
        Long lValueOf = null;
        try {
            String str = this.roomId;
            if (str == null) {
                return null;
            }
            lValueOf = Long.valueOf(Long.parseLong(str));
            return lValueOf;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.mo.roo3", "roomIdLong", "java/lang/Throwable", ProfileManager.VERSION);
            LogUtil.LIZJ("Room", "roomIdLong", th);
            return lValueOf;
        }
    }
}
