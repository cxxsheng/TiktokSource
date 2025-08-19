package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C262690ABc;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayStreamUrl;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ReplayStreamUrl_StreamAddr__ProtoDecoder implements IProtoDecoder<ReplayStreamUrl.StreamAddr> {
    public static final C262690ABc Companion;
    public static final InterfaceC21248117ym<ReplayStreamUrl.StreamAddr> META;
    public static final InterfaceC21252217zR meta_resolution_key;
    public static final InterfaceC21252217zR meta_resolution_name;
    public static final InterfaceC21252217zR meta_tsl_pull_url;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262690ABc c262690ABc = new C262690ABc();
        Companion = c262690ABc;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("resolution_name", 2, c260390A2g, null);
        meta_resolution_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("resolution_key", 1, c260390A2g, null);
        meta_resolution_key = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("tsl_pull_url", 3, c260390A2g, null);
        meta_tsl_pull_url = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        ReplayStreamUrl_StreamAddr__ProtoDecoder$Companion$META$1 replayStreamUrl_StreamAddr__ProtoDecoder$Companion$META$1 = new ReplayStreamUrl_StreamAddr__ProtoDecoder$Companion$META$1(c262690ABc);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StreamAddr");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(ReplayStreamUrl.StreamAddr.class, c21247617yh, arrayList, arrayList2, replayStreamUrl_StreamAddr__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ReplayStreamUrl.StreamAddr decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262690ABc.LIZ(flexDataNode);
    }
}
