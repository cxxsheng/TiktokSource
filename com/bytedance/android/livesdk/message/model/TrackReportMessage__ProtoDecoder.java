package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2466309ek;
import X.C2466409el;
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
public final class TrackReportMessage__ProtoDecoder implements IProtoDecoder<C2466409el> {
    public static final C2466309ek Companion;
    public static final InterfaceC21248117ym<C2466409el> META;
    public static final InterfaceC21252217zR meta_biz_extra;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_event_time;
    public static final InterfaceC21252217zR meta_event_type;
    public static final InterfaceC21252217zR meta_open_room_id;
    public static final InterfaceC21252217zR meta_unique_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2466309ek c2466309ek = new C2466309ek();
        Companion = c2466309ek;
        C21247917yk c21247917yk = new C21247917yk("event_type", 2, C260330A2a.LIZJ, null);
        meta_event_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("event_time", 3, C0A2Z.LIZJ, null);
        meta_event_time = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("unique_id", 4, c260390A2g, null);
        meta_unique_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("open_room_id", 5, c260390A2g, null);
        meta_open_room_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("biz_extra", 255, c260390A2g, null);
        meta_biz_extra = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2258));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk6, c21247917yk2, c21247917yk5, c21247917yk4};
        TrackReportMessage__ProtoDecoder$Companion$META$1 trackReportMessage__ProtoDecoder$Companion$META$1 = new TrackReportMessage__ProtoDecoder$Companion$META$1(c2466309ek);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ContentOpenTrackReportMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C2466409el.class, c21247617yh, arrayList, trackReportMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2466409el decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2466309ek.LIZ(flexDataNode);
    }
}
