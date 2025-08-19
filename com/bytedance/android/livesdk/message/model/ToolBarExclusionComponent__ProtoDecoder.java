package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2438509aG;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ToolBarExclusionComponent__ProtoDecoder implements IProtoDecoder<ToolBarExclusionComponent> {
    public static final C2438509aG Companion;
    public static final InterfaceC21248117ym<ToolBarExclusionComponent> META;
    public static final InterfaceC21252217zR meta_component_type;
    public static final InterfaceC21252217zR meta_op_type_anchor;
    public static final InterfaceC21252217zR meta_op_type_audience;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2438509aG c2438509aG = new C2438509aG();
        Companion = c2438509aG;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("component_type", 1, c0a2z, null);
        meta_component_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("op_type_anchor", 2, c0a2z, null);
        meta_op_type_anchor = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("op_type_audience", 3, c0a2z, null);
        meta_op_type_audience = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        ToolBarExclusionComponent__ProtoDecoder$Companion$META$1 toolBarExclusionComponent__ProtoDecoder$Companion$META$1 = new ToolBarExclusionComponent__ProtoDecoder$Companion$META$1(c2438509aG);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ToolBarExclusionComponent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(ToolBarExclusionComponent.class, c21247617yh, arrayList, arrayList2, toolBarExclusionComponent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ToolBarExclusionComponent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2438509aG.LIZ(flexDataNode);
    }
}
