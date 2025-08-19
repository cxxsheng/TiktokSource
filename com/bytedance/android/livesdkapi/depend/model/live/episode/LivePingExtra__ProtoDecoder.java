package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C07J0;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C262430AAc;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LivePingExtra__ProtoDecoder implements IProtoDecoder<C07J0> {
    public static final C262430AAc Companion;
    public static final InterfaceC21248117ym<C07J0> META;
    public static final InterfaceC21252217zR meta_ping_duration;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262430AAc c262430AAc = new C262430AAc();
        Companion = c262430AAc;
        C21247917yk c21247917yk = new C21247917yk("ping_duration", 1, C260330A2a.LIZJ, null);
        meta_ping_duration = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        LivePingExtra__ProtoDecoder$Companion$META$1 livePingExtra__ProtoDecoder$Companion$META$1 = new LivePingExtra__ProtoDecoder$Companion$META$1(c262430AAc);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.show.EnterRecordVideoResponse.Extra");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C07J0.class, c21247617yh, arrayList, livePingExtra__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C07J0 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262430AAc.LIZ(flexDataNode);
    }
}
