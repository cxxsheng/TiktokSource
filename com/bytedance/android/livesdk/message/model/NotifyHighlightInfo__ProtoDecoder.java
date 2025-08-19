package com.bytedance.android.livesdk.message.model;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2456009d5;
import X.C2456109d6;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class NotifyHighlightInfo__ProtoDecoder implements IProtoDecoder<C2456109d6> {
    public static final C2456009d5 Companion;
    public static final InterfaceC21248117ym<C2456109d6> META;
    public static final InterfaceC21252217zR meta_contents;
    public static final InterfaceC21252217zR meta_high_light_color;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2456009d5 c2456009d5 = new C2456009d5();
        Companion = c2456009d5;
        C21247917yk c21247917yk = new C21247917yk("high_light_color", 2, C260390A2g.LIZJ, null);
        meta_high_light_color = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("contents", 1, new C1607280rop(new C21247617yh("webcast.im.NotifyMessage.Content")), AFLambdaS301S0000000_5.get$arr$(1991));
        meta_contents = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        NotifyHighlightInfo__ProtoDecoder$Companion$META$1 notifyHighlightInfo__ProtoDecoder$Companion$META$1 = new NotifyHighlightInfo__ProtoDecoder$Companion$META$1(c2456009d5);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.NotifyMessage.ContentList");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C2456109d6.class, c21247617yh, arrayList, notifyHighlightInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2456109d6 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2456009d5.LIZ(flexDataNode);
    }
}
