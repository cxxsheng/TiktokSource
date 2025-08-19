package com.bytedance.android.livesdk.message.model;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2427509Wk;
import X.C2427609Wl;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class IntentRecognitionMessage__ProtoDecoder implements IProtoDecoder<C2427609Wl> {
    public static final C2427509Wk Companion;
    public static final InterfaceC21248117ym<C2427609Wl> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_result;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2427509Wk c2427509Wk = new C2427509Wk();
        Companion = c2427509Wk;
        C21247917yk c21247917yk = new C21247917yk("result", 2, new C1607280rop(new C21247617yh("webcast.im.ContentOpenIntentRecognitionResult")), AFLambdaS301S0000000_5.get$arr$(1577));
        meta_result = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1576));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        IntentRecognitionMessage__ProtoDecoder$Companion$META$1 intentRecognitionMessage__ProtoDecoder$Companion$META$1 = new IntentRecognitionMessage__ProtoDecoder$Companion$META$1(c2427509Wk);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ContentOpenIntentRecognitionMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C2427609Wl.class, c21247617yh, arrayList, intentRecognitionMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2427609Wl decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2427509Wk.LIZ(flexDataNode);
    }
}
