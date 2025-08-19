package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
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
public final class PaidLiveCamBaseInfo implements IPaidLiveCamBaseInfo, InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("paid_live_type")
    public int b;

    @SerializedName("ticket_session_id")
    public long c;

    @SerializedName("ticket_price")
    public long d;

    @SerializedName("view_right")
    public int e;

    @SerializedName("delivery")
    public int f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaidLiveCamBaseInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveCamBaseInfo
    public int getPaidLiveType() {
        return this.b;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveCamBaseInfo
    public final void setDelivery(int i) {
        this.f = i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveCamBaseInfo
    public final void setViewRight(int i) {
        this.e = i;
    }

    public PaidLiveCamBaseInfo() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("paid_live_type", 1, c260330A2a, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("ticket_session_id", 2, c0a2z, null), new C21247917yk("delivery", 5, c260330A2a, null), new C21247917yk("ticket_price", 3, c0a2z, null), new C21247917yk("view_right", 4, c260330A2a, null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PaidLiveCamBaseInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PaidLiveBaseInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(PaidLiveCamBaseInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
