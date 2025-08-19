package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2595509za;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicGuideMessage_AnchorGuideInfoItem__ProtoDecoder implements IProtoDecoder<LinkMicGuideMessage.AnchorGuideInfoItem> {
    public static final C2595509za Companion;
    public static final InterfaceC21248117ym<LinkMicGuideMessage.AnchorGuideInfoItem> META;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_icon;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2595509za c2595509za = new C2595509za();
        Companion = c2595509za;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, C260390A2g.LIZJ, null);
        meta_content = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1745));
        meta_icon = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        LinkMicGuideMessage_AnchorGuideInfoItem__ProtoDecoder$Companion$META$1 linkMicGuideMessage_AnchorGuideInfoItem__ProtoDecoder$Companion$META$1 = new LinkMicGuideMessage_AnchorGuideInfoItem__ProtoDecoder$Companion$META$1(c2595509za);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicGuideMessage.AnchorInfo.InfoItem");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LinkMicGuideMessage.AnchorGuideInfoItem.class, c21247617yh, arrayList, arrayList2, linkMicGuideMessage_AnchorGuideInfoItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicGuideMessage.AnchorGuideInfoItem decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2595509za.LIZ(flexDataNode);
    }
}
