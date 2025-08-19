package com.bytedance.android.livesdkapi.depend.message;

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
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.PopularStarModule")
/* loaded from: classes51.dex */
public final class PopularStarModule implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("module_id")
    public long a;

    @SerializedName("module_version")
    public long b;

    @SerializedName("update_type")
    public int c;

    @IgnoreProtoFieldCheck
    @SerializedName("update_list")
    public List<StarProfile> d;

    @SerializedName("delete_list")
    public List<String> e;
    public final transient ReflectiveFlexDataNode f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PopularStarModule(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
        if (this.d == null) {
            this.d = new ArrayList();
        }
        if (this.e == null) {
            this.e = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public PopularStarModule() {
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("update_type", 3, C260330A2a.LIZJ, null), new C21247917yk("module_id", 1, c0a2z, null), new C21247917yk("update_list", 4, new C1607280rop(new C21247617yh("webcast.im.StarProfile")), AFLambdaS301S0000000_5.get$arr$(2445)), new C21247917yk("module_version", 2, c0a2z, null), new C21247917yk("delete_list", 5, new C1607280rop(C260390A2g.LIZJ), null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PopularStarModule.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PopularStarModule");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(PopularStarModule.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
