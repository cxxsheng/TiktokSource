package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2449009bx;
import X.C2449109by;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class QuizResult__ProtoDecoder implements IProtoDecoder<C2449109by> {
    public static final C2449009bx Companion;
    public static final InterfaceC21248117ym<C2449109by> META;
    public static final InterfaceC21252217zR meta_gain;
    public static final InterfaceC21252217zR meta_result;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2449009bx c2449009bx = new C2449009bx();
        Companion = c2449009bx;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 1, C260390A2g.LIZJ, null);
        meta_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("result", 2, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2077));
        meta_result = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("gain", 3, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2076));
        meta_gain = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        QuizResult__ProtoDecoder$Companion$META$1 quizResult__ProtoDecoder$Companion$META$1 = new QuizResult__ProtoDecoder$Companion$META$1(c2449009bx);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.QuizResult");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2449109by.class, c21247617yh, arrayList, quizResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2449109by decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2449009bx.LIZ(flexDataNode);
    }
}
