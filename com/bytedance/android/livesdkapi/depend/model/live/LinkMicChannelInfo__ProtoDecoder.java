package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C265550AMc;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicChannelInfo__ProtoDecoder implements IProtoDecoder<LinkMicChannelInfo> {
    public static final C265550AMc Companion;
    public static final InterfaceC21248117ym<LinkMicChannelInfo> META;
    public static final InterfaceC21252217zR meta_dimension;
    public static final InterfaceC21252217zR meta_layout;
    public static final InterfaceC21252217zR meta_vendor;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265550AMc c265550AMc = new C265550AMc();
        Companion = c265550AMc;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("layout", 1, c0a2z, null);
        meta_layout = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("vendor", 2, c0a2z, null);
        meta_vendor = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("dimension", 3, c0a2z, null);
        meta_dimension = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        LinkMicChannelInfo__ProtoDecoder$Companion$META$1 linkMicChannelInfo__ProtoDecoder$Companion$META$1 = new LinkMicChannelInfo__ProtoDecoder$Companion$META$1(c265550AMc);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkMic.LinkMicChannelInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(LinkMicChannelInfo.class, c21247617yh, arrayList, linkMicChannelInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicChannelInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265550AMc.LIZ(flexDataNode);
    }
}
