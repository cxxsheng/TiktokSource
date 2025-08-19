package com.bytedance.android.livesdk.wrds.syncdata.highlight;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2496809jf;
import X.C2496909jg;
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
public final class HighlightItem_HighlightDataComment__ProtoDecoder implements IProtoDecoder<C2496909jg> {
    public static final C2496809jf Companion;
    public static final InterfaceC21248117ym<C2496909jg> META;
    public static final InterfaceC21252217zR meta_chat_id;
    public static final InterfaceC21252217zR meta_commenter_id;
    public static final InterfaceC21252217zR meta_commenter_open_id;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_msg_id;
    public static final InterfaceC21252217zR meta_nick_name;
    public static final InterfaceC21252217zR meta_pin_common;
    public static final InterfaceC21252217zR meta_pre_id;
    public static final InterfaceC21252217zR meta_scene;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2496809jf c2496809jf = new C2496809jf();
        Companion = c2496809jf;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 1, c260390A2g, null);
        meta_scene = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("chat_id", 2, c0a2z, null);
        meta_chat_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, c260390A2g, null);
        meta_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("nick_name", 4, c260390A2g, null);
        meta_nick_name = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("commenter_id", 5, c0a2z, null);
        meta_commenter_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("commenter_open_id", 5000, c260390A2g, null);
        meta_commenter_open_id = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("msg_id", 6, c0a2z, null);
        meta_msg_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("pre_id", 7, c0a2z, null);
        meta_pre_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("pin_common", 255, new C21247617yh("webcast.im.PinCommon"), AFLambdaS301S0000000_5.get$arr$(2378));
        meta_pin_common = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk8, c21247917yk9, c21247917yk4, c21247917yk6, c21247917yk7, c21247917yk3, c21247917yk, c21247917yk2};
        HighlightItem_HighlightDataComment__ProtoDecoder$Companion$META$1 highlightItem_HighlightDataComment__ProtoDecoder$Companion$META$1 = new HighlightItem_HighlightDataComment__ProtoDecoder$Companion$META$1(c2496809jf);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.HighlightDataComment");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(C2496909jg.class, c21247617yh, arrayList, highlightItem_HighlightDataComment__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2496909jg decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2496809jf.LIZ(flexDataNode);
    }
}
