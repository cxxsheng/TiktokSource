package com.bytedance.android.livesdk.message.model;

import X.C07A7;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.TempStateAreaReachMessage")
/* loaded from: classes34.dex */
public final class TempStateAreaReachMessage extends BaseLiveMessage {

    @SerializedName("elem_type")
    public long a;

    @SerializedName("elem_id")
    public long b;

    @SerializedName("item_id")
    public long c;

    @SerializedName("status")
    public long d;

    @SerializedName("resource")
    public C07A7 e;

    public TempStateAreaReachMessage() {
        setType(MessageType.TEMP_STATE_AREA_MESSAGE);
    }

    public enum ELEM_TYPE {
        OPEN_GAME(1),
        PREDICTOR(2),
        INTERACTION_MORE(3),
        KTV_GROUP(4),
        PLAY_TOGETHER(5),
        GUEST_BATTLE_ADMIN(6),
        TEAM_FIGHT_ADMIN(7),
        ROOM_FIGHT_ADMIN(8),
        INTERACT_SONG_ADMIN(9),
        PROFIT_OPEN_GAME_ENTRANCE(10);

        public final long type;

        ELEM_TYPE(long j) {
            this.type = j;
        }
    }

    public enum Status {
        ADD(1),
        UPDATE(2),
        DELETE(3);

        public final int value;

        Status(int i) {
            this.value = i;
        }
    }
}
