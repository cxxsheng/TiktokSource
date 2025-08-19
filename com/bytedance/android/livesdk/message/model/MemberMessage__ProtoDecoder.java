package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607300ror;
import X.C1621690sC4;
import X.C1621700sC5;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260350A2c;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.message.lazy.ITextWrapper;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class MemberMessage__ProtoDecoder implements IProtoDecoder<C1621690sC4> {
    public static final C1621700sC5 Companion;
    public static final InterfaceC21248117ym<C1621690sC4> META;
    public static final InterfaceC21252217zR meta_action;
    public static final InterfaceC21252217zR meta_action_description;
    public static final InterfaceC21252217zR meta_alternative_effect_config;
    public static final InterfaceC21252217zR meta_anchor_display_text;
    public static final InterfaceC21252217zR meta_anchor_enter_tip_type;
    public static final InterfaceC21252217zR meta_background_image_v2;
    public static final InterfaceC21252217zR meta_buried_point;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_enter_effect_config;
    public static final InterfaceC21252217zR meta_enter_type;
    public static final InterfaceC21252217zR meta_is_set_to_admin;
    public static final InterfaceC21252217zR meta_is_top_user;
    public static final InterfaceC21252217zR meta_member_count;
    public static final InterfaceC21252217zR meta_operator;
    public static final InterfaceC21252217zR meta_pop_str;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_rank_score;
    public static final InterfaceC21252217zR meta_top_user_no;
    public static final InterfaceC21252217zR meta_user;
    public static final InterfaceC21252217zR meta_user_enter_tip_type;
    public static final InterfaceC21252217zR meta_user_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C1621700sC5 c1621700sC5 = new C1621700sC5();
        Companion = c1621700sC5;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("member_count", 3, c0a2z, null);
        meta_member_count = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS350S0000000_52.get$arr$(162));
        meta_user = c21247917yk2;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("is_top_user", 6, c260360A2d, null);
        meta_is_top_user = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("action", 10, c0a2z, null);
        meta_action = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("top_user_no", 8, c0a2z, null);
        meta_top_user_no = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("operator", 4, new C21247617yh("webcast.data.User"), AFLambdaS350S0000000_52.get$arr$(161));
        meta_operator = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("is_set_to_admin", 5, c260360A2d, null);
        meta_is_set_to_admin = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("rank_score", 7, c0a2z, null);
        meta_rank_score = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("enter_type", 9, c0a2z, null);
        meta_enter_type = c21247917yk9;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk10 = new C21247917yk("action_description", 11, c260390A2g, null);
        meta_action_description = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("anchor_display_text", 18, C260350A2c.LIZ(ITextWrapper.class), AFLambdaS330S0000000_32.get$arr$(416));
        meta_anchor_display_text = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("enter_effect_config", 15, new C21247617yh("webcast.im.MemberMessage.EffectConfig"), AFLambdaS341S0000000_43.get$arr$(84));
        meta_enter_effect_config = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("user_id", 12, c0a2z, null);
        meta_user_id = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("pop_str", 14, c260390A2g, null);
        meta_pop_str = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("background_image_v2", 17, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(BalanceExecutionNormalLow.ID));
        meta_background_image_v2 = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("user_enter_tip_type", 20, c0a2z, null);
        meta_user_enter_tip_type = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("anchor_enter_tip_type", 21, c0a2z, null);
        meta_anchor_enter_tip_type = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("buried_point", 22, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_buried_point = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("public_area_common", 19, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(1967));
        meta_public_area_common = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("alternative_effect_config", 23, new C1607300ror(c260390A2g, new C21247617yh("webcast.im.MemberMessage.EffectConfig")), AFLambdaS341S0000000_43.get$arr$(83));
        meta_alternative_effect_config = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(417));
        meta_common = c21247917yk21;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk15, c21247917yk11, c21247917yk16, c21247917yk6, c21247917yk19, c21247917yk7, c21247917yk10, c21247917yk20, c21247917yk21, c21247917yk13, c21247917yk3, c21247917yk18, c21247917yk12, c21247917yk14, c21247917yk4, c21247917yk9, c21247917yk17, c21247917yk, c21247917yk2, c21247917yk5};
        MemberMessage__ProtoDecoder$Companion$META$1 memberMessage__ProtoDecoder$Companion$META$1 = new MemberMessage__ProtoDecoder$Companion$META$1(c1621700sC5);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.MemberMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 21);
        META = new C21247717yi(C1621690sC4.class, c21247617yh, arrayList, memberMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1621690sC4 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1621700sC5.LIZ(flexDataNode);
    }
}
