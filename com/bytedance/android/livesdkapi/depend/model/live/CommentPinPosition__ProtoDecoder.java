package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AGD;
import X.C0AGE;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260370A2e;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CommentPinPosition__ProtoDecoder implements IProtoDecoder<C0AGE> {
    public static final C0AGD Companion;
    public static final InterfaceC21248117ym<C0AGE> META;
    public static final InterfaceC21252217zR meta_event_time;
    public static final InterfaceC21252217zR meta_x;
    public static final InterfaceC21252217zR meta_y;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AGD c0agd = new C0AGD();
        Companion = c0agd;
        C260370A2e c260370A2e = C260370A2e.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("y", 2, c260370A2e, null);
        meta_y = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("x", 1, c260370A2e, null);
        meta_x = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("event_time", 3, C0A2Z.LIZJ, null);
        meta_event_time = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        CommentPinPosition__ProtoDecoder$Companion$META$1 commentPinPosition__ProtoDecoder$Companion$META$1 = new CommentPinPosition__ProtoDecoder$Companion$META$1(c0agd);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CommentWallPosition");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C0AGE.class, c21247617yh, arrayList, commentPinPosition__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AGE decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AGD.LIZ(flexDataNode);
    }
}
