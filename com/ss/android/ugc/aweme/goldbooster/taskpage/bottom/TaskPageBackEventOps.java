package com.ss.android.ugc.aweme.goldbooster.taskpage.bottom;

import X.C1154180g21;
import X.C1154200g23;
import X.C1154210g24;
import X.InterfaceC1142870fjm;
import X.RunnableC1143040fk3;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageBackEventOpt;
import com.ss.android.ugc.aweme.goldbooster.taskpage.bottom.TaskPageBackEventOps;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TaskPageBackEventOps {
    public final FragmentActivity LIZ;
    public final InterfaceC1142870fjm LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;
    public final TransmitHandler LJ;
    public final C1154200g23 LJFF;
    public final C1154180g21 LJI;
    public final RunnableC1143040fk3 LJII;

    public final void LIZIZ() {
        ALog.i("task_page_back_event_ops", "registerJsEventSubscriber is called.");
        if (((C1154210g24) TaskPageBackEventOpt.LIZIZ.getValue()).LIZJ()) {
            EventCenter.registerJsEventSubscriber("luckycatTaskPageBackEvent", this.LJFF);
            EventCenter.registerJsEventSubscriber("luckycatTaskPageTriggerBackEvent", this.LJI);
        }
    }

    public final boolean LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkContainerId is called, ");
        sb.append(this.LIZIZ.hashCode());
        sb.append(", containerIdFromFe = ");
        sb.append(str);
        sb.append(", containerIdFromClient = ");
        sb.append(str2);
        ALog.i("task_page_back_event_ops", StringBuilderCache.release(sb));
        if (DefaultPathUtils.INSTANCE.isNotNullOrEmpty(str)) {
            return Intrinsics.areEqual(str, str2);
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0g23] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0g21] */
    public TaskPageBackEventOps(FragmentActivity activity, InterfaceC1142870fjm taskPageFragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(taskPageFragment, "taskPageFragment");
        this.LIZ = activity;
        this.LIZIZ = taskPageFragment;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 195));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TaskPageBackEventOps_<init>_handler");
        this.LJ = transmitHandler;
        this.LJFF = new JsEventSubscriber() { // from class: X.0g23
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                String string;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("luckycatTaskPageBackEvent is called, ");
                sb.append(this.a.LIZIZ.hashCode());
                sb.append(", get Js Event, jsEvent is ");
                XReadableMap params = jsEvent.getParams();
                Map<String, Object> map2 = null;
                if (params != null) {
                    map = params.toMap();
                } else {
                    map = null;
                }
                sb.append(map);
                ALog.i("task_page_back_event_ops", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("luckycatTaskPageBackEvent is called, ");
                sb2.append(this.a.LIZIZ.hashCode());
                sb2.append(", get Js Event, jsEvent is ");
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    map2 = params2.toMap();
                }
                sb2.append(map2);
                StringBuilderCache.release(sb2);
                XReadableMap params3 = jsEvent.getParams();
                TaskPageBackEventOps taskPageBackEventOps = this.a;
                String str = "";
                if (params3 == null || (string = params3.getString("instance_id")) == null) {
                    string = "";
                }
                String containerId = this.a.LIZIZ.getContainerId();
                if (containerId != null) {
                    str = containerId;
                }
                if (!taskPageBackEventOps.LIZ(string, str)) {
                    return;
                }
                ALog.i("task_page_back_event_ops", "luckycatTaskPageBackEvent is called");
                this.a.LIZLLL = true;
            }
        };
        this.LJI = new JsEventSubscriber() { // from class: X.0g21
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                String string;
                String string2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("luckycatTaskPageTriggerBackEvent is called, ");
                sb.append(this.a.LIZIZ.hashCode());
                sb.append(", get Js Event, jsEvent is ");
                XReadableMap params = jsEvent.getParams();
                Map<String, Object> map2 = null;
                if (params != null) {
                    map = params.toMap();
                } else {
                    map = null;
                }
                sb.append(map);
                ALog.i("task_page_back_event_ops", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("luckycatTaskPageTriggerBackEvent is called, ");
                sb2.append(this.a.LIZIZ.hashCode());
                sb2.append(", get Js Event, jsEvent is ");
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    map2 = params2.toMap();
                }
                sb2.append(map2);
                StringBuilderCache.release(sb2);
                XReadableMap params3 = jsEvent.getParams();
                TaskPageBackEventOps taskPageBackEventOps = this.a;
                String str = "";
                if (params3 == null || (string = params3.getString("instance_id")) == null) {
                    string = "";
                }
                String containerId = this.a.LIZIZ.getContainerId();
                if (containerId == null) {
                    containerId = "";
                }
                if (!taskPageBackEventOps.LIZ(string, containerId)) {
                    return;
                }
                InterfaceC1142870fjm interfaceC1142870fjm = this.a.LIZIZ;
                if ((interfaceC1142870fjm instanceof InterfaceC1142870fjm) && interfaceC1142870fjm != null && interfaceC1142870fjm.isShow()) {
                    if (params3 != null && (string2 = params3.getString("status")) != null) {
                        str = string2;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("luckycatTaskPageTriggerBackEvent is called, status = ");
                    sb3.append(str);
                    ALog.i("task_page_back_event_ops", StringBuilderCache.release(sb3));
                    if (Intrinsics.areEqual(str, "cancel")) {
                        TaskPageBackEventOps taskPageBackEventOps2 = this.a;
                        QmiHandler.removeCallbacks2(taskPageBackEventOps2.LJ, taskPageBackEventOps2.LJII);
                        return;
                    } else {
                        if (!Intrinsics.areEqual(str, "close")) {
                            return;
                        }
                        TaskPageBackEventOps taskPageBackEventOps3 = this.a;
                        QmiHandler.removeCallbacks2(taskPageBackEventOps3.LJ, taskPageBackEventOps3.LJII);
                        TaskPageBackEventOps taskPageBackEventOps4 = this.a;
                        taskPageBackEventOps4.LJ.post(taskPageBackEventOps4.LJII);
                        return;
                    }
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(this.a.LIZIZ.hashCode());
                sb4.append(" is not show.");
                ALog.i("task_page_back_event_ops", StringBuilderCache.release(sb4));
            }
        };
        this.LJII = RunnableC1143040fk3.a;
    }
}
