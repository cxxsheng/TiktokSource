package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260080A1b;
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
public final class Combined implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("bind_sub_ticket_list")
    public List<C260080A1b> a;

    @SerializedName("parent_ticket_panel_data")
    public ParentProductSimpleData b;
    public final transient ReflectiveFlexDataNode c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Combined(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
        if (this.a == null) {
            this.a = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public Combined() {
        this.c = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("parent_ticket_panel_data", 2, new C21247617yh("webcast.data.ParentProductSimpleData"), AFLambdaS301S0000000_5.get$arr$(3105)), new C21247917yk("bind_sub_ticket_list", 1, new C1607280rop(new C21247617yh("webcast.data.BindSubProductData")), AFLambdaS301S0000000_5.get$arr$(3104))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Combined.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Combined");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(Combined.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
