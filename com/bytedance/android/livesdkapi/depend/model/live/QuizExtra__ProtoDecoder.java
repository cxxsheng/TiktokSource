package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AG7;
import X.C0AG8;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class QuizExtra__ProtoDecoder implements IProtoDecoder<C0AG8> {
    public static final C0AG7 Companion;
    public static final InterfaceC21248117ym<C0AG8> META;
    public static final InterfaceC21252217zR meta_quiz_infos;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AG7 c0ag7 = new C0AG7();
        Companion = c0ag7;
        C21247917yk c21247917yk = new C21247917yk("quiz_infos", 1, C260390A2g.LIZJ, null);
        meta_quiz_infos = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        QuizExtra__ProtoDecoder$Companion$META$1 quizExtra__ProtoDecoder$Companion$META$1 = new QuizExtra__ProtoDecoder$Companion$META$1(c0ag7);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.QuizExtra");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C0AG8.class, c21247617yh, arrayList, quizExtra__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AG8 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AG7.LIZ(flexDataNode);
    }
}
