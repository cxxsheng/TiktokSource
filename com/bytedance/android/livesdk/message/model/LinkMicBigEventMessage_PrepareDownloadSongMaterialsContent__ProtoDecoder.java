package com.bytedance.android.livesdk.message.model;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2593609zH;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicBigEventMessage_PrepareDownloadSongMaterialsContent__ProtoDecoder implements IProtoDecoder<LinkMicBigEventMessage.PrepareDownloadSongMaterialsContent> {
    public static final C2593609zH Companion;
    public static final InterfaceC21248117ym<LinkMicBigEventMessage.PrepareDownloadSongMaterialsContent> META;
    public static final InterfaceC21252217zR meta_music_list;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2593609zH c2593609zH = new C2593609zH();
        Companion = c2593609zH;
        C21247917yk c21247917yk = new C21247917yk("music_list", 1, new C1607280rop(new C21247617yh("webcast.data.KtvSongStruct")), AFLambdaS301S0000000_5.get$arr$(1716));
        meta_music_list = c21247917yk;
        LinkMicBigEventMessage_PrepareDownloadSongMaterialsContent__ProtoDecoder$Companion$META$1 linkMicBigEventMessage_PrepareDownloadSongMaterialsContent__ProtoDecoder$Companion$META$1 = new LinkMicBigEventMessage_PrepareDownloadSongMaterialsContent__ProtoDecoder$Companion$META$1(c2593609zH);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PrepareDownloadSongMaterialsContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(LinkMicBigEventMessage.PrepareDownloadSongMaterialsContent.class, c21247617yh, arrayList, arrayList2, linkMicBigEventMessage_PrepareDownloadSongMaterialsContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicBigEventMessage.PrepareDownloadSongMaterialsContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2593609zH.LIZ(flexDataNode);
    }
}
