package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.C0A4G;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2557209tP;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class Product implements InterfaceC2508409lX {
    public static final C21247717yi l;

    @SerializedName("price_info")
    public C2557209tP a;

    @SerializedName("payment_arrea")
    public PaymentArea b;

    @SerializedName("basic_info")
    public ProductBasicInfo basicInfo;

    @SerializedName("sku_list")
    public List<SKU> c;

    @SerializedName("content_info")
    public ContentInfo contentInfo;

    @SerializedName("share_ticket")
    public ShareTicket d;

    @SerializedName("privilege")
    public PrivilegeTicket e;

    @SerializedName("combined")
    public Combined f;

    @SerializedName("comments")
    public Comments g;

    @SerializedName("rating")
    public C0A4G h;

    @SerializedName("user")
    public IBaseUser i;

    @SerializedName("item_info")
    public ItemInfo itemInfo;

    @SerializedName("authors")
    public List<Author> j;
    public final transient ReflectiveFlexDataNode k;

    @SerializedName("live_info")
    public LiveInfo liveInfo;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Product(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.k = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, l);
        if (this.c == null) {
            this.c = new ArrayList();
        }
        if (this.j == null) {
            this.j = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.k;
    }

    public Product() {
        this.k = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("basic_info", 1, new C21247617yh("webcast.data.ProductBasicInfo"), AFLambdaS301S0000000_5.get$arr$(3123));
        C21247917yk c21247917yk2 = new C21247917yk("price_info", 2, new C21247617yh("webcast.data.ProductPriceStruct"), AFLambdaS301S0000000_5.get$arr$(3130));
        C21247917yk c21247917yk3 = new C21247917yk("live_info", 3, new C21247617yh("webcast.data.LiveInfo"), AFLambdaS301S0000000_5.get$arr$(3128));
        C21247917yk c21247917yk4 = new C21247917yk("item_info", 4, new C21247617yh("webcast.data.ItemInfo"), AFLambdaS301S0000000_5.get$arr$(3127));
        C21247917yk c21247917yk5 = new C21247917yk("content_info", 5, new C21247617yh("webcast.data.ContentInfo"), AFLambdaS301S0000000_5.get$arr$(3126));
        C21247917yk c21247917yk6 = new C21247917yk("payment_arrea", 6, new C21247617yh("webcast.data.PaymentArea"), AFLambdaS301S0000000_5.get$arr$(3129));
        C21247917yk c21247917yk7 = new C21247917yk("sku_list", 17, new C1607280rop(new C21247617yh("webcast.data.SKU")), AFLambdaS301S0000000_5.get$arr$(3134));
        C21247917yk c21247917yk8 = new C21247917yk("share_ticket", 29, new C21247617yh("webcast.data.ShareTicket"), AFLambdaS301S0000000_5.get$arr$(3133));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk, new C21247917yk("comments", 32, new C21247617yh("webcast.data.Comments"), AFLambdaS301S0000000_5.get$arr$(3125)), new C21247917yk("rating", 33, new C21247617yh("webcast.data.Rating"), AFLambdaS301S0000000_5.get$arr$(3132)), new C21247917yk("privilege", 30, new C21247617yh("webcast.data.PrivilegeTicket"), AFLambdaS301S0000000_5.get$arr$(3131)), c21247917yk7, c21247917yk6, c21247917yk5, new C21247917yk("combined", 31, new C21247617yh("webcast.data.Combined"), AFLambdaS301S0000000_5.get$arr$(3124)), new C21247917yk("user", 35, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(3135)), c21247917yk3, c21247917yk8, new C21247917yk("authors", 36, new C1607280rop(new C21247617yh("webcast.data.Author")), AFLambdaS301S0000000_5.get$arr$(3122))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Product.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Product");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 14);
        l = new C21247717yi(Product.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
