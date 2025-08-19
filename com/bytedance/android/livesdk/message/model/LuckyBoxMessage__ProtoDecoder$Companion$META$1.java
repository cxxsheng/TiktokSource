package com.bytedance.android.livesdk.message.model;

import X.AnonymousClass1821;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes51.dex */
public /* synthetic */ class LuckyBoxMessage__ProtoDecoder$Companion$META$1 extends FunctionReferenceImpl implements Function1 {
    public LuckyBoxMessage__ProtoDecoder$Companion$META$1(Object obj) {
        super(1, obj, AnonymousClass1821.class, "createInstanceWith", "createInstanceWith(Lcom/bytedance/tools/kcp/modelx/runtime/FlexDataNode;)Lcom/bytedance/android/livesdk/message/model/LuckyBoxMessage;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.receiver.getClass();
        return AnonymousClass1821.LIZ((FlexDataNode) obj);
    }
}
