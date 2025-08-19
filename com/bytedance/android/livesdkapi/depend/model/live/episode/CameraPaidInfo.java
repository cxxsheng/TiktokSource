package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C07P2;
import X.C0A1Y;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2557409tR;
import X.C260330A2a;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.pay.AsyncAuthData;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class CameraPaidInfo implements C07P2, InterfaceC2508409lX {
    public static final C21247717yi h;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("max_duration")
    public int b;

    @SerializedName("duration")
    public long c;

    @SerializedName("price_info")
    public C2557409tR d;

    @SerializedName("paid_live_base_info")
    public PaidLiveCamBaseInfo e;

    @SerializedName("paid_live_biz_extra")
    public C0A1Y f;

    @SerializedName("async_auth_data")
    public AsyncAuthData g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CameraPaidInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    @Override // X.C07P2
    public final PaidLiveCamBaseInfo LIZ() {
        return this.e;
    }

    public CameraPaidInfo() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("max_duration", 1, C260330A2a.LIZJ, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("duration", 2, C0A2Z.LIZJ, null), new C21247917yk("price_info", 3, new C21247617yh("webcast.data.CameraPaidInfo.PriceInfo"), AFLambdaS301S0000000_5.get$arr$(2828)), new C21247917yk("async_auth_data", 6, new C21247617yh("webcast.data.AsyncAuthData"), AFLambdaS301S0000000_5.get$arr$(2825)), new C21247917yk("paid_live_base_info", 4, new C21247617yh("webcast.data.PaidLiveBaseInfo"), AFLambdaS301S0000000_5.get$arr$(2826)), c21247917yk, new C21247917yk("paid_live_biz_extra", 5, new C21247617yh("webcast.data.CameraPaidInfo.PaidLiveBizExtra"), AFLambdaS301S0000000_5.get$arr$(2827))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CameraPaidInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CameraPaidInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(CameraPaidInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final String toString() {
        int paidLiveType;
        String string;
        String string2;
        String string3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraPaidInfo{paidType=");
        PaidLiveCamBaseInfo paidLiveCamBaseInfo = this.e;
        int i = 0;
        if (paidLiveCamBaseInfo != null) {
            paidLiveType = paidLiveCamBaseInfo.getPaidLiveType();
        } else {
            paidLiveType = 0;
        }
        sb.append(paidLiveType);
        sb.append(", viewRight=");
        PaidLiveCamBaseInfo paidLiveCamBaseInfo2 = this.e;
        if (paidLiveCamBaseInfo2 != null) {
            i = paidLiveCamBaseInfo2.e;
        }
        sb.append(i);
        sb.append(", keepAliveTime");
        AsyncAuthData asyncAuthData = this.g;
        String string4 = null;
        if (asyncAuthData != null) {
            string = Long.valueOf(asyncAuthData.keepAliveTime).toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", asyncAuthAb");
        AsyncAuthData asyncAuthData2 = this.g;
        if (asyncAuthData2 != null) {
            string2 = Long.valueOf(asyncAuthData2.asyncAuthAB).toString();
        } else {
            string2 = null;
        }
        sb.append(string2);
        sb.append(", buffer");
        AsyncAuthData asyncAuthData3 = this.g;
        if (asyncAuthData3 != null) {
            string3 = Long.valueOf(asyncAuthData3.tempWatchBuffer).toString();
        } else {
            string3 = null;
        }
        sb.append(string3);
        sb.append(", needRefreshStream");
        AsyncAuthData asyncAuthData4 = this.g;
        if (asyncAuthData4 != null) {
            string4 = Long.valueOf(asyncAuthData4.needRefreshStream).toString();
        }
        sb.append(string4);
        sb.append("'}");
        return StringBuilderCache.release(sb);
    }
}
