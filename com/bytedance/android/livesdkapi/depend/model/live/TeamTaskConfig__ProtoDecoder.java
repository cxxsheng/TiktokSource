package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AMU;
import X.C0AMV;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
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
public final class TeamTaskConfig__ProtoDecoder implements IProtoDecoder<C0AMV> {
    public static final C0AMU Companion;
    public static final InterfaceC21248117ym<C0AMV> META;
    public static final InterfaceC21252217zR meta_period_config;
    public static final InterfaceC21252217zR meta_reward_buff_multiple;
    public static final InterfaceC21252217zR meta_task_type;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AMU c0amu = new C0AMU();
        Companion = c0amu;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("period_config", 1, new C1607300ror(c0a2z, new C21247617yh("webcast.data.TeamTask.PeriodConfig")), AFLambdaS301S0000000_5.get$arr$(2806));
        meta_period_config = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("reward_buff_multiple", 2, c0a2z, null);
        meta_reward_buff_multiple = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("task_type", 3, C260330A2a.LIZJ, null);
        meta_task_type = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        TeamTaskConfig__ProtoDecoder$Companion$META$1 teamTaskConfig__ProtoDecoder$Companion$META$1 = new TeamTaskConfig__ProtoDecoder$Companion$META$1(c0amu);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TeamTask.Config");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C0AMV.class, c21247617yh, arrayList, teamTaskConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AMV decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AMU.LIZ(flexDataNode);
    }
}
