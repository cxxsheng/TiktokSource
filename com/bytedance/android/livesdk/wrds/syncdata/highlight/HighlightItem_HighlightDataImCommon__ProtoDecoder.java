package com.bytedance.android.livesdk.wrds.syncdata.highlight;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2426009Vv;
import X.C2426109Vw;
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
public final class HighlightItem_HighlightDataImCommon__ProtoDecoder implements IProtoDecoder<C2426109Vw> {
    public static final C2426009Vv Companion;
    public static final InterfaceC21248117ym<C2426109Vw> META;
    public static final InterfaceC21252217zR meta_display_text;
    public static final InterfaceC21252217zR meta_msg_id;
    public static final InterfaceC21252217zR meta_picture_text_style;
    public static final InterfaceC21252217zR meta_pin_common;
    public static final InterfaceC21252217zR meta_pin_id;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2426009Vv c2426009Vv = new C2426009Vv();
        Companion = c2426009Vv;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 1, c260390A2g, null);
        meta_scene = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("pin_id", 2, c0a2z, null);
        meta_pin_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("msg_id", 3, c0a2z, null);
        meta_msg_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_TITLE, 4, c260390A2g, null);
        meta_title = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("display_text", 5, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2379));
        meta_display_text = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("pin_common", 255, new C21247617yh("webcast.im.PinCommon"), AFLambdaS301S0000000_5.get$arr$(2381));
        meta_pin_common = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("picture_text_style", 100, new C21247617yh("webcast.im.PictureTextStyle"), AFLambdaS301S0000000_5.get$arr$(2380));
        meta_picture_text_style = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk7, c21247917yk5, c21247917yk};
        HighlightItem_HighlightDataImCommon__ProtoDecoder$Companion$META$1 highlightItem_HighlightDataImCommon__ProtoDecoder$Companion$META$1 = new HighlightItem_HighlightDataImCommon__ProtoDecoder$Companion$META$1(c2426009Vv);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.HighlightDataImCommon");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(C2426109Vw.class, c21247617yh, arrayList, highlightItem_HighlightDataImCommon__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2426109Vw decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2426009Vv.LIZ(flexDataNode);
    }
}
