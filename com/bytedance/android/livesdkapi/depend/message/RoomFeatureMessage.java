package com.bytedance.android.livesdkapi.depend.message;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C261980A8j;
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

@ProtoMessage("webcast.im.RoomFeatureMessage")
/* loaded from: classes51.dex */
public final class RoomFeatureMessage implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("anchor_id")
    public Long b;

    @SerializedName("anchor_open_id")
    public String c;

    @SerializedName("push_type")
    public String d;

    @SerializedName("featureMap")
    public Map<String, C261980A8j> e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomFeatureMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public RoomFeatureMessage() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("anchor_id", 1, C0A2Z.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("push_type", 2, c260390A2g, null), new C21247917yk("featureMap", 3, new C1607300ror(c260390A2g, new C21247617yh("webcast.im.RoomFeatureValue")), AFLambdaS301S0000000_5.get$arr$(2449)), c21247917yk, new C21247917yk("anchor_open_id", 5000, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomFeatureMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomFeatureMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(RoomFeatureMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
