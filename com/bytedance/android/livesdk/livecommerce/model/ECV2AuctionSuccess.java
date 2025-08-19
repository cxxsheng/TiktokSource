package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C260700A3l;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.AuctionSuccess")
/* loaded from: classes51.dex */
public final class ECV2AuctionSuccess implements InterfaceC2508409lX {
    public static final C260700A3l Companion = new Object() { // from class: X.0A3l
    };
    public static final InterfaceC21248117ym<ECV2AuctionSuccess> META;
    public static final InterfaceC21252217zR meta_biz_id;
    public static final InterfaceC21252217zR meta_button_label;
    public static final InterfaceC21252217zR meta_charge;
    public static final InterfaceC21252217zR meta_deposit_info;
    public static final InterfaceC21252217zR meta_freight;
    public static final InterfaceC21252217zR meta_freight_collect;
    public static final InterfaceC21252217zR meta_jump_url;
    public static final InterfaceC21252217zR meta_left_payment_time;
    public static final InterfaceC21252217zR meta_price;
    public static final InterfaceC21252217zR meta_product_id;
    public static final InterfaceC21252217zR meta_product_name;
    public static final InterfaceC21252217zR meta_product_pic;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_total;

    @SerializedName("biz_id")
    public long bizId;

    @SerializedName("button_label")
    public String buttonLabel;

    @SerializedName("charge")
    public long charge;
    public transient FlexDataNode dataNode;

    @SerializedName("deposit_info")
    public String depositInfo;

    @SerializedName("freight")
    public long freight;

    @SerializedName("freight_collect")
    public String freightCollect;

    @SerializedName("jump_url")
    public String jumpUrl;

    @SerializedName("left_payment_time")
    public long leftPaymentTime;

    @SerializedName("price")
    public long price;

    @SerializedName("product_id")
    public long productId;

    @SerializedName("product_name")
    public String productName;

    @SerializedName("product_pic")
    public String productPic;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("total")
    public long total;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2AuctionSuccess(ProtoReader reader) {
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

    public ECV2AuctionSuccess() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3l] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        meta_title = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("product_id", 2, c0a2z, null);
        meta_product_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("product_name", 3, c260390A2g, null);
        meta_product_name = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("product_pic", 4, c260390A2g, null);
        meta_product_pic = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("price", 5, c0a2z, null);
        meta_price = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("charge", 6, c0a2z, null);
        meta_charge = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("freight", 7, c0a2z, null);
        meta_freight = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("total", 8, c0a2z, null);
        meta_total = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("button_label", 9, c260390A2g, null);
        meta_button_label = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("jump_url", 10, c260390A2g, null);
        meta_jump_url = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("freight_collect", 11, c260390A2g, null);
        meta_freight_collect = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("left_payment_time", 12, c0a2z, null);
        meta_left_payment_time = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("biz_id", 13, C260330A2a.LIZJ, null);
        meta_biz_id = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("deposit_info", 14, c260390A2g, null);
        meta_deposit_info = c21247917yk14;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk4, c21247917yk7, c21247917yk, c21247917yk3, c21247917yk11, c21247917yk14, c21247917yk8, c21247917yk10, c21247917yk5, c21247917yk2, c21247917yk9, c21247917yk12, c21247917yk13};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2AuctionSuccess.class));
        C21247617yh c21247617yh = new C21247617yh("live.AuctionSuccess");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 14);
        META = new C21247717yi(ECV2AuctionSuccess.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
