package com.bytedance.im.core.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class RedPacketExchangeCmdModel {

    @SerializedName("message_id")
    public final Long LIZ;

    @SerializedName("client_msg_id")
    public final String LIZIZ;

    @SerializedName("conv_short_id")
    public final String LIZJ;

    @SerializedName("user_info")
    public List<ExchangeUserInfo> LIZLLL;

    @SerializedName("member_cnt")
    public Integer LJ;

    @SerializedName("play_status")
    public Integer LJFF;

    @SerializedName("dead_line")
    public Long LJI;

    @SerializedName("version")
    public Long LJII;

    @SerializedName("order_no")
    public String LJIIIIZZ;

    public static final class Companion {
    }

    public final Long LIZ() {
        return this.LJI;
    }

    public final Integer LIZIZ() {
        return this.LJFF;
    }

    public final List<ExchangeUserInfo> LIZJ() {
        return this.LIZLLL;
    }

    static {
        new Companion();
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof RedPacketExchangeCmdModel)) {
            return false;
        }
        RedPacketExchangeCmdModel redPacketExchangeCmdModel = (RedPacketExchangeCmdModel) obj;
        if (!Intrinsics.areEqual(this.LJIIIIZZ, redPacketExchangeCmdModel.LJIIIIZZ) || !Intrinsics.areEqual(this.LJ, redPacketExchangeCmdModel.LJ) || !Intrinsics.areEqual(this.LJFF, redPacketExchangeCmdModel.LJFF)) {
            return false;
        }
        return true;
    }
}
