package com.bytedance.android.livesdk.message.model;

import X.C09VH;
import X.C09VT;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ToolbarItemMessage_ToolbarItemBehaviourParams__ProtoDecoder implements IProtoDecoder<C09VT> {
    public static final C09VH Companion;
    public static final InterfaceC21248117ym<C09VT> META;
    public static final InterfaceC21252217zR meta_key;
    public static final InterfaceC21252217zR meta_params;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09VH c09vh = new C09VH();
        Companion = c09vh;
        C21247917yk c21247917yk = new C21247917yk("key", 1, C260390A2g.LIZJ, null);
        meta_key = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("params", 2, new C1607280rop(new C21247617yh("webcast.im.ToolbarItemBehaviourParam")), AFLambdaS301S0000000_5.get$arr$(2245));
        meta_params = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        ToolbarItemMessage_ToolbarItemBehaviourParams__ProtoDecoder$Companion$META$1 toolbarItemMessage_ToolbarItemBehaviourParams__ProtoDecoder$Companion$META$1 = new ToolbarItemMessage_ToolbarItemBehaviourParams__ProtoDecoder$Companion$META$1(c09vh);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ToolbarItemBehaviourParams");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C09VT.class, c21247617yh, arrayList, toolbarItemMessage_ToolbarItemBehaviourParams__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C09VT decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09VH.LIZ(flexDataNode);
    }
}
