package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2450709cE;
import X.C260330A2a;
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
public final class TaskRecord implements InterfaceC2508409lX {
    public static final C21247717yi h;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("task_status")
    public int b;

    @SerializedName("task_class_id")
    public long c;

    @SerializedName("todos")
    public List<TaskTodo> d;

    @SerializedName("current_info")
    public C2450709cE e;

    @SerializedName("wish_type")
    public int f;

    @SerializedName("wish_contributor")
    public WishContributor g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TaskRecord(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
        if (this.d == null) {
            this.d = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public TaskRecord() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("task_status", 1, c260330A2a, null), new C21247917yk("wish_type", 5, c260330A2a, null), new C21247917yk("task_class_id", 2, C0A2Z.LIZJ, null), new C21247917yk("todos", 3, new C1607280rop(new C21247617yh("webcast.data.TaskTodo")), AFLambdaS301S0000000_5.get$arr$(2214)), new C21247917yk("current_info", 4, new C21247617yh("webcast.data.TaskCurrentInfo"), AFLambdaS301S0000000_5.get$arr$(2213)), new C21247917yk("wish_contributor", 6, new C21247617yh("webcast.data.WishContributor"), AFLambdaS301S0000000_5.get$arr$(2215))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TaskRecord.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TaskRecord");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(TaskRecord.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
