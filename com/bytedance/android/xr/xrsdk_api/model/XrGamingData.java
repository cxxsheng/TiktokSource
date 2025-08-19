package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class XrGamingData {
    public long create_at;
    public long from_user_id;
    public long game_id;
    public Long game_room_id;
    public boolean hasShowCameraGuide;
    public int maxSoundId;
    public Long roleId = -1L;

    public final long getCreate_at() {
        return this.create_at;
    }

    public final long getFrom_user_id() {
        return this.from_user_id;
    }

    public final long getGame_id() {
        return this.game_id;
    }

    public final Long getGame_room_id() {
        return this.game_room_id;
    }

    public final boolean getHasShowCameraGuide() {
        return this.hasShowCameraGuide;
    }

    public final int getMaxSoundId() {
        return this.maxSoundId;
    }

    public final Long getRoleId() {
        return this.roleId;
    }

    public final void release() {
        this.roleId = 0L;
        this.maxSoundId = 0;
        this.hasShowCameraGuide = false;
    }

    public final boolean isMock() {
        Long l = this.game_room_id;
        if (l != null) {
            Intrinsics.checkNotNull(l);
            if (l.longValue() >= 0) {
                return false;
            }
            return true;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("game_id = ");
        sb.append(this.game_id);
        sb.append(". gameRoomId = ");
        sb.append(this.game_room_id);
        sb.append(", fromUid = ");
        sb.append(this.from_user_id);
        sb.append(", create_at = ");
        sb.append(this.create_at);
        return StringBuilderCache.release(sb);
    }

    public final void setCreate_at(long j) {
        this.create_at = j;
    }

    public final void setFrom_user_id(long j) {
        this.from_user_id = j;
    }

    public final void setGame_id(long j) {
        this.game_id = j;
    }

    public final void setGame_room_id(Long l) {
        this.game_room_id = l;
    }

    public final void setHasShowCameraGuide(boolean z) {
        this.hasShowCameraGuide = z;
    }

    public final void setMaxSoundId(int i) {
        this.maxSoundId = i;
    }

    public final void setRoleId(Long l) {
        this.roleId = l;
    }

    public final void update(XrGamingData gamingData) {
        Intrinsics.checkNotNullParameter(gamingData, "gamingData");
        this.game_room_id = gamingData.game_room_id;
        this.game_id = gamingData.game_id;
        this.from_user_id = gamingData.from_user_id;
        this.create_at = gamingData.create_at;
        this.hasShowCameraGuide = gamingData.hasShowCameraGuide;
        this.maxSoundId = gamingData.maxSoundId;
        this.roleId = gamingData.roleId;
    }

    public XrGamingData(Long l, long j, long j2, long j3) {
        this.game_room_id = l;
        this.game_id = j;
        this.from_user_id = j2;
        this.create_at = j3;
    }
}
