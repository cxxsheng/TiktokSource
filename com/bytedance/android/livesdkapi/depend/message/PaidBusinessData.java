package com.bytedance.android.livesdkapi.depend.message;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.PaidBusinessData")
/* loaded from: classes51.dex */
public final class PaidBusinessData implements InterfaceC2508409lX {

    /* renamed from: m, reason: collision with root package name */
    public static final C21247717yi f6970m;

    @SerializedName("ret_type")
    public int a;

    @SerializedName("right_type")
    public int b;

    @SerializedName("duration")
    public long c;

    @SerializedName("delivery")
    public int d;

    @SerializedName("id")
    public long e;

    @SerializedName("id_type")
    public int f;

    @SerializedName("ticket_id")
    public long g;

    @SerializedName("ticket_sku_id")
    public long h;

    @SerializedName("purchase_type")
    public long i;

    @SerializedName("entity_rels")
    public Map<Long, Integer> j;

    @SerializedName("purchase_paid_live_type")
    public int k;
    public final transient ReflectiveFlexDataNode l;

    @SerializedName("parent_ticket_id")
    public long parentTicketId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaidBusinessData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.l = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f6970m);
        if (this.j == null) {
            this.j = new LinkedHashMap();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.l;
    }

    public PaidBusinessData() {
        this.l = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("ret_type", 1, c0a2z, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("right_type", 13, c260330A2a, null);
        C21247917yk c21247917yk3 = new C21247917yk("duration", 2, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("delivery", 3, c260330A2a, null);
        C21247917yk c21247917yk5 = new C21247917yk("id", 4, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("id_type", 5, c260330A2a, null);
        C21247917yk c21247917yk7 = new C21247917yk("ticket_id", 6, c0a2z, null);
        C21247917yk c21247917yk8 = new C21247917yk("ticket_sku_id", 7, c0a2z, null);
        C21247917yk c21247917yk9 = new C21247917yk("parent_ticket_id", 11, c0a2z, null);
        C21247917yk c21247917yk10 = new C21247917yk("purchase_type", 12, c260330A2a, null);
        C21247917yk c21247917yk11 = new C21247917yk("entity_rels", 8, new C1607300ror(c0a2z, c260330A2a), null);
        C21247917yk c21247917yk12 = new C21247917yk("purchase_paid_live_type", 9, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk10, c21247917yk4, c21247917yk11, c21247917yk, c21247917yk2, c21247917yk12, c21247917yk6, c21247917yk9, c21247917yk5, c21247917yk7, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PaidBusinessData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PaidBusinessData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        f6970m = new C21247717yi(PaidBusinessData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
