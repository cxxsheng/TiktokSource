package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.User;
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
public final class ChorusStageContent implements InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("chorus_id")
    public Long b;

    @SerializedName("user_list")
    public List<? extends User> c;

    @SerializedName("chorus_info")
    public RTChorusInfo d;

    @SerializedName("chorus_id_str")
    public String e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChorusStageContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }

    public final RTChorusInfo getChorusInfo() {
        return this.d;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final List<User> getUserList() {
        return this.c;
    }

    public ChorusStageContent() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("chorus_id", 1, C0A2Z.LIZJ, null), new C21247917yk("user_list", 2, new C1607280rop(new C21247617yh("webcast.data.User")), AFLambdaS301S0000000_5.get$arr$(1393)), new C21247917yk("chorus_id_str", 4, C260390A2g.LIZJ, null), new C21247917yk("chorus_info", 3, new C21247617yh("webcast.data.RealTimeChorusInfo"), AFLambdaS301S0000000_5.get$arr$(1392))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChorusStageContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ChorusStageContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(ChorusStageContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
