package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2500109kC;
import X.C2500209kD;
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
public final class SocialMessage__ProtoDecoder implements IProtoDecoder<C2500209kD> {
    public static final C2500109kC Companion;
    public static final InterfaceC21248117ym<C2500209kD> META;
    public static final InterfaceC21252217zR meta_action;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_share_target;
    public static final InterfaceC21252217zR meta_share_total_count;
    public static final InterfaceC21252217zR meta_share_type;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2500109kC c2500109kC = new C2500109kC();
        Companion = c2500109kC;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("action", 4, c0a2z, null);
        meta_action = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(2197));
        meta_user = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("share_target", 5, C260390A2g.LIZJ, null);
        meta_share_target = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("share_type", 3, c0a2z, null);
        meta_share_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("public_area_common", 7, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(2196));
        meta_public_area_common = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("share_total_count", 8, c0a2z, null);
        meta_share_total_count = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2195));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk4, c21247917yk7, c21247917yk, c21247917yk3, c21247917yk2, c21247917yk5};
        SocialMessage__ProtoDecoder$Companion$META$1 socialMessage__ProtoDecoder$Companion$META$1 = new SocialMessage__ProtoDecoder$Companion$META$1(c2500109kC);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.SocialMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(C2500209kD.class, c21247617yh, arrayList, socialMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2500209kD decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2500109kC.LIZ(flexDataNode);
    }
}
