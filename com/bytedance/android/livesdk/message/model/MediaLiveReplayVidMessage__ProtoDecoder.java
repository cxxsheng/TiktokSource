package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2437109a2;
import X.C2437209a3;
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
public final class MediaLiveReplayVidMessage__ProtoDecoder implements IProtoDecoder<C2437209a3> {
    public static final C2437109a2 Companion;
    public static final InterfaceC21248117ym<C2437209a3> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_vid;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2437109a2 c2437109a2 = new C2437109a2();
        Companion = c2437109a2;
        C21247917yk c21247917yk = new C21247917yk("vid", 2, C260390A2g.LIZJ, null);
        meta_vid = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1965));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        MediaLiveReplayVidMessage__ProtoDecoder$Companion$META$1 mediaLiveReplayVidMessage__ProtoDecoder$Companion$META$1 = new MediaLiveReplayVidMessage__ProtoDecoder$Companion$META$1(c2437109a2);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.MediaLiveReplayVidMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C2437209a3.class, c21247617yh, arrayList, mediaLiveReplayVidMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2437209a3 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2437109a2.LIZ(flexDataNode);
    }
}
