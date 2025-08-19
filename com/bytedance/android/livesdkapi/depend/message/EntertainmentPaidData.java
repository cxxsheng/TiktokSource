package com.bytedance.android.livesdkapi.depend.message;

import X.C0A7C;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.EntertainmentPaidData")
/* loaded from: classes51.dex */
public final class EntertainmentPaidData implements InterfaceC2508409lX {
    public static final C0A7C Companion = new C0A7C();
    public static final InterfaceC21248117ym<EntertainmentPaidData> META;
    public static final InterfaceC21252217zR meta_business_type;
    public static final InterfaceC21252217zR meta_current_item_info;
    public static final InterfaceC21252217zR meta_item_info_list;
    public static final InterfaceC21252217zR meta_order_id;
    public static final InterfaceC21252217zR meta_payment_order_type;
    public static final InterfaceC21252217zR meta_product_info_list;
    public static final InterfaceC21252217zR meta_purchase_from_source_type;
    public static final InterfaceC21252217zR meta_right_type;

    @SerializedName("business_type")
    public int businessType;

    @SerializedName("current_item_info")
    public ItemContentInfo currentItemInfo;
    public transient FlexDataNode dataNode;

    @SerializedName("item_info_list")
    public List<ItemContentInfo> itemInfoList;

    @SerializedName("order_id")
    public String orderId;

    @SerializedName("payment_order_type")
    public int paymentOrderType;

    @SerializedName("product_info_list")
    public List<ProductSimpleInfo> productInfoList;

    @SerializedName("purchase_from_source_type")
    public int purchaseFromSourceType;

    @SerializedName("right_type")
    public int rightType;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public EntertainmentPaidData() {
        this.orderId = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("right_type", 1, c260330A2a, null);
        meta_right_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("business_type", 2, c260330A2a, null);
        meta_business_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("product_info_list", 3, new C1607280rop(new C21247617yh("webcast.im.ProductSimpleInfo")), AFLambdaS301S0000000_5.get$arr$(2412));
        meta_product_info_list = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("item_info_list", 4, new C1607280rop(new C21247617yh("webcast.im.ItemContentInfo")), AFLambdaS301S0000000_5.get$arr$(2411));
        meta_item_info_list = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("current_item_info", 5, new C21247617yh("webcast.im.ItemContentInfo"), AFLambdaS301S0000000_5.get$arr$(2410));
        meta_current_item_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("payment_order_type", 6, c260330A2a, null);
        meta_payment_order_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("purchase_from_source_type", 7, c260330A2a, null);
        meta_purchase_from_source_type = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("order_id", 8, C260390A2g.LIZJ, null);
        meta_order_id = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk7, c21247917yk, c21247917yk2, c21247917yk3, c21247917yk6, c21247917yk5, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EntertainmentPaidData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.EntertainmentPaidData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(EntertainmentPaidData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EntertainmentPaidData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.orderId = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.productInfoList == null) {
            this.productInfoList = new ArrayList();
        }
        if (this.itemInfoList == null) {
            this.itemInfoList = new ArrayList();
        }
    }
}
