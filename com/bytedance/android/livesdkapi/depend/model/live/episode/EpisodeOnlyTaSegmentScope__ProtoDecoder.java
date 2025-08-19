package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C0ABU;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EpisodeOnlyTaSegmentScope__ProtoDecoder implements IProtoDecoder<EpisodeOnlyTaSegmentScope> {
    public static final C0ABU Companion;
    public static final InterfaceC21248117ym<EpisodeOnlyTaSegmentScope> META;
    public static final InterfaceC21252217zR meta_start_offset;
    public static final InterfaceC21252217zR meta_stop_offset;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0ABU c0abu = new C0ABU();
        Companion = c0abu;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("start_offset", 1, c0a2z, null);
        meta_start_offset = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("stop_offset", 2, c0a2z, null);
        meta_stop_offset = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        EpisodeOnlyTaSegmentScope__ProtoDecoder$Companion$META$1 episodeOnlyTaSegmentScope__ProtoDecoder$Companion$META$1 = new EpisodeOnlyTaSegmentScope__ProtoDecoder$Companion$META$1(c0abu);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.OnlyTaSegment");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(EpisodeOnlyTaSegmentScope.class, c21247617yh, arrayList, episodeOnlyTaSegmentScope__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EpisodeOnlyTaSegmentScope decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ABU.LIZ(flexDataNode);
    }
}
