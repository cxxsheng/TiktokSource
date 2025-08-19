package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2475309gC;
import X.C2475409gD;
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
public final class CNYATaskMessage__ProtoDecoder implements IProtoDecoder<C2475409gD> {
    public static final C2475309gC Companion;
    public static final InterfaceC21248117ym<C2475409gD> META;
    public static final InterfaceC21252217zR meta_all_desc;
    public static final InterfaceC21252217zR meta_all_image;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_current_round;
    public static final InterfaceC21252217zR meta_pct;
    public static final InterfaceC21252217zR meta_round_target;
    public static final InterfaceC21252217zR meta_watch_duration;
    public static final InterfaceC21252217zR meta_watch_total;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2475309gC c2475309gC = new C2475309gC();
        Companion = c2475309gC;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("watch_duration", 2, c0a2z, null);
        meta_watch_duration = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("watch_total", 3, c0a2z, null);
        meta_watch_total = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("all_desc", 10, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_all_desc = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("all_image", 11, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(1355));
        meta_all_image = c21247917yk4;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("current_round", 7, c260330A2a, null);
        meta_current_round = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("pct", 8, c260330A2a, null);
        meta_pct = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("round_target", 9, new C1607280rop(c0a2z), null);
        meta_round_target = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1356));
        meta_common = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, c21247917yk7, c21247917yk8, c21247917yk3, c21247917yk4, c21247917yk, c21247917yk5};
        CNYATaskMessage__ProtoDecoder$Companion$META$1 cNYATaskMessage__ProtoDecoder$Companion$META$1 = new CNYATaskMessage__ProtoDecoder$Companion$META$1(c2475309gC);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CNYATaskMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(C2475409gD.class, c21247617yh, arrayList, cNYATaskMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2475409gD decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2475309gC.LIZ(flexDataNode);
    }
}
