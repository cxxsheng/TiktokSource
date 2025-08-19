package com.bytedance.android.livesdk.message.model;

import X.C09VA;
import X.C0A2Z;
import X.C1607280rop;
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
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.ShelfTradeData")
/* loaded from: classes51.dex */
public final class ShelfTradeData implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("room_id")
    public long b;

    @SerializedName("top_data_type")
    public int c;

    @SerializedName("top_data")
    public List<C09VA> d;

    @SerializedName("card_data")
    public Map<Long, ShelfCardTradeData> e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShelfTradeData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
        if (this.d == null) {
            this.d = new ArrayList();
        }
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public ShelfTradeData() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("room_id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("top_data_type", 2, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk3 = new C21247917yk("top_data", 3, new C1607280rop(new C21247617yh("webcast.data.ShelfTopTradeData")), AFLambdaS301S0000000_5.get$arr$(2185));
        C21247917yk c21247917yk4 = new C21247917yk("card_data", 4, new C1607300ror(c0a2z, new C21247617yh("webcast.data.ShelfCardTradeData")), AFLambdaS301S0000000_5.get$arr$(2184));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk4, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ShelfTradeData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShelfTradeData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(ShelfTradeData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
