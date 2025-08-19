package com.bytedance.android.livesdk.message.model;

import X.C09X5;
import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RankInfo__ProtoDecoder implements IProtoDecoder<RankInfo> {
    public static final C09X5 Companion;
    public static final InterfaceC21248117ym<RankInfo> META;
    public static final InterfaceC21252217zR meta_rank;
    public static final InterfaceC21252217zR meta_rank_type;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09X5 c09x5 = new C09X5();
        Companion = c09x5;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("rank_type", 1, c0a2z, null);
        meta_rank_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rank", 2, c0a2z, null);
        meta_rank = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        RankInfo__ProtoDecoder$Companion$META$1 rankInfo__ProtoDecoder$Companion$META$1 = new RankInfo__ProtoDecoder$Companion$META$1(c09x5);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.SunDailyRankMessage.RankInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(RankInfo.class, c21247617yh, arrayList, rankInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RankInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09X5.LIZ(flexDataNode);
    }
}
