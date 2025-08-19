package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C0OTH;
import X.C1607280rop;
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
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.LiveMarketingMessage")
/* loaded from: classes51.dex */
public final class LiveMarketingMessage extends C0OTH implements InterfaceC2508409lX {
    public static final C21247717yi l;

    @SerializedName("msg_type")
    public int b;

    @SerializedName("auction_success")
    public ECV2AuctionSuccess c;

    @SerializedName("auction_info")
    public ECV2AuctionInfo d;

    @SerializedName("redpack_activity_info")
    public ECV2RedpackActivityInfo e;

    @SerializedName("win_lotteryinfo")
    public ECV2WinLotteryInfo f;

    @SerializedName("lottery_info_list")
    public ECV2LotteryInfoList g;

    @SerializedName("coupon_info")
    public ECV2CouponInfo h;

    @SerializedName("task_info")
    public ECV2TaskInfo i;

    @SerializedName("product_ids")
    public List<Long> j;
    public final transient ReflectiveFlexDataNode k;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.k;
    }

    public LiveMarketingMessage() {
        this.b = 4;
        this.k = new ReflectiveFlexDataNode(this);
    }

    @Override // X.C0OTH
    public final String LIZ() {
        try {
            String json = new Gson().toJson(this);
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.mo.liv411", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
            return toString();
        }
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("msg_type", 1, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("auction_success", 3, new C21247617yh("live.AuctionSuccess"), AFLambdaS301S0000000_5.get$arr$(1214));
        C21247917yk c21247917yk3 = new C21247917yk("auction_info", 4, new C21247617yh("live.AuctionInfo"), AFLambdaS301S0000000_5.get$arr$(1213));
        C21247917yk c21247917yk4 = new C21247917yk("redpack_activity_info", 5, new C21247617yh("live.RedpackActivityInfo"), AFLambdaS301S0000000_5.get$arr$(1217));
        C21247917yk c21247917yk5 = new C21247917yk("win_lotteryinfo", 6, new C21247617yh("live.WinLotteryInfo"), AFLambdaS301S0000000_5.get$arr$(1219));
        C21247917yk c21247917yk6 = new C21247917yk("lottery_info_list", 7, new C21247617yh("live.LotteryInfoList"), AFLambdaS301S0000000_5.get$arr$(1216));
        C21247917yk c21247917yk7 = new C21247917yk("coupon_info", 8, new C21247617yh("live.CouponInfo"), AFLambdaS301S0000000_5.get$arr$(1215));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk3, new C21247917yk("product_ids", 2, new C1607280rop(C0A2Z.LIZJ), null), c21247917yk, c21247917yk6, c21247917yk2, new C21247917yk("task_info", 9, new C21247617yh("live.TaskInfo"), AFLambdaS301S0000000_5.get$arr$(1218)), c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LiveMarketingMessage.class));
        C21247617yh c21247617yh = new C21247617yh("live.LiveMarketingMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        l = new C21247717yi(LiveMarketingMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveMarketingMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.b = 4;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.k = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, l);
        if (this.j == null) {
            this.j = new ArrayList();
        }
    }
}
