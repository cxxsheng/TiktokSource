package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C259870A0g;
import X.C259880A0h;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LikeMessage__ProtoDecoder implements IProtoDecoder<C259880A0h> {
    public static final C259870A0g Companion;
    public static final InterfaceC21248117ym<C259880A0h> META;
    public static final InterfaceC21252217zR meta_color;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_count;
    public static final InterfaceC21252217zR meta_display_control_info;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_linkmic_guest_uid;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_total;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C259870A0g c259870A0g = new C259870A0g();
        Companion = c259870A0g;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("total", 3, c0a2z, null);
        meta_total = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("count", 2, c0a2z, null);
        meta_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("display_control_info", 8, new C21247617yh("webcast.im.DisplayControlInfo"), AFLambdaS301S0000000_5.get$arr$(1649));
        meta_display_control_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("linkmic_guest_uid", 9, c0a2z, null);
        meta_linkmic_guest_uid = c21247917yk4;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk(Scene.SCENE_SERVICE, 10, c260390A2g, null);
        meta_scene = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("public_area_common", 12, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(1650));
        meta_public_area_common = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("color", 4, c0a2z, null);
        meta_color = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("user", 5, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1651));
        meta_user = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("icon", 6, c260390A2g, null);
        meta_icon = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1648));
        meta_common = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk7, c21247917yk10, c21247917yk2, c21247917yk9, c21247917yk8, c21247917yk6, c21247917yk3, c21247917yk5};
        LikeMessage__ProtoDecoder$Companion$META$1 likeMessage__ProtoDecoder$Companion$META$1 = new LikeMessage__ProtoDecoder$Companion$META$1(c259870A0g);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LikeMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(C259880A0h.class, c21247617yh, arrayList, likeMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C259880A0h decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C259870A0g.LIZ(flexDataNode);
    }
}
