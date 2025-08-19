package com.ss.android.ugc.aweme.compliance.protection.teenmode;

import O.O;
import X.AbstractActivityC819310VyI;
import X.C020P;
import X.C0V36;
import X.C1245740iPh;
import X.C1271630j5S;
import X.C1313710kBK;
import X.C1314690kCu;
import X.C1315200kDj;
import X.C1315250kDo;
import X.C1315670kEU;
import X.C1315910kEs;
import X.C818910Vxe;
import X.C837190Wm2;
import X.C837200Wm3;
import X.C858660XfZ;
import X.C998803od;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonkit.Timon;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.api.event.TeenageModeChangeEvent;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenCommonSettings;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.AddictionHighRiskManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.presenter.TeenagerModePresenter;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenDialogController;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeSpHelper;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.ModifyTimeLockActivity;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockFragmentFactory;
import com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.TeenageModeSetting;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.secapi.ISecApi;
import com.ss.android.ugc.aweme.teen.host.service.TeenServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;

@Deprecated(message = "重构中，谨慎使用")
/* loaded from: classes22.dex */
public final class TeenageModeManager {
    public static final TeenageModeManager LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static TeenageModeSetting LIZJ;
    public static final TeenageModeSetting LIZLLL;
    public static final Lazy LJ;
    public static final Keva LJFF;
    public static boolean LJI;
    public static int LJII;
    public static Boolean LJIIIIZZ;
    public static final C1315670kEU LJIIIZ;
    public static boolean LJIIJ;
    public static String LJIIJJI;
    public static String LJIIL;
    public static Boolean LJIILIIL;
    public static boolean LJIILJJIL;
    public static boolean LJIILL;
    public static final CopyOnWriteArrayList<TeenModeStatusListener> LJIILLIIL;

    public static int LIZLLL() {
        TeenageModeSetting teenageModeSetting = LIZJ;
        if (teenageModeSetting != null) {
            return teenageModeSetting.getMinorModeType();
        }
        return -1;
    }

    public static boolean LJII() {
        return AccountProxyService.userService().isLogin();
    }

    public static boolean LJIIIIZZ() {
        TeenageModeSetting teenageModeSetting;
        TeenageModeSetting teenageModeSetting2 = LIZJ;
        if (teenageModeSetting2 != null && teenageModeSetting2.getMinorModeType() == 2 && (teenageModeSetting = LIZJ) != null && teenageModeSetting.getMinorMode()) {
            return true;
        }
        return false;
    }

    public static int LJFF() {
        if (TimeLockRuler.isTeenModeON()) {
            long jLIZIZ = C1315250kDo.LIZIZ();
            Calendar calendar = Calendar.getInstance(Locale.CHINA);
            calendar.setTime(new Date(jLIZIZ));
            int i = calendar.get(7);
            if (i < 1) {
                i = 1;
            }
            TeenCommonSettings teenCommonSettings = C1313710kBK.LIZ;
            if (i != 1 && i != 7) {
                return C1313710kBK.LIZ.getTimeForWeekday();
            }
            return C1313710kBK.LIZ.getTimeForWeekend();
        }
        TeenageModeSetting teenageModeSetting = LIZJ;
        if (teenageModeSetting == null) {
            return 0;
        }
        return teenageModeSetting.getScreenTime();
    }

    public static boolean LJIIIZ() {
        boolean minorMode;
        C1314690kCu c1314690kCu = C1314690kCu.LIZ;
        if (C1314690kCu.LIZIZ) {
            return true;
        }
        TeenageModeSetting teenageModeSetting = LIZJ;
        if (teenageModeSetting != null) {
            minorMode = teenageModeSetting.getMinorMode();
        } else {
            minorMode = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isTeenagerModeOn ");
        sb.append(minorMode);
        ALog.i("TeenageModeManager", StringBuilderCache.release(sb));
        return minorMode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    public static boolean LJIIJ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
        if ((!TimeLockRuler.isTeenModeON() && zBooleanValue) || LJFF() <= 0) {
            return false;
        }
        return true;
    }

    public static void LJIILL() {
        C0V36.LIZ("TeenageModeManager", "removeTeenageModeState");
        TeenageModeSetting teenageModeSetting = LIZJ;
        if (teenageModeSetting != null) {
            teenageModeSetting.setMinorMode(false);
        }
        TeenageModeSetting teenageModeSetting2 = LIZJ;
        if (teenageModeSetting2 != null) {
            teenageModeSetting2.setMinorModeType(0);
        }
        TeenageModeSetting teenageModeSetting3 = LIZJ;
        if (teenageModeSetting3 != null) {
            teenageModeSetting3.setScreenTime(0);
        }
        LIZ(LIZJ);
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0kEU] */
    static {
        TeenageModeSetting teenageModeSettingCopy;
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(TeenageModeManager.class, "mTeenModeStatus4Device", "getMTeenModeStatus4Device()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new TeenageModeManager();
        TeenageModeSetting teenageModeSettingLIZJ = LIZJ();
        LIZJ = teenageModeSettingLIZJ;
        if (teenageModeSettingLIZJ != null) {
            teenageModeSettingCopy = teenageModeSettingLIZJ.copy();
        } else {
            teenageModeSettingCopy = null;
        }
        LIZLLL = teenageModeSettingCopy;
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(193));
        LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("teen_mode_time_repo", 0);
        LJII = -1;
        final int i = -1;
        LJIIIZ = new ObservableProperty<Integer>(i) { // from class: X.0kEU
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                String str;
                Intrinsics.checkNotNullParameter(property, "property");
                int iIntValue = num2.intValue();
                int iIntValue2 = num.intValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mTeenModeStatus4Device set, oldValue:");
                sb.append(iIntValue2);
                sb.append(", newValue:");
                sb.append(iIntValue);
                sb.append(", isFromLogOut:");
                TeenageModeManager.LIZ.getClass();
                sb.append(TeenageModeManager.LJI);
                C0V36.LIZ("TeenageModeManager", StringBuilderCache.release(sb));
                if (iIntValue != -1 && iIntValue2 != -1) {
                    if (iIntValue == 2) {
                        str = "changePassword";
                    } else {
                        str = "statusChange";
                    }
                    if (!C01QW.LIZIZ()) {
                        if (iIntValue == 2 || iIntValue2 != iIntValue) {
                            ((TeenagerModePresenter) TeenageModeManager.LJ.getValue()).LIZJ(iIntValue, str, null);
                            return;
                        }
                    } else if ((iIntValue == 2 || iIntValue2 != iIntValue) && !TeenageModeManager.LJI) {
                        TeenageModeManager.LJI = false;
                        return;
                    }
                    TeenageModeManager.LJI = false;
                    if (iIntValue2 != iIntValue || iIntValue2 != 1) {
                        return;
                    }
                    AccountProxyService.userService().isLogin();
                }
            }
        };
        LJIIJJI = "";
        LJIILJJIL = TeenModeSpHelper.LIZ().getBoolean("teen_mode_quick_entrance", false);
        LJIILL = true;
        LJIILLIIL = new CopyOnWriteArrayList<>();
        Task.callInBackground(new Callable() { // from class: X.0VjB
            @Override // java.util.concurrent.Callable
            public final Object call() {
                EventBusWrapper.register(TeenageModeManager.LIZ);
                return Unit.INSTANCE;
            }
        });
    }

    public static TeenageModeSetting LIZJ() {
        int screenTime;
        boolean z = true;
        if (TeenModeSpHelper.LIZ().getBoolean("has_split_teen_mode_setting", false)) {
            boolean z2 = TeenModeSpHelper.LIZ().getBoolean("minor_mode", false);
            boolean z3 = TeenModeSpHelper.LIZ().getBoolean("is_teen_mode_self", false);
            if (!z2 && !z3) {
                z = false;
            }
            int i = TeenModeSpHelper.LIZ().getInt("minor_mode_type", 0);
            int i2 = TeenModeSpHelper.LIZ().getInt("screen_time", 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TeenageModeManager getCachedTeenageModeSetting isMinorMode=");
            sb.append(z2);
            sb.append(" isTeenModeSelf=");
            sb.append(z3);
            sb.append(" minorModeType=");
            sb.append(i);
            sb.append(" screenTime=");
            sb.append(i2);
            C020P.LIZ(StringBuilderCache.release(sb));
            return new TeenageModeSetting(z, i, i2);
        }
        String string = TeenModeSpHelper.LIZ().getString("teenage_mode_setting", "");
        if (!TextUtils.isEmpty(string)) {
            try {
                TeenageModeSetting teenageModeSetting = (TeenageModeSetting) new Gson().fromJson(string, TeenageModeSetting.class);
                if (teenageModeSetting != null) {
                    screenTime = teenageModeSetting.getScreenTime();
                    if (teenageModeSetting.getMinorModeType() == 4 && screenTime == 0) {
                        screenTime = 40;
                    }
                } else {
                    screenTime = 0;
                }
                TeenModeSpHelper.LIZ().storeBoolean("minor_mode", teenageModeSetting.getMinorMode());
                TeenModeSpHelper.LIZ().storeInt("minor_mode_type", teenageModeSetting.getMinorModeType());
                TeenModeSpHelper.LIZ().storeInt("screen_time", screenTime);
                TeenModeSpHelper.LIZ().storeBoolean("has_split_teen_mode_setting", true);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getCachedTeenageModeSetting ");
                sb2.append(string);
                ALog.i("TeenageModeManager", StringBuilderCache.release(sb2));
                return teenageModeSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.tee12", "gcactee1mod1set", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("TeenageModeManager", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        ALog.i("TeenageModeManager", "getCachedTeenageModeSetting cache setting is empty");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJI() {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager.LJI():int");
    }

    public static int LJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C837200Wm3 value = ((C837190Wm2) ViewModelProviders.of(activity).get(C837190Wm2.class)).a.getValue();
        if (value != null) {
            return value.LIZ;
        }
        return 0;
    }

    public static void LJIIZILJ(final int i) {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (appContextManager.isHotsoon()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(appContextManager.getApplicationContext(), i, 1));
        } else {
            ThreadUtils.LIZJ(1000L, new Runnable() { // from class: X.07q3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), i);
                }
            });
        }
    }

    public static void LIZIZ(C1315910kEs token) {
        Intrinsics.checkNotNullParameter(token, "token");
        C0V36.LIZ("TeenageModeManager", "didUploadAfterGetComplianceSetting");
        TeenModeSpHelper.LIZIZ(3);
        ((TeenagerModePresenter) LJ.getValue()).LIZJ(0, "logout", new ALambdaS859S0100000_28(token, 178));
    }

    @Subscribe
    public final void onHighPriorityDialogEvent(C998803od event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZ && LJIILL) {
            LJIILL = false;
            if (!AccountProxyService.userService().isLogin() && LJIILIIL == null) {
                C020P.LIZ("TeenageModeManager onHighPriorityDialogEvent");
                ComplianceServiceProvider.settingsService().LIZIZ(new C858660XfZ(TokenEnum.HIGH_PRIORITY_DIALOG_STATE_CHANGED).LIZJ(), new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager.onHighPriorityDialogEvent.1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                }, null);
            }
        }
    }

    public static void LJIILJJIL(FragmentActivity fragmentActivity) {
        int screenTime;
        ALog.i("TeenageModeManager", "processTimeLockOff");
        TeenageModeSetting teenageModeSetting = LIZJ;
        if (teenageModeSetting != null) {
            teenageModeSetting.setScreenTime(0);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJIIJJI);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_time_lock_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager", "processTimeLockOff", "(Landroidx/fragment/app/FragmentActivity;)V", "0");
        if (fragmentActivity instanceof ModifyTimeLockActivity) {
            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f118b79);
        } else {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f118b78).show();
        }
        if (fragmentActivity != null && !(fragmentActivity instanceof ModifyTimeLockActivity)) {
            C1315250kDo.LJIIL(fragmentActivity);
            ((AbstractActivityC819310VyI) fragmentActivity).X3(TimeLockFragmentFactory.LIZ(0, false), false);
        }
        LIZ(LIZJ);
        TeenageModeSetting teenageModeSetting2 = LIZJ;
        if (teenageModeSetting2 != null) {
            screenTime = teenageModeSetting2.getScreenTime();
        } else {
            screenTime = 0;
        }
        C1315200kDj.LIZLLL(screenTime, false);
    }

    public static void LIZ(TeenageModeSetting teenageModeSetting) {
        boolean minorMode;
        int minorModeType;
        int screenTime;
        String stringForLog;
        Lazy lazy = TeenModeSpHelper.LIZ;
        TeenModeSpHelper.LIZ().storeString("teenage_mode_setting", GsonProtectorUtils.toJson(new Gson(), teenageModeSetting));
        if (teenageModeSetting != null) {
            minorMode = teenageModeSetting.getMinorMode();
        } else {
            minorMode = false;
        }
        TeenModeSpHelper.LIZ().storeBoolean("minor_mode", minorMode);
        if (teenageModeSetting != null) {
            minorModeType = teenageModeSetting.getMinorModeType();
        } else {
            minorModeType = 0;
        }
        TeenModeSpHelper.LIZ().storeInt("minor_mode_type", minorModeType);
        if (teenageModeSetting != null) {
            screenTime = teenageModeSetting.getScreenTime();
            if (teenageModeSetting.getMinorModeType() == 4) {
                screenTime = 40;
            }
        } else {
            screenTime = 0;
        }
        TeenModeSpHelper.LIZ().storeInt("screen_time", screenTime);
        Bundle bundle = new Bundle();
        bundle.putInt("filter_warn", TimeLockRuler.getContentFilterFlag());
        AppLog.setCustomerHeader(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheTeenageModeSetting, ");
        Integer numValueOf = null;
        if (teenageModeSetting != null) {
            stringForLog = teenageModeSetting.toStringForLog();
        } else {
            stringForLog = null;
        }
        sb.append(stringForLog);
        C0V36.LIZ("TeenageModeManager", StringBuilderCache.release(sb));
        String str = AddictionHighRiskManager.LJFF;
        if (teenageModeSetting != null) {
            numValueOf = Integer.valueOf(teenageModeSetting.getScreenTime());
        }
        AddictionHighRiskManager.Companion.LIZJ(numValueOf);
    }

    public final void LJIILIIL(C1315910kEs token) {
        TeenageModeSetting teenageModeSetting;
        Intrinsics.checkNotNullParameter(token, "token");
        C0V36.LIZ("TeenageModeManager", O.C("processTeenageModeOn, token:", token.LIZ));
        TeenageModeSetting teenageModeSetting2 = LIZJ;
        if (teenageModeSetting2 != null) {
            teenageModeSetting2.setMinorMode(true);
        }
        TeenageModeSetting teenageModeSetting3 = LIZJ;
        if (teenageModeSetting3 != null) {
            teenageModeSetting3.setMinorModeType(3);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJIIJJI);
        TeenDialogController teenDialogController = TeenDialogController.LIZ;
        eventMapBuilderNewBuilder.appendParam("user_type", TeenDialogController.LIZJ);
        eventMapBuilderNewBuilder.appendParam("minor_mode_type", ComplianceServiceProvider.teenModeService().getMinorModeTypeStr());
        eventMapBuilderNewBuilder.appendParam("UI_ID", TeenDialogController.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("is_login", AccountProxyService.userService().isLogin() ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("open_teen_mode_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager", "processTeenageModeOn", "(Lcom/ss/android/ugc/aweme/compliance/api/config/ComplianceProtectionToken;)V", "0");
        LJFF.storeLong("teen_mode_start_time", System.currentTimeMillis());
        LJIIZILJ(R.string.__res_0x7f116273);
        LJIILLIIL(1);
        if (!TimeLockRuler.isSelfTimeLockOn() && !C818910Vxe.LIZ.LJI().getCache().booleanValue() && (teenageModeSetting = LIZJ) != null) {
            teenageModeSetting.setScreenTime(40);
        }
        LIZ(LIZJ);
        C1315250kDo.LJIILIIL();
        C020P.LIZ("TeenageModeManager processTeenageModeOn");
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        ComplianceManager.LIZJ(token, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager$processTeenageModeOn$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }, null);
    }

    public final void LJIILLIIL(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2 = LJII;
        LJII = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mTeenModeStatus set, oldValue:");
        sb.append(i2);
        sb.append(", newValue:");
        sb.append(i);
        C0V36.LIZ("TeenageModeManager", StringBuilderCache.release(sb));
        boolean z5 = false;
        LJIIIZ.setValue(this, LIZIZ[0], Integer.valueOf(i));
        int i3 = -1;
        if (i == -1 || i2 == -1 || i2 == i) {
            return;
        }
        Iterator<TeenModeStatusListener> it = LJIILLIIL.iterator();
        while (true) {
            boolean z6 = true;
            if (!it.hasNext()) {
                break;
            }
            TeenModeStatusListener next = it.next();
            if (i != 1) {
                z6 = false;
            }
            next.onTeenModeStatusChange(z6);
        }
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        EventBusWrapper.post(new TeenageModeChangeEvent(z));
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("tns_status", Boolean.valueOf(z2));
        C1271630j5S.monitorCommonLog("aweme_teen_switch_event", "", eventJsonBuilderNewBuilder.build());
        if (i == 1) {
            int iLIZLLL = LIZLLL();
            if (iLIZLLL <= 0) {
                if (AccountProxyService.userService().isLogin()) {
                    i3 = -2;
                }
            } else {
                i3 = iLIZLLL;
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_teen_type", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(new Pair("enter_from", String.valueOf(i3))), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager", "monitorOpenTeenMode", "()V", "0");
        }
        C1245740iPh c1245740iPhLIZ = C1245740iPh.LIZ();
        if (i == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        c1245740iPhLIZ.LJIIJJI("kids_mode_scene", z3);
        ISecApi iSecApiLIZ = SecApiImpl.LIZ();
        boolean zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
        if (i == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        iSecApiLIZ.setCollectMode(zIsGuestMode, z4, true);
        boolean z7 = Timon.LIZ;
        if (i == 1) {
            z5 = true;
        }
        Timon.LJFF(z5);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBroadCastEvent(X.C895903Vi r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager.onBroadCastEvent(X.03Vi):void");
    }

    public final void LJIIL(FragmentActivity fragmentActivity, C1315910kEs token, boolean z) {
        String stringExtra;
        Intent intent;
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processTeenageModeOff, token:");
        sb.append(token.LIZ);
        sb.append(", turnOffTimeLock:");
        sb.append(z);
        C0V36.LIZ("TeenageModeManager", StringBuilderCache.release(sb));
        TeenageModeSetting teenageModeSetting = LIZJ;
        if (teenageModeSetting != null) {
            teenageModeSetting.setMinorMode(false);
        }
        TeenageModeSetting teenageModeSetting2 = LIZJ;
        if (teenageModeSetting2 != null) {
            teenageModeSetting2.setMinorModeType(0);
        }
        if (z) {
            TeenageModeSetting teenageModeSetting3 = LIZJ;
            if (teenageModeSetting3 != null) {
                teenageModeSetting3.setScreenTime(0);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", LJIIJJI);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("close_time_lock_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager", "processTeenageModeOff", "(Landroidx/fragment/app/FragmentActivity;Lcom/ss/android/ugc/aweme/compliance/api/config/ComplianceProtectionToken;Z)V", "0");
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        String str = "";
        if (fragmentActivity == null || (intent = fragmentActivity.getIntent()) == null || (stringExtra = intent.getStringExtra("enter_from")) == null) {
            stringExtra = "";
        }
        eventMapBuilderNewBuilder2.appendParam("enter_method", stringExtra);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_teen_mode_finish", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager", "processTeenageModeOff", "(Landroidx/fragment/app/FragmentActivity;Lcom/ss/android/ugc/aweme/compliance/api/config/ComplianceProtectionToken;Z)V", "0");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TeenServiceImpl.LIZLLL().LIZIZ() == 1) {
            str = "android_fallback";
        }
        EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder3.appendParam("close_method", "close_teen_mode");
        eventMapBuilderNewBuilder3.appendParam("duration", jCurrentTimeMillis - LJFF.getLong("teen_mode_start_time", 0L));
        eventMapBuilderNewBuilder3.appendParam("enter_from", LJIIJJI);
        eventMapBuilderNewBuilder3.appendParam("teen_special_version", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_mode_duration", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager", "processTeenageModeOff", "(Landroidx/fragment/app/FragmentActivity;Lcom/ss/android/ugc/aweme/compliance/api/config/ComplianceProtectionToken;Z)V", "0");
        EventMapBuilder eventMapBuilderNewBuilder4 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder4.appendParam("enter_from", LJIIJJI);
        eventMapBuilderNewBuilder4.appendParam("teen_special_version", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_exit", eventMapBuilderNewBuilder4.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager", "processTeenageModeOff", "(Landroidx/fragment/app/FragmentActivity;Lcom/ss/android/ugc/aweme/compliance/api/config/ComplianceProtectionToken;Z)V", "0");
        LJIILLIIL(0);
        LJIIZILJ(R.string.__res_0x7f116272);
        LIZ(LIZJ);
        C1315250kDo.LJIILIIL();
        C020P.LIZ("TeenageModeManager processTeenageModeOff");
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        ComplianceManager.LIZJ(token, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager$processTeenageModeOff$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }, null);
    }

    public final void LJIIJJI(FragmentActivity fragmentActivity, C1315910kEs token, int i, boolean z) {
        int i2;
        int i3;
        int screenTime;
        int i4;
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processDigitWellbeingOn, token:");
        sb.append(token.LIZ);
        sb.append(", pageType:");
        sb.append(i);
        sb.append(", changePassword:");
        sb.append(z);
        C0V36.LIZ("TeenageModeManager", StringBuilderCache.release(sb));
        int screenTime2 = 0;
        if (z) {
            if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                LJIIIZ.setValue(this, LIZIZ[0], 2);
            }
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f118b73).show();
            if (fragmentActivity == null) {
                return;
            }
        } else if (i == 0) {
            ALog.i("TeenageModeManager", "processTimeLockOn");
            if (fragmentActivity == null) {
                ALog.i("TeenageModeManager", "act is null");
                return;
            }
            C837200Wm3 value = ((C837190Wm2) ViewModelProviders.of(fragmentActivity).get(C837190Wm2.class)).a.getValue();
            if (fragmentActivity instanceof ModifyTimeLockActivity) {
                TeenageModeSetting teenageModeSetting = LIZJ;
                if (teenageModeSetting != null) {
                    screenTime = teenageModeSetting.getScreenTime();
                } else {
                    screenTime = 0;
                }
                if (value != null) {
                    i4 = value.LIZ;
                } else {
                    i4 = 0;
                }
                if (screenTime <= 0 || i4 <= 0) {
                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f118b8d);
                }
            } else {
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f118b7a).show();
            }
            TeenageModeSetting teenageModeSetting2 = LIZJ;
            if (teenageModeSetting2 != null) {
                if (value != null) {
                    i3 = value.LIZ;
                } else {
                    i3 = 0;
                }
                teenageModeSetting2.setScreenTime(i3);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", LJIIJJI);
            if (value != null) {
                i2 = value.LIZ;
            } else {
                i2 = 0;
            }
            eventMapBuilderNewBuilder.appendParam("set_time", i2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("open_time_lock_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager", "processTimeLockOn", "(Landroidx/fragment/app/FragmentActivity;)V", "0");
            LIZ(LIZJ);
            TeenageModeSetting teenageModeSetting3 = LIZJ;
            if (teenageModeSetting3 != null) {
                screenTime2 = teenageModeSetting3.getScreenTime();
            }
            C1315200kDj.LIZLLL(screenTime2, true);
        } else {
            C020P.LIZ("TeenageModeManager processDigitWellbeingOn");
            LJIILIIL(token);
            return;
        }
        if (fragmentActivity instanceof ModifyTimeLockActivity) {
            ((ModifyTimeLockActivity) fragmentActivity).finish();
        } else {
            C1315250kDo.LJIIZILJ(i, fragmentActivity);
        }
    }
}
