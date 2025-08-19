package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2487809iD;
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
public final class LinkerContributeMessage__ProtoDecoder implements IProtoDecoder<LinkerContributeMessage> {
    public static final C2487809iD Companion;
    public static final InterfaceC21248117ym<LinkerContributeMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_micro_time_stamp;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_quick_interact;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_total_score;
    public static final InterfaceC21252217zR meta_total_score_real_str;
    public static final InterfaceC21252217zR meta_total_score_str;
    public static final InterfaceC21252217zR meta_user_contribute_list;
    public static final InterfaceC21252217zR meta_user_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2487809iD c2487809iD = new C2487809iD();
        Companion = c2487809iD;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("open_id", 5000, c260390A2g, null);
        meta_open_id = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(Scene.SCENE_SERVICE, 6, c0a2z, null);
        meta_scene = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user_id", 2, c0a2z, null);
        meta_user_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("total_score", 3, c0a2z, null);
        meta_total_score = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("micro_time_stamp", 5, c0a2z, null);
        meta_micro_time_stamp = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("user_contribute_list", 4, new C1607280rop(new C21247617yh("webcast.im.UserContribute")), AFLambdaS301S0000000_5.get$arr$(1821));
        meta_user_contribute_list = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("total_score_real_str", 7, c260390A2g, null);
        meta_total_score_real_str = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("total_score_str", 8, c260390A2g, null);
        meta_total_score_str = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("quick_interact", 9, new C21247617yh("webcast.data.LinkmicQuickInteract"), AFLambdaS301S0000000_5.get$arr$(1820));
        meta_quick_interact = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1819));
        meta_common = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk10, c21247917yk, c21247917yk3, c21247917yk7, c21247917yk8, c21247917yk4, c21247917yk5, c21247917yk6, c21247917yk2};
        LinkerContributeMessage__ProtoDecoder$Companion$META$1 linkerContributeMessage__ProtoDecoder$Companion$META$1 = new LinkerContributeMessage__ProtoDecoder$Companion$META$1(c2487809iD);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerContributeMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247817yj(LinkerContributeMessage.class, c21247617yh, arrayList, arrayList2, linkerContributeMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkerContributeMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2487809iD.LIZ(flexDataNode);
    }
}
