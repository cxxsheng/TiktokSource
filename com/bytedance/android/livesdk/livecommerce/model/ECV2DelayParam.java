package com.bytedance.android.livesdk.livecommerce.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260750A3q;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.DelayParam")
/* loaded from: classes51.dex */
public final class ECV2DelayParam implements InterfaceC2508409lX {
    public static final C260750A3q Companion = new Object() { // from class: X.0A3q
    };
    public static final InterfaceC21248117ym<ECV2DelayParam> META;
    public static final InterfaceC21252217zR meta_delay_strategy;
    public static final InterfaceC21252217zR meta_max_delay_ms;
    public static final InterfaceC21252217zR meta_min_delay_ms;
    public transient FlexDataNode dataNode;

    @SerializedName("delay_strategy")
    public int delayStrategy;

    @SerializedName("max_delay_ms")
    public long maxDelayMs;

    @SerializedName("min_delay_ms")
    public long minDelayMs;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public ECV2DelayParam() {
        this.minDelayMs = -1L;
        this.maxDelayMs = -1L;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3q] */
    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("delay_strategy", 1, c260330A2a, null);
        meta_delay_strategy = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("min_delay_ms", 2, c260330A2a, null);
        meta_min_delay_ms = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("max_delay_ms", 3, c260330A2a, null);
        meta_max_delay_ms = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2DelayParam.class));
        C21247617yh c21247617yh = new C21247617yh("live.DelayParam");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(ECV2DelayParam.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2DelayParam(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.minDelayMs = -1L;
        this.maxDelayMs = -1L;
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
