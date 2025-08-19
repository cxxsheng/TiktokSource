package com.bytedance.android.livesdkapi.depend.model.live;

import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@IgnoreProtoFieldCheck
@ProtoMessage("webcast.data.MetricTrackerData")
/* loaded from: classes51.dex */
public final class MetricTrackerData implements InterfaceC2508409lX {
    public static final C21247717yi h;
    public Map<String, String> a;
    public final transient ReflectiveFlexDataNode b;

    @SerializedName("event_name")
    public String c;

    @SerializedName("is_common_metric")
    public boolean d;

    @SerializedName("current_room_tracker")
    public Map<String, String> e;

    @SerializedName("use_once_tracker")
    public Map<String, String> f;

    @SerializedName("all_room_tracker")
    public Map<String, String> g;

    public final Map<String, String> LIZ() {
        return this.g;
    }

    public final Map<String, String> LIZIZ() {
        return this.e;
    }

    public final Map<String, String> LIZJ() {
        return this.f;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public final String getEventName() {
        return this.c;
    }

    public final boolean isCommonMetric() {
        return this.d;
    }

    public final Map<String, String> getFinalUseTracker() {
        return this.a;
    }

    public MetricTrackerData() {
        this.b = new ReflectiveFlexDataNode(this);
        this.c = "";
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("event_name", 1, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("is_common_metric", 2, C260360A2d.LIZJ, null), new C21247917yk("all_room_tracker", 5, new C1607300ror(c260390A2g, c260390A2g), null), c21247917yk, new C21247917yk("current_room_tracker", 3, new C1607300ror(c260390A2g, c260390A2g), null), new C21247917yk("use_once_tracker", 4, new C1607300ror(c260390A2g, c260390A2g), null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MetricTrackerData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MetricTrackerData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        h = new C21247717yi(MetricTrackerData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MetricTrackerData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        this.c = "";
        reflectiveFlexDataNode.initWith(reader, h);
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
    }
}
