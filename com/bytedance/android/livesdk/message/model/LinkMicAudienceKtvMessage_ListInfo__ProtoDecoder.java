package com.bytedance.android.livesdk.message.model;

import X.C0A0H;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicAudienceKtvMessage_ListInfo__ProtoDecoder implements IProtoDecoder<LinkMicAudienceKtvMessage.ListInfo> {
    public static final C0A0H Companion;
    public static final InterfaceC21248117ym<LinkMicAudienceKtvMessage.ListInfo> META;
    public static final InterfaceC21252217zR meta_is_self_seeing;
    public static final InterfaceC21252217zR meta_music;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C0A0H c0a0h = new C0A0H();
        Companion = c0a0h;
        C21247917yk c21247917yk = new C21247917yk("music", 1, new C21247617yh("webcast.data.KtvSongStruct"), AFLambdaS301S0000000_5.get$arr$(1695));
        meta_music = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("is_self_seeing", 2, C260360A2d.LIZJ, null);
        meta_is_self_seeing = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        LinkMicAudienceKtvMessage_ListInfo__ProtoDecoder$Companion$META$1 linkMicAudienceKtvMessage_ListInfo__ProtoDecoder$Companion$META$1 = new LinkMicAudienceKtvMessage_ListInfo__ProtoDecoder$Companion$META$1(c0a0h);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicAudienceKtvMessage.ListInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(LinkMicAudienceKtvMessage.ListInfo.class, c21247617yh, arrayList, linkMicAudienceKtvMessage_ListInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicAudienceKtvMessage.ListInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A0H.LIZ(flexDataNode);
    }
}
