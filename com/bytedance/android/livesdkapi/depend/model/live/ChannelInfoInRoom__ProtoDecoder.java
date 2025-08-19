package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AMR;
import X.C0AMT;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ChannelInfoInRoom__ProtoDecoder implements IProtoDecoder<C0AMT> {
    public static final C0AMR Companion;
    public static final InterfaceC21248117ym<C0AMT> META;
    public static final InterfaceC21252217zR meta_dimension;
    public static final InterfaceC21252217zR meta_layout;
    public static final InterfaceC21252217zR meta_vendor;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AMR c0amr = new C0AMR();
        Companion = c0amr;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("layout", 1, c0a2z, null);
        meta_layout = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("vendor", 2, c0a2z, null);
        meta_vendor = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("dimension", 3, c0a2z, null);
        meta_dimension = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        ChannelInfoInRoom__ProtoDecoder$Companion$META$1 channelInfoInRoom__ProtoDecoder$Companion$META$1 = new ChannelInfoInRoom__ProtoDecoder$Companion$META$1(c0amr);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkMic.LinkMicChannelInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C0AMT.class, c21247617yh, arrayList, channelInfoInRoom__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AMT decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AMR.LIZ(flexDataNode);
    }
}
