package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2594309zO;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicBigEventMessage_SwitchAvatarActionContent__ProtoDecoder implements IProtoDecoder<LinkMicBigEventMessage.SwitchAvatarActionContent> {
    public static final C2594309zO Companion;
    public static final InterfaceC21248117ym<LinkMicBigEventMessage.SwitchAvatarActionContent> META;
    public static final InterfaceC21252217zR meta_action_type;
    public static final InterfaceC21252217zR meta_avatar_id;
    public static final InterfaceC21252217zR meta_loop_action_index;
    public static final InterfaceC21252217zR meta_single_action_id;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2594309zO c2594309zO = new C2594309zO();
        Companion = c2594309zO;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("avatar_id", 1, c0a2z, null);
        meta_avatar_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("action_type", 2, C260330A2a.LIZJ, null);
        meta_action_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("single_action_id", 3, c0a2z, null);
        meta_single_action_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("loop_action_index", 4, c0a2z, null);
        meta_loop_action_index = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk2, c21247917yk3};
        LinkMicBigEventMessage_SwitchAvatarActionContent__ProtoDecoder$Companion$META$1 linkMicBigEventMessage_SwitchAvatarActionContent__ProtoDecoder$Companion$META$1 = new LinkMicBigEventMessage_SwitchAvatarActionContent__ProtoDecoder$Companion$META$1(c2594309zO);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.SwitchAvatarActionContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(LinkMicBigEventMessage.SwitchAvatarActionContent.class, c21247617yh, arrayList, arrayList2, linkMicBigEventMessage_SwitchAvatarActionContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicBigEventMessage.SwitchAvatarActionContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2594309zO.LIZ(flexDataNode);
    }
}
