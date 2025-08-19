package com.bytedance.android.livesdk.message.model;

import X.C09WN;
import X.C09WO;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class QuizResultMessage__ProtoDecoder implements IProtoDecoder<C09WO> {
    public static final C09WN Companion;
    public static final InterfaceC21248117ym<C09WO> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_quiz_result;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09WN c09wn = new C09WN();
        Companion = c09wn;
        C21247917yk c21247917yk = new C21247917yk("quiz_result", 3, new C21247617yh("webcast.im.QuizResult"), AFLambdaS301S0000000_5.get$arr$(2075));
        meta_quiz_result = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2074));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        QuizResultMessage__ProtoDecoder$Companion$META$1 quizResultMessage__ProtoDecoder$Companion$META$1 = new QuizResultMessage__ProtoDecoder$Companion$META$1(c09wn);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.QuizResultMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C09WO.class, c21247617yh, arrayList, quizResultMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C09WO decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09WN.LIZ(flexDataNode);
    }
}
