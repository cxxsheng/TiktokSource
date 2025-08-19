package com.bytedance.android.livesdk.message.model;

import X.C09WG;
import X.C09WH;
import X.C1607280rop;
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
public final class QuizChangeMessage__ProtoDecoder implements IProtoDecoder<C09WH> {
    public static final C09WG Companion;
    public static final InterfaceC21248117ym<C09WH> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_quiz_change_data;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09WG c09wg = new C09WG();
        Companion = c09wg;
        C21247917yk c21247917yk = new C21247917yk("quiz_change_data", 2, new C1607280rop(new C21247617yh("webcast.im.QuizChangeData")), AFLambdaS301S0000000_5.get$arr$(2073));
        meta_quiz_change_data = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2072));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        QuizChangeMessage__ProtoDecoder$Companion$META$1 quizChangeMessage__ProtoDecoder$Companion$META$1 = new QuizChangeMessage__ProtoDecoder$Companion$META$1(c09wg);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.QuizChangeMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C09WH.class, c21247617yh, arrayList, quizChangeMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C09WH decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09WG.LIZ(flexDataNode);
    }
}
