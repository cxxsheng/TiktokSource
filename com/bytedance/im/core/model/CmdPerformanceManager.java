package com.bytedance.im.core.model;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.proto.MessageBody;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CmdPerformanceManager extends MultiInstanceBaseObject {
    public final Lazy a;

    public final synchronized void g3() {
        ((HashMap) this.a.getValue()).clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmdPerformanceManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = LazyKt__LazyJVMKt.lazy((CmdPerformanceManager$cmdMsgReceiveInfoMap$2) new Function0<HashMap<Long, Pair<? extends Integer, ? extends Long>>>() { // from class: com.bytedance.im.core.model.CmdPerformanceManager$cmdMsgReceiveInfoMap$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ HashMap<Long, Pair<? extends Integer, ? extends Long>> invoke() {
                return new HashMap<>();
            }
        });
    }

    public final synchronized void h3(int i, MessageBody messageBody) {
        if (messageBody == null) {
            return;
        }
        ((HashMap) this.a.getValue()).put(messageBody.server_message_id, new Pair(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis())));
    }
}
