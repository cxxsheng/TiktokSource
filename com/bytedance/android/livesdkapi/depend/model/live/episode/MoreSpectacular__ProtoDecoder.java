package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C0ABM;
import X.C1607280rop;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MoreSpectacular__ProtoDecoder implements IProtoDecoder<MoreSpectacular> {
    public static final C0ABM Companion;
    public static final InterfaceC21248117ym<MoreSpectacular> META;
    public static final InterfaceC21252217zR meta_background_colors;
    public static final InterfaceC21252217zR meta_desc;
    public static final InterfaceC21252217zR meta_episodes;
    public static final InterfaceC21252217zR meta_extension_type;
    public static final InterfaceC21252217zR meta_more_entry_list;
    public static final InterfaceC21252217zR meta_more_seasons;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_total;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0ABM c0abm = new C0ABM();
        Companion = c0abm;
        C21247917yk c21247917yk = new C21247917yk("episodes", 3, new C1607280rop(new C21247617yh("webcast.data.AlbumItem")), AFLambdaS301S0000000_5.get$arr$(2948));
        meta_episodes = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("more_entry_list", 8, new C1607280rop(new C21247617yh("webcast.data.MoreEntry")), AFLambdaS301S0000000_5.get$arr$(2949));
        meta_more_entry_list = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        meta_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("background_colors", 4, new C1607280rop(c260390A2g), null);
        meta_background_colors = c21247917yk4;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("total", 6, c0a2z, null);
        meta_total = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("extension_type", 7, c0a2z, null);
        meta_extension_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("more_seasons", 5, new C21247617yh("webcast.data.MoreSeason"), AFLambdaS301S0000000_5.get$arr$(2950));
        meta_more_seasons = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("desc", 2, c260390A2g, null);
        meta_desc = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk4, c21247917yk7, c21247917yk3, c21247917yk6, c21247917yk, c21247917yk2, c21247917yk8};
        MoreSpectacular__ProtoDecoder$Companion$META$1 moreSpectacular__ProtoDecoder$Companion$META$1 = new MoreSpectacular__ProtoDecoder$Companion$META$1(c0abm);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MoreHighlight");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(MoreSpectacular.class, c21247617yh, arrayList, moreSpectacular__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MoreSpectacular decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ABM.LIZ(flexDataNode);
    }
}
