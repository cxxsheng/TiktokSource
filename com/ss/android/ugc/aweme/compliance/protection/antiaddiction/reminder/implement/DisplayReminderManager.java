package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement;

import X.C012V;
import X.C03HC;
import X.C1316510kFq;
import X.C1316590kFy;
import X.C1316870kGQ;
import X.C1316920kGV;
import X.C1316930kGW;
import X.C1316960kGZ;
import X.C1317200kGx;
import X.C1317230kH0;
import X.C1317390kHG;
import X.C1317500kHR;
import X.C1317590kHa;
import X.C1317600kHb;
import X.C1317660kHh;
import X.C1317940kI9;
import X.C1318330kIm;
import X.C1318460kIz;
import X.C1671020tTd;
import X.C21337218Vj;
import X.C932603dx;
import X.InterfaceC1315280kDr;
import X.InterfaceC1316110kFC;
import X.InterfaceC1316950kGY;
import X.InterfaceC1317430kHK;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.PendingVideoState;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RuleTypeV2;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.AntiAddictionNoticeExperimentHolder;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.framework.Trigger;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.DisplayReminderManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.FastTimeManagerRemindHelper;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.RelaxReminderActivity;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.debug.DebugSwitcher;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.v2.CustomizableReminderStyleFactory;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.Iterator;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes22.dex */
public final class DisplayReminderManager {
    public final String LIZ;
    public final MutableLiveData<C932603dx> LIZIZ;
    public final Function1<RemindEvent, Unit> LIZJ;
    public final C1317600kHb LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final TransmitHandler LJI;
    public final C1316870kGQ LJII;
    public final C1316960kGZ LJIIIIZZ;
    public final AtomicBoolean LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final C1317200kGx LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public final Lazy LJJ;
    public final Lazy LJJI;
    public final Lazy LJJIFFI;
    public final Lazy LJJII;
    public final Lazy LJJIII;
    public final Lazy LJJIIJ;
    public boolean LJJIIJZLJL;

    public final InterfaceC1316950kGY LIZ() {
        return (InterfaceC1316950kGY) this.LJIL.getValue();
    }

    public final RemindFrequencyController LIZIZ() {
        return (RemindFrequencyController) this.LJJIII.getValue();
    }

    public final InterfaceC1317430kHK LIZJ() {
        return (InterfaceC1317430kHK) this.LJIILIIL.getValue();
    }

    public final void LJFF(RemindEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DisplayReminderManager 标记持久性的事件展示结束：");
        sb.append(event);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        this.LIZLLL.LJIIJJI(event);
    }

    public final void LJI(RemindEvent event) {
        C1317600kHb c1317600kHb = this.LIZLLL;
        c1317600kHb.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        Keva keva = C1317600kHb.LJJJJJ;
        keva.storeString(c1317600kHb.LJ(event), event.LJ());
        keva.storeString(c1317600kHb.LJFF(event), event.LJFF());
        this.LIZLLL.LJIIJ(event);
        this.LIZLLL.LJIIJJI(event);
        LIZIZ().LIZ(event);
    }

    public final boolean LJIIIZ(final RemindEvent remindEvent) {
        this.LJI.post(new Runnable() { // from class: X.0kIj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                DisplayReminderManager displayReminderManager = this.a;
                RemindEvent remindEvent2 = remindEvent;
                displayReminderManager.getClass();
                int iLJIIIZ = remindEvent2.LJIIIZ();
                if (iLJIIIZ != 1) {
                    if (iLJIIIZ != 2 && iLJIIIZ != 3 && iLJIIIZ != 4 && iLJIIIZ != 5 && iLJIIIZ != 16 && iLJIIIZ != 17) {
                        if (iLJIIIZ == 10) {
                            FastTimeManagerRemindHelper.LJFF();
                            return;
                        }
                        return;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("等待展示: ");
                        sb.append(remindEvent2);
                        C1316930kGW.LJ(StringBuilderCache.release(sb));
                        displayReminderManager.LIZJ.invoke(remindEvent2);
                        return;
                    }
                }
                IExternalInnerPushService innerPushService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getInnerPushService();
                C815600VsJ.LIZ.getClass();
                C815610VsK c815610VsKLIZ = C815600VsJ.LIZ();
                String strLIZJ = remindEvent2.LIZJ();
                if (Intrinsics.areEqual(strLIZJ, "dynamic")) {
                    str = "3";
                } else if (Intrinsics.areEqual(strLIZJ, "midnight")) {
                    str = "2";
                } else {
                    str = ProfileManager.VERSION;
                }
                innerPushService.LJJIJL(c815610VsKLIZ, "toast", str, remindEvent2);
            }
        });
        return SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 10, 9, 11}).contains(Integer.valueOf(remindEvent.LJIIIZ()));
    }

    public final boolean LIZLLL(RemindEvent event) {
        C1317600kHb c1317600kHb = this.LIZLLL;
        c1317600kHb.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        Keva keva = C1317600kHb.LJJJJJ;
        if (!Intrinsics.areEqual(keva.getString(c1317600kHb.LJ(event), ""), event.LJ()) && !Intrinsics.areEqual(keva.getString(c1317600kHb.LJFF(event), ""), event.LJFF())) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【过滤】已经展示过事件 ");
        sb.append(event);
        C1316930kGW.LJ(StringBuilderCache.release(sb));
        return true;
    }

    public final RemindEvent LJ(RemindEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("标记事件已展示：");
        sb.append(event);
        C1316930kGW.LJ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DisplayReminderManager 标记事件已展示：");
        sb2.append(event);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
        if (event.LJII() > 0 && event.LJIIJJI() == 0) {
            Platform.LIZ.getClass();
            event = RemindEvent.LIZ(event, System.currentTimeMillis() + event.LJII());
        }
        LJI(event);
        C1316960kGZ c1316960kGZ = this.LJIIIIZZ;
        c1316960kGZ.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        Platform.LIZ.getClass();
        if (System.currentTimeMillis() < event.LJIIJJI()) {
            c1316960kGZ.LIZ = event;
            c1316960kGZ.LIZIZ.LIZLLL.LJIIL(event);
        }
        return event;
    }

    public final void LJII(Trigger trigger) {
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if (!this.LJIIIZ.getAndSet(true)) {
            try {
                C1316930kGW.LJ("--------触发提醒时机开始--------: " + trigger);
                LJIIIIZZ(trigger);
                sb = new StringBuilder("--------触发提醒时机结束--------: ");
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.ant.rem1.imp1.dis26", "maysrem2", "java/lang/Throwable", ProfileManager.VERSION);
                    ALog.w("AntiAddiction", "unknown error", th);
                    sb = new StringBuilder("--------触发提醒时机结束--------: ");
                } catch (Throwable th2) {
                    C1316930kGW.LJ("--------触发提醒时机结束--------: " + trigger);
                    this.LJIIIZ.set(false);
                    throw th2;
                }
            }
            sb.append(trigger);
            C1316930kGW.LJ(sb.toString());
            this.LJIIIZ.set(false);
            return;
        }
        CrashlyticsWrapper.log("DisplayReminderManager 已有提醒处理中，忽略: " + trigger);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIIZZ(Trigger trigger) {
        C1316590kFy c1316590kFyLIZ;
        Set<Long> periodRangesSet;
        boolean z;
        PendingVideoState pendingVideoState;
        String displayName;
        this.LJJ.getValue().getClass();
        if (AntiAddictionNoticeExperimentHolder.LIZ() && !AppMonitor.INSTANCE.isAppBackground() && !ComplianceServiceProvider.teenModeService().isTeenModeON() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            Activity[] activityStack = ActivityStack.getActivityStack();
            Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
            for (Activity activity : activityStack) {
                if (activity.getClass() == RelaxReminderActivity.class) {
                    return;
                }
            }
            C1671020tTd c1671020tTd = (C1671020tTd) CommonFeedServiceImpl.LJJJ().LJIJJ().getValue();
            if (c1671020tTd != null && c1671020tTd.LIZIZ) {
                return;
            }
            ComponentCallbacks2 topActivity = ActivityStack.getTopActivity();
            if ((topActivity instanceof InterfaceC1315280kDr) && ((InterfaceC1315280kDr) topActivity).M2()) {
                return;
            }
            Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
            C21337218Vj value = C03HC.LIZ().LIZ.getValue();
            if ((value == null || !value.LIZ()) && !C1318330kIm.LIZLLL()) {
                AntiAddictionNoticeComponent.a.getClass();
                C1316590kFy c1316590kFy = AntiAddictionNoticeComponent.h.LIZLLL;
                if (c1316590kFy != null && (c1316590kFyLIZ = C1316590kFy.LIZ(c1316590kFy)) != null) {
                    final RemindEvent remindEventLIZ = this.LJIIIIZZ.LIZ();
                    if (remindEventLIZ != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("展示有效期内的历史提醒：");
                        sb.append(remindEventLIZ);
                        C1316930kGW.LJ(StringBuilderCache.release(sb));
                        ((C1317940kI9) this.LJFF.getValue()).LIZ();
                        this.LJI.post(new Runnable() { // from class: X.0kH1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LJIIIZ(remindEventLIZ);
                            }
                        });
                        return;
                    }
                    C1317600kHb c1317600kHb = this.LIZLLL;
                    c1317600kHb.LIZ();
                    C1317660kHh c1317660kHh = c1317600kHb.LJJIIZI;
                    if (c1317660kHh == null || (periodRangesSet = c1317660kHh.LIZIZ()) == null) {
                        periodRangesSet = SetsKt__SetsKt.emptySet();
                    }
                    Intrinsics.checkNotNullParameter(periodRangesSet, "periodRangesSet");
                    C1318460kIz<Long, C1317500kHR> c1318460kIzLJ = AntiAddictionNoticeComponent.h.LJ(periodRangesSet, true);
                    C1317500kHR c1317500kHR = c1318460kIzLJ.LIZ;
                    double dLIZ = C1317390kHG.LIZ(c1317500kHR);
                    C1317230kH0 c1317230kH0 = (C1317230kH0) this.LJIIJ.getValue();
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    long seconds = timeUnit.toSeconds(c1317500kHR.LIZ);
                    long seconds2 = timeUnit.toSeconds(c1317500kHR.LIZIZ);
                    long seconds3 = timeUnit.toSeconds(c1316590kFyLIZ.LJ());
                    long seconds4 = timeUnit.toSeconds(c1316590kFyLIZ.LIZLLL());
                    c1317230kH0.LIZIZ = seconds2;
                    c1317230kH0.LIZJ = dLIZ;
                    c1317230kH0.LIZLLL = seconds3;
                    c1317230kH0.LJ = seconds4;
                    C1317600kHb c1317600kHb2 = c1317230kH0.LIZ;
                    Keva keva = C1317600kHb.LJJJJJ;
                    long j = keva.getLong(c1317600kHb2.LJIIIIZZ, 0L);
                    if (1 <= j && j < seconds) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        keva.storeLong(c1317230kH0.LIZ.LJIIIIZZ, 0L);
                        C1317600kHb c1317600kHb3 = c1317230kH0.LIZ;
                        c1317600kHb3.getClass();
                        keva.storeString(c1317600kHb3.LJII, "");
                    }
                    int length = c1317230kH0.LIZ.LJII().length();
                    int i = C012V.LIZ;
                    if (length > i) {
                        c1317230kH0.LIZ.LJIILL("");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("length ");
                        sb2.append(length);
                        sb2.append(" over limitation ");
                        sb2.append(i);
                        sb2.append(", clean it");
                        ALog.i("AddictionInformation", StringBuilderCache.release(sb2));
                    }
                    Sequence sequenceFilter = SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.mapNotNull(SequencesKt___SequencesKt.flatMap(SequencesKt__SequencesKt.sequenceOf(this.LJIILJJIL.getValue(), this.LJIILL.getValue(), this.LJIIZILJ.getValue(), this.LJIILLIIL.getValue(), this.LJIJI.getValue()), new ALambdaS912S0100000_28(trigger, 58)), new ALambdaS501S0200000_28(c1316590kFyLIZ, (C1316590kFy) c1318460kIzLJ, (C1318460kIz<Long, C1317500kHR>) 18)), new ALambdaS912S0100000_28(this, 59)), new ALambdaS912S0100000_28(this, 60)), new ALambdaS912S0100000_28(this, 61)), new ALambdaS912S0100000_28(this, 62));
                    RemindFrequencyController frequencyController = LIZIZ();
                    Intrinsics.checkNotNullParameter(sequenceFilter, "<this>");
                    Intrinsics.checkNotNullParameter(frequencyController, "frequencyController");
                    Iterator it = sequenceFilter.iterator();
                    boolean z2 = false;
                    while (it.hasNext()) {
                        if (C1317590kHa.LIZIZ(((RemindEvent) it.next()).LJIIIZ()) == RuleTypeV2.SystemNormal) {
                            z2 = true;
                        }
                    }
                    if (z2 && frequencyController.LJI()) {
                        sequenceFilter = SequencesKt___SequencesKt.filter(sequenceFilter, AFLambdaS386S0000000_28.get$arr$(37));
                    }
                    C1317200kGx comparator = this.LJIJJ;
                    Intrinsics.checkNotNullParameter(sequenceFilter, "<this>");
                    Intrinsics.checkNotNullParameter(comparator, "comparator");
                    RemindEvent remindEvent = (RemindEvent) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.sortedWith(sequenceFilter, comparator));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("尝试展示提醒：");
                    sb3.append(remindEvent);
                    C1316930kGW.LJ(StringBuilderCache.release(sb3));
                    if (remindEvent != null) {
                        Lazy lazy2 = DebugSwitcher.LIZ;
                        if (!((InterfaceC1316110kFC) this.LJIJJLI.getValue()).LIZIZ(remindEvent)) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("启动时长不满足条件: ");
                            sb4.append(remindEvent);
                            C1316930kGW.LJ(StringBuilderCache.release(sb4));
                            return;
                        }
                        if (remindEvent.LJIIIZ() == 10 && C1318330kIm.LIZ()) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("避让春节活动弹窗: ");
                            sb5.append(remindEvent);
                            C1316930kGW.LJ(StringBuilderCache.release(sb5));
                            return;
                        }
                        if (!LIZ().LIZJ(remindEvent)) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("提醒展示间隔不满足条件: ");
                            sb6.append(remindEvent);
                            C1316930kGW.LJ(StringBuilderCache.release(sb6));
                            return;
                        }
                        C1316510kFq c1316510kFq = (C1316510kFq) this.LJJ.getValue();
                        c1316510kFq.getClass();
                        AntiAddictionNoticeComponent.a.getClass();
                        MutableLiveData<C932603dx> mutableLiveData = AntiAddictionNoticeComponent.e;
                        C932603dx value2 = mutableLiveData.getValue();
                        if (value2 != null) {
                            pendingVideoState = value2.LIZJ;
                        } else {
                            pendingVideoState = null;
                        }
                        if (pendingVideoState == PendingVideoState.Pending) {
                            C1317200kGx c1317200kGx = c1316510kFq.LIZ;
                            RemindEvent remindEvent2 = value2.LJ;
                            c1317200kGx.getClass();
                            if (C1317200kGx.LIZIZ(remindEvent, remindEvent2)) {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("有新的防沉迷提醒 ");
                                sb7.append(remindEvent.LJIIIZ());
                                sb7.append(" 需要展示，提醒视频被回撤 ");
                                sb7.append(value2.LJ.LJIIIZ());
                                C1316930kGW.LJ(StringBuilderCache.release(sb7));
                                mutableLiveData.postValue(C932603dx.LIZ(value2, PendingVideoState.Deleting));
                            } else {
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("有待展示的提醒视频 ");
                                sb8.append(value2.LJ.LJIIIZ());
                                sb8.append("，防沉迷提醒 ");
                                sb8.append(remindEvent.LJIIIZ());
                                sb8.append(" 需要避让");
                                C1316930kGW.LJ(StringBuilderCache.release(sb8));
                                return;
                            }
                        }
                        if (SetsKt__SetsKt.setOf((Object[]) new Integer[]{2, 3, 5, 16, 4}).contains(Integer.valueOf(remindEvent.LJIIIZ()))) {
                            ((C1317940kI9) this.LJFF.getValue()).LIZ();
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("DisplayReminderManager preload aweme config for ");
                            sb9.append(remindEvent);
                            CrashlyticsWrapper.log(StringBuilderCache.release(sb9));
                        } else {
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append("DisplayReminderManager no nee to preload aweme config for ");
                            sb10.append(remindEvent);
                            CrashlyticsWrapper.log(StringBuilderCache.release(sb10));
                        }
                        StringBuilder sb11 = StringBuilderCache.get();
                        sb11.append("展示提醒：");
                        sb11.append(remindEvent);
                        sb11.append(", Trigger=");
                        sb11.append(trigger);
                        sb11.append(", TimeZone=");
                        TimeZone timeZone = TimeZone.getDefault();
                        if (timeZone != null) {
                            displayName = timeZone.getDisplayName();
                        } else {
                            displayName = null;
                        }
                        sb11.append(displayName);
                        sb11.append(", UserId=");
                        sb11.append(this.LIZ);
                        sb11.append(", ShownMarker=");
                        C1317600kHb c1317600kHb4 = this.LIZLLL;
                        c1317600kHb4.getClass();
                        StringBuilder sb12 = StringBuilderCache.get();
                        Keva keva2 = C1317600kHb.LJJJJJ;
                        sb12.append(keva2.getString(c1317600kHb4.LJ(remindEvent), ""));
                        sb12.append(" | ");
                        sb12.append(keva2.getString(c1317600kHb4.LJFF(remindEvent), ""));
                        sb11.append(StringBuilderCache.release(sb12));
                        sb11.append("， DisplayReminderManager");
                        CrashlyticsWrapper.log(StringBuilderCache.release(sb11));
                        if (LJIIIZ(remindEvent)) {
                            LJ(remindEvent);
                            return;
                        }
                        return;
                    }
                    if (trigger == Trigger.STATISTIC_UPDATE) {
                        this.LIZJ.invoke(null);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DisplayReminderManager(String str, String tag, AtomicReference<RemindEvent> testEvent, MutableLiveData<C932603dx> pendingAntiAddictVideoEvent, Function1<? super RemindEvent, Unit> onRemindEventListener) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(testEvent, "testEvent");
        Intrinsics.checkNotNullParameter(pendingAntiAddictVideoEvent, "pendingAntiAddictVideoEvent");
        Intrinsics.checkNotNullParameter(onRemindEventListener, "onRemindEventListener");
        this.LIZ = str;
        this.LIZIZ = pendingAntiAddictVideoEvent;
        this.LIZJ = onRemindEventListener;
        this.LIZLLL = new C1317600kHb(tag);
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 130));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 117));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DisplayReminderManager_<init>_mainHandler");
        this.LJI = transmitHandler;
        this.LJII = new C1316870kGQ(tag);
        this.LJIIIIZZ = new C1316960kGZ(this);
        this.LJIIIZ = new AtomicBoolean(false);
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new Function0<C1317230kH0>() { // from class: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.DisplayReminderManager$addictionInfo$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C1317230kH0 invoke() {
                return new C1317230kH0(this.this$0.LIZLLL);
            }
        });
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 118));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new Function0<CustomizableReminderStyleFactory>() { // from class: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.DisplayReminderManager$feedReminderStyleFactory$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ CustomizableReminderStyleFactory invoke() {
                DisplayReminderManager displayReminderManager = this.this$0;
                return new CustomizableReminderStyleFactory(displayReminderManager.LIZLLL, (C1316920kGV) displayReminderManager.LJ.getValue());
            }
        });
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 126));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 116));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 131));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, NitaOptAB.OPEN_ALL));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 122));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, BuildConfig.VERSION_CODE));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 119));
        this.LJIJJ = new C1317200kGx();
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(138));
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 123));
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 115));
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 125));
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 128));
        this.LJJII = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 129));
        this.LJJIII = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 124));
        this.LJJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 120));
    }
}
