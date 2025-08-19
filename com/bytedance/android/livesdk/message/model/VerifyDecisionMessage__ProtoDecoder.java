package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2487309i8;
import X.C2487409i9;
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
public final class VerifyDecisionMessage__ProtoDecoder implements IProtoDecoder<C2487409i9> {
    public static final C2487309i8 Companion;
    public static final InterfaceC21248117ym<C2487409i9> META;
    public static final InterfaceC21252217zR meta_check_reason;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_decision_conf;
    public static final InterfaceC21252217zR meta_pop_time;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2487309i8 c2487309i8 = new C2487309i8();
        Companion = c2487309i8;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("decision_conf", 1, c260390A2g, null);
        meta_decision_conf = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("check_reason", 2, c260390A2g, null);
        meta_check_reason = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("pop_time", 4, C0A2Z.LIZJ, null);
        meta_pop_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 3, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2290));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk, c21247917yk3};
        VerifyDecisionMessage__ProtoDecoder$Companion$META$1 verifyDecisionMessage__ProtoDecoder$Companion$META$1 = new VerifyDecisionMessage__ProtoDecoder$Companion$META$1(c2487309i8);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.VerifyDecisionMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C2487409i9.class, c21247617yh, arrayList, verifyDecisionMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2487409i9 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2487309i8.LIZ(flexDataNode);
    }
}
