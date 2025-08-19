package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2445209bL;
import X.C2445309bM;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class QuizAudienceStatusMessage_Quiz__ProtoDecoder implements IProtoDecoder<C2445309bM> {
    public static final C2445209bL Companion;
    public static final InterfaceC21248117ym<C2445309bM> META;
    public static final InterfaceC21252217zR meta_absolute_end_time;
    public static final InterfaceC21252217zR meta_bet_option;
    public static final InterfaceC21252217zR meta_countdown_time;
    public static final InterfaceC21252217zR meta_gain;
    public static final InterfaceC21252217zR meta_options;
    public static final InterfaceC21252217zR meta_quiz_id;
    public static final InterfaceC21252217zR meta_quiz_status;
    public static final InterfaceC21252217zR meta_template_id;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_win_option;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2445209bL c2445209bL = new C2445209bL();
        Companion = c2445209bL;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("quiz_id", 1, c260390A2g, null);
        meta_quiz_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        meta_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("options", 3, c260390A2g, null);
        meta_options = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("quiz_status", 4, C260330A2a.LIZJ, null);
        meta_quiz_status = c21247917yk4;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("countdown_time", 5, c0a2z, null);
        meta_countdown_time = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("win_option", 6, c0a2z, null);
        meta_win_option = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("bet_option", 7, c0a2z, null);
        meta_bet_option = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("gain", 8, c260390A2g, null);
        meta_gain = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("template_id", 9, c260390A2g, null);
        meta_template_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("absolute_end_time", 10, c0a2z, null);
        meta_absolute_end_time = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk3, c21247917yk6, c21247917yk10, c21247917yk9, c21247917yk2, c21247917yk7, c21247917yk4, c21247917yk8};
        QuizAudienceStatusMessage_Quiz__ProtoDecoder$Companion$META$1 quizAudienceStatusMessage_Quiz__ProtoDecoder$Companion$META$1 = new QuizAudienceStatusMessage_Quiz__ProtoDecoder$Companion$META$1(c2445209bL);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Quiz");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(C2445309bM.class, c21247617yh, arrayList, quizAudienceStatusMessage_Quiz__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2445309bM decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2445209bL.LIZ(flexDataNode);
    }
}
