package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C262670ABa;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EpisodePremierePlay__ProtoDecoder implements IProtoDecoder<EpisodePremierePlay> {
    public static final C262670ABa Companion;
    public static final InterfaceC21248117ym<EpisodePremierePlay> META;
    public static final InterfaceC21252217zR meta_highlights;
    public static final InterfaceC21252217zR meta_play_text;
    public static final InterfaceC21252217zR meta_play_type;
    public static final InterfaceC21252217zR meta_start_time;
    public static final InterfaceC21252217zR meta_text_duration;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262670ABa c262670ABa = new C262670ABa();
        Companion = c262670ABa;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("start_time", 3, c0a2z, null);
        meta_start_time = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("play_text", 4, C260390A2g.LIZJ, null);
        meta_play_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("play_type", 2, C260330A2a.LIZJ, null);
        meta_play_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("highlights", 1, new C1607280rop(new C21247617yh("webcast.data.EpisodeHighLight")), AFLambdaS301S0000000_5.get$arr$(2884));
        meta_highlights = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("text_duration", 5, c0a2z, null);
        meta_text_duration = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk5};
        EpisodePremierePlay__ProtoDecoder$Companion$META$1 episodePremierePlay__ProtoDecoder$Companion$META$1 = new EpisodePremierePlay__ProtoDecoder$Companion$META$1(c262670ABa);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EpisodePremierePlay");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(EpisodePremierePlay.class, c21247617yh, arrayList, arrayList2, episodePremierePlay__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EpisodePremierePlay decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262670ABa.LIZ(flexDataNode);
    }
}
