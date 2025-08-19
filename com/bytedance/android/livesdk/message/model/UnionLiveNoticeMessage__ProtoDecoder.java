package com.bytedance.android.livesdk.message.model;

import X.C09XR;
import X.C1607300ror;
import X.C1870407Ed;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
public final class UnionLiveNoticeMessage__ProtoDecoder implements IProtoDecoder<C1870407Ed> {
    public static final C09XR Companion;
    public static final InterfaceC21248117ym<C1870407Ed> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_schema;
    public static final InterfaceC21252217zR meta_text;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09XR c09xr = new C09XR();
        Companion = c09xr;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("text", 2, c260390A2g, null);
        meta_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("schema", 3, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_schema = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("duration", 4, C260330A2a.LIZJ, null);
        meta_duration = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2262));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk};
        UnionLiveNoticeMessage__ProtoDecoder$Companion$META$1 unionLiveNoticeMessage__ProtoDecoder$Companion$META$1 = new UnionLiveNoticeMessage__ProtoDecoder$Companion$META$1(c09xr);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.UnionAnchorMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C1870407Ed.class, c21247617yh, arrayList, unionLiveNoticeMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1870407Ed decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09XR.LIZ(flexDataNode);
    }
}
