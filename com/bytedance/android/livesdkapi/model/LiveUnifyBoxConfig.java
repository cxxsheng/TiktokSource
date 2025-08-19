package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes16.dex */
public final class LiveUnifyBoxConfig {
    public static final Companion Companion = new Companion();
    public static boolean LJIIIIZZ;

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("handle_room_move")
    public boolean LIZIZ;

    @SerializedName("qos_constraint_move")
    public boolean LIZJ;

    @SerializedName("resolution_move")
    public boolean LIZLLL;

    @SerializedName("volume_balance_move")
    public boolean LJ;

    @SerializedName("sr_move")
    public boolean LJFF;

    @SerializedName("sp_move")
    public boolean LJI;

    @SerializedName("pull_stream_nodes")
    public List<String> LJII = new ArrayList();

    public static final class Companion {
        public final boolean getUnifyServiceInit() {
            return LiveUnifyBoxConfig.LJIIIIZZ;
        }

        public final void setUnifyServiceInit(boolean z) {
            LiveUnifyBoxConfig.LJIIIIZZ = z;
        }
    }

    public final boolean LIZ() {
        return this.LJI;
    }

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final boolean getHandleRoomMove() {
        return this.LIZIZ;
    }

    public final List<String> getPullStreamNodes() {
        return this.LJII;
    }

    public final boolean getQosConstraintMove() {
        return this.LIZJ;
    }

    public final boolean getResolutionMove() {
        return this.LIZLLL;
    }

    public final boolean getSrMove() {
        return this.LJFF;
    }

    public final boolean getVolumeBalanceMove() {
        return this.LJ;
    }
}
