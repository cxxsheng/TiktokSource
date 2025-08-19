package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2425009Vl;
import X.C2425109Vm;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GameInviteMessage_SwitchExtraBase__ProtoDecoder implements IProtoDecoder<C2425109Vm> {
    public static final C2425009Vl Companion;
    public static final InterfaceC21248117ym<C2425109Vm> META;
    public static final InterfaceC21252217zR meta_schema_for_check;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2425009Vl c2425009Vl = new C2425009Vl();
        Companion = c2425009Vl;
        C21247917yk c21247917yk = new C21247917yk("schema_for_check", 1, C260390A2g.LIZJ, null);
        meta_schema_for_check = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        GameInviteMessage_SwitchExtraBase__ProtoDecoder$Companion$META$1 gameInviteMessage_SwitchExtraBase__ProtoDecoder$Companion$META$1 = new GameInviteMessage_SwitchExtraBase__ProtoDecoder$Companion$META$1(c2425009Vl);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.SwitchExtraBase");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C2425109Vm.class, c21247617yh, arrayList, gameInviteMessage_SwitchExtraBase__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2425109Vm decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2425009Vl.LIZ(flexDataNode);
    }
}
