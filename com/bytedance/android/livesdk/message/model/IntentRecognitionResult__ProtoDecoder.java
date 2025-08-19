package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2427709Wm;
import X.C2427809Wn;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class IntentRecognitionResult__ProtoDecoder implements IProtoDecoder<C2427809Wn> {
    public static final C2427709Wm Companion;
    public static final InterfaceC21248117ym<C2427809Wn> META;
    public static final InterfaceC21252217zR meta_intent;
    public static final InterfaceC21252217zR meta_result;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2427709Wm c2427709Wm = new C2427709Wm();
        Companion = c2427709Wm;
        C21247917yk c21247917yk = new C21247917yk("intent", 1, C260390A2g.LIZJ, null);
        meta_intent = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("result", 2, C0A2Z.LIZJ, null);
        meta_result = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        IntentRecognitionResult__ProtoDecoder$Companion$META$1 intentRecognitionResult__ProtoDecoder$Companion$META$1 = new IntentRecognitionResult__ProtoDecoder$Companion$META$1(c2427709Wm);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ContentOpenIntentRecognitionResult");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C2427809Wn.class, c21247617yh, arrayList, intentRecognitionResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2427809Wn decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2427709Wm.LIZ(flexDataNode);
    }
}
