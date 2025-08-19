package com.bytedance.android.livesdk.message.model.ag;

import X.C09XJ;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkInfo__ProtoDecoder implements IProtoDecoder<LinkInfo> {
    public static final C09XJ Companion;
    public static final InterfaceC21248117ym<LinkInfo> META;
    public static final InterfaceC21252217zR meta_link_type;
    public static final InterfaceC21252217zR meta_link_url;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09XJ c09xj = new C09XJ();
        Companion = c09xj;
        C21247917yk c21247917yk = new C21247917yk("link_type", 1, C260330A2a.LIZJ, null);
        meta_link_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("link_url", 2, C260390A2g.LIZJ, null);
        meta_link_url = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        LinkInfo__ProtoDecoder$Companion$META$1 linkInfo__ProtoDecoder$Companion$META$1 = new LinkInfo__ProtoDecoder$Companion$META$1(c09xj);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(LinkInfo.class, c21247617yh, arrayList, linkInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09XJ.LIZ(flexDataNode);
    }
}
