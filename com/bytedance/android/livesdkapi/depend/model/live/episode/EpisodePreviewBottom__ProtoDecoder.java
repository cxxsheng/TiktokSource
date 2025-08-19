package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C262720ABf;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EpisodePreviewBottom__ProtoDecoder implements IProtoDecoder<EpisodePreviewBottom> {
    public static final C262720ABf Companion;
    public static final InterfaceC21248117ym<EpisodePreviewBottom> META;
    public static final InterfaceC21252217zR meta_latest_period_str;
    public static final InterfaceC21252217zR meta_watch_period_str;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262720ABf c262720ABf = new C262720ABf();
        Companion = c262720ABf;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("latest_period_str", 2, c260390A2g, null);
        meta_latest_period_str = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("watch_period_str", 1, c260390A2g, null);
        meta_watch_period_str = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        EpisodePreviewBottom__ProtoDecoder$Companion$META$1 episodePreviewBottom__ProtoDecoder$Companion$META$1 = new EpisodePreviewBottom__ProtoDecoder$Companion$META$1(c262720ABf);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EpisodePreviewBottom");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(EpisodePreviewBottom.class, c21247617yh, arrayList, arrayList2, episodePreviewBottom__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EpisodePreviewBottom decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262720ABf.LIZ(flexDataNode);
    }
}
