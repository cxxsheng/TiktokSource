package com.bytedance.android.livesdk.message.model;

import X.AnonymousClass1821;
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
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class LuckyBoxMessage__ProtoDecoder implements IProtoDecoder<LuckyBoxMessage> {
    public static final AnonymousClass1821 Companion;
    public static final InterfaceC21248117ym<LuckyBoxMessage> META;
    public static final InterfaceC21252217zR meta_activity_id;
    public static final InterfaceC21252217zR meta_biz_extra;
    public static final InterfaceC21252217zR meta_bottom_comment_msg;
    public static final InterfaceC21252217zR meta_box_id;
    public static final InterfaceC21252217zR meta_box_id_str;
    public static final InterfaceC21252217zR meta_box_status;
    public static final InterfaceC21252217zR meta_box_type;
    public static final InterfaceC21252217zR meta_business_type;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_delay_time;
    public static final InterfaceC21252217zR meta_description_list;
    public static final InterfaceC21252217zR meta_diamond_count;
    public static final InterfaceC21252217zR meta_display_duration;
    public static final InterfaceC21252217zR meta_is_risky_owner;
    public static final InterfaceC21252217zR meta_join_frozen_duration;
    public static final InterfaceC21252217zR meta_lucky_icon;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_send_time;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        AnonymousClass1821 anonymousClass1821 = new AnonymousClass1821();
        Companion = anonymousClass1821;
        C21247917yk c21247917yk = new C21247917yk("user", 12, new C21247617yh("webcast.data.User"), AFLambdaS350S0000000_52.get$arr$(152));
        meta_user = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("box_id", 3, c0a2z, null);
        meta_box_id = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("box_id_str", 24, c260390A2g, null);
        meta_box_id_str = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("send_time", 4, c0a2z, null);
        meta_send_time = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("delay_time", 5, c0a2z, null);
        meta_delay_time = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("box_type", 6, c0a2z, null);
        meta_box_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk(MiPushMessage.KEY_TITLE, 7, c260390A2g, null);
        meta_title = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("diamond_count", 2, c0a2z, null);
        meta_diamond_count = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("description_list", 13, new C1607280rop(new C21247617yh("webcast.im.LuckyBoxMessage.ImgText")), AFLambdaS330S0000000_32.get$arr$(415));
        meta_description_list = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("lucky_icon", 14, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(151));
        meta_lucky_icon = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("display_duration", 15, c0a2z, null);
        meta_display_duration = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("box_status", 16, C260330A2a.LIZJ, null);
        meta_box_status = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("business_type", 21, c0a2z, null);
        meta_business_type = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("bottom_comment_msg", 25, new C21247617yh("webcast.im.LuckyBoxMessage.BottomCommentMsg"), AFLambdaS330S0000000_32.get$arr$(413));
        meta_bottom_comment_msg = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("is_risky_owner", 26, C260360A2d.LIZJ, null);
        meta_is_risky_owner = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("activity_id", 27, c260390A2g, null);
        meta_activity_id = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("public_area_common", 29, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(1960));
        meta_public_area_common = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("join_frozen_duration", 30, c0a2z, null);
        meta_join_frozen_duration = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("biz_extra", 31, c260390A2g, null);
        meta_biz_extra = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(414));
        meta_common = c21247917yk20;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk14, c21247917yk10, c21247917yk7, c21247917yk18, c21247917yk17, c21247917yk19, c21247917yk12, c21247917yk4, c21247917yk6, c21247917yk20, c21247917yk9, c21247917yk11, c21247917yk13, c21247917yk16, c21247917yk8, c21247917yk, c21247917yk15, c21247917yk5};
        LuckyBoxMessage__ProtoDecoder$Companion$META$1 luckyBoxMessage__ProtoDecoder$Companion$META$1 = new LuckyBoxMessage__ProtoDecoder$Companion$META$1(anonymousClass1821);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LuckyBoxMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 20);
        META = new C21247817yj(LuckyBoxMessage.class, c21247617yh, arrayList, arrayList2, luckyBoxMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LuckyBoxMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return AnonymousClass1821.LIZ(flexDataNode);
    }
}
