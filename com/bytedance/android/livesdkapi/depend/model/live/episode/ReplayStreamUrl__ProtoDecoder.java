package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C0AB5;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ReplayStreamUrl__ProtoDecoder implements IProtoDecoder<ReplayStreamUrl> {
    public static final C0AB5 Companion;
    public static final InterfaceC21248117ym<ReplayStreamUrl> META;
    public static final InterfaceC21252217zR meta_default_resolution_key;
    public static final InterfaceC21252217zR meta_play_align_offset;
    public static final InterfaceC21252217zR meta_stream_addr_list;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0AB5 c0ab5 = new C0AB5();
        Companion = c0ab5;
        C21247917yk c21247917yk = new C21247917yk("stream_addr_list", 5, new C1607280rop(new C21247617yh("webcast.data.StreamAddr")), AFLambdaS301S0000000_5.get$arr$(2955));
        meta_stream_addr_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("play_align_offset", 4, C0A2Z.LIZJ, null);
        meta_play_align_offset = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("default_resolution_key", 3, C260390A2g.LIZJ, null);
        meta_default_resolution_key = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        ReplayStreamUrl__ProtoDecoder$Companion$META$1 replayStreamUrl__ProtoDecoder$Companion$META$1 = new ReplayStreamUrl__ProtoDecoder$Companion$META$1(c0ab5);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ReplayStreamUrl");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(ReplayStreamUrl.class, c21247617yh, arrayList, arrayList2, replayStreamUrl__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ReplayStreamUrl decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AB5.LIZ(flexDataNode);
    }
}
