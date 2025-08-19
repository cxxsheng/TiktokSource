package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2509809ll;
import X.C2510009ln;
import X.C2556909tM;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class SKU implements InterfaceC2508409lX {
    public static final C21247717yi y;

    @SerializedName("id")
    public String a;

    @SerializedName("category")
    public int b;

    @SerializedName("price")
    public long c;

    @SerializedName("sale_start_time")
    public long d;

    @SerializedName("sale_end_time")
    public long e;

    @SerializedName("refundable")
    public int f;

    @SerializedName("cover_uri")
    public String g;

    @SerializedName("cover")
    public IImageModel h;

    @SerializedName("introduction")
    public String i;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String j;

    @SerializedName("sale_status")
    public int k;

    @SerializedName("product_id")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("related_sku_simple_infos")
    public List<C2556909tM> f6980m;

    @SerializedName("order_item_type")
    public int n;

    @SerializedName("order_biz_ext_info")
    public String o;

    @SerializedName("limit_count")
    public int p;

    @SerializedName("purchase_status")
    public int q;

    @SerializedName("can_purchase")
    public boolean r;

    @SerializedName("episode")
    public long s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("introduction_text")
    public String f6981t;

    @SerializedName("price_type")
    public int u;

    @SerializedName("camera_info")
    public C2510009ln v;

    @SerializedName("entity_ids_map")
    public List<C2509809ll> w;
    public final transient ReflectiveFlexDataNode x;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SKU(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.x = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, y);
        if (this.f6980m == null) {
            this.f6980m = new ArrayList();
        }
        if (this.w == null) {
            this.w = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.x;
    }

    public SKU() {
        this.x = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("category", 2, c260330A2a, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("price", 3, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("sale_start_time", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("sale_end_time", 5, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("refundable", 6, c260330A2a, null);
        C21247917yk c21247917yk7 = new C21247917yk("cover_uri", 7, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("cover", 8, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3144));
        C21247917yk c21247917yk9 = new C21247917yk("introduction", 9, c260390A2g, null);
        C21247917yk c21247917yk10 = new C21247917yk(MiPushMessage.KEY_TITLE, 10, c260390A2g, null);
        C21247917yk c21247917yk11 = new C21247917yk("sale_status", 11, c260330A2a, null);
        C21247917yk c21247917yk12 = new C21247917yk("product_id", 12, c260390A2g, null);
        C21247917yk c21247917yk13 = new C21247917yk("related_sku_simple_infos", 13, new C1607280rop(new C21247617yh("webcast.data.SKU.RelatedSkuSimpleInfo")), AFLambdaS301S0000000_5.get$arr$(3146));
        C21247917yk c21247917yk14 = new C21247917yk("order_item_type", 14, c260330A2a, null);
        C21247917yk c21247917yk15 = new C21247917yk("order_biz_ext_info", 15, c260390A2g, null);
        C21247917yk c21247917yk16 = new C21247917yk("limit_count", 16, c260330A2a, null);
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk15, c21247917yk7, new C21247917yk("entity_ids_map", 23, new C1607280rop(new C21247617yh("webcast.data.SKU.EntityIDsMap")), AFLambdaS301S0000000_5.get$arr$(3145)), c21247917yk13, new C21247917yk("purchase_status", 17, c260330A2a, null), new C21247917yk("can_purchase", 18, C260360A2d.LIZJ, null), c21247917yk11, new C21247917yk("episode", 19, c0a2z, null), c21247917yk10, c21247917yk8, c21247917yk14, c21247917yk4, new C21247917yk("introduction_text", 20, c260390A2g, null), c21247917yk3, c21247917yk5, c21247917yk12, new C21247917yk("price_type", 21, c260330A2a, null), c21247917yk6, c21247917yk, c21247917yk16, c21247917yk2, c21247917yk9, new C21247917yk("camera_info", 22, new C21247617yh("webcast.data.SKU.CaremaInfo"), AFLambdaS301S0000000_5.get$arr$(3143))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SKU.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.SKU");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 23);
        y = new C21247717yi(SKU.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
