package com.ss.android.ugc.aweme.compliance.protection.teenmode;

import O.O;
import X.AbstractActivityC819310VyI;
import X.C01QW;
import X.C0V36;
import X.C1245740iPh;
import X.C1271630j5S;
import X.C1313710kBK;
import X.C1315200kDj;
import X.C1315250kDo;
import X.C1315910kEs;
import X.C690302fy;
import X.C818910Vxe;
import X.C837190Wm2;
import X.C837200Wm3;
import X.C858660XfZ;
import X.C895903Vi;
import X.C998803od;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timonkit.Timon;
import com.google.gson.Gson;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.util.NetworkUtils;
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
import com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.AddictionHighRiskManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.presenter.TeenagerModePresenter;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenDialogController;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeSpHelper;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.ModifyTimeLockActivity;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockFragmentFactory;
import com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.TeenageModeSettingNew;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.teen.host.service.TeenServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class TeenageModeManagerNew {
    public static final TeenageModeManagerNew LIZ = new TeenageModeManagerNew();
    public static TeenageModeSettingNew LIZIZ;
    public static final TeenageModeSettingNew LIZJ;
    public static final Lazy LIZLLL;
    public static final Keva LJ;
    public static C1315910kEs LJFF;
    public static final CopyOnWriteArrayList<TeenModeStatusListener> LJI;
    public static Boolean LJII;
    public static boolean LJIIIIZZ;
    public static String LJIIIZ;
    public static String LJIIJ;
    public static Boolean LJIIJJI;
    public static boolean LJIIL;
    public static boolean LJIILIIL;

    public static boolean LJII() {
        return AccountProxyService.userService().isLogin();
    }

    public static boolean LJIIIIZZ() {
        TeenageModeSettingNew teenageModeSettingNew = LIZIZ;
        if (teenageModeSettingNew != null && teenageModeSettingNew.getMinorMode()) {
            return true;
        }
        return false;
    }

    public static void LJIILL() {
        C0V36.LIZ("TeenageModeManagerNew", "removeTeenageModeState");
        LJIJ(new TeenageModeSettingNew(false, 1, 0, 0));
        LIZIZ(LIZIZ);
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
        TeenageModeSettingNew teenageModeSettingNew = LIZIZ;
        if (teenageModeSettingNew == null) {
            return 0;
        }
        return teenageModeSettingNew.screenTime();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    public static boolean LJIIIZ() {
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

    static {
        TeenageModeSettingNew teenageModeSettingNewCopy;
        TeenageModeSettingNew teenageModeSettingNewLIZLLL = LIZLLL();
        LIZIZ = teenageModeSettingNewLIZLLL;
        if (teenageModeSettingNewLIZLLL != null) {
            teenageModeSettingNewCopy = teenageModeSettingNewLIZLLL.copy(teenageModeSettingNewLIZLLL.minorMode, teenageModeSettingNewLIZLLL.innerType, teenageModeSettingNewLIZLLL.minorModeType, teenageModeSettingNewLIZLLL.screenTime);
        } else {
            teenageModeSettingNewCopy = null;
        }
        LIZJ = teenageModeSettingNewCopy;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(194));
        LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("teen_mode_time_repo", 0);
        LJI = new CopyOnWriteArrayList<>();
        LJIIIZ = "";
        LJIILIIL = TeenModeSpHelper.LIZ().getBoolean("teen_mode_quick_entrance", false);
        Task.callInBackground(new Callable() { // from class: X.0VjC
            @Override // java.util.concurrent.Callable
            public final Object call() {
                EventBusWrapper.register(TeenageModeManagerNew.LIZ);
                return Unit.INSTANCE;
            }
        });
        LIZ(new TeenModeStatusListener() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew.2
            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onReceiveServerStatus(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onTeenModeStatusChange(boolean z) {
                String str;
                C1315250kDo.LJIILIIL();
                IComplianceSettingsService iComplianceSettingsService = ComplianceServiceProvider.settingsService();
                C858660XfZ c858660XfZ = new C858660XfZ(TokenEnum.TEENAGER_MODE_STATE_CHANGED_AND_RESTART);
                C1315910kEs c1315910kEs = TeenageModeManagerNew.LJFF;
                if (c1315910kEs == null || (str = c1315910kEs.LIZ) == null) {
                    str = "";
                }
                c858660XfZ.LIZ("last_token", str);
                iComplianceSettingsService.LJ(c858660XfZ.LIZJ(), new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew$2$onTeenModeStatusChange$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }
                });
            }
        }, false);
    }

    public static void LJIIZILJ() {
        C0V36.LIZ("TeenageModeManagerNew", "reportOpenTeenagerMode");
        LJ.storeLong("teen_mode_start_time", System.currentTimeMillis());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        TeenDialogController.LIZ.getClass();
        eventMapBuilderNewBuilder.appendParam("user_type", TeenDialogController.LIZJ);
        eventMapBuilderNewBuilder.appendParam("minor_mode_type", ComplianceServiceProvider.teenModeService().getMinorModeTypeStr());
        eventMapBuilderNewBuilder.appendParam("UI_ID", TeenDialogController.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("is_login", AccountProxyService.userService().isLogin() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("enter_from", LJIIIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("open_teen_mode_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew", "reportOpenTeenagerMode", "()V", "0");
    }

    public static TeenageModeSettingNew LIZLLL() {
        if (TeenModeSpHelper.LIZ().getBoolean("has_split_teen_mode_setting", false)) {
            boolean z = TeenModeSpHelper.LIZ().getBoolean("minor_mode", false);
            int i = TeenModeSpHelper.LIZ().getInt("minor_mode_type", 0);
            int i2 = TeenModeSpHelper.LIZ().getInt("screen_time", 0);
            int i3 = TeenModeSpHelper.LIZ().getInt("inner_type", 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getCacheTeenageModeSetting isMinorMode=");
            sb.append(z);
            sb.append(" minorModeType=");
            sb.append(i);
            sb.append(" screenTime=");
            sb.append(i2);
            sb.append(" innerType=");
            sb.append(i3);
            C0V36.LIZ("TeenageModeManagerNew", StringBuilderCache.release(sb));
            return new TeenageModeSettingNew(z, i3, i, i2);
        }
        String string = TeenModeSpHelper.LIZ().getString("teenage_mode_setting_new", "");
        if (!TextUtils.isEmpty(string)) {
            try {
                TeenageModeSettingNew teenageModeSettingNew = (TeenageModeSettingNew) new Gson().fromJson(string, TeenageModeSettingNew.class);
                int iScreenTime = teenageModeSettingNew.screenTime();
                if (teenageModeSettingNew.minorModeType() == 4 && iScreenTime == 0) {
                    iScreenTime = 40;
                }
                TeenModeSpHelper.LIZ().storeBoolean("minor_mode", teenageModeSettingNew.getMinorMode());
                TeenModeSpHelper.LIZ().storeInt("minor_mode_type", teenageModeSettingNew.minorModeType());
                TeenModeSpHelper.LIZ().storeInt("screen_time", iScreenTime);
                TeenModeSpHelper.LIZ().storeInt("inner_type", teenageModeSettingNew.getInnerType());
                TeenModeSpHelper.LIZ().storeBoolean("has_split_teen_mode_setting", true);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getCachedTeenageModeSetting: ");
                sb2.append(string);
                C0V36.LIZ("TeenageModeManagerNew", StringBuilderCache.release(sb2));
                return teenageModeSettingNew;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.TeenageModeManagerNew", "getCacheTeenageModeSetting", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "TeenageModeManagerNew getCachedTeenageModeSetting error");
                return null;
            }
        }
        C0V36.LIZ("TeenageModeManagerNew", "getCachedTeenageModeSetting, cachedSetting is null");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJI() {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew.LJI():int");
    }

    public static int LJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C837200Wm3 value = ((C837190Wm2) ViewModelProviders.of(activity).get(C837190Wm2.class)).a.getValue();
        if (value != null) {
            return value.LIZ;
        }
        return 0;
    }

    public static void LIZJ(C1315910kEs token) {
        Intrinsics.checkNotNullParameter(token, "token");
        C0V36.LIZ("TeenageModeManagerNew", "didUploadAfterGetComplianceSetting");
        TeenModeSpHelper.LIZIZ(3);
        ((TeenagerModePresenter) LIZLLL.getValue()).LIZJ(0, "logout", new ALambdaS859S0100000_28(token, 179));
    }

    @Subscribe
    public final void onHighPriorityDialogEvent(C998803od event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.LIZ && !LJIIL) {
            LJIIL = true;
            AFLambdaS326S0000000_28 aFLambdaS326S0000000_28 = AFLambdaS326S0000000_28.get$arr$(195);
            if (!AccountProxyService.userService().isLogin() && aFLambdaS326S0000000_28 != null) {
                aFLambdaS326S0000000_28.invoke();
            }
        }
    }

    public static void LJIILIIL(C1315910kEs token) {
        int iScreenTime;
        TeenageModeSettingNew teenageModeSettingNewCopy;
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processTeenageModeOn, token:");
        sb.append(token.LIZ);
        C0V36.LIZ("TeenageModeManagerNew", StringBuilderCache.release(sb));
        TeenageModeSettingNew teenageModeSettingNew = LIZIZ;
        if (teenageModeSettingNew != null) {
            iScreenTime = teenageModeSettingNew.screenTime();
        } else {
            iScreenTime = 0;
        }
        if (!TimeLockRuler.isSelfTimeLockOn() && !C818910Vxe.LIZ.LJI().getCache().booleanValue()) {
            iScreenTime = 40;
        }
        TeenageModeSettingNew teenageModeSettingNew2 = LIZIZ;
        if (teenageModeSettingNew2 != null) {
            teenageModeSettingNewCopy = teenageModeSettingNew2.copy(true, 1, 3, iScreenTime);
        } else {
            teenageModeSettingNewCopy = null;
        }
        LJIJ(teenageModeSettingNewCopy);
        LJIIZILJ();
        LIZIZ(LIZIZ);
    }

    public static void LIZIZ(TeenageModeSettingNew teenageModeSettingNew) {
        boolean z;
        int iMinorModeType;
        int iScreenTime;
        Lazy lazy = TeenModeSpHelper.LIZ;
        TeenModeSpHelper.LIZ().storeString("teenage_mode_setting_new", GsonProtectorUtils.toJson(new Gson(), teenageModeSettingNew));
        int innerType = 0;
        if (teenageModeSettingNew != null && teenageModeSettingNew.getMinorMode()) {
            z = true;
        } else {
            z = false;
        }
        TeenModeSpHelper.LIZ().storeBoolean("minor_mode", z);
        if (teenageModeSettingNew != null) {
            iMinorModeType = teenageModeSettingNew.minorModeType();
        } else {
            iMinorModeType = 0;
        }
        TeenModeSpHelper.LIZ().storeInt("minor_mode_type", iMinorModeType);
        if (teenageModeSettingNew != null) {
            iScreenTime = teenageModeSettingNew.screenTime();
            if (teenageModeSettingNew.minorModeType() == 4) {
                iScreenTime = 40;
            }
        } else {
            iScreenTime = 0;
        }
        TeenModeSpHelper.LIZ().storeInt("screen_time", iScreenTime);
        if (teenageModeSettingNew != null) {
            innerType = teenageModeSettingNew.getInnerType();
        }
        TeenModeSpHelper.LIZ().storeInt("inner_type", innerType);
        Bundle bundle = new Bundle();
        bundle.putInt("filter_warn", TimeLockRuler.getContentFilterFlag());
        AppLog.setCustomerHeader(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheTeenageModeSetting, ");
        sb.append(teenageModeSettingNew);
        C0V36.LIZ("TeenageModeManagerNew", StringBuilderCache.release(sb));
        String str = AddictionHighRiskManager.LJFF;
        AddictionHighRiskManager.Companion.LIZJ(Integer.valueOf(iScreenTime));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    public static void LJIILJJIL(FragmentActivity fragmentActivity) {
        TeenageModeSettingNew teenageModeSettingNewCopy;
        ?? r9;
        int iScreenTime;
        C0V36.LIZ("TeenageModeManagerNew", "processTimeLockOff");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        TeenageModeSettingNew teenageModeSettingNew = LIZIZ;
        if (teenageModeSettingNew != null) {
            teenageModeSettingNewCopy = teenageModeSettingNew.copy(teenageModeSettingNew.minorMode, teenageModeSettingNew.innerType, teenageModeSettingNew.minorModeType, 0);
        } else {
            teenageModeSettingNewCopy = null;
        }
        LJIJ(teenageModeSettingNewCopy);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJIIIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_time_lock_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew", "processTimeLockOff", "(Landroidx/fragment/app/FragmentActivity;)V", "0");
        if (fragmentActivity instanceof ModifyTimeLockActivity) {
            r9 = 0;
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, applicationContext, applicationContext.getString(R.string.__res_0x7f118b79), null, null, 0, false, null, false, 252, null);
        } else {
            r9 = 0;
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, applicationContext, applicationContext.getString(R.string.__res_0x7f118b78), null, null, 0, false, null, false, 252, null);
        }
        if (fragmentActivity != null && !(fragmentActivity instanceof ModifyTimeLockActivity)) {
            C1315250kDo.LJIIL(fragmentActivity);
            ((AbstractActivityC819310VyI) fragmentActivity).X3(TimeLockFragmentFactory.LIZ(r9, r9), r9);
        }
        LIZIZ(LIZIZ);
        TeenageModeSettingNew teenageModeSettingNew2 = LIZIZ;
        if (teenageModeSettingNew2 != null) {
            iScreenTime = teenageModeSettingNew2.screenTime();
        } else {
            iScreenTime = 0;
        }
        C1315200kDj.LIZLLL(iScreenTime, r9);
    }

    public static void LJIILLIIL(String str) {
        C0V36.LIZ("TeenageModeManagerNew", "reportCloseTeenagerMode");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_teen_mode_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew", "reportCloseTeenagerMode", "(Ljava/lang/String;)V", "0");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TeenServiceImpl.LIZLLL().LIZIZ() == 1) {
            str2 = "android_fallback";
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("close_method", "close_teen_mode");
        eventMapBuilderNewBuilder2.appendParam("duration", jCurrentTimeMillis - LJ.getLong("teen_mode_start_time", 0L));
        eventMapBuilderNewBuilder2.appendParam("teen_special_version", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_mode_duration", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew", "reportCloseTeenagerMode", "(Ljava/lang/String;)V", "0");
        EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder3.appendParam("enter_from", LJIIIZ);
        eventMapBuilderNewBuilder3.appendParam("teen_special_version", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_exit", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew", "reportCloseTeenagerMode", "(Ljava/lang/String;)V", "0");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onBroadCastEvent(C895903Vi event) {
        Intrinsics.checkNotNullParameter(event, "event");
        JSONObject jSONObject = event.LIZIZ;
        if (jSONObject == null) {
            return;
        }
        String string = JSONObjectProtectorUtils.getString(jSONObject, "event_name");
        String string2 = JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(jSONObject, "data"), "type");
        String string3 = JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(jSONObject, "data"), "enter_from");
        C0V36.LIZ("TeenageModeManagerNew", O.C("JsBroadCastEvent, eventName:", string, ", appealType:", string2, ", enterFrom:", string3));
        try {
            try {
                if (TextUtils.equals("reset_teen_protection", string)) {
                    C818910Vxe.LIZ.LJI().LIZLLL(Boolean.FALSE, true);
                    if (TextUtils.equals(string2, "reset") && C1315250kDo.LIZJ) {
                        C1315250kDo.LIZJ = false;
                    }
                    TextUtils.equals(string2, "appeal");
                    TextUtils.equals(string3, "teen_mode");
                }
                if (!TextUtils.equals("reset_teen_protection", string)) {
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.TeenageModeManagerNew", "obrocase", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "TeenageModeManagerNew onBroadCastEvent error");
                if (!TextUtils.equals("reset_teen_protection", string)) {
                    return;
                }
            }
            ComplianceManager complianceManager = ComplianceManager.LIZ;
            ComplianceManager.LIZLLL.LIZ(null);
            User curUser = AccountProxyService.userService().getCurUser();
            curUser.setMinor(false);
            AccountProxyService.userService().updateCurUser(curUser, "teenager_mode_manager_broadcast");
            C690302fy.LIZ.saveLastExitFaceToken(JSONObjectProtectorUtils.getJSONObject(event.LIZIZ, "data").optString("token"));
            LJIILL();
        } catch (Throwable th) {
            if (TextUtils.equals("reset_teen_protection", string)) {
                ComplianceManager.LIZLLL.LIZ(null);
                User curUser2 = AccountProxyService.userService().getCurUser();
                curUser2.setMinor(false);
                AccountProxyService.userService().updateCurUser(curUser2, "teenager_mode_manager_broadcast");
                C690302fy.LIZ.saveLastExitFaceToken(JSONObjectProtectorUtils.getJSONObject(event.LIZIZ, "data").optString("token"));
                LJIILL();
            }
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [T, kotlin.Unit] */
    public static void LJIJ(TeenageModeSettingNew teenageModeSettingNew) {
        final int i;
        if (!Intrinsics.areEqual(teenageModeSettingNew, LIZIZ) && teenageModeSettingNew != null) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getString(R.string.__res_0x7f116154), null, null, 0, false, null, false, 252, null);
                return;
            }
            TeenageModeSettingNew teenageModeSettingNew2 = LIZIZ;
            LIZIZ = teenageModeSettingNew;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mTeenageSettings set, oldValue:");
            sb.append(teenageModeSettingNew2);
            sb.append(" newValue:");
            sb.append(teenageModeSettingNew);
            C0V36.LIZ("TeenageModeManagerNew", StringBuilderCache.release(sb));
            if (teenageModeSettingNew2 == null || teenageModeSettingNew.getMinorMode() != teenageModeSettingNew2.getMinorMode()) {
                Iterator<TeenModeStatusListener> it = LJI.iterator();
                while (it.hasNext()) {
                    it.next().onTeenModeStatusChange(teenageModeSettingNew.getMinorMode());
                }
                EventBusWrapper.post(new TeenageModeChangeEvent(teenageModeSettingNew.getMinorMode()));
                boolean minorMode = teenageModeSettingNew.getMinorMode();
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("tns_status", Boolean.valueOf(minorMode));
                C1271630j5S.monitorCommonLog("aweme_teen_switch_event", "", eventJsonBuilderNewBuilder.build());
                C1245740iPh.LIZ().LJIIJJI("kids_mode_scene", teenageModeSettingNew.getMinorMode());
                SecApiImpl.LIZ().setCollectMode(ComplianceServiceProvider.businessService().isGuestMode(), teenageModeSettingNew.getMinorMode(), true);
                boolean z = Timon.LIZ;
                Timon.LJFF(teenageModeSettingNew.getMinorMode());
                if (teenageModeSettingNew.getMinorMode()) {
                    i = R.string.__res_0x7f116273;
                } else {
                    i = R.string.__res_0x7f116272;
                }
                final Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    ThreadUtils.LIZJ(1000L, new Runnable() { // from class: X.03hW
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                            Context context = applicationContext;
                            DuxToastV2.makeShowSystemToast$default(duxToastV2, context, context.getString(i), null, null, 0, false, null, false, 252, null);
                        }
                    });
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
            if (teenageModeSettingNew.getMinorMode()) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", teenageModeSettingNew.minorModeType());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_teen_type", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew", "monitorTeenStatusSwitch", "(Lcom/ss/android/ugc/aweme/compliance_protection_business_api/teen_mode/service/TeenageModeSettingNew;)V", "0");
                C0V36.LIZ("TeenageModeManagerNew", "monitorTeenStatusSwitch, enter_from: " + teenageModeSettingNew.minorModeType());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener r2, boolean r3) {
        /*
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener> r1 = com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew.LJI
            boolean r0 = r1.contains(r2)
            if (r0 != 0) goto L20
            r1.add(r2)
            if (r3 == 0) goto L20
            com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.TeenageModeSettingNew r0 = com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew.LIZIZ
            if (r0 == 0) goto L21
            boolean r1 = r0.getMinorMode()
            r0 = 1
            if (r1 != r0) goto L21
        L1d:
            r2.onReceiveServerStatus(r0)
        L20:
            return
        L21:
            r0 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew.LIZ(com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x029d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJ(X.C1315910kEs r13, com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting r14) {
        /*
            Method dump skipped, instructions count: 797
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew.LJIIJ(X.0kEs, com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting):void");
    }

    public static void LJIIL(FragmentActivity fragmentActivity, C1315910kEs token, boolean z) {
        int iScreenTime;
        String stringExtra;
        Intent intent;
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processTeenageModeOff, token:");
        sb.append(token.LIZ);
        sb.append(", turnOffTimeLock:");
        sb.append(z);
        C0V36.LIZ("TeenageModeManagerNew", StringBuilderCache.release(sb));
        TeenageModeSettingNew teenageModeSettingNew = LIZIZ;
        if (teenageModeSettingNew != null) {
            iScreenTime = teenageModeSettingNew.screenTime();
        } else {
            iScreenTime = 0;
        }
        if (z) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", LJIIIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("close_time_lock_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew", "processTeenageModeOff", "(Landroidx/fragment/app/FragmentActivity;Lcom/ss/android/ugc/aweme/compliance/api/config/ComplianceProtectionToken;Z)V", "0");
            iScreenTime = 0;
        }
        LJIJ(new TeenageModeSettingNew(false, 1, 0, iScreenTime));
        if (fragmentActivity != null && (intent = fragmentActivity.getIntent()) != null) {
            stringExtra = intent.getStringExtra("enter_from");
        } else {
            stringExtra = null;
        }
        LJIILLIIL(stringExtra);
        LIZIZ(LIZIZ);
    }

    public static void LJIIJJI(FragmentActivity fragmentActivity, C1315910kEs token, int i, boolean z) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processDigitWellbeingOn, token:");
        sb.append(token.LIZ);
        sb.append(", pageType:");
        sb.append(i);
        sb.append(", changePassword:");
        sb.append(z);
        C0V36.LIZ("TeenageModeManagerNew", StringBuilderCache.release(sb));
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        TeenageModeSettingNew teenageModeSettingNewCopy = null;
        if (z) {
            if (ComplianceServiceProvider.teenModeService().isTeenModeON() && !C01QW.LIZIZ()) {
                ((TeenagerModePresenter) LIZLLL.getValue()).LIZJ(2, "changePassword", null);
            }
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, applicationContext, applicationContext.getString(R.string.__res_0x7f118b73), null, null, 0, false, null, false, 252, null);
            if (fragmentActivity == null) {
                return;
            }
        } else if (i == 0) {
            C0V36.LIZ("TeenageModeManagerNew", "processTimeLockOn");
            if (fragmentActivity == null) {
                return;
            }
            Context applicationContext2 = appContextManager.getApplicationContext();
            C837200Wm3 value = ((C837190Wm2) ViewModelProviders.of(fragmentActivity).get(C837190Wm2.class)).a.getValue();
            int iScreenTime = 0;
            if (fragmentActivity instanceof ModifyTimeLockActivity) {
                TeenageModeSettingNew teenageModeSettingNew = LIZIZ;
                if (teenageModeSettingNew == null || teenageModeSettingNew.screenTime() <= 0 || value == null || value.LIZ <= 0) {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, applicationContext2, applicationContext2.getString(R.string.__res_0x7f118b8d), null, null, 0, false, null, false, 252, null);
                }
            } else {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, applicationContext2, applicationContext2.getString(R.string.__res_0x7f118b7a), null, null, 0, false, null, false, 252, null);
            }
            TeenageModeSettingNew teenageModeSettingNew2 = LIZIZ;
            if (teenageModeSettingNew2 != null) {
                if (value != null) {
                    i3 = value.LIZ;
                } else {
                    i3 = 0;
                }
                teenageModeSettingNewCopy = teenageModeSettingNew2.copy(teenageModeSettingNew2.minorMode, teenageModeSettingNew2.innerType, teenageModeSettingNew2.minorModeType, i3);
            }
            LJIJ(teenageModeSettingNewCopy);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", LJIIIZ);
            if (value != null) {
                i2 = value.LIZ;
            } else {
                i2 = 0;
            }
            eventMapBuilderNewBuilder.appendParam("set_time", i2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("open_time_lock_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew", "com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew", "processTimeLockOn", "(Landroidx/fragment/app/FragmentActivity;)V", "0");
            LIZIZ(LIZIZ);
            TeenageModeSettingNew teenageModeSettingNew3 = LIZIZ;
            if (teenageModeSettingNew3 != null) {
                iScreenTime = teenageModeSettingNew3.screenTime();
            }
            C1315200kDj.LIZLLL(iScreenTime, true);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("processDigitWellbeingOn, pageType:");
            sb2.append(i);
            C0V36.LIZ("TeenageModeManagerNew", StringBuilderCache.release(sb2));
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
