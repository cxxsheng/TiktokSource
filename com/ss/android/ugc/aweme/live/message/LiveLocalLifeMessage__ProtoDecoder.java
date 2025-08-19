package com.ss.android.ugc.aweme.live.message;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2477309gW;
import X.C260330A2a;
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
public final class LiveLocalLifeMessage__ProtoDecoder implements IProtoDecoder<LiveLocalLifeMessage> {
    public static final C2477309gW Companion;
    public static final InterfaceC21248117ym<LiveLocalLifeMessage> META;
    public static final InterfaceC21252217zR meta_body;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754645476591L;

    static {
        C2477309gW c2477309gW = new C2477309gW();
        Companion = c2477309gW;
        C21247917yk c21247917yk = new C21247917yk("body", 3, C260390A2g.LIZJ, null);
        meta_body = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("type", 2, C260330A2a.LIZJ, null);
        meta_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(3213));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        LiveLocalLifeMessage__ProtoDecoder$Companion$META$1 liveLocalLifeMessage__ProtoDecoder$Companion$META$1 = new LiveLocalLifeMessage__ProtoDecoder$Companion$META$1(c2477309gW);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.DataLifeLiveMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(LiveLocalLifeMessage.class, c21247617yh, arrayList, liveLocalLifeMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LiveLocalLifeMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2477309gW.LIZ(flexDataNode);
    }
}
