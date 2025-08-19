package com.ss.android.ugc.aweme.lego.landing;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.ReflectUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.condition.ConditionGroup;
import com.ss.android.ugc.aweme.lego.condition.DynamicConditionHelper;
import com.ss.android.ugc.aweme.lego.condition.LandingBaseCondition;
import com.ss.android.ugc.aweme.lego.condition.LandingPageConditions;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageOptExperiment;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageOptExperimentV2680;
import com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutAdjust15;
import com.ss.android.ugc.aweme.lego.landing.LandingPageFinder;
import com.ss.android.ugc.aweme.lego.utils.AppMessageUtils;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.helper.ReflectHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public class LandingPageChecker {
    public static final Object findIntentLock = new Object();
    public static AtomicBoolean isSendFinish = new AtomicBoolean(false);
    public volatile LandingPageUpdateListener updateListener;
    public volatile Condition withoutRescheduleCache;
    public final SparseArray<List<LandingPageFinder>> finders = new SparseArray<>();
    public volatile boolean flush = false;
    public int cacheMassageID = -1;
    public volatile int landingPage = -1;
    public volatile boolean useFastCheck = false;
    public volatile int bootProcessOnlyStatus = -1;
    public volatile boolean firstActivityIsMainActivity = false;
    public volatile boolean isDeeplinkHandlerActivity = false;
    public volatile Intent firstIntent = null;
    public volatile Message firstMessage = null;
    public volatile Object launchActivityItem = null;

    public static final class InstanceHolder {
        public static final LandingPageChecker instance = new LandingPageChecker();
    }

    public interface LandingPageUpdateListener {
        void update(int i);
    }

    public void releaseFirstIntent() {
        this.firstIntent = null;
    }

    public static LandingPageChecker getInstance() {
        return InstanceHolder.instance;
    }

    public int bootProcessOnlyCheckStatus() {
        return this.bootProcessOnlyStatus;
    }

    public Intent getFirstComponentIntent() {
        return this.firstIntent;
    }

    public int getLandingPage() {
        return this.landingPage;
    }

    public boolean isDeeplinkHandlerActivity() {
        return this.isDeeplinkHandlerActivity;
    }

    public boolean isMainLaunch() {
        return this.firstActivityIsMainActivity;
    }

    public void check() {
        this.firstIntent = findLandingIntent();
        if (this.firstIntent == null && Build.VERSION.SDK_INT > 34 && LandingPagePathCutAdjust15.INSTANCE.getTimeOut() > 0) {
            findLaunchActivity();
        }
        this.bootProcessOnlyStatus = checkBootProcessOnlyStatus(this.firstIntent);
        int iCheck = check(this.firstIntent);
        if (iCheck > 0) {
            updateLandingPage(iCheck);
        } else {
            updateLandingPage(0);
        }
    }

    public void forceFlushWithoutReschedule() {
        if (LandingPageOptExperiment.INSTANCE.getInOpt()) {
            int i = 0;
            while (true) {
                LandingPageConditions landingPageConditions = LandingPageConditions.INSTANCE;
                if (i < landingPageConditions.size()) {
                    LandingBaseCondition landingBaseCondition = landingPageConditions.get(landingPageConditions.keyAt(i));
                    if (landingBaseCondition != null && landingBaseCondition.getState() == 0) {
                        updateDynamicConditionCode(0);
                        landingBaseCondition.update(1);
                        this.withoutRescheduleCache = landingBaseCondition;
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void findLaunchActivity() {
        /*
            r8 = this;
            r8.sendFinishAttachApplication()
            java.util.concurrent.atomic.AtomicBoolean r0 = com.ss.android.ugc.aweme.lego.landing.LandingPageChecker.isSendFinish
            boolean r0 = r0.get()
            if (r0 != 0) goto Lc
            return
        Lc:
            long r6 = java.lang.System.currentTimeMillis()
        L10:
            android.content.Intent r0 = r8.firstIntent
            if (r0 != 0) goto L65
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r6
            com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutAdjust15 r0 = com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutAdjust15.INSTANCE
            int r0 = r0.getTimeOut()
            long r1 = (long) r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L65
            android.os.Message r2 = com.ss.android.ugc.aweme.lego.utils.AppMessageUtils.findFirstMessage()
            if (r2 != 0) goto L2d
            goto L10
        L2b:
            if (r2 == 0) goto L41
        L2d:
            int r1 = r2.what
            r0 = 159(0x9f, float:2.23E-43)
            if (r1 != r0) goto L47
            r8.cacheMassageID = r1
            r8.firstMessage = r2
            android.content.Intent r0 = com.ss.android.ugc.aweme.lego.utils.AppMessageUtils.getIntentFromMessage159(r2)
            r8.firstIntent = r0
            android.content.Intent r0 = r8.firstIntent
            if (r0 == 0) goto L47
        L41:
            java.lang.Object r5 = com.ss.android.ugc.aweme.lego.landing.LandingPageChecker.findIntentLock
            monitor-enter(r5)
            r0 = 20
            goto L4c
        L47:
            android.os.Message r2 = com.ss.android.ugc.aweme.lego.utils.AppMessageUtils.findNextMessage(r2)
            goto L2b
        L4c:
            r5.wait(r0)     // Catch: java.lang.Exception -> L51 java.lang.Throwable -> L62
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L62
            goto L10
        L51:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.leg1.lan2.LandingPageChecker"
            java.lang.String r2 = "findLaunchActivity"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L62
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L62
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L62
            return
        L62:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L62
            throw r0
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lego.landing.LandingPageChecker.findLaunchActivity():void");
    }

    public void flush() {
        if (this.flush) {
            return;
        }
        synchronized (this) {
            if (this.flush) {
                return;
            }
            if (LandingPageOptExperiment.INSTANCE.getInOpt()) {
                int i = 0;
                while (true) {
                    LandingPageConditions landingPageConditions = LandingPageConditions.INSTANCE;
                    if (i >= landingPageConditions.size()) {
                        break;
                    }
                    LandingBaseCondition landingBaseCondition = landingPageConditions.get(landingPageConditions.keyAt(i));
                    if (landingBaseCondition != null && landingBaseCondition.getState() == 0 && landingBaseCondition.isFlushable()) {
                        updateDynamicConditionCode(0);
                        landingBaseCondition.updateAndReschedule(1);
                    }
                    i++;
                }
                Condition condition = this.withoutRescheduleCache;
                if (condition != null) {
                    condition.reschedule();
                }
            }
            this.flush = true;
        }
    }

    public void sendFinishAttachApplication() {
        if (!isSendFinish.compareAndSet(false, true)) {
            return;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
            long jLongValue = ((Long) ReflectHelper.getInstanceField(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "mStartSeq", ReflectHelper.methodInvoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "currentActivityThread", null, new Object[0]))).longValue();
            Object objMethodInvoke = ReflectHelper.methodInvoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityManager"), "getService", null, new Object[0]);
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.IActivityManager");
            Class cls = Long.TYPE;
            ReflectUtils.invokeMethod(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2, "finishAttachApplication", new Class[]{cls, cls}, new Object[]{Long.valueOf(jLongValue), Long.valueOf(System.nanoTime())}, objMethodInvoke);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.lan2.LandingPageChecker", "sendFinishAttachApplication", "java/lang/Exception", ProfileManager.VERSION);
            isSendFinish.set(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private Intent findLandingIntent() {
        this.firstMessage = AppMessageUtils.findFirstMessage();
        Intent intentFromMessage113 = null;
        while (true) {
            if (this.firstMessage == null) {
                break;
            }
            this.cacheMassageID = this.firstMessage.what;
            if (this.firstMessage.what == 100) {
                intentFromMessage113 = AppMessageUtils.getIntentFromMessage100(this.firstMessage);
            } else if (this.firstMessage.what == 159) {
                this.launchActivityItem = AppMessageUtils.getLaunchActivityItemFromMessage159(this.firstMessage);
                intentFromMessage113 = AppMessageUtils.getIntentFromLaunchActivityItem(this.launchActivityItem);
            } else if (this.firstMessage.what == 115) {
                intentFromMessage113 = AppMessageUtils.getIntentFromMessage115(this.firstMessage);
            } else if (this.firstMessage.what == 121) {
                intentFromMessage113 = AppMessageUtils.getIntentFromMessage121(this.firstMessage);
            } else if (this.firstMessage.what == 113) {
                intentFromMessage113 = AppMessageUtils.getIntentFromMessage113(this.firstMessage);
            } else {
                continue;
                this.firstMessage = AppMessageUtils.findNextMessage(this.firstMessage);
            }
            if (intentFromMessage113 != null) {
                if (LandingPageOptExperimentV2680.INSTANCE.getLandingPageIntentOpt()) {
                    intentFromMessage113.setExtrasClassLoader(getClass().getClassLoader());
                }
            } else {
                this.firstMessage = AppMessageUtils.findNextMessage(this.firstMessage);
            }
        }
        return intentFromMessage113;
    }

    public void setIsDeeplinkHandlerActivity(boolean z) {
        this.isDeeplinkHandlerActivity = z;
    }

    public void setIsMainLaunch(boolean z) {
        this.firstActivityIsMainActivity = z;
    }

    public void setLandingPageUpdateListener(LandingPageUpdateListener landingPageUpdateListener) {
        this.updateListener = landingPageUpdateListener;
    }

    public void setUseFastCheck(boolean z) {
        this.useFastCheck = z;
    }

    private int checkBootProcessOnlyStatus(Intent intent) {
        if (intent == null || TextUtils.equals(intent.getType(), ":smp")) {
            return 1;
        }
        return 0;
    }

    public void addFinder(LandingPageFinder landingPageFinder) {
        int iType = landingPageFinder.type();
        List<LandingPageFinder> arrayList = this.finders.get(iType);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.finders.put(iType, arrayList);
        }
        arrayList.add(landingPageFinder);
    }

    private int getMessageType(int i) {
        if (Build.VERSION.SDK_INT < 28) {
            if (i == 100) {
                return 1;
            }
        } else if (i == 159) {
            return 1;
        }
        if (i != 115 && i != 121) {
            if (i == 113) {
                return 3;
            }
            return 0;
        }
        return 2;
    }

    public boolean canUseFastCheck(Uri uri) {
        if (this.useFastCheck) {
            String host = uri.getHost();
            String path = uri.getPath();
            for (LandingPageFinder.Schema schema : LandingPageFinder.Schema.getLiveFastCheckList()) {
                if (TextUtils.equals(host, schema.host()) && TextUtils.equals(path, schema.path())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public void updateLandingPage(int i) {
        if (this.landingPage == i || this.flush) {
            return;
        }
        synchronized (this) {
            if (this.flush) {
                return;
            }
            this.landingPage = i;
            if (this.updateListener != null) {
                this.updateListener.update(i);
            }
        }
    }

    private int check(Intent intent) {
        List<LandingPageFinder> list;
        int iFind;
        if (intent == null || (list = this.finders.get(getMessageType(this.cacheMassageID))) == null) {
            return 0;
        }
        for (LandingPageFinder landingPageFinder : list) {
            if (landingPageFinder.findBefore(intent) != 0 && (iFind = landingPageFinder.find(intent)) > 0) {
                return iFind;
            }
        }
        return 0;
    }

    public void updateDynamicConditionCode(int i) {
        int i2;
        if (i == 0) {
            DynamicConditionHelper.INSTANCE.updateCode(ConditionGroup.LANDING_PAGE_CONDITIONS, 0);
            return;
        }
        if (i != 17) {
            if (i != 102) {
                switch (i) {
                    case 1:
                        i2 = 1004;
                        break;
                    case 2:
                        i2 = 1005;
                        break;
                    case 3:
                        i2 = 1002;
                        break;
                    case 4:
                        i2 = 1006;
                        break;
                    case 5:
                        i2 = 1003;
                        break;
                    case 6:
                        i2 = 1011;
                        break;
                    case 7:
                        i2 = 1008;
                        break;
                    case 8:
                        i2 = 1009;
                        break;
                    case 9:
                        i2 = 1010;
                        break;
                    case 10:
                        i2 = 1012;
                        break;
                    case 11:
                        i2 = 1013;
                        break;
                    case 12:
                        i2 = 1014;
                        break;
                    case 13:
                        i2 = 1015;
                        break;
                    case 14:
                        i2 = 1018;
                        break;
                    case 15:
                        i2 = 1019;
                        break;
                    default:
                        return;
                }
            } else {
                i2 = 104;
            }
        } else {
            i2 = 1021;
        }
        DynamicConditionHelper.INSTANCE.updateCode(ConditionGroup.LANDING_PAGE_CONDITIONS, i2);
    }
}
