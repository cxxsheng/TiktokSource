package com.bytedance.android.livesdk.wrds.syncdata.highlight;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2497409jl;
import X.C2497509jm;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class HighlightItem_HighlightDataVideo__ProtoDecoder implements IProtoDecoder<C2497509jm> {
    public static final C2497409jl Companion;
    public static final InterfaceC21248117ym<C2497509jm> META;
    public static final InterfaceC21252217zR meta_item_id;
    public static final InterfaceC21252217zR meta_item_type;
    public static final InterfaceC21252217zR meta_msg_id;
    public static final InterfaceC21252217zR meta_nick_name;
    public static final InterfaceC21252217zR meta_pin_common;
    public static final InterfaceC21252217zR meta_role;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_url;
    public static final InterfaceC21252217zR meta_video_pin_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2497409jl c2497409jl = new C2497409jl();
        Companion = c2497409jl;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 1, c260390A2g, null);
        meta_scene = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("video_pin_id", 2, c0a2z, null);
        meta_video_pin_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("url", 3, c260390A2g, null);
        meta_url = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("item_id", 4, c0a2z, null);
        meta_item_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("item_type", 5, c0a2z, null);
        meta_item_type = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk(MiPushMessage.KEY_TITLE, 6, c260390A2g, null);
        meta_title = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("nick_name", 7, c260390A2g, null);
        meta_nick_name = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("msg_id", 8, c0a2z, null);
        meta_msg_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("role", 9, c0a2z, null);
        meta_role = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("pin_common", 255, new C21247617yh("webcast.im.PinCommon"), AFLambdaS301S0000000_5.get$arr$(2383));
        meta_pin_common = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk9, c21247917yk4, c21247917yk5, c21247917yk10, c21247917yk7, c21247917yk6, c21247917yk8, c21247917yk3, c21247917yk};
        HighlightItem_HighlightDataVideo__ProtoDecoder$Companion$META$1 highlightItem_HighlightDataVideo__ProtoDecoder$Companion$META$1 = new HighlightItem_HighlightDataVideo__ProtoDecoder$Companion$META$1(c2497409jl);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.HighlightDataVideo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(C2497509jm.class, c21247617yh, arrayList, highlightItem_HighlightDataVideo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2497509jm decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2497409jl.LIZ(flexDataNode);
    }
}
