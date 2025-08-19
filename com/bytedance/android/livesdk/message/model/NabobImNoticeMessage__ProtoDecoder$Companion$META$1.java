package com.bytedance.android.livesdk.message.model;

import X.C09VO;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes51.dex */
public /* synthetic */ class NabobImNoticeMessage__ProtoDecoder$Companion$META$1 extends FunctionReferenceImpl implements Function1 {
    public NabobImNoticeMessage__ProtoDecoder$Companion$META$1(Object obj) {
        super(1, obj, C09VO.class, "createInstanceWith", "createInstanceWith(Lcom/bytedance/tools/kcp/modelx/runtime/FlexDataNode;)Lcom/bytedance/android/livesdk/message/model/NabobImNoticeMessage;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.receiver.getClass();
        return C09VO.LIZ((FlexDataNode) obj);
    }
}
