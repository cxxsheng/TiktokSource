package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C0A3J;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.ProductRefreshMessage.AuctionInfo")
/* loaded from: classes51.dex */
public final class AuctionInfo implements InterfaceC2508409lX {
    public static final C0A3J Companion = new Object() { // from class: X.0A3J
    };
    public static final InterfaceC21248117ym<AuctionInfo> META;
    public static final InterfaceC21252217zR meta_auction_atmosphere;
    public static final InterfaceC21252217zR meta_current_user;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_price;
    public static final InterfaceC21252217zR meta_price_label;

    @SerializedName("auction_atmosphere")
    public AuctionAtmosphere atmosphere;

    @SerializedName("current_user")
    public AuctionUser currentUser;
    public transient FlexDataNode dataNode;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("price")
    public long price;

    @SerializedName("price_label")
    public String priceLabel;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuctionInfo(ProtoReader reader) {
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

    public AuctionInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3J] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("price", 1, c0a2z, null);
        meta_price = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("price_label", 2, C260390A2g.LIZJ, null);
        meta_price_label = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("auction_atmosphere", 3, new C21247617yh("live.AuctionAtmosphere"), AFLambdaS301S0000000_5.get$arr$(1170));
        meta_auction_atmosphere = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("end_time", 4, c0a2z, null);
        meta_end_time = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("current_user", 5, new C21247617yh("live.ProductRefreshMessage.AuctionInfo.AuctionUser"), AFLambdaS301S0000000_5.get$arr$(1171));
        meta_current_user = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2, c21247917yk4, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AuctionInfo.class));
        C21247617yh c21247617yh = new C21247617yh("live.ProductRefreshMessage.AuctionInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(AuctionInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
