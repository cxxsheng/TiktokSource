package com.bytedance.android.livesdk.rank.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C266530APw;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CurrentRankItem__ProtoDecoder implements IProtoDecoder<CurrentRankItem> {
    public static final C266530APw Companion;
    public static final InterfaceC21248117ym<CurrentRankItem> META;
    public static final InterfaceC21252217zR meta_delta;
    public static final InterfaceC21252217zR meta_exactly_score;
    public static final InterfaceC21252217zR meta_gap_description;
    public static final InterfaceC21252217zR meta_is_hidden;
    public static final InterfaceC21252217zR meta_rank;
    public static final InterfaceC21252217zR meta_score;
    public static final InterfaceC21252217zR meta_score_description;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C266530APw c266530APw = new C266530APw();
        Companion = c266530APw;
        C21247917yk c21247917yk = new C21247917yk("is_hidden", 7, C260360A2d.LIZJ, null);
        meta_is_hidden = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("score", 2, c0a2z, null);
        meta_score = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("rank", 3, c0a2z, null);
        meta_rank = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("score_description", 8, c260390A2g, null);
        meta_score_description = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("delta", 5, c0a2z, null);
        meta_delta = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(2349));
        meta_user = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("exactly_score", 9, c260390A2g, null);
        meta_exactly_score = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("gap_description", 4, c260390A2g, null);
        meta_gap_description = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk8, c21247917yk7, c21247917yk, c21247917yk5, c21247917yk3, c21247917yk6, c21247917yk4};
        CurrentRankItem__ProtoDecoder$Companion$META$1 currentRankItem__ProtoDecoder$Companion$META$1 = new CurrentRankItem__ProtoDecoder$Companion$META$1(c266530APw);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ranklist.RanklistRoomResponse.Rank");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(CurrentRankItem.class, c21247617yh, arrayList, currentRankItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public CurrentRankItem decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266530APw.LIZ(flexDataNode);
    }
}
