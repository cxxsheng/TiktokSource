package com.bytedance.android.livesdk.message.model.ag;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2425709Vs;
import X.C260330A2a;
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
public final class ActivityMagicAsianGamesMessage__ProtoDecoder implements IProtoDecoder<ActivityMagicAsianGamesMessage> {
    public static final C2425709Vs Companion;
    public static final InterfaceC21248117ym<ActivityMagicAsianGamesMessage> META;
    public static final InterfaceC21252217zR meta_collect;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_hot_live;
    public static final InterfaceC21252217zR meta_medal_list;
    public static final InterfaceC21252217zR meta_platform;
    public static final InterfaceC21252217zR meta_popular_star;
    public static final InterfaceC21252217zR meta_push_content;
    public static final InterfaceC21252217zR meta_push_id;
    public static final InterfaceC21252217zR meta_video_card;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2425709Vs c2425709Vs = new C2425709Vs();
        Companion = c2425709Vs;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("push_id", 2, c260390A2g, null);
        meta_push_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("push_content", 3, c260390A2g, null);
        meta_push_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("platform", 4, C260330A2a.LIZJ, null);
        meta_platform = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("video_card", 5, new C21247617yh("webcast.im.VideoCardPushModule"), AFLambdaS301S0000000_5.get$arr$(2318));
        meta_video_card = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("medal_list", 6, new C21247617yh("webcast.im.MedalRankListModule"), AFLambdaS301S0000000_5.get$arr$(2316));
        meta_medal_list = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("collect", 7, new C21247617yh("webcast.im.CollectModule"), AFLambdaS301S0000000_5.get$arr$(2313));
        meta_collect = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("popular_star", 8, new C21247617yh("webcast.im.ScheduleModule"), AFLambdaS301S0000000_5.get$arr$(2317));
        meta_popular_star = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("hot_live", 9, new C21247617yh("webcast.im.LatestNewsModule"), AFLambdaS301S0000000_5.get$arr$(2315));
        meta_hot_live = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2314));
        meta_common = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk9, c21247917yk, c21247917yk7, c21247917yk5, c21247917yk2, c21247917yk4, c21247917yk6, c21247917yk3};
        ActivityMagicAsianGamesMessage__ProtoDecoder$Companion$META$1 activityMagicAsianGamesMessage__ProtoDecoder$Companion$META$1 = new ActivityMagicAsianGamesMessage__ProtoDecoder$Companion$META$1(c2425709Vs);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ActivityMagicAsianGamesMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(ActivityMagicAsianGamesMessage.class, c21247617yh, arrayList, activityMagicAsianGamesMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ActivityMagicAsianGamesMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2425709Vs.LIZ(flexDataNode);
    }
}
