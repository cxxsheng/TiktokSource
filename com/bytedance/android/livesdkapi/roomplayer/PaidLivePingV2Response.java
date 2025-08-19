package com.bytedance.android.livesdkapi.roomplayer;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2513509mM;
import X.C260330A2a;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class PaidLivePingV2Response implements InterfaceC2508409lX {
    public static final C21247717yi k;
    public String a;
    public long b;

    @SerializedName("ret_type")
    public int c;

    @SerializedName("right_type")
    public int d;

    @SerializedName("duration")
    public long e;

    @SerializedName("delivery")
    public int f;

    @SerializedName("biz_extra")
    public C2513509mM g;

    @SerializedName("refresh_time")
    public long h;

    @SerializedName("paid_live_type")
    public int i;
    public final transient ReflectiveFlexDataNode j;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.j;
    }

    public final long getParentTicketId() {
        return this.b;
    }

    public PaidLivePingV2Response() {
        this.a = "";
        this.j = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("ret_type", 1, c0a2z, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("duration", 2, c0a2z, null), new C21247917yk("delivery", 3, c260330A2a, null), c21247917yk, new C21247917yk("right_type", 9, c260330A2a, null), new C21247917yk("biz_extra", 4, new C21247617yh("webcast.api.room.PaidLiveBizExtra"), AFLambdaS301S0000000_5.get$arr$(3196)), new C21247917yk("refresh_time", 5, c0a2z, null), new C21247917yk("paid_live_type", 6, c260330A2a, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PaidLivePingV2Response.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.PaidLiveData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        k = new C21247717yi(PaidLivePingV2Response.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setParentTicketId(long j) {
        this.b = j;
    }

    public final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaidLivePingV2Response(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.j = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, k);
    }
}
