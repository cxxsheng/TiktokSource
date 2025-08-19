package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2498209jt;
import X.C260330A2a;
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
public final class FansclubMessage__ProtoDecoder implements IProtoDecoder<FansclubMessage> {
    public static final C2498209jt Companion;
    public static final InterfaceC21248117ym<FansclubMessage> META;
    public static final InterfaceC21252217zR meta_action;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_left_diamond;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_upgrade_privilege;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2498209jt c2498209jt = new C2498209jt();
        Companion = c2498209jt;
        C21247917yk c21247917yk = new C21247917yk("action", 2, C260330A2a.LIZJ, null);
        meta_action = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, C260390A2g.LIZJ, null);
        meta_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user", 4, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1466));
        meta_user = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("upgrade_privilege", 5, new C21247617yh("webcast.im.FansclubMessage.UpgradePrivilege"), AFLambdaS301S0000000_5.get$arr$(1465));
        meta_upgrade_privilege = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("public_area_common", 6, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(1464));
        meta_public_area_common = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("left_diamond", 7, C0A2Z.LIZJ, null);
        meta_left_diamond = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1463));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk7, c21247917yk, c21247917yk6, c21247917yk3, c21247917yk2, c21247917yk5};
        FansclubMessage__ProtoDecoder$Companion$META$1 fansclubMessage__ProtoDecoder$Companion$META$1 = new FansclubMessage__ProtoDecoder$Companion$META$1(c2498209jt);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.FansclubMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(FansclubMessage.class, c21247617yh, arrayList, arrayList2, fansclubMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public FansclubMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2498209jt.LIZ(flexDataNode);
    }
}
