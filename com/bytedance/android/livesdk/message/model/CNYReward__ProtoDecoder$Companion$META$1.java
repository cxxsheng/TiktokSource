package com.bytedance.android.livesdk.message.model;

import X.C09XB;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes51.dex */
public /* synthetic */ class CNYReward__ProtoDecoder$Companion$META$1 extends FunctionReferenceImpl implements Function1 {
    public CNYReward__ProtoDecoder$Companion$META$1(Object obj) {
        super(1, obj, C09XB.class, "createInstanceWith", "createInstanceWith(Lcom/bytedance/tools/kcp/modelx/runtime/FlexDataNode;)Lcom/bytedance/android/livesdk/message/model/CNYReward;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.receiver.getClass();
        return C09XB.LIZ((FlexDataNode) obj);
    }
}
