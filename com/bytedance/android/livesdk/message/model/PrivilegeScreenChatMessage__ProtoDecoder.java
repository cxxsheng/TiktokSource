package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2536309q2;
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
public final class PrivilegeScreenChatMessage__ProtoDecoder implements IProtoDecoder<PrivilegeScreenChatMessage> {
    public static final C2536309q2 Companion;
    public static final InterfaceC21248117ym<PrivilegeScreenChatMessage> META;
    public static final InterfaceC21252217zR meta_activity_danmu_background;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_rtf_content_v2;
    public static final InterfaceC21252217zR meta_style;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2536309q2 c2536309q2 = new C2536309q2();
        Companion = c2536309q2;
        C21247917yk c21247917yk = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(2040));
        meta_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, C260390A2g.LIZJ, null);
        meta_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("public_area_common", 4, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(2038));
        meta_public_area_common = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("style", 5, c0a2z, null);
        meta_style = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("activity_danmu_background", 6, c0a2z, null);
        meta_activity_danmu_background = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("rtf_content_v2", 8, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2039));
        meta_rtf_content_v2 = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2037));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk7, c21247917yk4, c21247917yk, c21247917yk5, c21247917yk2, c21247917yk3};
        PrivilegeScreenChatMessage__ProtoDecoder$Companion$META$1 privilegeScreenChatMessage__ProtoDecoder$Companion$META$1 = new PrivilegeScreenChatMessage__ProtoDecoder$Companion$META$1(c2536309q2);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PrivilegeScreenChatMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(PrivilegeScreenChatMessage.class, c21247617yh, arrayList, arrayList2, privilegeScreenChatMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PrivilegeScreenChatMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2536309q2.LIZ(flexDataNode);
    }
}
