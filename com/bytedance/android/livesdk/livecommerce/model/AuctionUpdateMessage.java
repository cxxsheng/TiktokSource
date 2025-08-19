package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C0OTH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.AuctionUpdateMessage")
/* loaded from: classes51.dex */
public final class AuctionUpdateMessage extends C0OTH implements InterfaceC2508409lX {
    public static final C21247717yi i;

    @SerializedName("product_id")
    public long b;

    @SerializedName("auction_id")
    public long c;

    @SerializedName("action_type")
    public int d;

    @SerializedName("jump_schema")
    public String e;

    @SerializedName("end_time_refresh_info")
    public EndTimeRefreshInfo f;

    @SerializedName("price_refresh_info")
    public String g;
    public final transient ReflectiveFlexDataNode h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuctionUpdateMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.h = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.h;
    }

    public AuctionUpdateMessage() {
        this.h = new ReflectiveFlexDataNode(this);
    }

    @Override // X.C0OTH
    public final String LIZ() {
        try {
            String json = new Gson().toJson(this);
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.mo.AuctionUpdateMessage", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
            return toString();
        }
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("product_id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("auction_id", 2, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("action_type", 3, C260330A2a.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("jump_schema", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("end_time_refresh_info", 5, new C21247617yh("live.AuctionUpdateMessage.EndTimeRefreshInfo"), AFLambdaS301S0000000_5.get$arr$(1172));
        C21247917yk c21247917yk6 = new C21247917yk("price_refresh_info", 6, c260390A2g, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk, c21247917yk6, c21247917yk4, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AuctionUpdateMessage.class));
        C21247617yh c21247617yh = new C21247617yh("live.AuctionUpdateMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 6);
        i = new C21247717yi(AuctionUpdateMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
