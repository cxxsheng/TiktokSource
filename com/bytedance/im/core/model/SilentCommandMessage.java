package com.bytedance.im.core.model;

import com.bytedance.im.core.proto.BlockStatus;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class SilentCommandMessage {

    @SerializedName("block_status")
    public BlockStatus LIZ;

    @SerializedName("type")
    public int LIZIZ;

    @SerializedName("userID")
    public ArrayList<Long> LIZJ;

    @SerializedName("blockTime")
    public HashMap<Long, Long> LIZLLL;

    public final HashMap<Long, Long> LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final BlockStatus LIZJ() {
        return this.LIZ;
    }
}
