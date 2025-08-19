package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AMQ;
import X.C0AMS;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ChannelInfo__ProtoDecoder implements IProtoDecoder<C0AMS> {
    public static final C0AMQ Companion;
    public static final InterfaceC21248117ym<C0AMS> META;
    public static final InterfaceC21252217zR meta_dimension;
    public static final InterfaceC21252217zR meta_layout;
    public static final InterfaceC21252217zR meta_vendor;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AMQ c0amq = new C0AMQ();
        Companion = c0amq;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("layout", 2, c260330A2a, null);
        meta_layout = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("vendor", 1, c260330A2a, null);
        meta_vendor = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("dimension", 3, c260330A2a, null);
        meta_dimension = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        ChannelInfo__ProtoDecoder$Companion$META$1 channelInfo__ProtoDecoder$Companion$META$1 = new ChannelInfo__ProtoDecoder$Companion$META$1(c0amq);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChannelInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C0AMS.class, c21247617yh, arrayList, channelInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AMS decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AMQ.LIZ(flexDataNode);
    }
}
