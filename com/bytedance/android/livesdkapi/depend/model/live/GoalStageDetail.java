package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C262110A8w;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class GoalStageDetail implements InterfaceC2508409lX {
    public static final C262110A8w Companion = new Object() { // from class: X.0A8w
    };
    public static final InterfaceC21248117ym<GoalStageDetail> META;
    public static final InterfaceC21252217zR meta_first_half_goal;
    public static final InterfaceC21252217zR meta_overtime;
    public static final InterfaceC21252217zR meta_second_half_goal;
    public static final InterfaceC21252217zR meta_shots;
    public static final InterfaceC21252217zR meta_total;
    public transient FlexDataNode dataNode;

    @SerializedName("first_half_goal")
    public String firstHalfGoal;

    @SerializedName("overtime")
    public String overtime;

    @SerializedName("second_half_goal")
    public String secondHalfGoal;

    @SerializedName("shots")
    public String shots;

    @SerializedName("total")
    public String total;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GoalStageDetail(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public GoalStageDetail() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A8w] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("first_half_goal", 1, c260390A2g, null);
        meta_first_half_goal = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("second_half_goal", 2, c260390A2g, null);
        meta_second_half_goal = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("overtime", 3, c260390A2g, null);
        meta_overtime = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("shots", 4, c260390A2g, null);
        meta_shots = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("total", 5, c260390A2g, null);
        meta_total = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk2, c21247917yk3, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GoalStageDetail.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GoalStageDetail");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(GoalStageDetail.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
