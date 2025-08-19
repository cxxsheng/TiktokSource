package com.bytedance.im.core.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class UserAction {

    @SerializedName("command_type")
    public int LIZ;

    @SerializedName("inbox_type")
    public int LIZIZ;

    @SerializedName("conversation_id")
    public String LIZJ;

    @SerializedName("conversation_type")
    public int LIZLLL;

    @SerializedName("action_type")
    public int LJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Serializable LJFF;

    public static final class Builder {
        public final UserAction LIZ = new UserAction();
    }

    public UserAction() {
        this.LIZ = 12;
    }
}
