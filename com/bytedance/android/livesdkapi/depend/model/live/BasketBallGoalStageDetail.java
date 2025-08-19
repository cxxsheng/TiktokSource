package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C262100A8v;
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
public final class BasketBallGoalStageDetail implements InterfaceC2508409lX {
    public static final C262100A8v Companion = new Object() { // from class: X.0A8v
    };
    public static final InterfaceC21248117ym<BasketBallGoalStageDetail> META;
    public static final InterfaceC21252217zR meta_first_period;
    public static final InterfaceC21252217zR meta_forth_period;
    public static final InterfaceC21252217zR meta_overtime;
    public static final InterfaceC21252217zR meta_second_period;
    public static final InterfaceC21252217zR meta_third_period;
    public static final InterfaceC21252217zR meta_total;
    public transient FlexDataNode dataNode;

    @SerializedName("first_period")
    public int first_period;

    @SerializedName("forth_period")
    public int forth_period;

    @SerializedName("overtime")
    public int overtime;

    @SerializedName("second_period")
    public int second_period;

    @SerializedName("third_period")
    public int third_period;

    @SerializedName("total")
    public int total;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BasketBallGoalStageDetail(ProtoReader reader) {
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

    public BasketBallGoalStageDetail() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A8v] */
    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("first_period", 1, c260330A2a, null);
        meta_first_period = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("second_period", 2, c260330A2a, null);
        meta_second_period = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("third_period", 3, c260330A2a, null);
        meta_third_period = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("forth_period", 4, c260330A2a, null);
        meta_forth_period = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("overtime", 5, c260330A2a, null);
        meta_overtime = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("total", 6, c260330A2a, null);
        meta_total = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk6, c21247917yk, c21247917yk4, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BasketBallGoalStageDetail.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BasketBallGoalStageDetail");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(BasketBallGoalStageDetail.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
