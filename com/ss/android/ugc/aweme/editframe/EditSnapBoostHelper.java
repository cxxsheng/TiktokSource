package com.ss.android.ugc.aweme.editframe;

import X.C0R9I;
import X.C0RK9;
import X.C1G59;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.snapboost.ClassList;
import com.bytedance.common.profilesdk.snapboost.ProfileEditor;
import com.bytedance.common.profilesdk.snapboost.SnapBoost;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class EditSnapBoostHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context) {
        long jCurrentTimeMillis;
        ClassList.PreloadResult preloadResultTryPreloadClasses;
        int loadedCount;
        int notFoundCount;
        Intrinsics.checkNotNullParameter(context, "context");
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            SnapBoost.init(context, true);
            jCurrentTimeMillis = System.currentTimeMillis();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi20.edi21", "locla", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[EditSnapBoostHelper:loadClass] initError: ");
            sb.append(e.getMessage());
            C1G59.LJI(C0RK9.LIZIZ, StringBuilderCache.release(sb));
            jCurrentTimeMillis = jCurrentTimeMillis2;
        }
        try {
            SnapBoost.ProfileEditorBuilder profileEditorBuilderCreateEditorBuidler = SnapBoost.createEditorBuidler();
            profileEditorBuilderCreateEditorBuidler.name("camera-edit");
            profileEditorBuilderCreateEditorBuidler.version(ProfileManager.VERSION);
            ProfileEditor profileEditorBuild = profileEditorBuilderCreateEditorBuidler.build();
            profileEditorBuild.addClassList(SnapBoost.findClassList("snapboost_camera_edit.txt"));
            final int iCommit = profileEditorBuild.commit();
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            if (iCommit != ProfileEditor.RESULT_FAILED_UNSUPPORTED && iCommit != ProfileEditor.RESULT_FAILED_CREATE_LIST && iCommit != ProfileEditor.RESULT_FAILED_CREATE_PROFILE && iCommit != ProfileEditor.RESULT_FAILED_MERGE_CUR && iCommit != ProfileEditor.RESULT_COMPILED_NOIMAGE && iCommit != ProfileEditor.RESULT_FAILED_COMPILED) {
                preloadResultTryPreloadClasses = null;
            } else {
                preloadResultTryPreloadClasses = SnapBoost.findClassList("snapboost_camera_edit.txt").tryPreloadClasses();
            }
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            long j = jCurrentTimeMillis4 - jCurrentTimeMillis2;
            final long j2 = jCurrentTimeMillis - jCurrentTimeMillis2;
            final long j3 = jCurrentTimeMillis3 - jCurrentTimeMillis;
            if (preloadResultTryPreloadClasses == null) {
                loadedCount = -1;
                notFoundCount = -1;
            } else {
                try {
                    loadedCount = preloadResultTryPreloadClasses.getLoadedCount();
                    notFoundCount = preloadResultTryPreloadClasses.getNotFoundCount();
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi20.edi21", "locla", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[EditSnapBoostHelper:loadClass] loadError: ");
                    sb2.append(e.getMessage());
                    C1G59.LJI(C0RK9.LIZIZ, StringBuilderCache.release(sb2));
                    return;
                }
            }
            final long j4 = jCurrentTimeMillis4 - jCurrentTimeMillis3;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[EditSnapBoostHelper:loadClass] loadFinish, totalCost: ");
            sb3.append(j);
            sb3.append(", commitResult: ");
            sb3.append(iCommit);
            sb3.append(", initCost: ");
            sb3.append(j2);
            sb3.append(", commitCost: ");
            sb3.append(j3);
            sb3.append(", reflectCost: ");
            sb3.append(j4);
            sb3.append(", reflectSuccessCnt: ");
            sb3.append(loadedCount);
            sb3.append(", reflectFailCnt: ");
            sb3.append(notFoundCount);
            C0R9I.LIZIZ(StringBuilderCache.release(sb3));
            final int i = loadedCount;
            final int i2 = notFoundCount;
            CreativeMonitorExperiment.LJII("tool_performance_edit_snap_boost", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.editframe.EditSnapBoostHelper$loadClass$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("commit_result", iCommit);
                    creativeMobEvent.appendParam("init_cost", j2);
                    creativeMobEvent.appendParam("commit_cost", j3);
                    creativeMobEvent.appendParam("reflect_cost", j4);
                    creativeMobEvent.appendParam("reflect_success_cnt", i);
                    creativeMobEvent.appendParam("reflect_fail_cnt", i2);
                    return Unit.INSTANCE;
                }
            });
        } catch (Exception e3) {
            e = e3;
        }
    }
}
