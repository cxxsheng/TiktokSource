package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AGB;
import X.C0AGC;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomDecoration_TextComposeOption__ProtoDecoder implements IProtoDecoder<C0AGC> {
    public static final C0AGB Companion;
    public static final InterfaceC21248117ym<C0AGC> META;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AGB c0agb = new C0AGB();
        Companion = c0agb;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, c260390A2g, null);
        meta_content = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        meta_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("type", 3, C0A2Z.LIZJ, null);
        meta_type = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        RoomDecoration_TextComposeOption__ProtoDecoder$Companion$META$1 roomDecoration_TextComposeOption__ProtoDecoder$Companion$META$1 = new RoomDecoration_TextComposeOption__ProtoDecoder$Companion$META$1(c0agb);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.Tag");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C0AGC.class, c21247617yh, arrayList, roomDecoration_TextComposeOption__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AGC decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AGB.LIZ(flexDataNode);
    }
}
