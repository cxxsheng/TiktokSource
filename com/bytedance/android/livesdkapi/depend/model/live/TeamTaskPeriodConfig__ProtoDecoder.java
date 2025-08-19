package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AMW;
import X.C0AMX;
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
public final class TeamTaskPeriodConfig__ProtoDecoder implements IProtoDecoder<C0AMX> {
    public static final C0AMW Companion;
    public static final InterfaceC21248117ym<C0AMX> META;
    public static final InterfaceC21252217zR meta_begin_second_relative_battle_finish;
    public static final InterfaceC21252217zR meta_end_second_relative_battle_finish;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AMW c0amw = new C0AMW();
        Companion = c0amw;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("begin_second_relative_battle_finish", 1, c0a2z, null);
        meta_begin_second_relative_battle_finish = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("end_second_relative_battle_finish", 2, c0a2z, null);
        meta_end_second_relative_battle_finish = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        TeamTaskPeriodConfig__ProtoDecoder$Companion$META$1 teamTaskPeriodConfig__ProtoDecoder$Companion$META$1 = new TeamTaskPeriodConfig__ProtoDecoder$Companion$META$1(c0amw);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TeamTask.PeriodConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0AMX.class, c21247617yh, arrayList, teamTaskPeriodConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AMX decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AMW.LIZ(flexDataNode);
    }
}
