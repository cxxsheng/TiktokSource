package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2435809Zp;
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
public final class ProductBasicInfo implements InterfaceC2508409lX {
    public static final C21247717yi C;

    @SerializedName("new_product")
    public int A;
    public final transient ReflectiveFlexDataNode B;

    @SerializedName("owner_user_id")
    public long a;

    @SerializedName("owner_open_id")
    public String b;

    @SerializedName("biz")
    public int biz;

    @SerializedName("status")
    public int c;

    @SerializedName("category")
    public int category;

    @SerializedName("category_content")
    public String d;

    @SerializedName("source")
    public int e;

    @SerializedName("cover_uri")
    public String f;

    @SerializedName("cover")
    public IImageModel g;

    @SerializedName("review_status")
    public int h;

    @SerializedName("performance_status")
    public int i;

    @SerializedName("id")
    public long id;

    @SerializedName("id_str")
    public String idStr;

    @SerializedName("disable_reason")
    public int j;

    @SerializedName("sale_start_time")
    public long k;

    @SerializedName("sale_end_time")
    public long l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("refund_deadline")
    public long f6978m;

    @SerializedName("introduction_text")
    public String n;

    @SerializedName("introduction")
    public List<C2435809Zp> o;

    @SerializedName("header_media")
    public List<HeaderMedia> p;

    @SerializedName("tags")
    public List<ProductTag> q;

    @SerializedName("content_title")
    public String r;

    @SerializedName("content_category")
    public String s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("content_extent_info")
    public String f6979t;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("sale_status")
    public int u;

    @SerializedName("service_period")
    public long v;

    @SerializedName("geo_ban")
    public boolean w;

    @SerializedName("combined_view_right")
    public int x;

    @SerializedName("jump_schema")
    public String y;

    @SerializedName("detail_schema")
    public String z;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.B;
    }

    public ProductBasicInfo() {
        this.b = "0";
        this.B = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("id_str", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("owner_user_id", 3, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("owner_open_id", 5000, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("status", 4, c260330A2a, null);
        C21247917yk c21247917yk6 = new C21247917yk("biz", 5, c260330A2a, null);
        C21247917yk c21247917yk7 = new C21247917yk("category", 6, c260330A2a, null);
        C21247917yk c21247917yk8 = new C21247917yk("category_content", 7, c260390A2g, null);
        C21247917yk c21247917yk9 = new C21247917yk(MiPushMessage.KEY_TITLE, 8, c260390A2g, null);
        C21247917yk c21247917yk10 = new C21247917yk("source", 9, c260330A2a, null);
        C21247917yk c21247917yk11 = new C21247917yk("cover_uri", 10, c260390A2g, null);
        C21247917yk c21247917yk12 = new C21247917yk("cover", 11, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3136));
        C21247917yk c21247917yk13 = new C21247917yk("review_status", 12, c260330A2a, null);
        C21247917yk c21247917yk14 = new C21247917yk("performance_status", 13, c260330A2a, null);
        C21247917yk c21247917yk15 = new C21247917yk("disable_reason", 14, c260330A2a, null);
        C21247917yk c21247917yk16 = new C21247917yk("sale_start_time", 15, c0a2z, null);
        C21247917yk c21247917yk17 = new C21247917yk("sale_end_time", 16, c0a2z, null);
        C21247917yk c21247917yk18 = new C21247917yk("refund_deadline", 17, c0a2z, null);
        C21247917yk c21247917yk19 = new C21247917yk("introduction_text", 18, c260390A2g, null);
        C21247917yk c21247917yk20 = new C21247917yk("introduction", 19, new C1607280rop(new C21247617yh("webcast.data.Introduction")), AFLambdaS301S0000000_5.get$arr$(3138));
        C21247917yk c21247917yk21 = new C21247917yk("header_media", 20, new C1607280rop(new C21247617yh("webcast.data.HeaderMedia")), AFLambdaS301S0000000_5.get$arr$(3137));
        C21247917yk c21247917yk22 = new C21247917yk("tags", 21, new C1607280rop(new C21247617yh("webcast.data.ProductTag")), AFLambdaS301S0000000_5.get$arr$(3139));
        C21247917yk c21247917yk23 = new C21247917yk("content_title", 22, c260390A2g, null);
        C21247917yk c21247917yk24 = new C21247917yk("content_category", 23, c260390A2g, null);
        C21247917yk c21247917yk25 = new C21247917yk("content_extent_info", 24, c260390A2g, null);
        C21247917yk c21247917yk26 = new C21247917yk("sale_status", 26, c260330A2a, null);
        C21247917yk c21247917yk27 = new C21247917yk("service_period", 27, c0a2z, null);
        C21247917yk c21247917yk28 = new C21247917yk("geo_ban", 28, C260360A2d.LIZJ, null);
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk14, c21247917yk4, c21247917yk18, c21247917yk24, c21247917yk8, c21247917yk10, c21247917yk9, c21247917yk12, c21247917yk23, c21247917yk6, c21247917yk27, c21247917yk16, new C21247917yk("detail_schema", 31, c260390A2g, null), c21247917yk2, new C21247917yk("combined_view_right", 29, c260330A2a, null), c21247917yk, c21247917yk13, c21247917yk20, c21247917yk11, c21247917yk3, c21247917yk28, c21247917yk15, new C21247917yk("jump_schema", 30, c260390A2g, null), c21247917yk26, c21247917yk21, c21247917yk22, c21247917yk25, c21247917yk19, c21247917yk17, new C21247917yk("new_product", 32, c260330A2a, null), c21247917yk7, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ProductBasicInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ProductBasicInfo");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 32);
        C = new C21247717yi(ProductBasicInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductBasicInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.b = "0";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.B = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, C);
        if (this.o == null) {
            this.o = new ArrayList();
        }
        if (this.p == null) {
            this.p = new ArrayList();
        }
        if (this.q == null) {
            this.q = new ArrayList();
        }
    }
}
