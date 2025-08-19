package com.ss.android.ugc.aweme.goldbooster.red_packet;

import X.C1137910fbm;
import X.C1139710feg;
import X.C1141860fi9;
import X.C824140WEn;
import X.C965110b74;
import X.InterfaceC1132230fSc;
import X.InterfaceC1141740fhx;
import X.InterfaceC1141750fhy;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.goldbooster.api.RedPackRequest;
import com.ss.android.ugc.aweme.goldbooster.red_packet.RedPacketForLoginManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS44S2000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes19.dex */
public final class RedPacketForLoginManager {
    public static Disposable LIZIZ;
    public static Disposable LIZJ;
    public static volatile boolean LIZLLL;
    public static volatile boolean LJ;
    public static volatile boolean LJFF;
    public static int LJIIIIZZ;
    public static C1137910fbm LJIIIZ;
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("dylite_red_packet_for_login", 1);
    public static long LJI = 1800;
    public static String LJII = "online";

    public static void LIZJ() {
        ALog.i("RedPacketForLoginManager", "clearDisposable");
        Disposable disposable = LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        LIZJ = null;
        Disposable disposable2 = LIZIZ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        LIZIZ = null;
    }

    public static boolean LJFF() {
        C1137910fbm c1137910fbm = LJIIIZ;
        if (c1137910fbm == null || !Intrinsics.areEqual(c1137910fbm.LIZ(), Boolean.TRUE) || AccountProxyService.userService().isLogin()) {
            return false;
        }
        return true;
    }

    public static boolean LIZ() {
        Integer numLIZJ;
        C1137910fbm c1137910fbm = LJIIIZ;
        if (c1137910fbm != null && (numLIZJ = c1137910fbm.LIZJ()) != null && numLIZJ.intValue() == 2 && LJI > 0 && !LIZ.getBoolean("is_confirm_close_alienation_pendant", false)) {
            return true;
        }
        return false;
    }

    public static String LJ() {
        Integer numLIZJ;
        C1137910fbm c1137910fbm = LJIIIZ;
        if (c1137910fbm != null && (numLIZJ = c1137910fbm.LIZJ()) != null) {
            int iIntValue = numLIZJ.intValue();
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue == 3) {
                        return "three_eight_login";
                    }
                    return "";
                }
                return "two_time_login";
            }
            return "two_login";
        }
        return "";
    }

    public static void LJIIIZ() {
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            if (LJ || LJIIIZ == null) {
                return;
            }
            LJ = true;
            ALog.i("RedPacketForLoginManager", "startAlienationTask");
            boolean z = true ^ LIZ.getBoolean("is_confirm_close_alienation_pendant", false);
            AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0fhz
                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final /* synthetic */ AccountListenerParam getListenerParam() {
                    return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final String getListenerTag() {
                    return "RedPacketForLoginManager";
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserInfoUpdate(User user, User newUser) {
                    Intrinsics.checkNotNullParameter(newUser, "newUser");
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserLogout(User user) {
                    Intrinsics.checkNotNullParameter(user, "user");
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserSwitched(User oldUser, User newUser) {
                    Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                    Intrinsics.checkNotNullParameter(newUser, "newUser");
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserLogin(User user) {
                    Keva keva = RedPacketForLoginManager.LIZ;
                    ALog.i("RedPacketForLoginManager", "finishAlienationTask");
                    RedPacketForLoginManager.LIZJ();
                    RedPacketForLoginManager.LJFF = true;
                    RedPacketForLoginManager.LIZ.erase("is_confirm_close_alienation_pendant");
                    RedPacketForLoginManager.LIZIZ(false);
                }
            });
            if (LIZ()) {
                LIZJ = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(386), 71));
            }
            LIZIZ(z);
            return;
        }
        ALog.i("RedPacketForLoginManager", "teen mode or guest mode, return");
    }

    public static void LJIIJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startCountDown, remindTime=");
        sb.append(LJI);
        ALog.i("RedPacketForLoginManager", StringBuilderCache.release(sb));
        Disposable disposable = LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        LIZIZ = null;
        if (LJI <= 0) {
            return;
        }
        LIZIZ = Observable.interval(1L, TimeUnit.SECONDS).take(LJI).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(387), 71), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(388), 71), new Action() { // from class: X.0fi1
            @Override // io.reactivex.functions.Action
            public final void run() {
                Keva keva = RedPacketForLoginManager.LIZ;
                ALog.i("RedPacketForLoginManager", "countDownEndOrError");
                RedPacketForLoginManager.LJI = 0L;
                RedPacketForLoginManager.LIZIZ(false);
                RedPacketForLoginManager.LIZJ();
            }
        });
    }

    public static String LIZLLL(long j) {
        long j2 = 60;
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j / j2), Long.valueOf(j % j2)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static void LJIIIIZZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("bar_type", LJ());
        eventMapBuilderNewBuilder.appendParam("is_timecut", LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("click_position", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("read_progress_bar_alienation_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.red_packet.RedPacketForLoginManager", "com.ss.android.ugc.aweme.goldbooster.red_packet.RedPacketForLoginManager", "sendAlienationPendantClick", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changePendantStyle, isShowAlienationPendant=");
        sb.append(z);
        sb.append(",pendantStyle=");
        sb.append(LJII);
        ALog.i("RedPacketForLoginManager", StringBuilderCache.release(sb));
        C1137910fbm c1137910fbm = LJIIIZ;
        if (z && c1137910fbm != null) {
            GoldPendantService goldPendantService = GoldPendantService.INSTANCE;
            InterfaceC1141740fhx interfaceC1141740fhx = (InterfaceC1141740fhx) goldPendantService.query(InterfaceC1141740fhx.class);
            if (interfaceC1141740fhx != null) {
                interfaceC1141740fhx.LJI(c1137910fbm);
            }
            InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) goldPendantService.query(InterfaceC1132230fSc.class);
            if (interfaceC1132230fSc != null) {
                interfaceC1132230fSc.LJJIFFI();
            }
            InterfaceC1141750fhy interfaceC1141750fhy = (InterfaceC1141750fhy) LuckyBirdServiceImpl.LIZ().LJFF(InterfaceC1141750fhy.class, true);
            if (interfaceC1141750fhy != null) {
                interfaceC1141750fhy.LJI(c1137910fbm);
            }
            if (LIZ()) {
                LJIIJ();
                LJII = "amount_dis_time";
                LJIIIIZZ = 1;
            } else {
                LJII = "amount_dis";
                LJIIIIZZ = 0;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("bar_type", LJ());
            eventMapBuilderNewBuilder.appendParam("is_timecut", LJIIIIZZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("read_progress_bar_alienation_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.red_packet.RedPacketForLoginManager", "com.ss.android.ugc.aweme.goldbooster.red_packet.RedPacketForLoginManager", "sendAlienationPendantShow", "()V", "0");
            return;
        }
        InterfaceC1141750fhy interfaceC1141750fhy2 = (InterfaceC1141750fhy) LuckyBirdServiceImpl.LIZ().LJFF(InterfaceC1141750fhy.class, false);
        if (interfaceC1141750fhy2 != null) {
            interfaceC1141750fhy2.LJIIIIZZ();
        }
        GoldPendantService goldPendantService2 = GoldPendantService.INSTANCE;
        InterfaceC1141740fhx interfaceC1141740fhx2 = (InterfaceC1141740fhx) goldPendantService2.query(InterfaceC1141740fhx.class);
        if (interfaceC1141740fhx2 != null) {
            interfaceC1141740fhx2.LJIIIIZZ();
        }
        InterfaceC1132230fSc interfaceC1132230fSc2 = (InterfaceC1132230fSc) goldPendantService2.query(InterfaceC1132230fSc.class);
        if (interfaceC1132230fSc2 != null) {
            interfaceC1132230fSc2.LJJI();
        }
        LJII = "online";
        LJIIIIZZ = 0;
    }

    public static void LJII(final String enterFrom, final String requestEnterFrom) {
        final int i;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(requestEnterFrom, "requestEnterFrom");
        if (LIZLLL) {
            return;
        }
        LIZLLL = true;
        if (Intrinsics.areEqual(requestEnterFrom, "new_user_red_envelope_simplified_path")) {
            i = 9;
        } else {
            i = -1;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        RedPackRequest.LIZ("https://ic.snssdk.com/luckycat/aweme/v1/task/done/redpack", requestEnterFrom).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new Function1<C1139710feg<C824140WEn>, Unit>() { // from class: com.ss.android.ugc.aweme.goldbooster.red_packet.RedPacketForLoginManager$requestDoneRedPacket$request$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:47:0x0177  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x0188  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x01bf  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x01cd  */
            /* JADX WARN: Removed duplicated region for block: B:58:0x01d5 A[PHI: r6
              0x01d5: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:56:0x01d1, B:8:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C1139710feg<X.C824140WEn> r30) {
                /*
                    Method dump skipped, instructions count: 472
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.red_packet.RedPacketForLoginManager$requestDoneRedPacket$request$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, 71), new AConsumerS112S0100000_25((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.goldbooster.red_packet.RedPacketForLoginManager$requestDoneRedPacket$request$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                Keva keva = RedPacketForLoginManager.LIZ;
                String str = enterFrom;
                String str2 = requestEnterFrom;
                ALog.i("RedPacketForLoginManager", "showErrorDialog");
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                if (validTopActivity != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new RetryRequestDoneRedPackDialog(validTopActivity, new ALambdaS44S2000000_25(str, str2, 0)));
                }
                RedPacketForLoginManager.LIZLLL = false;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestDoneRedPacket, request client error, msg=");
                String message = th2.getMessage();
                String str3 = "";
                if (message == null) {
                    message = "";
                }
                sb.append(message);
                ALog.i("RedPacketForLoginManager", StringBuilderCache.release(sb));
                C1141860fi9.LJII("red_packet_for_login_request_client_fail", enterFrom, -99, -99, Boolean.FALSE, false, 0, 0, 0, 0, "");
                String str4 = enterFrom;
                String message2 = th2.getMessage();
                if (message2 != null) {
                    str3 = message2;
                }
                C1141860fi9.LJ(str4, "red_packet_for_login", false, jCurrentTimeMillis2, -1, str3, null, 64);
                return Unit.INSTANCE;
            }
        }, 71));
    }

    public static void LJI(final String str, final String str2) {
        Bundle bundle;
        int iIntValue;
        String strLIZ;
        String strLIZIZ;
        if (str == null) {
            if (!Intrinsics.areEqual(LJII, "online")) {
                LJIIIIZZ("icon");
            }
            str = LJII;
        }
        if (str2 == null) {
            if (Intrinsics.areEqual(LJII, "online")) {
                str2 = "read_progress_bar";
            } else {
                str2 = "alienation_pendant_click";
            }
        }
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null) {
            return;
        }
        C1137910fbm c1137910fbm = LJIIIZ;
        if (c1137910fbm == null) {
            bundle = new Bundle();
        } else {
            int currentX = (int) PendantConfigImpl.LIZ().getCurrentX();
            int currentY = (int) PendantConfigImpl.LIZ().getCurrentY();
            bundle = new Bundle();
            bundle.putBoolean("intercept_back_press", true);
            bundle.putString("red_packet_enter_from", "redpacket");
            bundle.putBoolean("need_detain", true);
            Integer numLIZLLL = c1137910fbm.LIZLLL();
            if (numLIZLLL != null) {
                iIntValue = numLIZLLL.intValue();
            } else {
                iIntValue = 0;
            }
            bundle.putInt("retain_dialog_img", iIntValue);
            C965110b74 c965110b74LIZIZ = c1137910fbm.LIZIZ();
            String str3 = "";
            if (c965110b74LIZIZ == null || (strLIZ = c965110b74LIZIZ.LIZ()) == null) {
                strLIZ = "";
            }
            bundle.putString("themeId", strLIZ);
            C965110b74 c965110b74LIZIZ2 = c1137910fbm.LIZIZ();
            if (c965110b74LIZIZ2 != null && (strLIZIZ = c965110b74LIZIZ2.LIZIZ()) != null) {
                str3 = strLIZIZ;
            }
            bundle.putString("loginDesc", str3);
            float f = 72;
            bundle.putParcelable("account_page_anim_position", new Rect(currentX, currentY, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + currentX, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + currentY));
            bundle.putBoolean("account_page_enter_alpha_anim", true);
        }
        AccountProxyService.showLogin(validTopActivity, str, str, bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0fi0
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                Keva keva = RedPacketForLoginManager.LIZ;
                RedPacketForLoginManager.LJII(str, str2);
                ALog.i("RedPacketForLoginManager", "openLoginPage, login suc");
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle2) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
                ALog.i("RedPacketForLoginManager", "openLoginPage, login cancel");
            }
        });
    }
}
