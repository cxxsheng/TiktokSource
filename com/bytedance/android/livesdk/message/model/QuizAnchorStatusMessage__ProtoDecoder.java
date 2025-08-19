package com.bytedance.android.livesdk.message.model;

import X.C09W0;
import X.C09W1;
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
public final class QuizAnchorStatusMessage__ProtoDecoder implements IProtoDecoder<C09W1> {
    public static final C09W0 Companion;
    public static final InterfaceC21248117ym<C09W1> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_items;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09W0 c09w0 = new C09W0();
        Companion = c09w0;
        C21247917yk c21247917yk = new C21247917yk("items", 2, new C1607280rop(new C21247617yh("webcast.data.AnchorHistoryItem")), AFLambdaS301S0000000_5.get$arr$(2066));
        meta_items = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2065));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        QuizAnchorStatusMessage__ProtoDecoder$Companion$META$1 quizAnchorStatusMessage__ProtoDecoder$Companion$META$1 = new QuizAnchorStatusMessage__ProtoDecoder$Companion$META$1(c09w0);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.QuizAnchorStatusMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C09W1.class, c21247617yh, arrayList, quizAnchorStatusMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C09W1 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09W0.LIZ(flexDataNode);
    }
}
