package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C0OTH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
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

@ProtoMessage("live.ProductRefreshMessage")
/* loaded from: classes51.dex */
public final class ProductRefreshMessage extends C0OTH implements InterfaceC2508409lX {

    /* renamed from: m, reason: collision with root package name */
    public static final C21247717yi f6824m;

    @SerializedName("promotion_id")
    public long b;

    @SerializedName("channel_type")
    public long c;

    @SerializedName("channel_id")
    public long d;

    @SerializedName("action_type")
    public int e;

    @SerializedName("request_info")
    public RequestInfo f;

    @SerializedName("product_info")
    public ProductInfo g;

    @SerializedName("hot_atmosphere")
    public ECV2HotAtmosphere h;

    @SerializedName("auction_info")
    public AuctionInfo i;

    @SerializedName("auction_atmosphere")
    public AuctionAtmosphere j;

    @SerializedName("update_ts")
    public long k;
    public final transient ReflectiveFlexDataNode l;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductRefreshMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.l = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f6824m);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.l;
    }

    public ProductRefreshMessage() {
        this.l = new ReflectiveFlexDataNode(this);
    }

    @Override // X.C0OTH
    public final String LIZ() {
        try {
            String json = new Gson().toJson(this);
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.mo.pro142", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
            return toString();
        }
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("promotion_id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("channel_type", 3, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("channel_id", 4, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("action_type", 6, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk5 = new C21247917yk("request_info", 7, new C21247617yh("live.ProductRefreshMessage.RequestInfo"), AFLambdaS301S0000000_5.get$arr$(1229));
        C21247917yk c21247917yk6 = new C21247917yk("product_info", 8, new C21247617yh("live.ProductRefreshMessage.ProductInfo"), AFLambdaS301S0000000_5.get$arr$(1228));
        C21247917yk c21247917yk7 = new C21247917yk("hot_atmosphere", 9, new C21247617yh("live.HotAtmosphere"), AFLambdaS301S0000000_5.get$arr$(1227));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("auction_info", 10, new C21247617yh("live.ProductRefreshMessage.AuctionInfo"), AFLambdaS301S0000000_5.get$arr$(1226)), new C21247917yk("update_ts", 5, c0a2z, null), c21247917yk4, new C21247917yk("auction_atmosphere", 11, new C21247617yh("live.AuctionAtmosphere"), AFLambdaS301S0000000_5.get$arr$(1225)), c21247917yk5, c21247917yk, c21247917yk6, c21247917yk2, c21247917yk3, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ProductRefreshMessage.class));
        C21247617yh c21247617yh = new C21247617yh("live.ProductRefreshMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        f6824m = new C21247717yi(ProductRefreshMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
