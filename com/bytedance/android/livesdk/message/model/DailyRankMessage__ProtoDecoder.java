package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C1IFB;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class DailyRankMessage__ProtoDecoder implements IProtoDecoder<DailyRankMessage> {
    public static final C1IFB Companion;
    public static final InterfaceC21248117ym<DailyRankMessage> META;
    public static final InterfaceC21252217zR meta_after_content;
    public static final InterfaceC21252217zR meta_after_display_text;
    public static final InterfaceC21252217zR meta_after_display_text_v2;
    public static final InterfaceC21252217zR meta_begin_time;
    public static final InterfaceC21252217zR meta_city_code;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_content_type;
    public static final InterfaceC21252217zR meta_delta_time;
    public static final InterfaceC21252217zR meta_display_text_v2;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_duration_v2;
    public static final InterfaceC21252217zR meta_entrance_appearing_text;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_message_type;
    public static final InterfaceC21252217zR meta_rank;
    public static final InterfaceC21252217zR meta_rank_stage;
    public static final InterfaceC21252217zR meta_ranks;
    public static final InterfaceC21252217zR meta_rich_content;
    public static final InterfaceC21252217zR meta_style;
    public static final InterfaceC21252217zR meta_user_side_content;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C1IFB c1ifb = new C1IFB();
        Companion = c1ifb;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, c260390A2g, null);
        meta_content = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("after_content", 4, c260390A2g, null);
        meta_after_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user_side_content", 12, c260390A2g, null);
        meta_user_side_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("after_display_text", 9, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(144));
        meta_after_display_text = c21247917yk4;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("duration", 3, c0a2z, null);
        meta_duration = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 5, c0a2z, null);
        meta_message_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk(MiPushMessage.KEY_EXTRA, 7, c260390A2g, null);
        meta_extra = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("rank", 10, c0a2z, null);
        meta_rank = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("rich_content", 11, c260390A2g, null);
        meta_rich_content = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("content_type", 13, c0a2z, null);
        meta_content_type = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("city_code", 14, c260390A2g, null);
        meta_city_code = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("style", 8, c260390A2g, null);
        meta_style = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("rank_stage", 15, C260330A2a.LIZJ, null);
        meta_rank_stage = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("ranks", 16, new C1607280rop(new C21247617yh("webcast.im.SunDailyRankMessage.RankInfo")), AFLambdaS301S0000000_5.get$arr$(1426));
        meta_ranks = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("begin_time", 17, c0a2z, null);
        meta_begin_time = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("delta_time", 18, c0a2z, null);
        meta_delta_time = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("entrance_appearing_text", 19, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        meta_entrance_appearing_text = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("display_text_v2", 20, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(146));
        meta_display_text_v2 = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("after_display_text_v2", 21, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(145));
        meta_after_display_text_v2 = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("duration_v2", 22, c0a2z, null);
        meta_duration_v2 = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(407));
        meta_common = c21247917yk21;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk17, c21247917yk19, c21247917yk4, c21247917yk20, c21247917yk18, c21247917yk11, c21247917yk15, c21247917yk6, c21247917yk3, c21247917yk16, c21247917yk, c21247917yk13, c21247917yk5, c21247917yk14, c21247917yk10, c21247917yk21, c21247917yk9, c21247917yk7, c21247917yk8, c21247917yk12, c21247917yk2};
        DailyRankMessage__ProtoDecoder$Companion$META$1 dailyRankMessage__ProtoDecoder$Companion$META$1 = new DailyRankMessage__ProtoDecoder$Companion$META$1(c1ifb);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.SunDailyRankMessage");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 21);
        META = new C21247717yi(DailyRankMessage.class, c21247617yh, arrayList, dailyRankMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public DailyRankMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1IFB.LIZ(flexDataNode);
    }
}
