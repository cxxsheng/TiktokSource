package com.bytedance.android.livesdk.message.linker;

import X.C09XM;
import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class SwitchSceneData__ProtoDecoder implements IProtoDecoder<SwitchSceneData> {
    public static final C09XM Companion;
    public static final InterfaceC21248117ym<SwitchSceneData> META;
    public static final InterfaceC21252217zR meta_inviter_from_scene;
    public static final InterfaceC21252217zR meta_multi_anchor_extra;
    public static final InterfaceC21252217zR meta_to_linker_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09XM c09xm = new C09XM();
        Companion = c09xm;
        C21247917yk c21247917yk = new C21247917yk("to_linker_id", 10, C0A2Z.LIZJ, null);
        meta_to_linker_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("inviter_from_scene", 13, C260330A2a.LIZJ, null);
        meta_inviter_from_scene = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("multi_anchor_extra", 11, new C21247617yh("webcast.data.MultiAnchorExtra"), AFLambdaS301S0000000_5.get$arr$(1266));
        meta_multi_anchor_extra = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        SwitchSceneData__ProtoDecoder$Companion$META$1 switchSceneData__ProtoDecoder$Companion$META$1 = new SwitchSceneData__ProtoDecoder$Companion$META$1(c09xm);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.SwitchSceneData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(SwitchSceneData.class, c21247617yh, arrayList, arrayList2, switchSceneData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public SwitchSceneData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09XM.LIZ(flexDataNode);
    }
}
