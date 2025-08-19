package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A3U;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.BrowseInfo")
/* loaded from: classes51.dex */
public final class ECV2BrowseInfo implements InterfaceC2508409lX {
    public static final C0A3U Companion = new Object() { // from class: X.0A3U
    };
    public static final InterfaceC21248117ym<ECV2BrowseInfo> META;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_stop_duration;
    public static final InterfaceC21252217zR meta_task_index;
    public transient FlexDataNode dataNode;

    @SerializedName("duration")
    public Integer duration;

    @SerializedName("stop_duration")
    public Integer stopDuration;

    @SerializedName("task_index")
    public String taskIndex;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public ECV2BrowseInfo() {
        this.duration = 0;
        this.taskIndex = "";
        this.stopDuration = 0;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3U] */
    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("duration", 1, c260330A2a, null);
        meta_duration = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("task_index", 2, C260390A2g.LIZJ, null);
        meta_task_index = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("stop_duration", 3, c260330A2a, null);
        meta_stop_duration = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2BrowseInfo.class));
        C21247617yh c21247617yh = new C21247617yh("live.BrowseInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(ECV2BrowseInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2BrowseInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.duration = 0;
        this.taskIndex = "";
        this.stopDuration = 0;
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
