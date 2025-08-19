package com.bytedance.android.livesdk.message.model;

import X.C0A27;
import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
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
public final class RankListAwardMessage__ProtoDecoder implements IProtoDecoder<RankListAwardMessage> {
    public static final C0A27 Companion;
    public static final InterfaceC21248117ym<RankListAwardMessage> META;
    public static final InterfaceC21252217zR meta_asset_id;
    public static final InterfaceC21252217zR meta_asset_image;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_effect_open;
    public static final InterfaceC21252217zR meta_play_priority;
    public static final InterfaceC21252217zR meta_rank;
    public static final InterfaceC21252217zR meta_rank_type;
    public static final InterfaceC21252217zR meta_scheme_url;
    public static final InterfaceC21252217zR meta_star_activity_grade_medal;
    public static final InterfaceC21252217zR meta_text;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C0A27 c0a27 = new C0A27();
        Companion = c0a27;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("asset_id", 2, c0a2z, null);
        meta_asset_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("effect_open", 3, C260360A2d.LIZJ, null);
        meta_effect_open = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("rank_type", 4, c0a2z, null);
        meta_rank_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("rank", 5, c0a2z, null);
        meta_rank = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("star_activity_grade_medal", 6, new C21247617yh("webcast.data.BattleStarActivityGradeMedal"), AFLambdaS301S0000000_5.get$arr$(2091));
        meta_star_activity_grade_medal = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("scheme_url", 7, C260390A2g.LIZJ, null);
        meta_scheme_url = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("asset_image", 8, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2089));
        meta_asset_image = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("play_priority", 9, C260330A2a.LIZJ, null);
        meta_play_priority = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("text", 10, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2092));
        meta_text = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2090));
        meta_common = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk10, c21247917yk6, c21247917yk7, c21247917yk4, c21247917yk2, c21247917yk, c21247917yk9, c21247917yk5, c21247917yk3, c21247917yk8};
        RankListAwardMessage__ProtoDecoder$Companion$META$1 rankListAwardMessage__ProtoDecoder$Companion$META$1 = new RankListAwardMessage__ProtoDecoder$Companion$META$1(c0a27);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RankListAwardMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247817yj(RankListAwardMessage.class, c21247617yh, arrayList, arrayList2, rankListAwardMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RankListAwardMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A27.LIZ(flexDataNode);
    }
}
