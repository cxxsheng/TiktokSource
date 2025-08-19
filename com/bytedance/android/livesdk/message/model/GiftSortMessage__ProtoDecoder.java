package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2476209gL;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GiftSortMessage__ProtoDecoder implements IProtoDecoder<GiftSortMessage> {
    public static final C2476209gL Companion;
    public static final InterfaceC21248117ym<GiftSortMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_message_type;
    public static final InterfaceC21252217zR meta_min_consume_level;
    public static final InterfaceC21252217zR meta_scene_insert_strategy;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2476209gL c2476209gL = new C2476209gL();
        Companion = c2476209gL;
        C21247917yk c21247917yk = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 2, C260330A2a.LIZJ, null);
        meta_message_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("min_consume_level", 3, C0A2Z.LIZJ, null);
        meta_min_consume_level = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("scene_insert_strategy", 4, new C21247617yh("webcast.data.GiftSortStrategy"), AFLambdaS301S0000000_5.get$arr$(1521));
        meta_scene_insert_strategy = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1520));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk, c21247917yk3};
        GiftSortMessage__ProtoDecoder$Companion$META$1 giftSortMessage__ProtoDecoder$Companion$META$1 = new GiftSortMessage__ProtoDecoder$Companion$META$1(c2476209gL);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GiftSortMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(GiftSortMessage.class, c21247617yh, arrayList, arrayList2, giftSortMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GiftSortMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2476209gL.LIZ(flexDataNode);
    }
}
