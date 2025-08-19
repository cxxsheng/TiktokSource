package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2594209zN;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicBigEventMessage_SwitchSongVolumeContent__ProtoDecoder implements IProtoDecoder<LinkMicBigEventMessage.SwitchSongVolumeContent> {
    public static final C2594209zN Companion;
    public static final InterfaceC21248117ym<LinkMicBigEventMessage.SwitchSongVolumeContent> META;
    public static final InterfaceC21252217zR meta_accompaniment_volume;
    public static final InterfaceC21252217zR meta_chorus_singers_volume;
    public static final InterfaceC21252217zR meta_singer_volume;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2594209zN c2594209zN = new C2594209zN();
        Companion = c2594209zN;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("singer_volume", 1, c0a2z, null);
        meta_singer_volume = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("accompaniment_volume", 2, c0a2z, null);
        meta_accompaniment_volume = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("chorus_singers_volume", 3, c0a2z, null);
        meta_chorus_singers_volume = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        LinkMicBigEventMessage_SwitchSongVolumeContent__ProtoDecoder$Companion$META$1 linkMicBigEventMessage_SwitchSongVolumeContent__ProtoDecoder$Companion$META$1 = new LinkMicBigEventMessage_SwitchSongVolumeContent__ProtoDecoder$Companion$META$1(c2594209zN);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.SwitchSongVolumeContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LinkMicBigEventMessage.SwitchSongVolumeContent.class, c21247617yh, arrayList, arrayList2, linkMicBigEventMessage_SwitchSongVolumeContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicBigEventMessage.SwitchSongVolumeContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2594209zN.LIZ(flexDataNode);
    }
}
