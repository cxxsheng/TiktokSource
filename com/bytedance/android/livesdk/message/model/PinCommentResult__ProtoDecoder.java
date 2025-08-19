package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2438309aE;
import X.C2438409aF;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PinCommentResult__ProtoDecoder implements IProtoDecoder<C2438409aF> {
    public static final C2438309aE Companion;
    public static final InterfaceC21248117ym<C2438409aF> META;
    public static final InterfaceC21252217zR meta_event_time;
    public static final InterfaceC21252217zR meta_new_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2438309aE c2438309aE = new C2438309aE();
        Companion = c2438309aE;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("event_time", 1, c0a2z, null);
        meta_event_time = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("new_id", 2, c0a2z, null);
        meta_new_id = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        PinCommentResult__ProtoDecoder$Companion$META$1 pinCommentResult__ProtoDecoder$Companion$META$1 = new PinCommentResult__ProtoDecoder$Companion$META$1(c2438309aE);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.CommentHighlightResponse.Response");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C2438409aF.class, c21247617yh, arrayList, pinCommentResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2438409aF decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2438309aE.LIZ(flexDataNode);
    }
}
