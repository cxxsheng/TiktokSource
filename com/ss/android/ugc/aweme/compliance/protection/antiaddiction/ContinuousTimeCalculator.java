package com.ss.android.ugc.aweme.compliance.protection.antiaddiction;

import X.AbstractC1315170kDg;
import X.C1316060kF7;
import X.C214400lP;
import X.InterfaceC1277160jEN;
import X.InterfaceC1316100kFB;
import Y.ACallableS390S0100000_2;
import Y.AObjectS507S0100000_28;
import android.app.Activity;
import android.os.Message;
import bolts.Task;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.common.base.Stopwatch;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.AntiAddictionNoticeExperimentHolder;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.AntiAddictionTipActivity;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerModeAppealActivity;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.U14RestForTimeLockOrNightLimitActivity;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.experiment.LowDeviceBootOptMainActivityConfigV1;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public class ContinuousTimeCalculator implements InterfaceC1277160jEN, WeakHandler.IHandler {
    public static Integer sBackgroundValue;
    public static Integer sCheckGap;
    public boolean hasCheckOnLaunch;
    public WeakHandler mHandler;
    public ArrayList<InterfaceC1316100kFB> observers = new ArrayList<>();
    public Stopwatch mStopwatch = Stopwatch.createUnstarted();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$onAppEnterForeground$0() {
        _onAppEnterForeground();
        return null;
    }

    public void unregisterAll() {
        this.observers.clear();
    }

    @Override // X.InterfaceC1277160jEN
    public void onAppEnterForeground() {
        if (LowDeviceBootOptMainActivityConfigV1.LIZ(4)) {
            BizDegradeStrategy.LIZLLL("ContinuousTimeCalculator", new AObjectS507S0100000_28(this, 2));
        } else {
            _onAppEnterForeground();
        }
    }

    @Override // X.InterfaceC1277160jEN
    public void onMainActivityResumed() {
        if (!this.hasCheckOnLaunch) {
            this.hasCheckOnLaunch = true;
            notifyTime(this.mStopwatch.elapsed(TimeUnit.MILLISECONDS));
        }
        if (AntiAddictionNoticeExperimentHolder.LIZ()) {
            AntiAddictionNoticeComponent.a.onMainActivityResumed();
        }
    }

    public ContinuousTimeCalculator() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "ContinuousTimeCalculator_<init>_mHandler");
        this.mHandler = weakHandler;
        unregisterAll();
        registerObserver(new C1316060kF7());
        registerObserver(new AbstractC1315170kDg() { // from class: X.0kDe
            static {
                new Object() { // from class: X.0kDf
                };
            }

            public static boolean LIZIZ() {
                Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
                calendar.setTimeInMillis(C1315250kDo.LIZIZ());
                int i = calendar.get(11);
                if (i < 22 && i >= 6) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC1315170kDg, X.InterfaceC1316100kFB
            public final void LIZ(long j) {
                boolean z;
                boolean z2;
                if (TimeLockRuler.isTeenModeON()) {
                    return;
                }
                if (TimeLockRuler.isSelfContentFilterOn() || C818910Vxe.LIZ.LJI().getCache().booleanValue()) {
                    if (ToolUtils.isMainProcess(AppContextManager.INSTANCE.getApplicationContext()) && !AppMonitor.INSTANCE.isAppBackground()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        Activity validTopActivity = ActivityStack.getValidTopActivity();
                        ComplianceManager complianceManager = ComplianceManager.LIZ;
                        if (ComplianceManager.LJIILIIL()) {
                            CrashlyticsWrapper.log("AntiAddictionTipTimeTicker", "showLockReal isU14 isBlockTimeLockPageShow=" + C1314760kD1.LIZIZ.LJI());
                            if (!(validTopActivity instanceof U14RestForTimeLockOrNightLimitActivity) && validTopActivity != null && !validTopActivity.isFinishing() && LIZIZ()) {
                                Iterator it = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
                                while (true) {
                                    if (it.hasNext()) {
                                        if (it.next() instanceof U14RestForTimeLockOrNightLimitActivity) {
                                            break;
                                        }
                                    } else if (!C1314760kD1.LIZIZ.LJI()) {
                                        SmartRouter.buildRoute(validTopActivity, "//teen_mode_only/u14_rest_for_time_lock_or_night").open();
                                    }
                                }
                            }
                        } else {
                            CrashlyticsWrapper.log("AntiAddictionTipTimeTicker", "activity=" + validTopActivity);
                            if (validTopActivity != null) {
                                StringBuilder sb = new StringBuilder("startAntiAddictionTipActivity activity=");
                                sb.append(Reflection.getOrCreateKotlinClass(validTopActivity.getClass()).getSimpleName());
                                sb.append(", isAntiAddictionInStack=");
                                Iterator it2 = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (it2.next() instanceof AntiAddictionTipActivity) {
                                            z2 = true;
                                            break;
                                        }
                                    } else {
                                        z2 = false;
                                        break;
                                    }
                                }
                                sb.append(z2);
                                CrashlyticsWrapper.log("AntiAddictionTipTimeTicker", sb.toString());
                            }
                            Iterator it3 = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
                            while (true) {
                                if (it3.hasNext()) {
                                    if (it3.next() instanceof AntiAddictionTipActivity) {
                                        if (!LIZIZ()) {
                                            EventBusWrapper.post(new Object() { // from class: X.0kDS
                                            });
                                        }
                                    }
                                } else {
                                    StringBuilder sb2 = new StringBuilder("hasShownAntiAddictionTipToday=");
                                    C1IMO c1imo = C818910Vxe.LIZ;
                                    sb2.append(c1imo.LJFF().getCache());
                                    sb2.append(", isShowAntiAddictionTime=");
                                    sb2.append(LIZIZ());
                                    CrashlyticsWrapper.log("AntiAddictionTipTimeTicker", sb2.toString());
                                    if (validTopActivity != null && !validTopActivity.isFinishing() && LIZIZ() && !c1imo.LJFF().getCache().booleanValue()) {
                                        if (c1imo.LJI().getCache().booleanValue()) {
                                            Iterator it4 = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    Activity activity = (Activity) it4.next();
                                                    if ((activity instanceof TeenagerModeAppealActivity) && ((TeenagerModeAppealActivity) activity).a == 1) {
                                                        break;
                                                    }
                                                } else {
                                                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(validTopActivity, "//teenagermode/appeal");
                                                    smartRouteBuildRoute.withParam("type", 1);
                                                    smartRouteBuildRoute.open();
                                                    break;
                                                }
                                            }
                                        } else if (!C1315250kDo.LIZJ) {
                                            Iterator it5 = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
                                            while (true) {
                                                if (it5.hasNext()) {
                                                    if (it5.next() instanceof InterfaceC1484805kp) {
                                                        break;
                                                    }
                                                } else {
                                                    Task.call(new ACallableS390S0100000_2(validTopActivity, 6), Task.UI_THREAD_EXECUTOR);
                                                    break;
                                                }
                                            }
                                        }
                                        C1IMO c1imo2 = C818910Vxe.LIZ;
                                        if (c1imo2.LJIJJ == null) {
                                            c1imo2.LJIJJ = new SharePrefCacheItem<>("last_show_anti_addiction_time", 0L);
                                        }
                                        c1imo2.LJIJJ.LIZLLL(Long.valueOf(C1315250kDo.LIZIZ()), false);
                                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                        eventMapBuilderNewBuilder.appendParam("enter_from", "night_block");
                                        eventMapBuilderNewBuilder.appendParam("is_login", AccountProxyService.userService().isLogin() ? 1 : 0);
                                        TrackerAttributionWrapper.mobClickHelperOnEventV3("time_lock_block_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.timeticker.AntiAddictionTipTimeTicker", "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.timeticker.AntiAddictionTipTimeTicker", "startAntiAddictionTipActivity", "()V", "0");
                                    }
                                }
                            }
                        }
                    }
                    Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
                    calendar.setTimeInMillis(C1315250kDo.LIZIZ());
                    int i = calendar.get(11);
                    int i2 = calendar.get(13);
                    C1IMO c1imo3 = C818910Vxe.LIZ;
                    if (c1imo3.LJFF().getCache().booleanValue()) {
                        if (i <= 6 ? i != 6 || i2 < 1 : i >= 22) {
                            long jLIZIZ = C1315250kDo.LIZIZ();
                            if (c1imo3.LJIJJ == null) {
                                c1imo3.LJIJJ = new SharePrefCacheItem<>("last_show_anti_addiction_time", 0L);
                            }
                            Long cache = c1imo3.LJIJJ.getCache();
                            Intrinsics.checkNotNullExpressionValue(cache, "getCache(...)");
                            if (jLIZIZ - cache.longValue() <= 57600000) {
                                return;
                            }
                        }
                        c1imo3.LJFF().LIZLLL(Boolean.FALSE, false);
                    }
                }
            }
        });
    }

    private void _onAppEnterForeground() {
        QmiHandler.removeMessages2(this.mHandler, 100004);
        if (!QmiHandler.hasMessages2(this.mHandler, 100003)) {
            this.mHandler.sendEmptyMessageDelayed(100003, getCheckGap());
        }
        if (!this.mStopwatch.isRunning()) {
            this.mStopwatch.start();
        }
        if (AntiAddictionNoticeExperimentHolder.LIZ()) {
            AntiAddictionNoticeComponent.a.onAppEnterForeground();
        }
    }

    public static int getBackgroundValue() {
        int i;
        if (sBackgroundValue == null) {
            if (ABManager.getInstance().getBooleanValue(true, "debug_test_anti_addiction", 31744, false)) {
                i = 20000;
            } else {
                i = 30000;
            }
            sBackgroundValue = Integer.valueOf(i);
        }
        return sBackgroundValue.intValue();
    }

    @Override // X.InterfaceC1277160jEN
    public void onAppEnterBackGround() {
        long backgroundValue;
        WeakHandler weakHandler = this.mHandler;
        AntiAddictionNoticeExperimentHolder.LIZ.getClass();
        if (AntiAddictionNoticeExperimentHolder.LIZ()) {
            backgroundValue = TimeUnit.SECONDS.toMillis(C214400lP.LIZ);
        } else {
            backgroundValue = getBackgroundValue();
        }
        weakHandler.sendEmptyMessageDelayed(100004, backgroundValue);
        if (AntiAddictionNoticeExperimentHolder.LIZ()) {
            AntiAddictionNoticeComponent.a.onAppEnterBackGround();
        }
    }

    public static int getCheckGap() {
        boolean zLJIIIZ;
        int i;
        if (TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
            zLJIIIZ = TeenageModeManagerNew.LJIIIIZZ();
        } else {
            TeenageModeManager.LIZ.getClass();
            zLJIIIZ = TeenageModeManager.LJIIIZ();
        }
        if (zLJIIIZ) {
            return 10000;
        }
        if (sCheckGap == null) {
            if (ABManager.getInstance().getBooleanValue(true, "debug_test_anti_addiction", 31744, false)) {
                i = 20000;
            } else {
                i = 60000;
            }
            sCheckGap = Integer.valueOf(i);
        }
        return sCheckGap.intValue();
    }

    public void unregisterObserver(InterfaceC1316100kFB interfaceC1316100kFB) {
        this.observers.remove(interfaceC1316100kFB);
    }

    private void notifyTime(final long j) {
        Worker.postWorker(new Runnable() { // from class: X.0kFA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1315250kDo.LIZIZ();
                Iterator<InterfaceC1316100kFB> it = this.b.observers.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(j);
                }
            }
        });
    }

    public void registerObserver(InterfaceC1316100kFB interfaceC1316100kFB) {
        if (!this.observers.contains(interfaceC1316100kFB)) {
            this.observers.add(interfaceC1316100kFB);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        switch (message.what) {
            case 100003:
                this.mHandler.sendEmptyMessageDelayed(100003, getCheckGap());
                notifyTime(this.mStopwatch.elapsed(TimeUnit.MILLISECONDS));
                break;
            case 100004:
                QmiHandler.removeMessages2(this.mHandler, 100003);
                this.mStopwatch.reset();
                break;
        }
    }
}
