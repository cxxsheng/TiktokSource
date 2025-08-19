package com.bytedance.android.livesdk.message.model;

import X.C09V3;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2423009Ur;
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

@ProtoMessage("webcast.data.ContentOpenTreasureTouchItem")
/* loaded from: classes51.dex */
public final class OpenTreasureTouchItem implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("detail")
    public C2423009Ur a;

    @SerializedName("freqCtr")
    public C09V3 b;

    @SerializedName("priority")
    public int c;

    @SerializedName("biz_extra")
    public Map<String, String> d;
    public final transient ReflectiveFlexDataNode e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenTreasureTouchItem(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public OpenTreasureTouchItem() {
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("detail", 1, new C21247617yh("webcast.data.ContentOpenTreasureDetail"), AFLambdaS301S0000000_5.get$arr$(2026));
        C21247917yk c21247917yk2 = new C21247917yk("freqCtr", 2, new C21247617yh("webcast.data.ContentOpenFreqCtrlParams"), AFLambdaS301S0000000_5.get$arr$(2027));
        C21247917yk c21247917yk3 = new C21247917yk("priority", 3, C260330A2a.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2, new C21247917yk("biz_extra", 4, new C1607300ror(c260390A2g, c260390A2g), null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OpenTreasureTouchItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ContentOpenTreasureTouchItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(OpenTreasureTouchItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
