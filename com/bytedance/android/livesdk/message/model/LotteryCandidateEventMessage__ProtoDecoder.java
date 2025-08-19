package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2451709cO;
import X.C260360A2d;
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
public final class LotteryCandidateEventMessage__ProtoDecoder implements IProtoDecoder<LotteryCandidateEventMessage> {
    public static final C2451709cO Companion;
    public static final InterfaceC21248117ym<LotteryCandidateEventMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_lottery_id;
    public static final InterfaceC21252217zR meta_participate_success;
    public static final InterfaceC21252217zR meta_user_id;
    public static final InterfaceC21252217zR meta_user_openid;
    public static final InterfaceC21252217zR meta_version;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2451709cO c2451709cO = new C2451709cO();
        Companion = c2451709cO;
        C21247917yk c21247917yk = new C21247917yk("user_openid", 5000, C260390A2g.LIZJ, null);
        meta_user_openid = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("lottery_id", 2, c0a2z, null);
        meta_lottery_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user_id", 3, c0a2z, null);
        meta_user_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("participate_success", 4, C260360A2d.LIZJ, null);
        meta_participate_success = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("version", 5, c0a2z, null);
        meta_version = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1955));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk6, c21247917yk3, c21247917yk2, c21247917yk5, c21247917yk4};
        LotteryCandidateEventMessage__ProtoDecoder$Companion$META$1 lotteryCandidateEventMessage__ProtoDecoder$Companion$META$1 = new LotteryCandidateEventMessage__ProtoDecoder$Companion$META$1(c2451709cO);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LotteryCandidateEventMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(LotteryCandidateEventMessage.class, c21247617yh, arrayList, arrayList2, lotteryCandidateEventMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LotteryCandidateEventMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2451709cO.LIZ(flexDataNode);
    }
}
