package com.bytedance.android.livesdk.message.model;

import X.C0A20;
import X.C0A2Z;
import X.C1607280rop;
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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ChatMessage__ProtoDecoder implements IProtoDecoder<ChatMessage> {
    public static final C0A20 Companion;
    public static final InterfaceC21248117ym<ChatMessage> META;
    public static final InterfaceC21252217zR meta_agree_msg_id;
    public static final InterfaceC21252217zR meta_background_image_v2;
    public static final InterfaceC21252217zR meta_chat_by;
    public static final InterfaceC21252217zR meta_chat_tags;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_event_time;
    public static final InterfaceC21252217zR meta_from_intercom;
    public static final InterfaceC21252217zR meta_full_screen_text_color;
    public static final InterfaceC21252217zR meta_gift_image;
    public static final InterfaceC21252217zR meta_individual_chat_priority;
    public static final InterfaceC21252217zR meta_intercom_hide_user_card;
    public static final InterfaceC21252217zR meta_landscape_area_common;
    public static final InterfaceC21252217zR meta_priority_level;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_rtf_content_v2;
    public static final InterfaceC21252217zR meta_send_review;
    public static final InterfaceC21252217zR meta_user;
    public static final InterfaceC21252217zR meta_visible_to_sender;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C0A20 c0a20 = new C0A20();
        Companion = c0a20;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, c260390A2g, null);
        meta_content = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1374));
        meta_user = c21247917yk2;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("visible_to_sender", 4, c260360A2d, null);
        meta_visible_to_sender = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("background_image_v2", 7, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1368));
        meta_background_image_v2 = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("full_screen_text_color", 6, c260390A2g, null);
        meta_full_screen_text_color = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("public_area_common", 9, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(1372));
        meta_public_area_common = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("gift_image", 10, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1370));
        meta_gift_image = c21247917yk7;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("agree_msg_id", 11, c0a2z, null);
        meta_agree_msg_id = c21247917yk8;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk9 = new C21247917yk("priority_level", 12, c260330A2a, null);
        meta_priority_level = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("landscape_area_common", 13, new C21247617yh("webcast.im.LandscapeAreaCommon"), AFLambdaS301S0000000_5.get$arr$(1371));
        meta_landscape_area_common = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("event_time", 15, c0a2z, null);
        meta_event_time = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("send_review", 16, c260360A2d, null);
        meta_send_review = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("chat_tags", 19, new C1607280rop(c260330A2a), null);
        meta_chat_tags = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("individual_chat_priority", 21, c260330A2a, null);
        meta_individual_chat_priority = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("from_intercom", 17, c260360A2d, null);
        meta_from_intercom = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("intercom_hide_user_card", 18, c260360A2d, null);
        meta_intercom_hide_user_card = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("chat_by", 20, c0a2z, null);
        meta_chat_by = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("rtf_content_v2", 41, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1373));
        meta_rtf_content_v2 = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1369));
        meta_common = c21247917yk19;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk9, c21247917yk, c21247917yk6, c21247917yk13, c21247917yk18, c21247917yk7, c21247917yk10, c21247917yk17, c21247917yk19, c21247917yk14, c21247917yk15, c21247917yk2, c21247917yk12, c21247917yk16, c21247917yk11, c21247917yk3, c21247917yk8};
        ChatMessage__ProtoDecoder$Companion$META$1 chatMessage__ProtoDecoder$Companion$META$1 = new ChatMessage__ProtoDecoder$Companion$META$1(c0a20);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ChatMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 19);
        META = new C21247817yj(ChatMessage.class, c21247617yh, arrayList, arrayList2, chatMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ChatMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A20.LIZ(flexDataNode);
    }
}
