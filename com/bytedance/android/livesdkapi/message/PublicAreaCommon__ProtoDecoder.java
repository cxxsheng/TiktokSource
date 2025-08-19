package com.bytedance.android.livesdkapi.message;

import X.C0A2Z;
import X.C0APL;
import X.C1607300ror;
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
public final class PublicAreaCommon__ProtoDecoder implements IProtoDecoder<PublicAreaCommon> {
    public static final C0APL Companion;
    public static final InterfaceC21248117ym<PublicAreaCommon> META;
    public static final InterfaceC21252217zR meta_batch_refresh;
    public static final InterfaceC21252217zR meta_forbidden_profile;
    public static final InterfaceC21252217zR meta_force_insertion_priority;
    public static final InterfaceC21252217zR meta_hover_info;
    public static final InterfaceC21252217zR meta_im_action;
    public static final InterfaceC21252217zR meta_individual_priority;
    public static final InterfaceC21252217zR meta_individual_strategy_result;
    public static final InterfaceC21252217zR meta_is_ai_msg;
    public static final InterfaceC21252217zR meta_is_featured;
    public static final InterfaceC21252217zR meta_is_like_comment;
    public static final InterfaceC21252217zR meta_light_interact_mob_params;
    public static final InterfaceC21252217zR meta_mention_info;
    public static final InterfaceC21252217zR meta_personalized_display_info;
    public static final InterfaceC21252217zR meta_should_log_light_interact_mob;
    public static final InterfaceC21252217zR meta_show_in_danmaku;
    public static final InterfaceC21252217zR meta_suffix_text;
    public static final InterfaceC21252217zR meta_support_pin;
    public static final InterfaceC21252217zR meta_tail_interact_type;
    public static final InterfaceC21252217zR meta_tracking_params;
    public static final InterfaceC21252217zR meta_user_consume_in_room;
    public static final InterfaceC21252217zR meta_user_label;
    public static final InterfaceC21252217zR meta_user_send_gift_cnt_in_room;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0APL c0apl = new C0APL();
        Companion = c0apl;
        C21247917yk c21247917yk = new C21247917yk("user_label", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3184));
        meta_user_label = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("user_consume_in_room", 2, c0a2z, null);
        meta_user_consume_in_room = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user_send_gift_cnt_in_room", 3, c0a2z, null);
        meta_user_send_gift_cnt_in_room = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("individual_priority", 4, c0a2z, null);
        meta_individual_priority = c21247917yk4;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("im_action", 8, c260330A2a, null);
        meta_im_action = c21247917yk5;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("individual_strategy_result", 5, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_individual_strategy_result = c21247917yk6;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("forbidden_profile", 9, c260360A2d, null);
        meta_forbidden_profile = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("support_pin", 6, c0a2z, null);
        meta_support_pin = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("personalized_display_info", 14, new C21247617yh("webcast.im.PersonalizedDisplayInfo"), AFLambdaS301S0000000_5.get$arr$(3182));
        meta_personalized_display_info = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("force_insertion_priority", 15, c0a2z, null);
        meta_force_insertion_priority = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("mention_info", 16, new C21247617yh("webcast.data.ChatMentionInfo"), AFLambdaS301S0000000_5.get$arr$(3181));
        meta_mention_info = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("suffix_text", 7, new C21247617yh("webcast.im.SuffixText"), AFLambdaS301S0000000_5.get$arr$(3183));
        meta_suffix_text = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("tracking_params", 11, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_tracking_params = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("hover_info", 17, new C21247617yh("webcast.im.HoverInfo"), AFLambdaS301S0000000_5.get$arr$(3180));
        meta_hover_info = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("is_like_comment", 19, c260360A2d, null);
        meta_is_like_comment = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("batch_refresh", 20, c260360A2d, null);
        meta_batch_refresh = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("show_in_danmaku", 18, c260360A2d, null);
        meta_show_in_danmaku = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("is_ai_msg", 21, c260360A2d, null);
        meta_is_ai_msg = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("should_log_light_interact_mob", 22, c260360A2d, null);
        meta_should_log_light_interact_mob = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("light_interact_mob_params", 23, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_light_interact_mob_params = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("tail_interact_type", 24, c260330A2a, null);
        meta_tail_interact_type = c21247917yk21;
        C21247917yk c21247917yk22 = new C21247917yk("is_featured", 12, c0a2z, null);
        meta_is_featured = c21247917yk22;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk7, c21247917yk20, c21247917yk, c21247917yk14, c21247917yk8, c21247917yk15, c21247917yk6, c21247917yk17, c21247917yk10, c21247917yk3, c21247917yk19, c21247917yk13, c21247917yk12, c21247917yk16, c21247917yk21, c21247917yk11, c21247917yk18, c21247917yk9, c21247917yk22, c21247917yk2};
        PublicAreaCommon__ProtoDecoder$Companion$META$1 publicAreaCommon__ProtoDecoder$Companion$META$1 = new PublicAreaCommon__ProtoDecoder$Companion$META$1(c0apl);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PublicAreaCommon");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 22);
        META = new C21247817yj(PublicAreaCommon.class, c21247617yh, arrayList, arrayList2, publicAreaCommon__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PublicAreaCommon decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0APL.LIZ(flexDataNode);
    }
}
