package com.ss.android.ugc.aweme.legoImp.task.mainprocess;

import X.C20302414Pj;
import X.InterfaceC20302614Pl;
import android.content.Context;
import android.content.res.Resources;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.UIRefreshMonitor;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.mainprocess.FluentTask;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class FluentTask implements LegoTask {
    public static boolean a;

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.156P] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (a) {
            return;
        }
        final boolean z = true;
        a = true;
        String channel = AppContextManager.INSTANCE.getChannel();
        if (!"douyin_outer_test".equals(channel) && !UIRefreshMonitor.LIZ()) {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("channel is ");
        sb.append(channel);
        ALog.e("DefaultReporter", StringBuilderCache.release(sb));
        ?? r1 = new Object() { // from class: X.156P
            /* JADX WARN: Type inference failed for: r1v0, types: [X.14Pc] */
            public final C20301714Pc LIZIZ() {
                final FluentTask fluentTask = this;
                return new InterfaceC20301914Pe() { // from class: X.14Pc
                    @Override // X.InterfaceC20301914Pe
                    public final void LIZ(C20301814Pd scene) throws JSONException {
                        String str;
                        Object objValueOf;
                        Object objValueOf2;
                        Object objValueOf3;
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        fluentTask.getClass();
                        ArrayList<C20302214Ph> arrayList = scene.LIZ;
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<C20302214Ph> it = arrayList.iterator();
                        while (it.hasNext()) {
                            C20302214Ph next = it.next();
                            if (next.LIZIZ.getViewName().length() > 0) {
                                arrayList2.add(next);
                            }
                        }
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            C20302214Ph c20302214Ph = (C20302214Ph) it2.next();
                            C20300414Op c20300414Op = c20302214Ph.LIZ.get(scene.LIZIZ);
                            long mMesureCost = c20302214Ph.LIZIZ.getMMesureCost();
                            Intrinsics.checkNotNull(c20300414Op);
                            long j = mMesureCost - c20300414Op.LIZ;
                            int measureCount = c20302214Ph.LIZIZ.getMeasureCount() - c20300414Op.LIZLLL;
                            long mLayoutCost = c20302214Ph.LIZIZ.getMLayoutCost() - c20300414Op.LIZJ;
                            int layoutCount = c20302214Ph.LIZIZ.getLayoutCount() - c20300414Op.LJFF;
                            long mDrawCost = c20302214Ph.LIZIZ.getMDrawCost() - c20300414Op.LIZIZ;
                            int drawCount = c20302214Ph.LIZIZ.getDrawCount() - c20300414Op.LJ;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(Scene.SCENE_SERVICE, scene.LIZIZ);
                            jSONObject.put("view_name", c20302214Ph.LIZIZ.getViewName());
                            if (c20302214Ph.LIZIZ.isViewGroup()) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            jSONObject.put("view_type", str);
                            jSONObject.put("visible", c20302214Ph.LIZIZ.getHasVisibled());
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("create_duration", c20302214Ph.LIZIZ.getMCreateCost());
                            jSONObject2.put("measure_total", j);
                            jSONObject2.put("measure_count", measureCount);
                            if (measureCount == 0) {
                                objValueOf = 0;
                            } else {
                                objValueOf = Float.valueOf(j / measureCount);
                            }
                            jSONObject2.put("measure_avg", objValueOf);
                            jSONObject2.put("layout_total", mLayoutCost);
                            jSONObject2.put("layout_count", layoutCount);
                            if (layoutCount == 0) {
                                objValueOf2 = 0;
                            } else {
                                objValueOf2 = Float.valueOf(mLayoutCost / layoutCount);
                            }
                            jSONObject2.put("layout_avg", objValueOf2);
                            jSONObject2.put("draw_total", mDrawCost);
                            jSONObject2.put("draw_count", drawCount);
                            if (drawCount == 0) {
                                objValueOf3 = 0;
                            } else {
                                objValueOf3 = Float.valueOf(mDrawCost / drawCount);
                            }
                            jSONObject2.put("draw_avg", objValueOf3);
                            ApmAgent.monitorEvent("view_render", jSONObject, jSONObject2, null);
                            long mMesureCost2 = c20302214Ph.LIZIZ.getMMesureCost();
                            Intrinsics.checkNotNull(c20300414Op);
                            long j2 = mMesureCost2 - c20300414Op.LIZ;
                            c20302214Ph.LIZIZ.getMeasureCount();
                            long mLayoutCost2 = c20302214Ph.LIZIZ.getMLayoutCost() - c20300414Op.LIZJ;
                            c20302214Ph.LIZIZ.getLayoutCount();
                            long mDrawCost2 = c20302214Ph.LIZIZ.getMDrawCost() - c20300414Op.LIZIZ;
                            c20302214Ph.LIZIZ.getDrawCount();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Name[");
                            sb2.append(c20302214Ph.LIZIZ.getViewName());
                            sb2.append("],isViewGroup[");
                            sb2.append(c20302214Ph.LIZIZ.isViewGroup());
                            sb2.append(']');
                            StringBuilderCache.release(sb2);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("C/M/L/D[");
                            sb3.append(c20302214Ph.LIZIZ.getMCreateCost());
                            sb3.append(',');
                            sb3.append(j2);
                            sb3.append(',');
                            sb3.append(mLayoutCost2);
                            sb3.append(',');
                            sb3.append(mDrawCost2);
                            sb3.append(']');
                            StringBuilderCache.release(sb3);
                        }
                    }
                };
            }

            public final boolean LIZ() {
                if (z && UIRefreshMonitor.LIZJ()) {
                    return true;
                }
                return false;
            }
        };
        C20302414Pj.LIZ = r1.LIZIZ();
        C20302414Pj.LIZJ = r1.LIZ();
        if (z && UIRefreshMonitor.LIZJ()) {
            C20302414Pj.LIZIZ = new InterfaceC20302614Pl() { // from class: X.1DsY
                @Override // X.InterfaceC20302614Pl
                public final void LIZJ(View view) {
                    if (view != null && C2273821DsX.LIZ == null && view.isAttachedToWindow() && C2273821DsX.LIZIZ(0)) {
                        C2273821DsX.LIZ = view;
                    }
                }

                @Override // X.InterfaceC20302614Pl
                public final void LIZIZ(View view) throws Resources.NotFoundException {
                    if (view != null && C2273821DsX.LIZ == view) {
                        C2273821DsX.LIZJ++;
                        if (UIRefreshMonitor.LIZ()) {
                            C2273821DsX.LIZJ(view);
                        }
                        C2273821DsX.LIZ = null;
                        if (UIRefreshMonitor.LIZIZ().LJ()) {
                            C2273821DsX.LJ(view, null, 0, C2273821DsX.LIZJ);
                        }
                        C2273821DsX.LIZLLL();
                    }
                }

                @Override // X.InterfaceC20302614Pl
                public final void LIZLLL(View view, View view2) {
                    if (view != null && view2 != null && C2273821DsX.LIZIZ == null && view.isAttachedToWindow() && !(view2 instanceof TextureView) && C2273821DsX.LIZIZ(1)) {
                        C2273821DsX.LIZIZ = view;
                        if (UIRefreshMonitor.LIZ()) {
                            System.nanoTime();
                        }
                    }
                }

                @Override // X.InterfaceC20302614Pl
                public final void LIZ(View view, View view2) throws Resources.NotFoundException {
                    View view3;
                    if (view != null && view2 != null && C2273821DsX.LIZIZ == view) {
                        C2273821DsX.LIZLLL++;
                        if (UIRefreshMonitor.LIZ()) {
                            System.nanoTime();
                            Object parent = view2.getParent();
                            if (!(parent instanceof ViewGroup) || (view3 = (View) parent) == null) {
                                view3 = view;
                            }
                            C2273821DsX.LIZJ(view2);
                            C2273821DsX.LIZJ(view3);
                        }
                        C2273821DsX.LIZIZ = null;
                        if (UIRefreshMonitor.LIZIZ().LJ()) {
                            C2273821DsX.LJ(view, view2, 1, C2273821DsX.LIZLLL);
                        }
                        C2273821DsX.LIZLLL();
                    }
                }
            };
        }
    }
}
