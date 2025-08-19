package com.ss.android.ugc.aweme.task.widgettask;

import X.C01S4;
import X.C0LNW;
import X.C1103920eix;
import X.C1104750ekI;
import X.C1104770ekK;
import X.C1104920ekZ;
import X.C1105410elM;
import X.C1105440elP;
import X.C1106300emn;
import X.C112J;
import X.C112K;
import X.InterfaceC1103990ej4;
import X.InterfaceC1106220emf;
import Y.AActionS588S0100000_25;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.legacy.desktopactivitytask.incentivetask.IncentiveWidgetServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.task.core.model.ProvideTaskData;
import com.ss.android.ugc.aweme.task.core.model.WidgetIncentiveInfo;
import com.ss.android.ugc.aweme.task.handler.WidgetIncentiveTaskHandlerV2;
import com.ss.android.ugc.aweme.task.ui.WidgetIncentiveDialog;
import com.ss.android.ugc.aweme.task.ui.WidgetIncentiveDialogTrigger;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class WidgetIncentiveTaskServiceImpl implements IWidgetIncentiveTaskService {
    public static volatile WidgetIncentiveTaskServiceImpl LIZJ;
    public Disposable LIZ;
    public String LIZIZ = "";

    public static WidgetIncentiveTaskServiceImpl LJFF() {
        if (LIZJ == null) {
            synchronized (WidgetIncentiveTaskServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new WidgetIncentiveTaskServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.task.widgettask.IWidgetIncentiveTaskService
    public final String LIZJ() {
        return this.LIZIZ;
    }

    public static IWidgetIncentiveTaskService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IWidgetIncentiveTaskService.class, false);
        if (serviceFromMap != null) {
            return (IWidgetIncentiveTaskService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.task.widgettask.IWidgetIncentiveTaskService
    public final void LIZIZ(String mallScene) {
        Intrinsics.checkNotNullParameter(mallScene, "mallScene");
        this.LIZIZ = mallScene;
    }

    /* JADX WARN: Type inference failed for: r15v1, types: [X.0elN] */
    @Override // com.ss.android.ugc.aweme.task.widgettask.IWidgetIncentiveTaskService
    public final WidgetIncentiveDialog LIZ(final String taskId, final String enterFrom, final String str, final boolean z, final boolean z2, final boolean z3, boolean z4) {
        final WidgetIncentiveTaskHandlerV2 widgetIncentiveTaskHandlerV2;
        Observable<C01S4<ProvideTaskData>> widgetGuideDataOutCoin;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        InterfaceC1103990ej4 interfaceC1103990ej4LJIILJJIL = TaskServiceImpl.LJJII().LJIILJJIL(taskId);
        if (!(interfaceC1103990ej4LJIILJJIL instanceof WidgetIncentiveTaskHandlerV2) || (widgetIncentiveTaskHandlerV2 = (WidgetIncentiveTaskHandlerV2) interfaceC1103990ej4LJIILJJIL) == null) {
            return null;
        }
        try {
            WidgetIncentiveInfo incentiveInfo = widgetIncentiveTaskHandlerV2.getIncentiveInfo();
            boolean increaseDialogShow = widgetIncentiveTaskHandlerV2.getIncreaseDialogShow();
            if (incentiveInfo != null) {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                    C1105440elP c1105440elP = WidgetIncentiveDialog.Companion;
                    ?? r15 = new InterfaceC1106220emf() { // from class: X.0elN
                        @Override // X.InterfaceC1106220emf
                        public final void onShow() {
                            if (z2 && !z3) {
                                widgetIncentiveTaskHandlerV2.tryStartTask();
                            }
                        }

                        @Override // X.InterfaceC1106220emf
                        public final void LIZ(String clickType) {
                            Intrinsics.checkNotNullParameter(clickType, "clickType");
                            if (z2 && z3 && Intrinsics.areEqual(clickType, "confirm")) {
                                widgetIncentiveTaskHandlerV2.tryStartTask();
                            }
                        }
                    };
                    c1105440elP.getClass();
                    return C1105440elP.LIZ(fragmentActivity, z, z2, enterFrom, increaseDialogShow, incentiveInfo, str, z3, r15);
                }
            } else {
                final boolean fromCoinApi = widgetIncentiveTaskHandlerV2.getFromCoinApi();
                if (z3 && z4) {
                    IncentiveWidgetRequest incentiveWidgetRequest = C1105410elM.LIZ;
                    String strLJ = IncentiveWidgetServiceImpl.LJFF().LJ();
                    if (fromCoinApi) {
                        widgetGuideDataOutCoin = C1105410elM.LIZ.getWidgetGuideDataInCoin(strLJ);
                    } else {
                        widgetGuideDataOutCoin = C1105410elM.LIZ.getWidgetGuideDataOutCoin(strLJ);
                    }
                    this.LIZ = widgetGuideDataOutCoin.observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).doFinally(new AActionS588S0100000_25(this, 0)).subscribe(new AConsumerS112S0100000_25((Function1) new Function1<C01S4<ProvideTaskData>, Unit>() { // from class: com.ss.android.ugc.aweme.task.widgettask.WidgetIncentiveTaskServiceImpl$tryShowWidgetGuideDialog$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(C01S4<ProvideTaskData> c01s4) {
                            ProvideTaskData provideTaskDataLIZ;
                            C1104920ekZ provideTask;
                            C01S4<ProvideTaskData> c01s42 = c01s4;
                            if (c01s42.LIZIZ() == 0 && (provideTaskDataLIZ = c01s42.LIZ()) != null && (provideTask = provideTaskDataLIZ.getProvideTask()) != null) {
                                String str2 = "";
                                if (fromCoinApi) {
                                    ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
                                    String strLJIIIIZZ = provideTask.LJIIIIZZ();
                                    if (strLJIIIIZZ != null) {
                                        str2 = strLJIIIIZZ;
                                    }
                                    InterfaceC1103990ej4 interfaceC1103990ej4LJIILJJIL2 = iTaskServiceLJJII.LJIILJJIL(str2);
                                    if (interfaceC1103990ej4LJIILJJIL2 != null) {
                                        interfaceC1103990ej4LJIILJJIL2.handleCoinTask(provideTask);
                                    }
                                } else {
                                    ITaskService iTaskServiceLJJII2 = TaskServiceImpl.LJJII();
                                    String strLJIIIIZZ2 = provideTask.LJIIIIZZ();
                                    if (strLJIIIIZZ2 != null) {
                                        str2 = strLJIIIIZZ2;
                                    }
                                    InterfaceC1103990ej4 interfaceC1103990ej4LJIILJJIL3 = iTaskServiceLJJII2.LJIILJJIL(str2);
                                    if (interfaceC1103990ej4LJIILJJIL3 != null) {
                                        ArrayList arrayList = new ArrayList();
                                        C1104770ekK c1104770ekK = new C1104770ekK();
                                        ArrayList arrayList2 = new ArrayList();
                                        arrayList2.add(provideTask);
                                        c1104770ekK.LJ(new C1104750ekI(arrayList2, 60, null, "", "{}", "[]"));
                                        arrayList.add(c1104770ekK);
                                        interfaceC1103990ej4LJIILJJIL3.handleTask("", "", "", new C1103920eix(null, null, null, null, null, null, null, arrayList, null, null), null, null);
                                    }
                                }
                                this.LIZ(taskId, enterFrom, str, z, z2, z3, false);
                            }
                            return Unit.INSTANCE;
                        }
                    }, BuildConfig.VERSION_CODE), new AConsumerS112S0100000_25((Function1) AFLambdaS353S0000000_1.get$arr$(429), BuildConfig.VERSION_CODE));
                    return null;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.wid18.wid19", "trswidgudi", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryShowWidgetGuideDialog error: ");
            sb.append(e.getMessage());
            campaignLogger.e("WidgetIncentiveTaskServiceImpl", StringBuilderCache.release(sb));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.task.widgettask.IWidgetIncentiveTaskService
    public final void LIZLLL(final String taskId, final String enterFrom, final String str, final boolean z, final boolean z2, final boolean z3, final boolean z4) {
        ComponentActivity componentActivity;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        boolean zBooleanValue = ((Boolean) IncentiveWidgetDialogSettings.LIZ.getValue()).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryShowWidgetGuideDialogWithRegisty, taskId:");
        sb.append(taskId);
        sb.append(" needCancel:");
        sb.append(z);
        sb.append(" clickGuide:");
        sb.append(z2);
        sb.append(" enterFrom:");
        sb.append(enterFrom);
        sb.append(" fromTaskPage:");
        sb.append(z3);
        sb.append(" canRetry:");
        sb.append(z4);
        sb.append(" canShow:");
        sb.append(zBooleanValue);
        ALog.i("WidgetIncentiveTaskServiceImpl", StringBuilderCache.release(sb));
        if (z2 && !z3 && !zBooleanValue) {
            return;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) currentActivity) != null) {
            WidgetIncentiveDialogTrigger widgetIncentiveDialogTrigger = WidgetIncentiveDialogTrigger.LIZ;
            widgetIncentiveDialogTrigger.getClass();
            PopViewManager.LJIIIIZZ(componentActivity, new String[]{C0LNW.LIZ(widgetIncentiveDialogTrigger)}, new Function0<Object>() { // from class: com.ss.android.ugc.aweme.task.widgettask.WidgetIncentiveTaskServiceImpl$tryShowWidgetGuideDialogWithRegisty$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return new C1106300emn(taskId, z, z2, enterFrom, z3, z4, str);
                }
            });
            PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, componentActivity, componentActivity), widgetIncentiveDialogTrigger);
        }
    }
}
