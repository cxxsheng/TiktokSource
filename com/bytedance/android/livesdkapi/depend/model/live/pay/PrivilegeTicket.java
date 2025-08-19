package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class PrivilegeTicket implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("sku_id")
    public List<String> a;

    @SerializedName("privilege_conf")
    public List<PrivilegeConfigure> b;

    @SerializedName("privilege_has_paid")
    public boolean c;
    public final transient ReflectiveFlexDataNode d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrivilegeTicket(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
        if (this.a == null) {
            this.a = new ArrayList();
        }
        if (this.b == null) {
            this.b = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public static final class PrivilegeConfigure implements InterfaceC2508409lX {
        public static final C21247717yi g;

        @SerializedName("icon")
        public IImageModel a;

        @SerializedName("name")
        public String b;

        @SerializedName("entity_type")
        public int c;

        @SerializedName("privilege_tab_key")
        public long d;

        @SerializedName("privilege_type")
        public int e;
        public final transient ReflectiveFlexDataNode f;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public PrivilegeConfigure(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.f = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, g);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.f;
        }

        public PrivilegeConfigure() {
            this.f = new ReflectiveFlexDataNode(this);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3121));
            C21247917yk c21247917yk2 = new C21247917yk("name", 2, C260390A2g.LIZJ, null);
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk3 = new C21247917yk("entity_type", 3, c260330A2a, null);
            C21247917yk c21247917yk4 = new C21247917yk("privilege_tab_key", 4, C0A2Z.LIZJ, null);
            C21247917yk c21247917yk5 = new C21247917yk("privilege_type", 5, c260330A2a, null);
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk3, c21247917yk4, c21247917yk, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PrivilegeConfigure.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.PrivilegeTicket.PrivilegeConfigure");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 5);
            g = new C21247717yi(PrivilegeConfigure.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public PrivilegeTicket() {
        this.d = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("privilege_conf", 2, new C1607280rop(new C21247617yh("webcast.data.PrivilegeTicket.PrivilegeConfigure")), AFLambdaS301S0000000_5.get$arr$(3120)), new C21247917yk("privilege_has_paid", 3, C260360A2d.LIZJ, null), new C21247917yk("sku_id", 1, new C1607280rop(C260390A2g.LIZJ), null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PrivilegeTicket.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PrivilegeTicket");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(PrivilegeTicket.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
