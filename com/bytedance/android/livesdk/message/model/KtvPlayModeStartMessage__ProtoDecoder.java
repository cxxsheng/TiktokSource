package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2504509ku;
import X.C260330A2a;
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
public final class KtvPlayModeStartMessage__ProtoDecoder implements IProtoDecoder<KtvPlayModeStartMessage> {
    public static final C2504509ku Companion;
    public static final InterfaceC21248117ym<KtvPlayModeStartMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_play_mode_type;
    public static final InterfaceC21252217zR meta_prompt;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2504509ku c2504509ku = new C2504509ku();
        Companion = c2504509ku;
        C21247917yk c21247917yk = new C21247917yk("prompt", 2, C260390A2g.LIZJ, null);
        meta_prompt = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("play_mode_type", 3, C260330A2a.LIZJ, null);
        meta_play_mode_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1641));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        KtvPlayModeStartMessage__ProtoDecoder$Companion$META$1 ktvPlayModeStartMessage__ProtoDecoder$Companion$META$1 = new KtvPlayModeStartMessage__ProtoDecoder$Companion$META$1(c2504509ku);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.KTVPlayModeStartMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(KtvPlayModeStartMessage.class, c21247617yh, arrayList, arrayList2, ktvPlayModeStartMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public KtvPlayModeStartMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2504509ku.LIZ(flexDataNode);
    }
}
