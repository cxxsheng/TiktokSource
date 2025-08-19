package com.bytedance.android.livesdk.message.model.ag;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2430709Xq;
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
public final class Match__ProtoDecoder implements IProtoDecoder<Match> {
    public static final C2430709Xq Companion;
    public static final InterfaceC21248117ym<Match> META;
    public static final InterfaceC21252217zR meta_ag_match_info;
    public static final InterfaceC21252217zR meta_focus;
    public static final InterfaceC21252217zR meta_match_live;
    public static final InterfaceC21252217zR meta_start_time_ms;
    public static final InterfaceC21252217zR meta_tag_type;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_unique_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2430709Xq c2430709Xq = new C2430709Xq();
        Companion = c2430709Xq;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        meta_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("start_time_ms", 2, C0A2Z.LIZJ, null);
        meta_start_time_ms = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("focus", 3, c260390A2g, null);
        meta_focus = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("tag_type", 4, C260330A2a.LIZJ, null);
        meta_tag_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("ag_match_info", 5, new C21247617yh("webcast.im.AGMatchInfo"), AFLambdaS301S0000000_5.get$arr$(2322));
        meta_ag_match_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("match_live", 6, new C21247617yh("webcast.im.MatchLive"), AFLambdaS301S0000000_5.get$arr$(2323));
        meta_match_live = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("unique_id", 7, c260390A2g, null);
        meta_unique_id = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk5, c21247917yk4, c21247917yk3, c21247917yk, c21247917yk2, c21247917yk6};
        Match__ProtoDecoder$Companion$META$1 match__ProtoDecoder$Companion$META$1 = new Match__ProtoDecoder$Companion$META$1(c2430709Xq);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.Match");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(Match.class, c21247617yh, arrayList, match__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public Match decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2430709Xq.LIZ(flexDataNode);
    }
}
