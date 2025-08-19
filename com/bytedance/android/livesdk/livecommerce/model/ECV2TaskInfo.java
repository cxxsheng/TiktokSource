package com.bytedance.android.livesdk.livecommerce.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C260600A3b;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.TaskInfo")
/* loaded from: classes51.dex */
public final class ECV2TaskInfo implements InterfaceC2508409lX {
    public static final C260600A3b Companion = new Object() { // from class: X.0A3b
    };
    public static final InterfaceC21248117ym<ECV2TaskInfo> META;
    public static final InterfaceC21252217zR meta_browse_task_info;
    public static final InterfaceC21252217zR meta_report_event;
    public static final InterfaceC21252217zR meta_task_status;
    public static final InterfaceC21252217zR meta_task_type;

    @SerializedName("browse_task_info")
    public ECV2BrowseInfo browseInfo;
    public long cumulativeDuration;
    public transient FlexDataNode dataNode;

    @SerializedName("report_event")
    public String reportEvent;

    @SerializedName("task_status")
    public int taskStatus;

    @SerializedName("task_type")
    public int taskType;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final long getCumulativeDuration() {
        return this.cumulativeDuration;
    }

    public ECV2TaskInfo() {
        this.reportEvent = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3b] */
    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("task_type", 1, c260330A2a, null);
        meta_task_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("task_status", 2, c260330A2a, null);
        meta_task_status = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("report_event", 3, C260390A2g.LIZJ, null);
        meta_report_event = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("browse_task_info", 4, new C21247617yh("live.BrowseInfo"), AFLambdaS301S0000000_5.get$arr$(1204));
        meta_browse_task_info = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk4, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2TaskInfo.class));
        C21247617yh c21247617yh = new C21247617yh("live.TaskInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(ECV2TaskInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setCumulativeDuration(long j) {
        this.cumulativeDuration = j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2TaskInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.reportEvent = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
