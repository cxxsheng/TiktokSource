package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C0ABO;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideo;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EpisodeVideo_StartLocation__ProtoDecoder implements IProtoDecoder<EpisodeVideo.StartLocation> {
    public static final C0ABO Companion;
    public static final InterfaceC21248117ym<EpisodeVideo.StartLocation> META;
    public static final InterfaceC21252217zR meta_loc;
    public static final InterfaceC21252217zR meta_time;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0ABO c0abo = new C0ABO();
        Companion = c0abo;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("loc", 1, c0a2z, null);
        meta_loc = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("time", 2, c0a2z, null);
        meta_time = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        EpisodeVideo_StartLocation__ProtoDecoder$Companion$META$1 episodeVideo_StartLocation__ProtoDecoder$Companion$META$1 = new EpisodeVideo_StartLocation__ProtoDecoder$Companion$META$1(c0abo);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VideoInfo.StartLocation");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(EpisodeVideo.StartLocation.class, c21247617yh, arrayList, arrayList2, episodeVideo_StartLocation__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EpisodeVideo.StartLocation decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ABO.LIZ(flexDataNode);
    }
}
