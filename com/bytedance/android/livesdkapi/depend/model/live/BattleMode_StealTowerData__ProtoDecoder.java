package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0ANQ;
import X.C0ANR;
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
public final class BattleMode_StealTowerData__ProtoDecoder implements IProtoDecoder<C0ANR> {
    public static final C0ANQ Companion;
    public static final InterfaceC21248117ym<C0ANR> META;
    public static final InterfaceC21252217zR meta_attacker_id;
    public static final InterfaceC21252217zR meta_count;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_finish;
    public static final InterfaceC21252217zR meta_finish_time;
    public static final InterfaceC21252217zR meta_open_score;
    public static final InterfaceC21252217zR meta_start_time;
    public static final InterfaceC21252217zR meta_target_score;
    public static final InterfaceC21252217zR meta_trigger_time;
    public static final InterfaceC21252217zR meta_win;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ANQ c0anq = new C0ANQ();
        Companion = c0anq;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("start_time", 4, c0a2z, null);
        meta_start_time = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("finish_time", 6, c0a2z, null);
        meta_finish_time = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("duration", 2, c0a2z, null);
        meta_duration = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("open_score", 9, c0a2z, null);
        meta_open_score = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("target_score", 3, c0a2z, null);
        meta_target_score = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("attacker_id", 5, c0a2z, null);
        meta_attacker_id = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("finish", 10, C260360A2d.LIZJ, null);
        meta_finish = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("win", 7, c0a2z, null);
        meta_win = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("trigger_time", 1, c0a2z, null);
        meta_trigger_time = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("count", 8, c0a2z, null);
        meta_count = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk4, c21247917yk6, c21247917yk9, c21247917yk5, c21247917yk10, c21247917yk7, c21247917yk8, c21247917yk2};
        BattleMode_StealTowerData__ProtoDecoder$Companion$META$1 battleMode_StealTowerData__ProtoDecoder$Companion$META$1 = new BattleMode_StealTowerData__ProtoDecoder$Companion$META$1(c0anq);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleMode.StealTowerData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(C0ANR.class, c21247617yh, arrayList, battleMode_StealTowerData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ANR decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ANQ.LIZ(flexDataNode);
    }
}
