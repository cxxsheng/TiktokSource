package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C0A6W;
import X.C0A6X;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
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
public final class VSShowChatMessage__ProtoDecoder implements IProtoDecoder<C0A6W> {
    public static final C0A6X Companion;
    public static final InterfaceC21248117ym<C0A6W> META;
    public static final InterfaceC21252217zR meta_agree_msg_id;
    public static final InterfaceC21252217zR meta_background_image;
    public static final InterfaceC21252217zR meta_comment_role;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_effect_type;
    public static final InterfaceC21252217zR meta_episode_id;
    public static final InterfaceC21252217zR meta_font_color_value;
    public static final InterfaceC21252217zR meta_gift_image;
    public static final InterfaceC21252217zR meta_landscape_area_common;
    public static final InterfaceC21252217zR meta_medal;
    public static final InterfaceC21252217zR meta_official_comment_config;
    public static final InterfaceC21252217zR meta_priority_level;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_user;
    public static final InterfaceC21252217zR meta_visible_to_sender;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C0A6X c0a6x = new C0A6X();
        Companion = c0a6x;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("episode_id", 2, c0a2z, null);
        meta_episode_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, c260390A2g, null);
        meta_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("agree_msg_id", 4, c0a2z, null);
        meta_agree_msg_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("visible_to_sender", 5, C260360A2d.LIZJ, null);
        meta_visible_to_sender = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("user", 20, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(2287));
        meta_user = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("public_area_common", 30, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(2286));
        meta_public_area_common = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("landscape_area_common", 31, new C21247617yh("webcast.im.LandscapeAreaCommon"), AFLambdaS301S0000000_5.get$arr$(2283));
        meta_landscape_area_common = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("official_comment_config", 43, new C21247617yh("webcast.im.OfficialCommentConfig"), AFLambdaS301S0000000_5.get$arr$(2285));
        meta_official_comment_config = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("background_image", 40, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2279));
        meta_background_image = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("gift_image", 42, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2282));
        meta_gift_image = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("font_color_value", 41, new C1607280rop(c260390A2g), null);
        meta_font_color_value = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("comment_role", 44, new C21247617yh("webcast.im.CommentRoleConfig"), AFLambdaS301S0000000_5.get$arr$(2280));
        meta_comment_role = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("medal", 45, new C21247617yh("webcast.data.CommentMedal"), AFLambdaS301S0000000_5.get$arr$(2284));
        meta_medal = c21247917yk13;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk14 = new C21247917yk("effect_type", 7, c260330A2a, null);
        meta_effect_type = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("priority_level", 6, c260330A2a, null);
        meta_priority_level = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2281));
        meta_common = c21247917yk16;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk14, c21247917yk15, c21247917yk2, c21247917yk6, c21247917yk9, c21247917yk, c21247917yk7, c21247917yk10, c21247917yk16, c21247917yk11, c21247917yk13, c21247917yk5, c21247917yk12, c21247917yk3, c21247917yk4};
        VSShowChatMessage__ProtoDecoder$Companion$META$1 vSShowChatMessage__ProtoDecoder$Companion$META$1 = new VSShowChatMessage__ProtoDecoder$Companion$META$1(c0a6x);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ShowChatMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 16);
        META = new C21247717yi(C0A6W.class, c21247617yh, arrayList, vSShowChatMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0A6W decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A6X.LIZ(flexDataNode);
    }
}
