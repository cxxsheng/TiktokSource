package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2472909fo;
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
public final class PullStreamUpdateMessage__ProtoDecoder implements IProtoDecoder<PullStreamUpdateMessage> {
    public static final C2472909fo Companion;
    public static final InterfaceC21248117ym<PullStreamUpdateMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_push_stream_level;
    public static final InterfaceC21252217zR meta_random_seconds;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2472909fo c2472909fo = new C2472909fo();
        Companion = c2472909fo;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("push_stream_level", 2, c260330A2a, null);
        meta_push_stream_level = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("random_seconds", 3, c260330A2a, null);
        meta_random_seconds = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2064));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        PullStreamUpdateMessage__ProtoDecoder$Companion$META$1 pullStreamUpdateMessage__ProtoDecoder$Companion$META$1 = new PullStreamUpdateMessage__ProtoDecoder$Companion$META$1(c2472909fo);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PullStreamUpdateMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(PullStreamUpdateMessage.class, c21247617yh, arrayList, pullStreamUpdateMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PullStreamUpdateMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2472909fo.LIZ(flexDataNode);
    }
}
