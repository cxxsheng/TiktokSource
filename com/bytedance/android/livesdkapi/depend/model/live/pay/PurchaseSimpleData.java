package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2557209tP;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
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
public final class PurchaseSimpleData implements InterfaceC2508409lX {
    public static final C21247717yi j;

    @SerializedName("type")
    public int a;

    @SerializedName("name")
    public String b;

    @SerializedName("tags")
    public List<ProductTag> c;

    @SerializedName("start_sell_time")
    public long d;

    @SerializedName("closing_sell_time")
    public long e;

    @SerializedName("sell_status")
    public int f;

    @SerializedName("purchase_status")
    public int g;

    @SerializedName("price_info")
    public C2557209tP h;
    public final transient ReflectiveFlexDataNode i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PurchaseSimpleData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.i = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.i;
    }

    public PurchaseSimpleData() {
        this.i = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("type", 1, c260330A2a, null);
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, C260390A2g.LIZJ, null);
        C21247917yk c21247917yk3 = new C21247917yk("tags", 3, new C1607280rop(new C21247617yh("webcast.data.ProductTag")), AFLambdaS301S0000000_5.get$arr$(3142));
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("start_sell_time", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("closing_sell_time", 5, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("sell_status", 6, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("price_info", 8, new C21247617yh("webcast.data.ProductPriceStruct"), AFLambdaS301S0000000_5.get$arr$(3141)), new C21247917yk("purchase_status", 7, c260330A2a, null), c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk, c21247917yk6, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PurchaseSimpleData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PurchaseSimpleData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(PurchaseSimpleData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
