package com.bytedance.android.livesdk.message.model;

import X.C0ATD;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes51.dex */
public /* synthetic */ class OrderInfo__ProtoDecoder$Companion$META$1 extends FunctionReferenceImpl implements Function1 {
    public OrderInfo__ProtoDecoder$Companion$META$1(Object obj) {
        super(1, obj, C0ATD.class, "createInstanceWith", "createInstanceWith(Lcom/bytedance/tools/kcp/modelx/runtime/FlexDataNode;)Lcom/bytedance/android/livesdk/message/model/OrderInfo;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.receiver.getClass();
        return C0ATD.LIZ((FlexDataNode) obj);
    }
}
