package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0ANC;
import X.C0AND;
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
public final class TeamTaskInfo__ProtoDecoder implements IProtoDecoder<C0AND> {
    public static final C0ANC Companion;
    public static final InterfaceC21248117ym<C0AND> META;
    public static final InterfaceC21252217zR meta_finish_user_count;
    public static final InterfaceC21252217zR meta_ratio;
    public static final InterfaceC21252217zR meta_result;
    public static final InterfaceC21252217zR meta_reward;
    public static final InterfaceC21252217zR meta_role;
    public static final InterfaceC21252217zR meta_target_user_count;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ANC c0anc = new C0ANC();
        Companion = c0anc;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("target_user_count", 1, c0a2z, null);
        meta_target_user_count = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("finish_user_count", 2, c0a2z, null);
        meta_finish_user_count = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("result", 3, c260330A2a, null);
        meta_result = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("reward", 4, new C21247617yh("webcast.data.TeamTask.Reward"), AFLambdaS301S0000000_5.get$arr$(2807));
        meta_reward = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("ratio", 5, c0a2z, null);
        meta_ratio = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("role", 6, c260330A2a, null);
        meta_role = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk6, c21247917yk, c21247917yk5};
        TeamTaskInfo__ProtoDecoder$Companion$META$1 teamTaskInfo__ProtoDecoder$Companion$META$1 = new TeamTaskInfo__ProtoDecoder$Companion$META$1(c0anc);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TeamTask.Info");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C0AND.class, c21247617yh, arrayList, teamTaskInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AND decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ANC.LIZ(flexDataNode);
    }
}
