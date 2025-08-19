package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2435209Zj;
import X.C2435309Zk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class QuizStartMessage__ProtoDecoder implements IProtoDecoder<C2435309Zk> {
    public static final C2435209Zj Companion;
    public static final InterfaceC21248117ym<C2435309Zk> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_display_text;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2435209Zj c2435209Zj = new C2435209Zj();
        Companion = c2435209Zj;
        C21247917yk c21247917yk = new C21247917yk("display_text", 2, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2079));
        meta_display_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2078));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        QuizStartMessage__ProtoDecoder$Companion$META$1 quizStartMessage__ProtoDecoder$Companion$META$1 = new QuizStartMessage__ProtoDecoder$Companion$META$1(c2435209Zj);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.QuizStartMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C2435309Zk.class, c21247617yh, arrayList, quizStartMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2435309Zk decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2435209Zj.LIZ(flexDataNode);
    }
}
