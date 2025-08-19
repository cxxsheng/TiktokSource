package com.bytedance.android.livesdk.message.model;

import X.C09WI;
import X.C09WJ;
import X.C0A2Z;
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
public final class QuizChangeData__ProtoDecoder implements IProtoDecoder<C09WJ> {
    public static final C09WI Companion;
    public static final InterfaceC21248117ym<C09WJ> META;
    public static final InterfaceC21252217zR meta_options;
    public static final InterfaceC21252217zR meta_quiz_id;
    public static final InterfaceC21252217zR meta_status;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09WI c09wi = new C09WI();
        Companion = c09wi;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("quiz_id", 1, c0a2z, null);
        meta_quiz_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("status", 2, c0a2z, null);
        meta_status = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("options", 4, new C1607280rop(new C21247617yh("webcast.data.BetOption")), AFLambdaS301S0000000_5.get$arr$(2071));
        meta_options = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        QuizChangeData__ProtoDecoder$Companion$META$1 quizChangeData__ProtoDecoder$Companion$META$1 = new QuizChangeData__ProtoDecoder$Companion$META$1(c09wi);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.QuizChangeData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C09WJ.class, c21247617yh, arrayList, quizChangeData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C09WJ decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09WI.LIZ(flexDataNode);
    }
}
