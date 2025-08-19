package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AM1;
import X.C0AM2;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BattleTask__ProtoDecoder implements IProtoDecoder<C0AM2> {
    public static final C0AM1 Companion;
    public static final InterfaceC21248117ym<C0AM2> META;
    public static final InterfaceC21252217zR meta_enable_task;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AM1 c0am1 = new C0AM1();
        Companion = c0am1;
        C21247917yk c21247917yk = new C21247917yk("enable_task", 1, C260360A2d.LIZJ, null);
        meta_enable_task = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        BattleTask__ProtoDecoder$Companion$META$1 battleTask__ProtoDecoder$Companion$META$1 = new BattleTask__ProtoDecoder$Companion$META$1(c0am1);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleTask");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C0AM2.class, c21247617yh, arrayList, battleTask__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AM2 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AM1.LIZ(flexDataNode);
    }
}
