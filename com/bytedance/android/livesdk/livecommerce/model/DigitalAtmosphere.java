package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C0A3L;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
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

@ProtoMessage("live.DigitalAtmosphere")
/* loaded from: classes51.dex */
public final class DigitalAtmosphere implements InterfaceC2508409lX {
    public static final C0A3L Companion = new Object() { // from class: X.0A3L
    };
    public static final InterfaceC21248117ym<DigitalAtmosphere> META;
    public static final InterfaceC21252217zR meta_data;
    public static final InterfaceC21252217zR meta_frequency_count;
    public static final InterfaceC21252217zR meta_frequency_key;

    @SerializedName("data")
    public AtmosphereData data;
    public transient FlexDataNode dataNode;

    @SerializedName("frequency_count")
    public long frequencyCount;

    @SerializedName("frequency_key")
    public String frequencyKey;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DigitalAtmosphere(ProtoReader reader) {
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

    public DigitalAtmosphere() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3L] */
    static {
        C21247917yk c21247917yk = new C21247917yk("frequency_key", 1, C260390A2g.LIZJ, null);
        meta_frequency_key = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("frequency_count", 2, C0A2Z.LIZJ, null);
        meta_frequency_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("data", 3, new C21247617yh("live.AtmosphereData"), AFLambdaS301S0000000_5.get$arr$(1175));
        meta_data = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(DigitalAtmosphere.class));
        C21247617yh c21247617yh = new C21247617yh("live.DigitalAtmosphere");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(DigitalAtmosphere.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
