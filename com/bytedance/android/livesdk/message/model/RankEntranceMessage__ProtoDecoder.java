package com.bytedance.android.livesdk.message.model;

import X.C09VY;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RankEntranceMessage__ProtoDecoder implements IProtoDecoder<RankEntranceMessage> {
    public static final C09VY Companion;
    public static final InterfaceC21248117ym<RankEntranceMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_hour_enter_info;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09VY c09vy = new C09VY();
        Companion = c09vy;
        C21247917yk c21247917yk = new C21247917yk("hour_enter_info", 2, new C21247617yh("webcast.data.RankEnterInfo"), AFLambdaS301S0000000_5.get$arr$(2088));
        meta_hour_enter_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2087));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        RankEntranceMessage__ProtoDecoder$Companion$META$1 rankEntranceMessage__ProtoDecoder$Companion$META$1 = new RankEntranceMessage__ProtoDecoder$Companion$META$1(c09vy);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RankListHourEnterMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(RankEntranceMessage.class, c21247617yh, arrayList, rankEntranceMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RankEntranceMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09VY.LIZ(flexDataNode);
    }
}
