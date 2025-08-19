package com.bytedance.android.livesdk.message.model;

import X.C0A08;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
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
public final class LinkMicGuideMessage_PlayModeGuideBubbleContent__ProtoDecoder implements IProtoDecoder<LinkMicGuideMessage.PlayModeGuideBubbleContent> {
    public static final C0A08 Companion;
    public static final InterfaceC21248117ym<LinkMicGuideMessage.PlayModeGuideBubbleContent> META;
    public static final InterfaceC21252217zR meta_anchor_show_position;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_play_mode;
    public static final InterfaceC21252217zR meta_play_mode_enhance_type;
    public static final InterfaceC21252217zR meta_schema;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_toast;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C0A08 c0a08 = new C0A08();
        Companion = c0a08;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("play_mode", 1, c260330A2a, null);
        meta_play_mode = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("toast", 2, c260390A2g, null);
        meta_toast = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("play_mode_enhance_type", 3, c260330A2a, null);
        meta_play_mode_enhance_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("text", 4, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1751));
        meta_text = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("schema", 5, c260390A2g, null);
        meta_schema = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk(MiPushMessage.KEY_EXTRA, 6, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_extra = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("anchor_show_position", 7, c260330A2a, null);
        meta_anchor_show_position = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk2, c21247917yk7, c21247917yk6, c21247917yk, c21247917yk4, c21247917yk3};
        LinkMicGuideMessage_PlayModeGuideBubbleContent__ProtoDecoder$Companion$META$1 linkMicGuideMessage_PlayModeGuideBubbleContent__ProtoDecoder$Companion$META$1 = new LinkMicGuideMessage_PlayModeGuideBubbleContent__ProtoDecoder$Companion$META$1(c0a08);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PlayModeGuideBubbleContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(LinkMicGuideMessage.PlayModeGuideBubbleContent.class, c21247617yh, arrayList, arrayList2, linkMicGuideMessage_PlayModeGuideBubbleContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicGuideMessage.PlayModeGuideBubbleContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A08.LIZ(flexDataNode);
    }
}
