package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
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
public final class ParentProductSimpleData implements InterfaceC2508409lX {
    public static final C21247717yi l;

    @SerializedName("product_id")
    public String a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String b;

    @SerializedName("sub_title")
    public String c;

    @SerializedName("cover")
    public IImageModel d;

    @SerializedName("status")
    public int e;

    @SerializedName("view_right")
    public long f;

    @SerializedName("bind_sub_product_count")
    public int g;

    @SerializedName("data")
    public List<PurchaseSimpleData> h;

    @SerializedName("sub_title_tag")
    public String i;

    @SerializedName("current_show_num")
    public int j;
    public final transient ReflectiveFlexDataNode k;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ParentProductSimpleData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.k = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, l);
        if (this.h == null) {
            this.h = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.k;
    }

    public ParentProductSimpleData() {
        this.k = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("product_id", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("sub_title", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("cover", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3114));
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("status", 5, c260330A2a, null);
        C21247917yk c21247917yk6 = new C21247917yk("view_right", 6, C0A2Z.LIZJ, null);
        C21247917yk c21247917yk7 = new C21247917yk("bind_sub_product_count", 7, c260330A2a, null);
        C21247917yk c21247917yk8 = new C21247917yk("data", 8, new C1607280rop(new C21247617yh("webcast.data.PurchaseSimpleData")), AFLambdaS301S0000000_5.get$arr$(3115));
        C21247917yk c21247917yk9 = new C21247917yk("sub_title_tag", 9, c260390A2g, null);
        C21247917yk c21247917yk10 = new C21247917yk("current_show_num", 10, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk8, c21247917yk7, c21247917yk9, c21247917yk, c21247917yk2, c21247917yk10, c21247917yk6, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ParentProductSimpleData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ParentProductSimpleData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        l = new C21247717yi(ParentProductSimpleData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
