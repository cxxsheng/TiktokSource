package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C0ABX;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260380A2f;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EpisodeUserStatistics__ProtoDecoder implements IProtoDecoder<EpisodeUserStatistics> {
    public static final C0ABX Companion;
    public static final InterfaceC21248117ym<EpisodeUserStatistics> META;
    public static final InterfaceC21252217zR meta_watch_duration;
    public static final InterfaceC21252217zR meta_watch_ratio;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0ABX c0abx = new C0ABX();
        Companion = c0abx;
        C21247917yk c21247917yk = new C21247917yk("watch_duration", 1, C0A2Z.LIZJ, null);
        meta_watch_duration = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("watch_ratio", 2, C260380A2f.LIZJ, null);
        meta_watch_ratio = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        EpisodeUserStatistics__ProtoDecoder$Companion$META$1 episodeUserStatistics__ProtoDecoder$Companion$META$1 = new EpisodeUserStatistics__ProtoDecoder$Companion$META$1(c0abx);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.UserStatistics");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(EpisodeUserStatistics.class, c21247617yh, arrayList, arrayList2, episodeUserStatistics__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EpisodeUserStatistics decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ABX.LIZ(flexDataNode);
    }
}
