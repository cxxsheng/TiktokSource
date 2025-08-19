package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2463309eG;
import X.C2463409eH;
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
public final class DouplusIndicatorMessage__ProtoDecoder implements IProtoDecoder<C2463409eH> {
    public static final C2463309eG Companion;
    public static final InterfaceC21248117ym<C2463409eH> META;
    public static final InterfaceC21252217zR meta_buyer_nickname;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_number;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_toast;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2463309eG c2463309eG = new C2463309eG();
        Companion = c2463309eG;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("number", 2, c0a2z, null);
        meta_number = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("status", 3, c0a2z, null);
        meta_status = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("toast", 4, c260390A2g, null);
        meta_toast = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("buyer_nickname", 5, c260390A2g, null);
        meta_buyer_nickname = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1444));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk2};
        DouplusIndicatorMessage__ProtoDecoder$Companion$META$1 douplusIndicatorMessage__ProtoDecoder$Companion$META$1 = new DouplusIndicatorMessage__ProtoDecoder$Companion$META$1(c2463309eG);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.DouplusIndicatorMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C2463409eH.class, c21247617yh, arrayList, douplusIndicatorMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2463409eH decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2463309eG.LIZ(flexDataNode);
    }
}
