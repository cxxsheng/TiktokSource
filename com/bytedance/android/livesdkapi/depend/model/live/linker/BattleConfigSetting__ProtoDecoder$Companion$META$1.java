package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C265280ALb;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public /* synthetic */ class BattleConfigSetting__ProtoDecoder$Companion$META$1 extends FunctionReferenceImpl implements Function1 {
    public BattleConfigSetting__ProtoDecoder$Companion$META$1(Object obj) {
        super(1, obj, C265280ALb.class, "createInstanceWith", "createInstanceWith(Lcom/bytedance/tools/kcp/modelx/runtime/FlexDataNode;)Lcom/bytedance/android/livesdkapi/depend/model/live/linker/BattleConfigSetting;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FlexDataNode dataNode = (FlexDataNode) obj;
        this.receiver.getClass();
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        BattleConfigSetting battleConfigSetting = new BattleConfigSetting();
        ((ReflectiveFlexDataNode) battleConfigSetting.getDataNode()).setupFieldValueMapFrom(dataNode);
        return battleConfigSetting;
    }
}
