package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2445409bN;
import X.C2445509bO;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class QuizAnchorStatusMessage_AnchorHistoryItem__ProtoDecoder implements IProtoDecoder<C2445509bO> {
    public static final C2445409bN Companion;
    public static final InterfaceC21248117ym<C2445509bO> META;
    public static final InterfaceC21252217zR meta_countdown_time;
    public static final InterfaceC21252217zR meta_create_time;
    public static final InterfaceC21252217zR meta_fail_reason;
    public static final InterfaceC21252217zR meta_options;
    public static final InterfaceC21252217zR meta_quiz_id;
    public static final InterfaceC21252217zR meta_quiz_status;
    public static final InterfaceC21252217zR meta_quiz_title;
    public static final InterfaceC21252217zR meta_template_id;
    public static final InterfaceC21252217zR meta_win_option;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2445409bN c2445409bN = new C2445409bN();
        Companion = c2445409bN;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("quiz_id", 1, c260390A2g, null);
        meta_quiz_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("quiz_title", 2, c260390A2g, null);
        meta_quiz_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("options", 3, c260390A2g, null);
        meta_options = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("quiz_status", 4, C260330A2a.LIZJ, null);
        meta_quiz_status = c21247917yk4;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("countdown_time", 5, c0a2z, null);
        meta_countdown_time = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("win_option", 6, c0a2z, null);
        meta_win_option = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("template_id", 7, c260390A2g, null);
        meta_template_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("fail_reason", 8, c260390A2g, null);
        meta_fail_reason = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("create_time", 9, c0a2z, null);
        meta_create_time = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk9, c21247917yk3, c21247917yk6, c21247917yk7, c21247917yk2, c21247917yk8, c21247917yk4};
        QuizAnchorStatusMessage_AnchorHistoryItem__ProtoDecoder$Companion$META$1 quizAnchorStatusMessage_AnchorHistoryItem__ProtoDecoder$Companion$META$1 = new QuizAnchorStatusMessage_AnchorHistoryItem__ProtoDecoder$Companion$META$1(c2445409bN);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AnchorHistoryItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(C2445509bO.class, c21247617yh, arrayList, quizAnchorStatusMessage_AnchorHistoryItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2445509bO decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2445409bN.LIZ(flexDataNode);
    }
}
