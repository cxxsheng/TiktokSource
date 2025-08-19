package com.bytedance.android.livesdk.rank;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2506009l9;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RankEntranceSingleInfo__ProtoDecoder implements IProtoDecoder<RankEntranceSingleInfo> {
    public static final C2506009l9 Companion;
    public static final InterfaceC21248117ym<RankEntranceSingleInfo> META;
    public static final InterfaceC21252217zR meta_entrance_extra;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_pages;
    public static final InterfaceC21252217zR meta_position;
    public static final InterfaceC21252217zR meta_rank_extra;
    public static final InterfaceC21252217zR meta_rank_type;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2506009l9 c2506009l9 = new C2506009l9();
        Companion = c2506009l9;
        C21247917yk c21247917yk = new C21247917yk("pages", 1, new C1607280rop(new C21247617yh("webcast.data.RankEnterInfo.Page")), AFLambdaS301S0000000_5.get$arr$(2348));
        meta_pages = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("position", 3, c260330A2a, null);
        meta_position = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2347));
        meta_icon = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("rank_type", 4, c260330A2a, null);
        meta_rank_type = c21247917yk4;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_TITLE, 5, c260390A2g, null);
        meta_title = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("rank_extra", 6, c260390A2g, null);
        meta_rank_extra = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("entrance_extra", 7, c260390A2g, null);
        meta_entrance_extra = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk7, c21247917yk2, c21247917yk5, c21247917yk4, c21247917yk6};
        RankEntranceSingleInfo__ProtoDecoder$Companion$META$1 rankEntranceSingleInfo__ProtoDecoder$Companion$META$1 = new RankEntranceSingleInfo__ProtoDecoder$Companion$META$1(c2506009l9);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RankEnterInfo.RankInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(RankEntranceSingleInfo.class, c21247617yh, arrayList, rankEntranceSingleInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RankEntranceSingleInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2506009l9.LIZ(flexDataNode);
    }
}
