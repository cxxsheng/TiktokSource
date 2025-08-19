package com.bytedance.android.livesdk.message.model;

import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2488109iG;
import X.C2488209iH;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TopLeftBubbleMessage__ProtoDecoder implements IProtoDecoder<C2488209iH> {
    public static final C2488109iG Companion;
    public static final InterfaceC21248117ym<C2488209iH> META;
    public static final InterfaceC21252217zR meta_bubble_config;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_extra;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2488109iG c2488109iG = new C2488109iG();
        Companion = c2488109iG;
        C21247917yk c21247917yk = new C21247917yk("bubble_config", 2, new C21247617yh("webcast.im.CommonBubbleConfig"), AFLambdaS301S0000000_5.get$arr$(2256));
        meta_bubble_config = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_EXTRA, 3, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_extra = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2257));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        TopLeftBubbleMessage__ProtoDecoder$Companion$META$1 topLeftBubbleMessage__ProtoDecoder$Companion$META$1 = new TopLeftBubbleMessage__ProtoDecoder$Companion$META$1(c2488109iG);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.TopLeftBubbleMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2488209iH.class, c21247617yh, arrayList, topLeftBubbleMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2488209iH decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2488109iG.LIZ(flexDataNode);
    }
}
