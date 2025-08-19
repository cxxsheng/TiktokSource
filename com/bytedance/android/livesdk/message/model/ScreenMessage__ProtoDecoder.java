package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2582909xY;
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
public final class ScreenMessage__ProtoDecoder implements IProtoDecoder<ScreenMessage> {
    public static final C2582909xY Companion;
    public static final InterfaceC21248117ym<ScreenMessage> META;
    public static final InterfaceC21252217zR meta_background_image_v2;
    public static final InterfaceC21252217zR meta_chat_identity_info;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_content_ext;
    public static final InterfaceC21252217zR meta_effect_v2;
    public static final InterfaceC21252217zR meta_event_time;
    public static final InterfaceC21252217zR meta_official_comment_config;
    public static final InterfaceC21252217zR meta_priority;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_public_area_does_not_display;
    public static final InterfaceC21252217zR meta_rtf_content_v2;
    public static final InterfaceC21252217zR meta_screen_chat_type;
    public static final InterfaceC21252217zR meta_send_review;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2582909xY c2582909xY = new C2582909xY();
        Companion = c2582909xY;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 4, C260390A2g.LIZJ, null);
        meta_content = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(2176));
        meta_user = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("screen_chat_type", 3, c0a2z, null);
        meta_screen_chat_type = c21247917yk3;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("public_area_does_not_display", 31, c260360A2d, null);
        meta_public_area_does_not_display = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("priority", 5, c0a2z, null);
        meta_priority = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("effect_v2", 8, new C21247617yh("webcast.im.ScreenChatMessage.Effect"), AFLambdaS301S0000000_5.get$arr$(2172));
        meta_effect_v2 = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("background_image_v2", 9, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2168));
        meta_background_image_v2 = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("public_area_common", 10, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(2174));
        meta_public_area_common = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("official_comment_config", 11, new C21247617yh("webcast.im.ScreenChatMessage.OfficialCommentConfig"), AFLambdaS301S0000000_5.get$arr$(2173));
        meta_official_comment_config = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("content_ext", 33, new C21247617yh("webcast.im.ScreenChatMessageContentExt"), AFLambdaS301S0000000_5.get$arr$(2171));
        meta_content_ext = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("event_time", 12, c0a2z, null);
        meta_event_time = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("send_review", 13, c260360A2d, null);
        meta_send_review = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("rtf_content_v2", 32, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2175));
        meta_rtf_content_v2 = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("chat_identity_info", 14, new C21247617yh("webcast.data.ChatIdentity"), AFLambdaS301S0000000_5.get$arr$(2169));
        meta_chat_identity_info = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2170));
        meta_common = c21247917yk15;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk7, c21247917yk14, c21247917yk10, c21247917yk5, c21247917yk9, c21247917yk3, c21247917yk, c21247917yk8, c21247917yk13, c21247917yk15, c21247917yk6, c21247917yk2, c21247917yk12, c21247917yk11};
        ScreenMessage__ProtoDecoder$Companion$META$1 screenMessage__ProtoDecoder$Companion$META$1 = new ScreenMessage__ProtoDecoder$Companion$META$1(c2582909xY);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ScreenChatMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 15);
        META = new C21247817yj(ScreenMessage.class, c21247617yh, arrayList, arrayList2, screenMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ScreenMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2582909xY.LIZ(flexDataNode);
    }
}
