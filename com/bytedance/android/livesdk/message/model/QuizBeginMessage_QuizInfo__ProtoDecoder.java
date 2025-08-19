package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2429809Xh;
import X.C2429909Xi;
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
public final class QuizBeginMessage_QuizInfo__ProtoDecoder implements IProtoDecoder<C2429909Xi> {
    public static final C2429809Xh Companion;
    public static final InterfaceC21248117ym<C2429909Xi> META;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_startTime;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2429809Xh c2429809Xh = new C2429809Xh();
        Companion = c2429809Xh;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        meta_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, C260390A2g.LIZJ, null);
        meta_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("startTime", 3, c0a2z, null);
        meta_startTime = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("duration", 4, c0a2z, null);
        meta_duration = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("status", 5, c0a2z, null);
        meta_status = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk, c21247917yk2, c21247917yk5};
        QuizBeginMessage_QuizInfo__ProtoDecoder$Companion$META$1 quizBeginMessage_QuizInfo__ProtoDecoder$Companion$META$1 = new QuizBeginMessage_QuizInfo__ProtoDecoder$Companion$META$1(c2429809Xh);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AllQuizInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C2429909Xi.class, c21247617yh, arrayList, quizBeginMessage_QuizInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2429909Xi decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2429809Xh.LIZ(flexDataNode);
    }
}
