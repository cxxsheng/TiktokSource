package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C0A3K;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.CountdownAtmosphere")
/* loaded from: classes51.dex */
public final class CountdownAtmosphere implements InterfaceC2508409lX {
    public static final C0A3K Companion = new Object() { // from class: X.0A3K
    };
    public static final InterfaceC21248117ym<CountdownAtmosphere> META;
    public static final InterfaceC21252217zR meta_data;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_start_time;

    @SerializedName("data")
    public AtmosphereData data;
    public transient FlexDataNode dataNode;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("start_time")
    public long startTime;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CountdownAtmosphere(ProtoReader reader) {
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

    public CountdownAtmosphere() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3K] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("start_time", 1, c0a2z, null);
        meta_start_time = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("end_time", 2, c0a2z, null);
        meta_end_time = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("data", 3, new C21247617yh("live.AtmosphereData"), AFLambdaS301S0000000_5.get$arr$(1174));
        meta_data = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CountdownAtmosphere.class));
        C21247617yh c21247617yh = new C21247617yh("live.CountdownAtmosphere");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(CountdownAtmosphere.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
