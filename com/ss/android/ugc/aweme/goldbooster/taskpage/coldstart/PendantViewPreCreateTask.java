package com.ss.android.ugc.aweme.goldbooster.taskpage.coldstart;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.api.downgradeimpl.MainFrameServiceDowngradeImpl;
import com.ss.android.ugc.aweme.api.mainframe.IMainFrameService;
import com.ss.android.ugc.aweme.api.mainframe.STATUS;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.taskpage.coldstart.PendantViewPreCreateTask;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PendantViewPreCreateTask {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;

    public static final class Companion {
        public static void LIZ(String from) {
            IMainFrameService iMainFrameServiceLIZ;
            Intrinsics.checkNotNullParameter(from, "from");
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trigger pendant view preCreate:");
            sb.append(currentActivity);
            sb.append(", from:");
            sb.append(from);
            ALog.d("PendantViewPreCreateTask", StringBuilderCache.release(sb));
            if (GoldBoosterDowngradeImpl.LIZ().enableColdStartGoldBoosterOpt() && (currentActivity instanceof IMainActivity) && !PendantViewPreCreateTask.LIZIZ) {
                ALog.d("PendantViewPreCreateTask", "trigger pendant view preCreate start");
                PendantViewPreCreateTask.LIZIZ = true;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                final ViewGroup viewGroup = (ViewGroup) currentActivity.findViewById(R.id.content);
                if (viewGroup != null) {
                    if (viewGroup.getContext().getTheme() != null) {
                        PendantConfigImpl.LIZ().showVideoPendantWithDefaultConfig(viewGroup, AFLambdaS297S0000000_1.get$arr$(546), new Function2<ViewGroup, View, Unit>() { // from class: com.ss.android.ugc.aweme.goldbooster.taskpage.coldstart.PendantViewPreCreateTask$Companion$dealPendantLogic$1$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(ViewGroup viewGroup2, View view) {
                                final ViewGroup container = viewGroup2;
                                final View view2 = view;
                                Intrinsics.checkNotNullParameter(container, "container");
                                Intrinsics.checkNotNullParameter(view2, "view");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("sub thread trigger pendant view preCreate end, duration:");
                                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                ALog.d("PendantViewPreCreateTask", StringBuilderCache.release(sb2));
                                final ViewGroup viewGroup3 = viewGroup;
                                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.03o0
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        if (container.getParent() == null && view2.getParent() == null) {
                                            PendantViewPreCreateTask.LIZ = true;
                                            container.addView(view2, 0, new ViewGroup.LayoutParams(-2, -2));
                                            viewGroup3.addView(container, -1, -1);
                                            while (true) {
                                                Queue<Function0<Unit>> queue = C995703o8.LIZIZ;
                                                if (!queue.isEmpty()) {
                                                    Function0 function0 = (Function0) ((LinkedList) queue).poll();
                                                    if (function0 != null) {
                                                        function0.invoke();
                                                    }
                                                } else {
                                                    ALog.d("PendantViewPreCreateTask", "main thread trigger pendant view preCreate end");
                                                    return;
                                                }
                                            }
                                        } else {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("error container exception:");
                                            sb3.append(container.getContext());
                                            sb3.append(", error view exception:");
                                            sb3.append(view2.getContext());
                                            ALog.d("PendantViewPreCreateTask", StringBuilderCache.release(sb3));
                                        }
                                    }
                                });
                                return Unit.INSTANCE;
                            }
                        });
                        return;
                    }
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMainFrameService.class, false);
                    if (serviceFromMap != null) {
                        iMainFrameServiceLIZ = (IMainFrameService) serviceFromMap;
                    } else {
                        iMainFrameServiceLIZ = MainFrameServiceDowngradeImpl.LIZ();
                    }
                    iMainFrameServiceLIZ.reportCommonTaskProcessEvent(STATUS.FAILED, "pendant_pre_create", "root context theme is null");
                    ALog.e("PendantViewPreCreateTask", "context theme is null");
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.03on
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            PendantConfigImpl.LIZ().showVideoPendantWithDefaultConfig(viewGroup, "homepage");
                        }
                    });
                }
            }
        }
    }
}
