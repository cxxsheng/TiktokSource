package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2429609Xf;
import X.C2429709Xg;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class QuizBeginMessage__ProtoDecoder implements IProtoDecoder<C2429709Xg> {
    public static final C2429609Xf Companion;
    public static final InterfaceC21248117ym<C2429709Xg> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_quizID;
    public static final InterfaceC21252217zR meta_quizInfos;
    public static final InterfaceC21252217zR meta_status;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2429609Xf c2429609Xf = new C2429609Xf();
        Companion = c2429609Xf;
        C21247917yk c21247917yk = new C21247917yk("quizInfos", 4, new C1607280rop(new C21247617yh("webcast.im.AllQuizInfo")), AFLambdaS301S0000000_5.get$arr$(2070));
        meta_quizInfos = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("quizID", 2, C0A2Z.LIZJ, null);
        meta_quizID = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("status", 3, C260330A2a.LIZJ, null);
        meta_status = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2069));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk2, c21247917yk3};
        QuizBeginMessage__ProtoDecoder$Companion$META$1 quizBeginMessage__ProtoDecoder$Companion$META$1 = new QuizBeginMessage__ProtoDecoder$Companion$META$1(c2429609Xf);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.QuizBeginMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C2429709Xg.class, c21247617yh, arrayList, quizBeginMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2429709Xg decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2429609Xf.LIZ(flexDataNode);
    }
}
