package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0ANE;
import X.C0ANF;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TeamTaskReward__ProtoDecoder implements IProtoDecoder<C0ANF> {
    public static final C0ANE Companion;
    public static final InterfaceC21248117ym<C0ANF> META;
    public static final InterfaceC21252217zR meta_begin_second_relative_battle_finish;
    public static final InterfaceC21252217zR meta_end_second_relative_battle_finish;
    public static final InterfaceC21252217zR meta_reward_score;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ANE c0ane = new C0ANE();
        Companion = c0ane;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("begin_second_relative_battle_finish", 1, c0a2z, null);
        meta_begin_second_relative_battle_finish = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("end_second_relative_battle_finish", 2, c0a2z, null);
        meta_end_second_relative_battle_finish = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("reward_score", 3, c0a2z, null);
        meta_reward_score = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        TeamTaskReward__ProtoDecoder$Companion$META$1 teamTaskReward__ProtoDecoder$Companion$META$1 = new TeamTaskReward__ProtoDecoder$Companion$META$1(c0ane);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TeamTask.Reward");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C0ANF.class, c21247617yh, arrayList, teamTaskReward__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ANF decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ANE.LIZ(flexDataNode);
    }
}
