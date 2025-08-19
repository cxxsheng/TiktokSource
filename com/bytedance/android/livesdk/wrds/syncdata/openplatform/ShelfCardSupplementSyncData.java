package com.bytedance.android.livesdk.wrds.syncdata.openplatform;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.ShelfCardSupplementSyncData")
/* loaded from: classes51.dex */
public final class ShelfCardSupplementSyncData implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("room_id")
    public long a;

    @SerializedName("card_id")
    public long b;

    @SerializedName("supplement_map")
    public Map<Integer, ExplainCardSupplementInfo> c;

    @SerializedName("supplement_card_map_str")
    public String d;
    public final transient ReflectiveFlexDataNode e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShelfCardSupplementSyncData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public ShelfCardSupplementSyncData() {
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("room_id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("card_id", 2, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("supplement_card_map_str", 4, C260390A2g.LIZJ, null), new C21247917yk("supplement_map", 3, new C1607300ror(C260330A2a.LIZJ, new C21247617yh("webcast.im.ShelfSupplementInfo")), AFLambdaS301S0000000_5.get$arr$(2401)), c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ShelfCardSupplementSyncData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ShelfCardSupplementSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(ShelfCardSupplementSyncData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
