package com.bytedance.im.core.abtest;

import com.bytedance.im.core.proto.IMCMD;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;

/* loaded from: classes25.dex */
public final class RequestZTConfig {

    @SerializedName("enable")
    public boolean LIZ = true;

    @SerializedName("need_sign_cmd_list")
    public List<Integer> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(IMCMD.SEND_MESSAGE.getValue()), Integer.valueOf(IMCMD.CREATE_CONVERSATION_V2.getValue()), Integer.valueOf(IMCMD.ADD_CONVERSATION_PARTICIPANTS.getValue())});
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 702));

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZIZ;
    }
}
