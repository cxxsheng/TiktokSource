package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2454609cr;
import X.C2454709cs;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AnchorBoostMessage__ProtoDecoder implements IProtoDecoder<C2454709cs> {
    public static final C2454609cr Companion;
    public static final InterfaceC21248117ym<C2454709cs> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_data;
    public static final InterfaceC21252217zR meta_public_area_common;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2454609cr c2454609cr = new C2454609cr();
        Companion = c2454609cr;
        C21247917yk c21247917yk = new C21247917yk("data", 2, new C21247617yh("webcast.im.AnchorBoost"), AFLambdaS301S0000000_5.get$arr$(1277));
        meta_data = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("public_area_common", 3, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(1278));
        meta_public_area_common = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1276));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AnchorBoostMessage__ProtoDecoder$Companion$META$1 anchorBoostMessage__ProtoDecoder$Companion$META$1 = new AnchorBoostMessage__ProtoDecoder$Companion$META$1(c2454609cr);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AnchorBoostMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2454709cs.class, c21247617yh, arrayList, anchorBoostMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2454709cs decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2454609cr.LIZ(flexDataNode);
    }
}
