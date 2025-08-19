package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AP0;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C266300AOz;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BattleStarActivityGrade__ProtoDecoder implements IProtoDecoder<C0AP0> {
    public static final C266300AOz Companion;
    public static final InterfaceC21248117ym<C0AP0> META;
    public static final InterfaceC21252217zR meta_grade;
    public static final InterfaceC21252217zR meta_level;
    public static final InterfaceC21252217zR meta_star_activity_grade_medal;
    public static final InterfaceC21252217zR meta_star_count;
    public static final InterfaceC21252217zR meta_target_star_count;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C266300AOz c266300AOz = new C266300AOz();
        Companion = c266300AOz;
        C21247917yk c21247917yk = new C21247917yk("grade", 1, C260390A2g.LIZJ, null);
        meta_grade = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("level", 2, c0a2z, null);
        meta_level = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("star_count", 3, c0a2z, null);
        meta_star_count = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("target_star_count", 4, c0a2z, null);
        meta_target_star_count = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("star_activity_grade_medal", 5, new C21247617yh("webcast.data.BattleStarActivityGradeMedal"), AFLambdaS301S0000000_5.get$arr$(2521));
        meta_star_activity_grade_medal = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk4, c21247917yk5, c21247917yk3};
        BattleStarActivityGrade__ProtoDecoder$Companion$META$1 battleStarActivityGrade__ProtoDecoder$Companion$META$1 = new BattleStarActivityGrade__ProtoDecoder$Companion$META$1(c266300AOz);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleStarActivityGrade");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C0AP0.class, c21247617yh, arrayList, battleStarActivityGrade__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AP0 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266300AOz.LIZ(flexDataNode);
    }
}
