package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2587209yF;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicBigEventMessage_KtvEffectDegradeContent__ProtoDecoder implements IProtoDecoder<LinkMicBigEventMessage.KtvEffectDegradeContent> {
    public static final C2587209yF Companion;
    public static final InterfaceC21248117ym<LinkMicBigEventMessage.KtvEffectDegradeContent> META;
    public static final InterfaceC21252217zR meta_effect_types;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2587209yF c2587209yF = new C2587209yF();
        Companion = c2587209yF;
        C21247917yk c21247917yk = new C21247917yk("effect_types", 1, new C1607280rop(C0A2Z.LIZJ), null);
        meta_effect_types = c21247917yk;
        LinkMicBigEventMessage_KtvEffectDegradeContent__ProtoDecoder$Companion$META$1 linkMicBigEventMessage_KtvEffectDegradeContent__ProtoDecoder$Companion$META$1 = new LinkMicBigEventMessage_KtvEffectDegradeContent__ProtoDecoder$Companion$META$1(c2587209yF);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.KtvEffectDegradeContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(LinkMicBigEventMessage.KtvEffectDegradeContent.class, c21247617yh, arrayList, arrayList2, linkMicBigEventMessage_KtvEffectDegradeContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicBigEventMessage.KtvEffectDegradeContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2587209yF.LIZ(flexDataNode);
    }
}
