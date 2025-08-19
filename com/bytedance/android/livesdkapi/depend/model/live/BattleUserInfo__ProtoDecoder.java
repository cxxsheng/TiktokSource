package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AP3;
import X.C0AP4;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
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
public final class BattleUserInfo__ProtoDecoder implements IProtoDecoder<C0AP4> {
    public static final C0AP3 Companion;
    public static final InterfaceC21248117ym<C0AP4> META;
    public static final InterfaceC21252217zR meta_consecutive_record;
    public static final InterfaceC21252217zR meta_grade;
    public static final InterfaceC21252217zR meta_grade_change;
    public static final InterfaceC21252217zR meta_multi_pk_team_id;
    public static final InterfaceC21252217zR meta_pk_result;
    public static final InterfaceC21252217zR meta_pk_role;
    public static final InterfaceC21252217zR meta_tags;
    public static final InterfaceC21252217zR meta_team_coach_score;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AP3 c0ap3 = new C0AP3();
        Companion = c0ap3;
        C21247917yk c21247917yk = new C21247917yk("user", 1, new C21247617yh("webcast.data.BattleUserInfo.BaseUserInfo"), AFLambdaS301S0000000_5.get$arr$(2527));
        meta_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("tags", 2, new C1607280rop(new C21247617yh("webcast.data.BattleRivalTag")), AFLambdaS301S0000000_5.get$arr$(2526));
        meta_tags = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("consecutive_record", 3, new C21247617yh("webcast.data.BattleConsecutiveRecordInfo"), AFLambdaS301S0000000_5.get$arr$(2523));
        meta_consecutive_record = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("grade", 4, new C21247617yh("webcast.data.BattleStarActivityGrade"), AFLambdaS301S0000000_5.get$arr$(2524));
        meta_grade = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("grade_change", 5, new C21247617yh("webcast.data.BattleStarActivityGradeChange"), AFLambdaS301S0000000_5.get$arr$(2525));
        meta_grade_change = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("team_coach_score", 6, C260390A2g.LIZJ, null);
        meta_team_coach_score = c21247917yk6;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("pk_role", 7, c260330A2a, null);
        meta_pk_role = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("pk_result", 8, c260330A2a, null);
        meta_pk_result = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("multi_pk_team_id", 10, C0A2Z.LIZJ, null);
        meta_multi_pk_team_id = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk3, c21247917yk5, c21247917yk4, c21247917yk6, c21247917yk7, c21247917yk, c21247917yk8, c21247917yk2};
        BattleUserInfo__ProtoDecoder$Companion$META$1 battleUserInfo__ProtoDecoder$Companion$META$1 = new BattleUserInfo__ProtoDecoder$Companion$META$1(c0ap3);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleUserInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(C0AP4.class, c21247617yh, arrayList, battleUserInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AP4 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AP3.LIZ(flexDataNode);
    }
}
