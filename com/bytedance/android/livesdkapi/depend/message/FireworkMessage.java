package com.bytedance.android.livesdkapi.depend.message;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2484909hk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.FireworkMessage")
/* loaded from: classes51.dex */
public final class FireworkMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("count")
    public long a;

    @SerializedName("report_time_gap")
    public long b;

    @SerializedName("push_id")
    public long c;

    @SerializedName("push_id_str")
    public String d;

    @SerializedName("users")
    public List<C2484909hk> e;
    public final transient ReflectiveFlexDataNode f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public FireworkMessage() {
        this.type = MessageType.FIREWORK_MESSAGE;
        this.d = "";
        this.e = CollectionsKt__CollectionsKt.emptyList();
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("count", 2, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("report_time_gap", 3, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("push_id", 4, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("push_id_str", 5, C260390A2g.LIZJ, null), new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2415)), c21247917yk3, c21247917yk, c21247917yk2, new C21247917yk("users", 6, new C1607280rop(new C21247617yh("webcast.im.FireworkMessage.User")), AFLambdaS301S0000000_5.get$arr$(2416))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(FireworkMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.FireworkMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        g = new C21247717yi(FireworkMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FireworkMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.FIREWORK_MESSAGE;
        this.d = "";
        this.e = CollectionsKt__CollectionsKt.emptyList();
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
