package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C259910A0k;
import X.C259920A0l;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CrossLinkGuideAudioBubbleAnimationContent__ProtoDecoder implements IProtoDecoder<C259920A0l> {
    public static final C259910A0k Companion;
    public static final InterfaceC21248117ym<C259920A0l> META;
    public static final InterfaceC21252217zR meta_show_time_ms;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C259910A0k c259910A0k = new C259910A0k();
        Companion = c259910A0k;
        C21247917yk c21247917yk = new C21247917yk("show_time_ms", 1, C0A2Z.LIZJ, null);
        meta_show_time_ms = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        CrossLinkGuideAudioBubbleAnimationContent__ProtoDecoder$Companion$META$1 crossLinkGuideAudioBubbleAnimationContent__ProtoDecoder$Companion$META$1 = new CrossLinkGuideAudioBubbleAnimationContent__ProtoDecoder$Companion$META$1(c259910A0k);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CrossLinkGuideAudioBubbleAnimationContent");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C259920A0l.class, c21247617yh, arrayList, crossLinkGuideAudioBubbleAnimationContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C259920A0l decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C259910A0k.LIZ(flexDataNode);
    }
}
