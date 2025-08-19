package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2570809vb;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.SkuInfo")
/* loaded from: classes51.dex */
public final class ECV2SkuInfo implements InterfaceC2508409lX {
    public static final C2570809vb Companion = new Object() { // from class: X.09vb
    };
    public static final InterfaceC21248117ym<ECV2SkuInfo> META;
    public static final InterfaceC21252217zR meta_coupon_price;
    public static final InterfaceC21252217zR meta_price;
    public static final InterfaceC21252217zR meta_sku_id;
    public static final InterfaceC21252217zR meta_stock_num;

    @SerializedName("coupon_price")
    public long couponPrice;
    public transient FlexDataNode dataNode;

    @SerializedName("price")
    public long price;

    @SerializedName("sku_id")
    public String skuId;

    @SerializedName("stock_num")
    public long stockNum;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2SkuInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public ECV2SkuInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09vb] */
    static {
        C21247917yk c21247917yk = new C21247917yk("sku_id", 1, C260390A2g.LIZJ, null);
        meta_sku_id = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("stock_num", 2, c0a2z, null);
        meta_stock_num = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("price", 3, c0a2z, null);
        meta_price = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("coupon_price", 4, c0a2z, null);
        meta_coupon_price = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk4, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2SkuInfo.class));
        C21247617yh c21247617yh = new C21247617yh("live.SkuInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(ECV2SkuInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
