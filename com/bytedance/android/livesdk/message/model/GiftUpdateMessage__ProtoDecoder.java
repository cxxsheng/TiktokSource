package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2476309gM;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GiftUpdateMessage__ProtoDecoder implements IProtoDecoder<GiftUpdateMessage> {
    public static final C2476309gM Companion;
    public static final InterfaceC21248117ym<GiftUpdateMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_gift_sort_strategy;
    public static final InterfaceC21252217zR meta_update_gift_ids;
    public static final InterfaceC21252217zR meta_update_type;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2476309gM c2476309gM = new C2476309gM();
        Companion = c2476309gM;
        C21247917yk c21247917yk = new C21247917yk("update_type", 2, C260330A2a.LIZJ, null);
        meta_update_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("update_gift_ids", 3, new C1607280rop(C0A2Z.LIZJ), null);
        meta_update_gift_ids = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("gift_sort_strategy", 5, new C21247617yh("webcast.data.GiftSortStrategy"), AFLambdaS301S0000000_5.get$arr$(1523));
        meta_gift_sort_strategy = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1522));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk3, c21247917yk2};
        GiftUpdateMessage__ProtoDecoder$Companion$META$1 giftUpdateMessage__ProtoDecoder$Companion$META$1 = new GiftUpdateMessage__ProtoDecoder$Companion$META$1(c2476309gM);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GiftUpdateMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(GiftUpdateMessage.class, c21247617yh, arrayList, arrayList2, giftUpdateMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GiftUpdateMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2476309gM.LIZ(flexDataNode);
    }
}
