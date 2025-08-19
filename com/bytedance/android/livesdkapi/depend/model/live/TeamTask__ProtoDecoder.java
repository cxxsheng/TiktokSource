package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AMY;
import X.C0AMZ;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
public final class TeamTask__ProtoDecoder implements IProtoDecoder<C0AMZ> {
    public static final C0AMY Companion;
    public static final InterfaceC21248117ym<C0AMZ> META;
    public static final InterfaceC21252217zR meta_config;
    public static final InterfaceC21252217zR meta_info;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AMY c0amy = new C0AMY();
        Companion = c0amy;
        C21247917yk c21247917yk = new C21247917yk("config", 1, new C21247617yh("webcast.data.TeamTask.Config"), AFLambdaS301S0000000_5.get$arr$(2808));
        meta_config = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("info", 2, new C1607300ror(C260390A2g.LIZJ, new C21247617yh("webcast.data.TeamTask.Info")), AFLambdaS301S0000000_5.get$arr$(2809));
        meta_info = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        TeamTask__ProtoDecoder$Companion$META$1 teamTask__ProtoDecoder$Companion$META$1 = new TeamTask__ProtoDecoder$Companion$META$1(c0amy);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TeamTask");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0AMZ.class, c21247617yh, arrayList, teamTask__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AMZ decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AMY.LIZ(flexDataNode);
    }
}
