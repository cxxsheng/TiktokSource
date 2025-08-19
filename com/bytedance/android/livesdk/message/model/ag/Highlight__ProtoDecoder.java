package com.bytedance.android.livesdk.message.model.ag;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2438709aI;
import X.C260330A2a;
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
public final class Highlight__ProtoDecoder implements IProtoDecoder<Highlight> {
    public static final C2438709aI Companion;
    public static final InterfaceC21248117ym<Highlight> META;
    public static final InterfaceC21252217zR meta_cover_img_url;
    public static final InterfaceC21252217zR meta_group_name;
    public static final InterfaceC21252217zR meta_highlight_type;
    public static final InterfaceC21252217zR meta_item_id;
    public static final InterfaceC21252217zR meta_play_time_ms;
    public static final InterfaceC21252217zR meta_replay_id;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_unique_id;
    public static final InterfaceC21252217zR meta_video_source;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2438709aI c2438709aI = new C2438709aI();
        Companion = c2438709aI;
        C21247917yk c21247917yk = new C21247917yk("highlight_type", 1, C260330A2a.LIZJ, null);
        meta_highlight_type = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("item_id", 2, c260390A2g, null);
        meta_item_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("replay_id", 3, c260390A2g, null);
        meta_replay_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("video_source", 4, c260390A2g, null);
        meta_video_source = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("unique_id", 5, c260390A2g, null);
        meta_unique_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("cover_img_url", 6, c260390A2g, null);
        meta_cover_img_url = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("play_time_ms", 7, C0A2Z.LIZJ, null);
        meta_play_time_ms = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk(MiPushMessage.KEY_TITLE, 8, c260390A2g, null);
        meta_title = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("group_name", 9, c260390A2g, null);
        meta_group_name = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk7, c21247917yk2, c21247917yk9, c21247917yk3, c21247917yk8, c21247917yk4, c21247917yk6, c21247917yk};
        Highlight__ProtoDecoder$Companion$META$1 highlight__ProtoDecoder$Companion$META$1 = new Highlight__ProtoDecoder$Companion$META$1(c2438709aI);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.Highlight");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(Highlight.class, c21247617yh, arrayList, highlight__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public Highlight decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2438709aI.LIZ(flexDataNode);
    }
}
