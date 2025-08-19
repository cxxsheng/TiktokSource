package com.bytedance.android.livesdk.rank;

import X.C09VM;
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
public final class RankEntranceResponse__ProtoDecoder implements IProtoDecoder<RankEntranceResponse> {
    public static final C09VM Companion;
    public static final InterfaceC21248117ym<RankEntranceResponse> META;
    public static final InterfaceC21252217zR meta_hour_enter_info;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09VM c09vm = new C09VM();
        Companion = c09vm;
        C21247917yk c21247917yk = new C21247917yk("hour_enter_info", 1, new C21247617yh("webcast.data.RankEnterInfo"), AFLambdaS301S0000000_5.get$arr$(2346));
        meta_hour_enter_info = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        RankEntranceResponse__ProtoDecoder$Companion$META$1 rankEntranceResponse__ProtoDecoder$Companion$META$1 = new RankEntranceResponse__ProtoDecoder$Companion$META$1(c09vm);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ranklist.RankListHourEnterResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(RankEntranceResponse.class, c21247617yh, arrayList, rankEntranceResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RankEntranceResponse decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09VM.LIZ(flexDataNode);
    }
}
