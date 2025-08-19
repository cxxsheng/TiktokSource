package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C262740ABh;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MoreEntry__ProtoDecoder implements IProtoDecoder<MoreEntry> {
    public static final C262740ABh Companion;
    public static final InterfaceC21248117ym<MoreEntry> META;
    public static final InterfaceC21252217zR meta_background_colors;
    public static final InterfaceC21252217zR meta_batch_size;
    public static final InterfaceC21252217zR meta_desc;
    public static final InterfaceC21252217zR meta_display_type;
    public static final InterfaceC21252217zR meta_episode_ids;
    public static final InterfaceC21252217zR meta_episode_ids_str;
    public static final InterfaceC21252217zR meta_episodes;
    public static final InterfaceC21252217zR meta_extension_type;
    public static final InterfaceC21252217zR meta_second_title;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_total;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262740ABh c262740ABh = new C262740ABh();
        Companion = c262740ABh;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("background_colors", 4, new C1607280rop(c260390A2g), null);
        meta_background_colors = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("extension_type", 7, c0a2z, null);
        meta_extension_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("display_type", 8, c0a2z, null);
        meta_display_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("episodes", 3, new C1607280rop(new C21247617yh("webcast.data.AlbumItem")), AFLambdaS301S0000000_5.get$arr$(2946));
        meta_episodes = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("batch_size", 10, c0a2z, null);
        meta_batch_size = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("episode_ids_str", 12, new C1607280rop(c260390A2g), null);
        meta_episode_ids_str = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        meta_title = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("total", 6, c0a2z, null);
        meta_total = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("second_title", 11, c260390A2g, null);
        meta_second_title = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("episode_ids", 9, new C1607280rop(c0a2z), null);
        meta_episode_ids = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("desc", 2, c260390A2g, null);
        meta_desc = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk8, c21247917yk, c21247917yk5, c21247917yk9, c21247917yk6, c21247917yk2, c21247917yk7, c21247917yk10, c21247917yk4, c21247917yk11};
        MoreEntry__ProtoDecoder$Companion$META$1 moreEntry__ProtoDecoder$Companion$META$1 = new MoreEntry__ProtoDecoder$Companion$META$1(c262740ABh);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MoreEntry");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247717yi(MoreEntry.class, c21247617yh, arrayList, moreEntry__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MoreEntry decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262740ABh.LIZ(flexDataNode);
    }
}
