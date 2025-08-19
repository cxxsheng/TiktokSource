package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2438009aB;
import X.C2438109aC;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BetOption__ProtoDecoder implements IProtoDecoder<C2438109aC> {
    public static final C2438009aB Companion;
    public static final InterfaceC21248117ym<C2438109aC> META;
    public static final InterfaceC21252217zR meta_can_bet;
    public static final InterfaceC21252217zR meta_can_bet_money;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_money;
    public static final InterfaceC21252217zR meta_option_name;
    public static final InterfaceC21252217zR meta_rate;
    public static final InterfaceC21252217zR meta_win;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2438009aB c2438009aB = new C2438009aB();
        Companion = c2438009aB;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        meta_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("option_name", 2, C260390A2g.LIZJ, null);
        meta_option_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("money", 3, c0a2z, null);
        meta_money = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("rate", 4, c0a2z, null);
        meta_rate = c21247917yk4;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("win", 5, c260360A2d, null);
        meta_win = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("can_bet", 6, c260360A2d, null);
        meta_can_bet = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("can_bet_money", 7, c0a2z, null);
        meta_can_bet_money = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk, c21247917yk6, c21247917yk5, c21247917yk7};
        BetOption__ProtoDecoder$Companion$META$1 betOption__ProtoDecoder$Companion$META$1 = new BetOption__ProtoDecoder$Companion$META$1(c2438009aB);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BetOption");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(C2438109aC.class, c21247617yh, arrayList, betOption__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2438109aC decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2438009aB.LIZ(flexDataNode);
    }
}
