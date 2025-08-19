package com.bytedance.android.livesdk.wrds.syncdata.highlight;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2497209jj;
import X.C2497309jk;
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
public final class HighlightItem_HighlightDataAnswer__ProtoDecoder implements IProtoDecoder<C2497309jk> {
    public static final C2497209jj Companion;
    public static final InterfaceC21248117ym<C2497309jk> META;
    public static final InterfaceC21252217zR meta_anchor_id;
    public static final InterfaceC21252217zR meta_answer;
    public static final InterfaceC21252217zR meta_answer_id;
    public static final InterfaceC21252217zR meta_answer_msg_id;
    public static final InterfaceC21252217zR meta_answer_open_id;
    public static final InterfaceC21252217zR meta_audience_number;
    public static final InterfaceC21252217zR meta_audience_number_str;
    public static final InterfaceC21252217zR meta_commenter_id;
    public static final InterfaceC21252217zR meta_commenter_open_id;
    public static final InterfaceC21252217zR meta_nick_name;
    public static final InterfaceC21252217zR meta_pin_common;
    public static final InterfaceC21252217zR meta_question;
    public static final InterfaceC21252217zR meta_question_msg_id;
    public static final InterfaceC21252217zR meta_scene;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2497209jj c2497209jj = new C2497209jj();
        Companion = c2497209jj;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 1, c260390A2g, null);
        meta_scene = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("answer_id", 2, c0a2z, null);
        meta_answer_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("question", 3, c260390A2g, null);
        meta_question = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("answer", 4, c260390A2g, null);
        meta_answer = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("audience_number", 5, c0a2z, null);
        meta_audience_number = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("audience_number_str", 6, c260390A2g, null);
        meta_audience_number_str = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("nick_name", 7, c260390A2g, null);
        meta_nick_name = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("anchor_id", 8, c0a2z, null);
        meta_anchor_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("commenter_id", 9, c0a2z, null);
        meta_commenter_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("question_msg_id", 10, c0a2z, null);
        meta_question_msg_id = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("answer_msg_id", 11, c0a2z, null);
        meta_answer_msg_id = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("pin_common", 255, new C21247617yh("webcast.im.PinCommon"), AFLambdaS301S0000000_5.get$arr$(2377));
        meta_pin_common = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("answer_open_id", 5001, c260390A2g, null);
        meta_answer_open_id = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("commenter_open_id", 5002, c260390A2g, null);
        meta_commenter_open_id = c21247917yk14;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk8, c21247917yk13, c21247917yk10, c21247917yk2, c21247917yk, c21247917yk5, c21247917yk11, c21247917yk9, c21247917yk4, c21247917yk12, c21247917yk7, c21247917yk14, c21247917yk6};
        HighlightItem_HighlightDataAnswer__ProtoDecoder$Companion$META$1 highlightItem_HighlightDataAnswer__ProtoDecoder$Companion$META$1 = new HighlightItem_HighlightDataAnswer__ProtoDecoder$Companion$META$1(c2497209jj);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.HighlightDataAnswer");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 14);
        META = new C21247717yi(C2497309jk.class, c21247617yh, arrayList, highlightItem_HighlightDataAnswer__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2497309jk decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2497209jj.LIZ(flexDataNode);
    }
}
