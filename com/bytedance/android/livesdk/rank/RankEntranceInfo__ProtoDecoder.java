package com.bytedance.android.livesdk.rank;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2506109lA;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RankEntranceInfo__ProtoDecoder implements IProtoDecoder<RankEntranceInfo> {
    public static final C2506109lA Companion;
    public static final InterfaceC21248117ym<RankEntranceInfo> META;
    public static final InterfaceC21252217zR meta_customized_default_rank_infos;
    public static final InterfaceC21252217zR meta_default_rank_infos;
    public static final InterfaceC21252217zR meta_display_ktv_rank;
    public static final InterfaceC21252217zR meta_hidden_enter;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_period_remaining_second;
    public static final InterfaceC21252217zR meta_rank_infos;
    public static final InterfaceC21252217zR meta_rank_infos_without_shop;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2506109lA c2506109lA = new C2506109lA();
        Companion = c2506109lA;
        C21247917yk c21247917yk = new C21247917yk("rank_infos", 1, new C1607280rop(new C21247617yh("webcast.data.RankEnterInfo.RankInfo")), AFLambdaS301S0000000_5.get$arr$(2344));
        meta_rank_infos = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rank_infos_without_shop", 6, new C1607280rop(new C21247617yh("webcast.data.RankEnterInfo.RankInfo")), AFLambdaS301S0000000_5.get$arr$(2345));
        meta_rank_infos_without_shop = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("default_rank_infos", 8, new C1607280rop(new C21247617yh("webcast.data.RankEnterInfo.RankInfo")), AFLambdaS301S0000000_5.get$arr$(2342));
        meta_default_rank_infos = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("customized_default_rank_infos", 9, new C1607280rop(new C21247617yh("webcast.data.RankEnterInfo.RankInfo")), AFLambdaS301S0000000_5.get$arr$(2341));
        meta_customized_default_rank_infos = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("period_remaining_second", 5, C0A2Z.LIZJ, null);
        meta_period_remaining_second = c21247917yk5;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("hidden_enter", 2, c260360A2d, null);
        meta_hidden_enter = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2343));
        meta_icon = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("display_ktv_rank", 7, c260360A2d, null);
        meta_display_ktv_rank = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk6, c21247917yk8, c21247917yk7, c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk5};
        RankEntranceInfo__ProtoDecoder$Companion$META$1 rankEntranceInfo__ProtoDecoder$Companion$META$1 = new RankEntranceInfo__ProtoDecoder$Companion$META$1(c2506109lA);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RankEnterInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(RankEntranceInfo.class, c21247617yh, arrayList, rankEntranceInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RankEntranceInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2506109lA.LIZ(flexDataNode);
    }
}
