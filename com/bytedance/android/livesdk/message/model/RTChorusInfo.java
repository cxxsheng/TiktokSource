package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class RTChorusInfo implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("chorus_id")
    public Long b;

    @SerializedName("dress_id")
    public Long c;

    @SerializedName("stage")
    public Integer d;

    @SerializedName("chorus_id_str")
    public String e;

    @SerializedName("cdn_singer_only")
    public long f;

    public final Long getChorusId() {
        return this.b;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final Integer getStage() {
        return this.d;
    }

    public final void setStage(Integer num) {
        this.d = num;
    }

    public RTChorusInfo() {
        this.a = new ReflectiveFlexDataNode(this);
        this.d = Integer.valueOf(RealTimeChorusStage.RealTimeChorusStage_Normal.getValue());
        this.e = "";
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTChorusInfo(chorusId=");
        sb.append(getChorusId());
        sb.append(", dressId=");
        sb.append(this.c);
        sb.append(", stage=");
        sb.append(getStage());
        sb.append(", displayList=");
        sb.append((Object) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("chorus_id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("dress_id", 2, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("cdn_singer_only", 5, c0a2z, null), new C21247917yk("stage", 3, C260330A2a.LIZJ, null), c21247917yk, new C21247917yk("chorus_id_str", 4, C260390A2g.LIZJ, null), c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RTChorusInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RealTimeChorusInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(RTChorusInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RTChorusInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.d = Integer.valueOf(RealTimeChorusStage.RealTimeChorusStage_Normal.getValue());
        this.e = "";
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
