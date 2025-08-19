package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C262730ABg;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AlbumItem__ProtoDecoder implements IProtoDecoder<AlbumItem> {
    public static final C262730ABg Companion;
    public static final InterfaceC21248117ym<AlbumItem> META;
    public static final InterfaceC21252217zR meta_episode;
    public static final InterfaceC21252217zR meta_is_hide;
    public static final InterfaceC21252217zR meta_is_playing;
    public static final InterfaceC21252217zR meta_item_type;
    public static final InterfaceC21252217zR meta_room;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262730ABg c262730ABg = new C262730ABg();
        Companion = c262730ABg;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("is_playing", 4, c260360A2d, null);
        meta_is_playing = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("episode", 1, new C21247617yh("webcast.data.Episode"), AFLambdaS301S0000000_5.get$arr$(2823));
        meta_episode = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("is_hide", 5, c260360A2d, null);
        meta_is_hide = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("item_type", 3, C260330A2a.LIZJ, null);
        meta_item_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("room", 2, new C21247617yh("webcast.data.Room"), AFLambdaS301S0000000_5.get$arr$(2824));
        meta_room = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk, c21247917yk2, c21247917yk5};
        AlbumItem__ProtoDecoder$Companion$META$1 albumItem__ProtoDecoder$Companion$META$1 = new AlbumItem__ProtoDecoder$Companion$META$1(c262730ABg);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AlbumItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(AlbumItem.class, c21247617yh, arrayList, albumItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AlbumItem decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262730ABg.LIZ(flexDataNode);
    }
}
