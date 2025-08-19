package com.bytedance.android.livesdk.message.model;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2568509vE;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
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
public final class IAnchorTaskMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C2568509vE Companion = new C2568509vE();
    public static final InterfaceC21248117ym<IAnchorTaskMessage> META;
    public static final InterfaceC21252217zR meta_action;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_task_records;

    @SerializedName("action")
    public int _action;

    @SerializedName("task_records")
    public List<TaskRecord> _taskRecords;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final int getAction() {
        return this._action;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final List<TaskRecord> getTaskRecords() {
        return this._taskRecords;
    }

    public final int get_action() {
        return this._action;
    }

    public final List<TaskRecord> get_taskRecords() {
        return this._taskRecords;
    }

    public final void setAction(int i) {
        this._action = i;
    }

    public final void setTaskRecords(List<TaskRecord> list) {
        this._taskRecords = list;
    }

    public final void set_action(int i) {
        this._action = i;
    }

    public final void set_taskRecords(List<TaskRecord> list) {
        this._taskRecords = list;
    }

    public IAnchorTaskMessage() {
        this.type = MessageType.ANCHOR_TASK_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("task_records", 2, new C1607280rop(new C21247617yh("webcast.data.TaskRecord")), AFLambdaS301S0000000_5.get$arr$(1546));
        meta_task_records = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("action", 3, C260330A2a.LIZJ, null);
        meta_action = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1545));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IAnchorTaskMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.TaskMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(IAnchorTaskMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAnchorTaskMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.ANCHOR_TASK_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._taskRecords == null) {
            this._taskRecords = new ArrayList();
        }
    }
}
