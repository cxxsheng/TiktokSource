package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AP1;
import X.C0AP2;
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
public final class BattleStarActivityGradeMedal__ProtoDecoder implements IProtoDecoder<C0AP2> {
    public static final C0AP1 Companion;
    public static final InterfaceC21248117ym<C0AP2> META;
    public static final InterfaceC21252217zR meta_grade_medal;
    public static final InterfaceC21252217zR meta_level_image;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AP1 c0ap1 = new C0AP1();
        Companion = c0ap1;
        C21247917yk c21247917yk = new C21247917yk("grade_medal", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2519));
        meta_grade_medal = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("level_image", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2520));
        meta_level_image = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        BattleStarActivityGradeMedal__ProtoDecoder$Companion$META$1 battleStarActivityGradeMedal__ProtoDecoder$Companion$META$1 = new BattleStarActivityGradeMedal__ProtoDecoder$Companion$META$1(c0ap1);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleStarActivityGradeMedal");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0AP2.class, c21247617yh, arrayList, battleStarActivityGradeMedal__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AP2 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AP1.LIZ(flexDataNode);
    }
}
