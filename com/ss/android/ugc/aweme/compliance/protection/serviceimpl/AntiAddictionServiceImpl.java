package com.ss.android.ugc.aweme.compliance.protection.serviceimpl;

import X.AbstractC1318360kIp;
import X.C012V;
import X.C08HT;
import X.C0UY2;
import X.C1293950jfS;
import X.C1316050kF6;
import X.C1316490kFo;
import X.C1316710kGA;
import X.C1316790kGI;
import X.C1316800kGJ;
import X.C1316810kGK;
import X.C1316820kGL;
import X.C1316850kGO;
import X.C1316860kGP;
import X.C1316870kGQ;
import X.C1316890kGS;
import X.C1316930kGW;
import X.C1317230kH0;
import X.C1317250kH2;
import X.C1317540kHV;
import X.C1317560kHX;
import X.C1317570kHY;
import X.C1317580kHZ;
import X.C1317590kHa;
import X.C1317600kHb;
import X.C1317650kHg;
import X.C1317660kHh;
import X.C1317670kHi;
import X.C1317710kHm;
import X.C1317770kHs;
import X.C1317800kHv;
import X.C1318270kIg;
import X.C1318330kIm;
import X.C1318380kIr;
import X.C1318730kJQ;
import X.C1318850kJc;
import X.C1322750kPu;
import X.C1671020tTd;
import X.C2399211IpI;
import X.C300810Bjw;
import X.C779950Ubu;
import X.C854440XXb;
import X.C932603dx;
import X.InterfaceC1277160jEN;
import X.InterfaceC1317890kI4;
import Y.ACallableS123S0200000_28;
import Y.ACallableS415S0100000_28;
import android.app.Activity;
import android.content.Context;
import androidx.core.util.Predicate;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.experiments.PortraitSupportTimingCloseExp;
import com.ss.android.ugc.aweme.compliance.api.model.TimingCloseType;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.NoticeType;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RuleTypeV2;
import com.ss.android.ugc.aweme.compliance.api.trigger.AntiAddictionTimeManagerDialogTrigger;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ContinuousTimeCalculator;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.AntiAddictionNoticeExperimentHolder;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.OnTimeVideoExperiment;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.OnTimeVideoPreCacheScatterTime;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.OnTimeVideoPreCacheTime;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.RelieveVideoRevokeInterval;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.entity.AddictionAvoidConfigKt;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.DisplayReminderManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.RemindFrequencyController;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.FastTimeManagerRemindHelper;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.RemindIdentifierUtilsKt;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.ManageTimePageLauncher;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.RelaxReminderActivity;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.debug.DebugSwitcher;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.core.UsageStatistic;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.TimeUnlockActivity;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.U14RestForTimeLockOrNightLimitActivity;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.TimingCloseActivity;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.TimingCloseManager;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.CountDownDispatcher;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.task.state.CountDownCancelToken;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.event.TimingCloseActionKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.global.config.settings.pojo.IESSettingsProxy;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.ChimeVideoInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.security.SecureRandom;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class AntiAddictionServiceImpl implements IAntiAddictionService {
    public static volatile AntiAddictionServiceImpl LIZ;

    public static AntiAddictionServiceImpl LJJJLL() {
        if (LIZ == null) {
            synchronized (AntiAddictionServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AntiAddictionServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final boolean LJJJIL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final boolean LJIIZILJ() {
        return TimingCloseActivity.o;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final Class<?> LJJ() {
        return C854440XXb.class;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final String getTimingCloseActivityName() {
        return "TimingCloseActivity";
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final void LIZLLL() {
        C1318270kIg.LIZ = System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final boolean LJIL() {
        return AntiAddictionNoticeExperimentHolder.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final String LJJI() {
        return C1316930kGW.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final void LJJIFFI() {
        TimingCloseManager.LIZ.LIZ(CountDownCancelToken.USER_CANCEL);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final LiveData<RemindEvent> LJJIIZ() {
        AntiAddictionNoticeComponent.a.getClass();
        return AntiAddictionNoticeComponent.c;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final boolean LJJIJL() {
        return PopViewManager.LJIIIZ(AntiAddictionTimeManagerDialogTrigger.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final InterfaceC1277160jEN LJJJ() {
        return new ContinuousTimeCalculator();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final LiveData<C932603dx> LJJJJI() {
        AntiAddictionNoticeComponent.a.getClass();
        return AntiAddictionNoticeComponent.e;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final LongRange LJFF() {
        Platform.LIZ.getClass();
        return Platform.LIZLLL(5, System.currentTimeMillis());
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final boolean LJII() {
        return ((Boolean) OnTimeVideoExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final C0UY2 LJIIJJI() {
        AntiAddictionNoticeComponent.a.getClass();
        C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
        c1317600kHb.LIZ();
        return c1317600kHb.LJJIJLIJ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final long LJIILL() {
        return ((Number) RelieveVideoRevokeInterval.LIZ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final C1318380kIr LJIJI() {
        TimingCloseManager.LIZ.getClass();
        return TimingCloseManager.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final boolean LJJIIJZLJL() {
        TimingCloseManager.LIZ.getClass();
        return TimingCloseManager.LIZIZ().LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final long LJJIJLIJ() {
        TimingCloseManager.LIZ.getClass();
        return TimingCloseManager.LIZIZ().LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final long LJJIZ() {
        TimingCloseManager.LIZ.getClass();
        return TimingCloseManager.LIZIZ().LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final long getTimingCloseTotalTime() {
        TimingCloseManager.LIZ.getClass();
        return TimingCloseManager.LIZIZ().LIZ;
    }

    public static IAntiAddictionService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAntiAddictionService.class, false);
        if (serviceFromMap != null) {
            return (IAntiAddictionService) serviceFromMap;
        }
        return LJJJLL();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final void LJIIIIZZ() {
        AntiAddictionNoticeComponent.a.getClass();
        UsageStatistic usageStatistic = AntiAddictionNoticeComponent.h;
        if (usageStatistic.LIZLLL != null) {
            if (usageStatistic.LIZJ.isRunning()) {
                usageStatistic.LIZJ.stop();
            }
            usageStatistic.LJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final boolean LJIILIIL() {
        AntiAddictionNoticeComponent.a.getClass();
        C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
        c1317600kHb.LIZ();
        C1318850kJc c1318850kJc = c1317600kHb.LJJIL;
        if (c1318850kJc == null || !c1318850kJc.LIZLLL()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final void LJIJ() {
        AntiAddictionNoticeComponent.a.getClass();
        UsageStatistic usageStatistic = AntiAddictionNoticeComponent.h;
        if (usageStatistic.LIZLLL != null) {
            if (!usageStatistic.LIZJ.isRunning()) {
                usageStatistic.LIZJ.start();
            }
            usageStatistic.LJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final boolean LJJIIZI() {
        TimingCloseManager.LIZ.getClass();
        if (PortraitSupportTimingCloseExp.LIZ()) {
            if (TimingCloseActivity.p) {
                return true;
            }
            CountDownDispatcher countDownDispatcher = TimingCloseManager.LIZIZ;
            if (countDownDispatcher != null) {
                return countDownDispatcher.LJIJI;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final List<Class<? extends XBridgeMethod>> registerXBridge() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C1322750kPu.class, C1318730kJQ.class});
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final boolean LIZ() {
        Lazy lazy = FastTimeManagerRemindHelper.LIZ;
        User curUser = AccountProxyService.userService().getCurUser();
        if (AccountProxyService.userService().isLogin() && curUser != null) {
            if (new C1316870kGQ(C1316930kGW.LJII(curUser)).LIZIZ() > 0) {
                return true;
            }
            return false;
        }
        ALog.i("FastTimeManagerHelper", "设置用户睡觉提醒失败，未登录");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final boolean LJJIIJ() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (!AccountProxyService.userService().isLogin() || curUser == null) {
            return false;
        }
        C1316870kGQ c1316870kGQ = new C1316870kGQ(C1316930kGW.LJII(curUser));
        Lazy lazy = FastTimeManagerRemindHelper.LIZ;
        if (c1316870kGQ.LIZIZ() > 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final void LJJIJIL() {
        AntiAddictionNoticeComponent.a.getClass();
        MutableLiveData<C932603dx> mutableLiveData = AntiAddictionNoticeComponent.e;
        if (mutableLiveData.getValue() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("清空待展示的提醒视频状态 ");
            sb.append(mutableLiveData.getValue());
            C1316930kGW.LJ(StringBuilderCache.release(sb));
            mutableLiveData.postValue(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final boolean LJJJJJL() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (!AccountProxyService.userService().isLogin() || curUser == null) {
            return false;
        }
        C1316870kGQ c1316870kGQ = new C1316870kGQ(C1316930kGW.LJII(curUser));
        Lazy lazy = FastTimeManagerRemindHelper.LIZ;
        if (c1316870kGQ.LIZ() > 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final Predicate<Aweme> LJJJJLI() {
        boolean z;
        int iIntValue = ((Number) RelieveVideoRevokeInterval.LIZ.getValue()).intValue();
        if (iIntValue > 0) {
            long millis = TimeUnit.MINUTES.toMillis(iIntValue);
            long jCurrentTimeMillis = System.currentTimeMillis() - C1318270kIg.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shouldRetract >> ");
            if (jCurrentTimeMillis > millis) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            StringBuilderCache.release(sb);
            if (jCurrentTimeMillis > millis) {
                return new Predicate() { // from class: X.142r
                    @Override // androidx.core.util.Predicate
                    public final /* synthetic */ Predicate and(Predicate predicate) {
                        return Predicate.CC.$default$and(this, predicate);
                    }

                    @Override // androidx.core.util.Predicate
                    public final /* synthetic */ Predicate negate() {
                        return Predicate.CC.$default$negate(this);
                    }

                    @Override // androidx.core.util.Predicate
                    public final /* synthetic */ Predicate or(Predicate predicate) {
                        return Predicate.CC.$default$or(this, predicate);
                    }

                    @Override // androidx.core.util.Predicate
                    public final boolean test(Object obj) {
                        Aweme aweme = (Aweme) obj;
                        if (aweme.isRelieve() && !aweme.isOnTimeVideo()) {
                            return true;
                        }
                        return false;
                    }
                };
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final boolean LJJJJZI() {
        MutableLiveData mutableLiveDataLJIJJ;
        C1671020tTd c1671020tTd;
        Activity[] activityStack = ActivityStack.getActivityStack();
        Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
        for (Activity activity : activityStack) {
            if (activity.getClass() == RelaxReminderActivity.class) {
                return true;
            }
        }
        ICommonFeedService iCommonFeedServiceLJJJ = CommonFeedServiceImpl.LJJJ();
        if (iCommonFeedServiceLJJJ == null || (mutableLiveDataLJIJJ = iCommonFeedServiceLJJJ.LJIJJ()) == null || (c1671020tTd = (C1671020tTd) mutableLiveDataLJIJJ.getValue()) == null || !c1671020tTd.LIZIZ) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final boolean LJJJJL() {
        Activity[] activityStack = ActivityStack.getActivityStack();
        Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
        for (Activity activity : activityStack) {
            if (activity != null) {
                if (!Intrinsics.areEqual(activity.getClass(), TimeUnlockActivity.class) && !Intrinsics.areEqual(activity.getClass(), U14RestForTimeLockOrNightLimitActivity.class)) {
                    String name = activity.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "TeenTimeLockActivity", false, 2, (Object) null)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final String LJJJJZ() {
        AntiAddictionNoticeComponent.a.getClass();
        C1317600kHb c1317600kHb = ((C1317250kH2) AntiAddictionNoticeComponent.i.LJIIJJI.getValue()).LIZ;
        Keva keva = C1317600kHb.LJJJJJ;
        String string = keva.getString(c1317600kHb.LJIIJ, "");
        int length = string.length();
        int i = C012V.LIZ;
        if (length <= i) {
            Intrinsics.checkNotNull(string);
            return string;
        }
        keva.storeString(c1317600kHb.LJIIJ, "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("previousDisplayChimeInfo length ");
        sb.append(string.length());
        sb.append(" over limitation ");
        sb.append(i);
        sb.append(", clear");
        ALog.i("DisplayStatePersistence", StringBuilderCache.release(sb));
        return "";
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final Map<String, IJavaMethod> LJIJJLI() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("getDailyAppLiveTime", new C1317580kHZ()), TuplesKt.to("setSleepRemindTime", new C1316890kGS()), TuplesKt.to("setRestRemindInterval", new C1316860kGP()), TuplesKt.to("setRestRemindState", new C1316850kGO()), TuplesKt.to("setLastSelectedVideo", new C1316820kGL()), TuplesKt.to("getLastSelectedVideo", new C1316810kGK()), TuplesKt.to("setCurrentSelectedVideo", new C1316800kGJ()), TuplesKt.to("getCurrentSelectedVideo", new C1316790kGI()), TuplesKt.to("getTimeManagerExperiment", new C779950Ubu()), TuplesKt.to("getAllAntiAddictOfficialVideo", new C300810Bjw()));
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final String LJJIL() throws JSONException {
        int i;
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            return "";
        }
        AntiAddictionNoticeComponent.a.getClass();
        DisplayReminderManager displayReminderManager = AntiAddictionNoticeComponent.i;
        C1317230kH0 c1317230kH0 = (C1317230kH0) displayReminderManager.LJIIJ.getValue();
        c1317230kH0.getClass();
        JSONObject jSONObject = new JSONObject();
        C1317600kHb c1317600kHb = c1317230kH0.LIZ;
        Keva keva = C1317600kHb.LJJJJJ;
        String string = keva.getString(c1317600kHb.LJII, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        jSONObject.put("previous_display_aweme", string);
        jSONObject.put("previous_display_time", keva.getLong(c1317230kH0.LIZ.LJIIIIZZ, 0L));
        jSONObject.put("previous_display_passback", c1317230kH0.LIZ.LJII());
        jSONObject.put("today_usage", c1317230kH0.LIZIZ);
        jSONObject.put("today_fatigue", c1317230kH0.LIZJ);
        jSONObject.put("current_session_usage", c1317230kH0.LIZLLL);
        jSONObject.put("current_session_start_time", c1317230kH0.LJ);
        C1316490kFo c1316490kFo = (C1316490kFo) displayReminderManager.LJJI.getValue();
        c1316490kFo.getClass();
        Lazy lazy = DebugSwitcher.LIZ;
        RemindEvent remindEvent = new RemindEvent(0L, "", "", "", 13, 0, 0L, 0L, "", -1, null, MapsKt__MapsKt.emptyMap());
        if (!c1316490kFo.LIZ.LIZIZ(remindEvent) || C1318330kIm.LIZLLL() || !c1316490kFo.LIZIZ.LIZJ(remindEvent) || ((C1317590kHa.LIZIZ(remindEvent.LJIIIZ()) == RuleTypeV2.SystemNormal && c1316490kFo.LIZLLL.LJI()) || c1316490kFo.LIZLLL.LJFF(13) || c1316490kFo.LIZIZ.LIZ(13))) {
            i = 0;
        } else {
            i = 1;
        }
        jSONObject.put("is_avoid", i ^ 1);
        String string2 = jSONObject.toString(0);
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final Integer LJJII() {
        C1317540kHV c1317540kHVLIZJ;
        int iLJFF;
        String strLIZIZ;
        String strLIZIZ2;
        C1317670kHi c1317670kHiLJIIJ;
        C1317570kHY c1317570kHY;
        List<ChimeVideoInfo> listLIZ;
        List<ChimeVideoInfo> listLIZ2;
        int i;
        AntiAddictionNoticeComponent.a.getClass();
        C1317560kHX c1317560kHX = (C1317560kHX) AntiAddictionNoticeComponent.i.LJIJ.getValue();
        c1317560kHX.getClass();
        if (C2399211IpI.LIZIZ.LJII() && (c1317540kHVLIZJ = c1317560kHX.LIZ.LIZJ()) != null) {
            Date date = new Date();
            LongRange longRangeLIZIZ = c1317540kHVLIZJ.LIZIZ(date);
            C1317600kHb c1317600kHb = c1317560kHX.LIZJ;
            c1317600kHb.LIZ();
            C1317650kHg c1317650kHg = c1317600kHb.LJJIJL;
            if (c1317650kHg == null && (c1317650kHg = AddictionAvoidConfigKt.LIZ) == null) {
                iLJFF = 15;
            } else {
                iLJFF = c1317650kHg.LJFF();
            }
            int iIntValue = ((Number) OnTimeVideoPreCacheTime.LIZ.getValue()).intValue();
            long first = longRangeLIZIZ.getFirst();
            TimeUnit timeUnit = TimeUnit.MINUTES;
            long millis = first - timeUnit.toMillis(iIntValue);
            if (OnTimeVideoPreCacheScatterTime.LIZIZ == -1) {
                if (((Number) OnTimeVideoPreCacheScatterTime.LIZ.getValue()).intValue() > 0) {
                    OnTimeVideoPreCacheScatterTime.LIZIZ = (new SecureRandom().nextInt(r1) + 1) * 1000;
                } else {
                    OnTimeVideoPreCacheScatterTime.LIZIZ = 0L;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("【整点报时提醒】本次启动期间增加随机打散时间：");
            sb.append(OnTimeVideoPreCacheScatterTime.LIZIZ);
            sb.append("ms");
            C1316930kGW.LJ(StringBuilderCache.release(sb));
            LongRange longRange = new LongRange(millis + OnTimeVideoPreCacheScatterTime.LIZIZ, longRangeLIZIZ.getFirst() - timeUnit.toMillis(iLJFF));
            long first2 = longRange.getFirst();
            long last = longRange.getLast();
            long time = date.getTime();
            if (first2 <= time && time <= last) {
                C1317770kHs c1317770kHsLIZLLL = RemindIdentifierUtilsKt.LIZLLL(longRangeLIZIZ);
                C1317570kHY c1317570kHY2 = c1317560kHX.LJ;
                if (c1317570kHY2 != null) {
                    strLIZIZ = c1317570kHY2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                if (Intrinsics.areEqual(strLIZIZ, c1317770kHsLIZLLL.LIZ) && (c1317570kHY = c1317560kHX.LJ) != null && (listLIZ = c1317570kHY.LIZ()) != null && (!listLIZ.isEmpty())) {
                    C1317570kHY c1317570kHY3 = c1317560kHX.LJ;
                    if (c1317570kHY3 != null && (listLIZ2 = c1317570kHY3.LIZ()) != null && (!(listLIZ2 instanceof Collection) || !listLIZ2.isEmpty())) {
                        Iterator<T> it = listLIZ2.iterator();
                        while (it.hasNext() && (i = ((ChimeVideoInfo) it.next()).resultCode) != 1 && i != 2) {
                        }
                        return null;
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("【整点报时提醒】缓存视频不满足复用条件或无缓存视频：need ");
                    sb2.append(c1317770kHsLIZLLL.LIZ);
                    sb2.append(" but ");
                    C1317570kHY c1317570kHY4 = c1317560kHX.LJ;
                    if (c1317570kHY4 != null) {
                        strLIZIZ2 = c1317570kHY4.LIZIZ();
                    } else {
                        strLIZIZ2 = null;
                    }
                    sb2.append(strLIZIZ2);
                    C1316930kGW.LJ(StringBuilderCache.release(sb2));
                    if (!c1317560kHX.LIZIZ.LJFF(17)) {
                        AntiAddictionNoticeComponent.a.getClass();
                        C1317600kHb c1317600kHb2 = AntiAddictionNoticeComponent.i.LIZLLL;
                        c1317600kHb2.LIZ();
                        C1317660kHh c1317660kHh = c1317600kHb2.LJJIIZI;
                        if (c1317660kHh != null && (c1317670kHiLJIIJ = c1317660kHh.LJIIJ()) != null) {
                            return c1317670kHiLJIIJ.LIZJ();
                        }
                    }
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("【整点报时提醒】不满足拉取条件：未到预拉取时间段 now=");
                sb3.append(date.getTime());
                sb3.append(", range=");
                sb3.append(longRange);
                C1316930kGW.LJ(StringBuilderCache.release(sb3));
                return null;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final void LJJJJLL(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        C1293950jfS.LIZ(tag, null, null, false);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final C1316710kGA LJI(RemindEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AntiAddictionNoticeComponent.a.getClass();
        DisplayReminderManager displayReminderManager = AntiAddictionNoticeComponent.i;
        displayReminderManager.getClass();
        return ((InterfaceC1317890kI4) displayReminderManager.LJIIL.getValue()).LIZIZ(event, "");
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final void LJJIJIIJI(final String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        TimingCloseManager.LIZ.getClass();
        if (TimingCloseManager.LIZIZ != null) {
            ((LiveData) TimingCloseActionKt.LIZ.getValue()).postValue(new AbstractC1318360kIp(from) { // from class: X.0kIo
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(from);
                    Intrinsics.checkNotNullParameter(from, "from");
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final void LJJJJ(IESSettingsProxy settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        C1316050kF6 c1316050kF6LIZ = C1316050kF6.LIZ();
        c1316050kF6LIZ.getClass();
        c1316050kF6LIZ.LIZ = settings.getAntiAddictionSeparation().intValue();
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final void LJJJJJ(final String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        TimingCloseManager.LIZ.getClass();
        if (TimingCloseManager.LIZIZ != null) {
            ((LiveData) TimingCloseActionKt.LIZ.getValue()).postValue(new AbstractC1318360kIp(from) { // from class: X.0kIn
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(from);
                    Intrinsics.checkNotNullParameter(from, "from");
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final void LJJJLIIL(List<ChimeVideoInfo> chimeVideoList) {
        Intrinsics.checkNotNullParameter(chimeVideoList, "chimeVideoList");
        AntiAddictionNoticeComponent.a.getClass();
        Task.callInBackground(new ACallableS415S0100000_28(chimeVideoList, 3));
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final void LJIJJ(String aid) {
        String str;
        Intrinsics.checkNotNullParameter(aid, "aid");
        AntiAddictionNoticeComponent.a.getClass();
        MutableLiveData<C932603dx> mutableLiveData = AntiAddictionNoticeComponent.e;
        C932603dx value = mutableLiveData.getValue();
        if (value != null) {
            str = value.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(aid, str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("已删除待展示的提醒视频 aid ");
            sb.append(aid);
            C1316930kGW.LJ(StringBuilderCache.release(sb));
            mutableLiveData.postValue(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final void LJIIL(String aid) {
        String str;
        Intrinsics.checkNotNullParameter(aid, "aid");
        AntiAddictionNoticeComponent.a.getClass();
        DisplayReminderManager displayReminderManager = AntiAddictionNoticeComponent.i;
        displayReminderManager.getClass();
        C932603dx value = displayReminderManager.LIZIZ.getValue();
        if (value != null) {
            str = value.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(aid, str)) {
            Task.callInBackground(new ACallableS123S0200000_28(displayReminderManager, value.LJ, 3));
            displayReminderManager.LIZIZ.setValue(null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AntiAddiction: 标记提醒视频展示：pendingVideo ");
            sb.append(value);
            C1316930kGW.LJ(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AntiAddiction: 标记提醒视频展示：pendingVideo ");
            sb2.append(value);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("AntiAddiction: 提醒展示标记失败，pendingVideo ");
        sb3.append(value);
        C1316930kGW.LJ(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("AntiAddiction: 提醒展示标记失败，pendingVideo ");
        sb4.append(value);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb4));
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final Aweme LJIILJJIL(RemindEvent remindEvent) {
        ChimeVideoInfo chimeVideoInfo;
        Aweme aweme;
        if (remindEvent == null) {
            return null;
        }
        AntiAddictionNoticeComponent.a.getClass();
        C1317560kHX c1317560kHX = (C1317560kHX) AntiAddictionNoticeComponent.i.LJIJ.getValue();
        c1317560kHX.getClass();
        if (remindEvent.LJIIIZ() != 17) {
            return null;
        }
        c1317560kHX.LIZ();
        C1317570kHY c1317570kHY = c1317560kHX.LJ;
        if (c1317570kHY == null) {
            return null;
        }
        if (Intrinsics.areEqual(c1317570kHY.LIZIZ(), remindEvent.LJFF())) {
            List<ChimeVideoInfo> listLIZ = c1317570kHY.LIZ();
            if (listLIZ == null || (chimeVideoInfo = (ChimeVideoInfo) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) == null || (aweme = chimeVideoInfo.video) == null) {
                return null;
            }
            return aweme.m838clone();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【整点报时提醒】获取提醒视频失败：缓存失效 need ");
        sb.append(remindEvent.LJFF());
        sb.append(" but ");
        sb.append(c1317570kHY.LIZIZ());
        C1316930kGW.LJ(StringBuilderCache.release(sb));
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fc  */
    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIII(com.ss.android.ugc.aweme.feed.model.Aweme r29) {
        /*
            Method dump skipped, instructions count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.serviceimpl.AntiAddictionServiceImpl.LJJIII(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final void LJJJI(long j, TimingCloseType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        TimingCloseManager.LIZ.LIZJ(j, type, "long_press");
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final void LJJJJIZL(Context context, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ManageTimePageLauncher.Companion.LIZ(context, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final void LJIIIZ(String str, String toastType) {
        String str2;
        Intrinsics.checkNotNullParameter(toastType, "toastType");
        Pair[] pairArr = new Pair[2];
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        pairArr[0] = TuplesKt.to(MiPushMessage.KEY_CONTENT, str2);
        pairArr[1] = TuplesKt.to("toast_type", toastType);
        C08HT.LIZ("anti_addiction_toast_show", MapsKt__MapsKt.mapOf(pairArr));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyAntiAddictionInAppPushShow, push_notice, content=");
        sb.append(str);
        sb.append(", toastType=");
        sb.append(toastType);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final void LJIIJ(RemindEvent event, Aweme aweme) {
        Intrinsics.checkNotNullParameter(event, "event");
        AntiAddictionNoticeComponent.a.getClass();
        DisplayReminderManager displayReminderManager = AntiAddictionNoticeComponent.i;
        displayReminderManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("标记整点报时提醒已展示: ");
        sb.append(event);
        sb.append(", aweme=");
        sb.append(aweme.getAid());
        C1316930kGW.LJ(StringBuilderCache.release(sb));
        displayReminderManager.LJI(event);
        C1317250kH2 c1317250kH2 = (C1317250kH2) displayReminderManager.LJIIJJI.getValue();
        c1317250kH2.getClass();
        if (aweme.isOnTimeVideo()) {
            C1317600kHb c1317600kHb = c1317250kH2.LIZ;
            String str = aweme.chimeInfo;
            if (str == null) {
                str = "";
            }
            c1317600kHb.getClass();
            int length = str.length();
            int i = C012V.LIZ;
            if (length <= i) {
                C1317600kHb.LJJJJJ.storeString(c1317600kHb.LJIIJ, str);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("previousDisplayRelieveAwemePassbacklength ");
                sb2.append(str.length());
                sb2.append(" over limitation ");
                sb2.append(i);
                sb2.append(", ignore storeString");
                ALog.i("DisplayStatePersistence", StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("markDisplay Chime Aweme: id=");
            sb3.append(aweme.getAid());
            sb3.append(", chimeInfo=");
            sb3.append(aweme.chimeInfo);
            C1316930kGW.LJ(StringBuilderCache.release(sb3));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013f  */
    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL(com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent r16, X.C1316710kGA r17) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.serviceimpl.AntiAddictionServiceImpl.LJJIJIIJIL(com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent, X.0kGA):void");
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final void LIZJ(int i, Context context, String successText) {
        Intrinsics.checkNotNullParameter(successText, "successText");
        Lazy lazy = FastTimeManagerRemindHelper.LIZ;
        FastTimeManagerRemindHelper.LJ(i, context, successText, null);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final void LJ(int i, Context context, String successText) {
        Intrinsics.checkNotNullParameter(successText, "successText");
        FastTimeManagerRemindHelper.LJ(i, context, successText, null);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final void LJIILLIIL(int i, Context context, String successText) {
        Intrinsics.checkNotNullParameter(successText, "successText");
        FastTimeManagerRemindHelper.LJIIIIZZ(i, context, successText, null);
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService
    public final void LJJIJ(String str, String str2, NoticeType noticeType, RemindEvent remindEvent) {
        String type;
        Pair[] pairArr = new Pair[3];
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to(MiPushMessage.KEY_CONTENT, str);
        if (str2 == null) {
            str2 = "";
        }
        pairArr[1] = TuplesKt.to("toast_type", str2);
        if (noticeType == null || (type = noticeType.getType()) == null) {
            type = "";
        }
        pairArr[2] = TuplesKt.to("notice_type", type);
        C08HT.LIZ("anti_addiction_toast_click", MapsKt__MapsKt.mapOf(pairArr));
        if (remindEvent != null) {
            AntiAddictionNoticeComponent.a.getClass();
            RemindFrequencyController remindFrequencyControllerLIZIZ = AntiAddictionNoticeComponent.i.LIZIZ();
            remindFrequencyControllerLIZIZ.getClass();
            Platform.LIZ.getClass();
            C1317800kHv c1317800kHv = new C1317800kHv(remindEvent.LJIIIZ(), remindEvent.LIZLLL(), remindEvent.LJFF(), System.currentTimeMillis());
            if (remindEvent.LJIIIZ() == 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("push事件点击 ");
                sb.append(c1317800kHv);
                C1316930kGW.LJ(StringBuilderCache.release(sb));
            }
            C1317710kHm c1317710kHm = (C1317710kHm) remindFrequencyControllerLIZIZ.LIZLLL.getValue();
            c1317710kHm.getClass();
            if (c1317710kHm.LIZJ.containsKey(c1317800kHv.LIZJ())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("already record history: ");
                sb2.append(c1317800kHv);
                ALog.i("RemindFrequencyController", StringBuilderCache.release(sb2));
                return;
            }
            C1317710kHm c1317710kHm2 = (C1317710kHm) remindFrequencyControllerLIZIZ.LIZLLL.getValue();
            synchronized (c1317710kHm2) {
                c1317710kHm2.LIZ(c1317800kHv);
                c1317710kHm2.LIZIZ = new TreeSet<>((SortedSet) c1317710kHm2.LIZ);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("add record ");
                sb3.append(c1317800kHv);
                ALog.i("RecentRemindClickHistory", StringBuilderCache.release(sb3));
            }
            C1317600kHb c1317600kHb = remindFrequencyControllerLIZIZ.LIZ;
            Iterable records = ((C1317710kHm) remindFrequencyControllerLIZIZ.LIZLLL.getValue()).LIZIZ;
            if (records == null) {
                records = CollectionsKt__CollectionsKt.emptyList();
            }
            c1317600kHb.getClass();
            Intrinsics.checkNotNullParameter(records, "records");
            Keva sRepo = C1317600kHb.LJJJJJ;
            Intrinsics.checkNotNullExpressionValue(sRepo, "sRepo");
            String str3 = c1317600kHb.LJJIIJ;
            List list = CollectionsKt___CollectionsKt.toList(records);
            if (list == null) {
                sRepo.erase(str3);
            } else {
                sRepo.storeString(str3, GsonUtil.toJson(list));
            }
        }
    }
}
