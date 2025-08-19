package com.bytedance.android.livesdk.wrds.syncdata.highlight;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2437909aA;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class HighlightContainerSyncData__ProtoDecoder implements IProtoDecoder<HighlightContainerSyncData> {
    public static final C2437909aA Companion;
    public static final InterfaceC21248117ym<HighlightContainerSyncData> META;
    public static final InterfaceC21252217zR meta_carousel_info;
    public static final InterfaceC21252217zR meta_highlight_items;
    public static final InterfaceC21252217zR meta_sync_version;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2437909aA c2437909aA = new C2437909aA();
        Companion = c2437909aA;
        C21247917yk c21247917yk = new C21247917yk("highlight_items", 1, new C1607280rop(new C21247617yh("webcast.im.HighlightItem")), AFLambdaS301S0000000_5.get$arr$(2374));
        meta_highlight_items = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("sync_version", 2, C0A2Z.LIZJ, null);
        meta_sync_version = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("carousel_info", 3, new C21247617yh("webcast.im.CarouselInfo"), AFLambdaS301S0000000_5.get$arr$(2373));
        meta_carousel_info = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        HighlightContainerSyncData__ProtoDecoder$Companion$META$1 highlightContainerSyncData__ProtoDecoder$Companion$META$1 = new HighlightContainerSyncData__ProtoDecoder$Companion$META$1(c2437909aA);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.HighlightContainerSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(HighlightContainerSyncData.class, c21247617yh, arrayList, highlightContainerSyncData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public HighlightContainerSyncData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2437909aA.LIZ(flexDataNode);
    }
}
