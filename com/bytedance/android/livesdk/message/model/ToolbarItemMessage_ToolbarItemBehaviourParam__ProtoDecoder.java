package com.bytedance.android.livesdk.message.model;

import X.C09W7;
import X.C09W8;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ToolbarItemMessage_ToolbarItemBehaviourParam__ProtoDecoder implements IProtoDecoder<C09W8> {
    public static final C09W7 Companion;
    public static final InterfaceC21248117ym<C09W8> META;
    public static final InterfaceC21252217zR meta_behaviour_type;
    public static final InterfaceC21252217zR meta_values;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09W7 c09w7 = new C09W7();
        Companion = c09w7;
        C21247917yk c21247917yk = new C21247917yk("behaviour_type", 1, C260330A2a.LIZJ, null);
        meta_behaviour_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("values", 2, C260390A2g.LIZJ, null);
        meta_values = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        ToolbarItemMessage_ToolbarItemBehaviourParam__ProtoDecoder$Companion$META$1 toolbarItemMessage_ToolbarItemBehaviourParam__ProtoDecoder$Companion$META$1 = new ToolbarItemMessage_ToolbarItemBehaviourParam__ProtoDecoder$Companion$META$1(c09w7);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ToolbarItemBehaviourParam");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C09W8.class, c21247617yh, arrayList, toolbarItemMessage_ToolbarItemBehaviourParam__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C09W8 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09W7.LIZ(flexDataNode);
    }
}
