package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2488309iI;
import X.C2488409iJ;
import X.C260360A2d;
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
public final class RecommendUserMessage__ProtoDecoder implements IProtoDecoder<C2488309iI> {
    public static final C2488409iJ Companion;
    public static final InterfaceC21248117ym<C2488309iI> META;
    public static final InterfaceC21252217zR meta_alive_ids;
    public static final InterfaceC21252217zR meta_alive_scene;
    public static final InterfaceC21252217zR meta_check_alive;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_display_time;
    public static final InterfaceC21252217zR meta_img_horizontal;
    public static final InterfaceC21252217zR meta_img_vertical;
    public static final InterfaceC21252217zR meta_list_title;
    public static final InterfaceC21252217zR meta_max_push_delay_time;
    public static final InterfaceC21252217zR meta_users;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2488409iJ c2488409iJ = new C2488409iJ();
        Companion = c2488409iJ;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("alive_scene", 5000, c260390A2g, null);
        meta_alive_scene = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("alive_ids", 5001, c260390A2g, null);
        meta_alive_ids = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("list_title", 2, c260390A2g, null);
        meta_list_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("img_vertical", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2098));
        meta_img_vertical = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("img_horizontal", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2097));
        meta_img_horizontal = c21247917yk5;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("display_time", 6, c0a2z, null);
        meta_display_time = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("check_alive", 8, C260360A2d.LIZJ, null);
        meta_check_alive = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("users", 3, new C1607280rop(new C21247617yh("webcast.im.RcmdUser")), AFLambdaS301S0000000_5.get$arr$(2099));
        meta_users = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("max_push_delay_time", 7, c0a2z, null);
        meta_max_push_delay_time = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2096));
        meta_common = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk10, c21247917yk2, c21247917yk9, c21247917yk4, c21247917yk6, c21247917yk7, c21247917yk, c21247917yk5, c21247917yk8};
        RecommendUserMessage__ProtoDecoder$Companion$META$1 recommendUserMessage__ProtoDecoder$Companion$META$1 = new RecommendUserMessage__ProtoDecoder$Companion$META$1(c2488409iJ);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RecommendUsersMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(C2488309iI.class, c21247617yh, arrayList, recommendUserMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2488309iI decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2488409iJ.LIZ(flexDataNode);
    }
}
