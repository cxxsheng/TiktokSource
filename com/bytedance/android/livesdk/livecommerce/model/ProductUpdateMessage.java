package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C0OTH;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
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
import kotlin.Deprecated;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Deprecated(message = "use live.ProductRefreshMessage instead")
@ProtoMessage("live.ProductUpdateMessage")
/* loaded from: classes51.dex */
public final class ProductUpdateMessage extends C0OTH implements InterfaceC2508409lX {
    public static final C21247717yi q;

    @SerializedName("updated_product_ids")
    public List<Long> b;

    @SerializedName("update_type")
    public int c;

    @SerializedName("sold_out")
    public boolean d;

    @SerializedName("can_sold")
    public boolean e;

    @SerializedName("updated_product_info")
    public ECV2UpdatedProductInfo f;

    @SerializedName("updated_coupon_info")
    public ECV2UpdatedCouponInfo g;

    @SerializedName("updated_campaign_info")
    public ECV2UpdatedCampaignInfo h;

    @SerializedName("update_timestamp")
    public long i;

    @SerializedName("update_sku_info")
    public ECV2UpdatedSkuInfo j;

    @SerializedName("updated_commentary_video_info")
    public ECV2UpdatedCommentaryVideoInfo k;

    @SerializedName("updated_group_info")
    public ECV2UpdatedGroupInfo l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("hot_atmosphere")
    public ECV2HotAtmosphere f6825m;

    @SerializedName("promotion_header_interaction")
    public ECV2InteractionData n;

    @SerializedName("bid_info")
    public ECV2BidInfo o;
    public final transient ReflectiveFlexDataNode p;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductUpdateMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.p = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, q);
        if (this.b == null) {
            this.b = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.p;
    }

    public ProductUpdateMessage() {
        this.p = new ReflectiveFlexDataNode(this);
    }

    @Override // X.C0OTH
    public final String LIZ() {
        try {
            String json = new Gson().toJson(this);
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.mo.pro249", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
            return toString();
        }
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("updated_product_ids", 1, new C1607280rop(c0a2z), null);
        C21247917yk c21247917yk2 = new C21247917yk("update_type", 2, C260330A2a.LIZJ, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("sold_out", 5, c260360A2d, null);
        C21247917yk c21247917yk4 = new C21247917yk("can_sold", 13, c260360A2d, null);
        C21247917yk c21247917yk5 = new C21247917yk("updated_product_info", 4, new C21247617yh("live.UpdatedProductInfo"), AFLambdaS301S0000000_5.get$arr$(1238));
        C21247917yk c21247917yk6 = new C21247917yk("updated_coupon_info", 6, new C21247617yh("live.UpdatedCouponInfo"), AFLambdaS301S0000000_5.get$arr$(1236));
        C21247917yk c21247917yk7 = new C21247917yk("updated_campaign_info", 7, new C21247617yh("live.UpdatedCampaignInfo"), AFLambdaS301S0000000_5.get$arr$(1234));
        C21247917yk c21247917yk8 = new C21247917yk("update_timestamp", 8, c0a2z, null);
        C21247917yk c21247917yk9 = new C21247917yk("update_sku_info", 9, new C21247617yh("live.UpdatedSkuInfo"), AFLambdaS301S0000000_5.get$arr$(1233));
        C21247917yk c21247917yk10 = new C21247917yk("updated_commentary_video_info", 10, new C21247617yh("live.UpdatedCommentaryVideoInfo"), AFLambdaS301S0000000_5.get$arr$(1235));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, new C21247917yk("bid_info", 15, new C21247617yh("live.BidInfo"), AFLambdaS301S0000000_5.get$arr$(1230)), c21247917yk9, c21247917yk7, new C21247917yk("updated_group_info", 11, new C21247617yh("live.UpdatedGroupInfo"), AFLambdaS301S0000000_5.get$arr$(1237)), c21247917yk, c21247917yk8, c21247917yk4, c21247917yk3, c21247917yk5, c21247917yk10, new C21247917yk("hot_atmosphere", 12, new C21247617yh("live.HotAtmosphere"), AFLambdaS301S0000000_5.get$arr$(1231)), new C21247917yk("promotion_header_interaction", 14, new C21247617yh("live.InteractionData"), AFLambdaS301S0000000_5.get$arr$(1232))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ProductUpdateMessage.class));
        C21247617yh c21247617yh = new C21247617yh("live.ProductUpdateMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 14);
        q = new C21247717yi(ProductUpdateMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
