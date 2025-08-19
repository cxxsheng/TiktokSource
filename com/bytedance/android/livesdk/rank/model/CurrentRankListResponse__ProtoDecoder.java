package com.bytedance.android.livesdk.rank.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C266520APv;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CurrentRankListResponse__ProtoDecoder implements IProtoDecoder<CurrentRankListResponse> {
    public static final C266520APv Companion;
    public static final InterfaceC21248117ym<CurrentRankListResponse> META;
    public static final InterfaceC21252217zR meta_currency;
    public static final InterfaceC21252217zR meta_has_more;
    public static final InterfaceC21252217zR meta_music_wave;
    public static final InterfaceC21252217zR meta_ranks;
    public static final InterfaceC21252217zR meta_rules_url;
    public static final InterfaceC21252217zR meta_seats;
    public static final InterfaceC21252217zR meta_total;
    public static final InterfaceC21252217zR meta_user_count_desc;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C266520APv c266520APv = new C266520APv();
        Companion = c266520APv;
        C21247917yk c21247917yk = new C21247917yk("ranks", 1, new C1607280rop(new C21247617yh("webcast.api.ranklist.RanklistRoomResponse.Rank")), AFLambdaS301S0000000_5.get$arr$(2350));
        meta_ranks = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("seats", 2, new C1607280rop(new C21247617yh("webcast.api.ranklist.RanklistRoomResponse.Rank")), AFLambdaS301S0000000_5.get$arr$(2351));
        meta_seats = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("has_more", 4, C260360A2d.LIZJ, null);
        meta_has_more = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("music_wave", 5, c260390A2g, null);
        meta_music_wave = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("total", 6, C0A2Z.LIZJ, null);
        meta_total = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("currency", 7, c260390A2g, null);
        meta_currency = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("rules_url", 9, c260390A2g, null);
        meta_rules_url = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("user_count_desc", 10, c260390A2g, null);
        meta_user_count_desc = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk, c21247917yk7, c21247917yk6, c21247917yk3, c21247917yk2, c21247917yk8};
        CurrentRankListResponse__ProtoDecoder$Companion$META$1 currentRankListResponse__ProtoDecoder$Companion$META$1 = new CurrentRankListResponse__ProtoDecoder$Companion$META$1(c266520APv);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ranklist.RanklistRoomResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(CurrentRankListResponse.class, c21247617yh, arrayList, currentRankListResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public CurrentRankListResponse decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266520APv.LIZ(flexDataNode);
    }
}
