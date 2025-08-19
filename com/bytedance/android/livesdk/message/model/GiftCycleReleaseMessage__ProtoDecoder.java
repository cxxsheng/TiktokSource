package com.bytedance.android.livesdk.message.model;

import X.C07JJ;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2464009eN;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GiftCycleReleaseMessage__ProtoDecoder implements IProtoDecoder<C07JJ> {
    public static final C2464009eN Companion;
    public static final InterfaceC21248117ym<C07JJ> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_gift_icon;
    public static final InterfaceC21252217zR meta_gift_ids;
    public static final InterfaceC21252217zR meta_release_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2464009eN c2464009eN = new C2464009eN();
        Companion = c2464009eN;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("release_id", 2, c0a2z, null);
        meta_release_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("gift_icon", 3, new C21247617yh("webcast.im.GiftCycleReleaseMessage.GiftIcon"), AFLambdaS301S0000000_5.get$arr$(1509));
        meta_gift_icon = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("gift_ids", 4, new C1607280rop(c0a2z), null);
        meta_gift_ids = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1508));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk2, c21247917yk3};
        GiftCycleReleaseMessage__ProtoDecoder$Companion$META$1 giftCycleReleaseMessage__ProtoDecoder$Companion$META$1 = new GiftCycleReleaseMessage__ProtoDecoder$Companion$META$1(c2464009eN);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GiftCycleReleaseMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C07JJ.class, c21247617yh, arrayList, giftCycleReleaseMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C07JJ decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2464009eN.LIZ(flexDataNode);
    }
}
