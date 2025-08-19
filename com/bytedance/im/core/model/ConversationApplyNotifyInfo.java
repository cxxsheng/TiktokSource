package com.bytedance.im.core.model;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes37.dex */
public class ConversationApplyNotifyInfo {

    @SerializedName("user_id")
    public long LIZ;

    @SerializedName("sec_uid")
    public String LIZIZ;

    @SerializedName("conversation_short_id")
    public long LIZJ;

    @SerializedName("conversation_type")
    public int LIZLLL;

    @SerializedName("apply_status")
    public int LJ;

    @SerializedName("apply_id")
    public long LJFF;

    @SerializedName("create_time")
    public long LJI;

    @SerializedName("modify_user")
    public long LJII;

    @SerializedName("modify_time")
    public long LJIIIIZZ;

    @SerializedName("command_type")
    public int LJIIIZ;

    @SerializedName("index")
    public long LJIIJ;

    @SerializedName("invite_user_id")
    public long LJIIJJI;

    @SerializedName("sec_invite_uid")
    public String LJIIL;

    @SerializedName("unread_count")
    public long LJIILIIL;

    @SerializedName("ext")
    public Map<String, String> LJIILJJIL;

    public final long LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final long LJ() {
        return this.LJI;
    }

    public final Map<String, String> LJFF() {
        return this.LJIILJJIL;
    }

    public final long LJI() {
        return this.LJIIJJI;
    }

    public final long LJII() {
        return this.LJIIIIZZ;
    }

    public final long LJIIIIZZ() {
        return this.LJII;
    }

    public final String LJIIIZ() {
        return this.LJIIL;
    }

    public final String LJIIJ() {
        return this.LIZIZ;
    }

    public final long LJIIJJI() {
        return this.LJIILIIL;
    }

    public final long LJIIL() {
        return this.LIZ;
    }
}
