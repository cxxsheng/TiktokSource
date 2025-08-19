package com.ss.android.ugc.aweme.goldbooster.popup.activity.manager;

import X.C0WXH;
import X.C1139710feg;
import X.C1141860fi9;
import X.C779860Ubl;
import X.C824140WEn;
import X.C856600XcF;
import X.InterfaceC1141840fi7;
import X.RunnableC1141820fi5;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.activity.RedPacketActivityNewStyle;
import com.ss.android.ugc.aweme.goldbooster.api.RedPackRequest;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS9S1000100_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class RedPacketLandingManager implements InterfaceC1141840fi7 {
    public static final RedPacketLandingManager LIZ = new RedPacketLandingManager();
    public static String LIZIZ = "https://ic.snssdk.com/luckycat/aweme/v1/task/done/redpack";
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static C856600XcF LJFF;
    public static final TransmitHandler LJI;
    public static final RunnableC1141820fi5 LJII;

    public static void LIZIZ() {
        C856600XcF c856600XcF = LJFF;
        if (c856600XcF != null) {
            c856600XcF.LIZIZ();
        }
        LJFF = null;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RedPacketLandingManager_<clinit>_handler");
        LJI = transmitHandler;
        LJII = RunnableC1141820fi5.a;
    }

    public static boolean LJII(Integer num) {
        if (num != null) {
            if (num.intValue() == 7 || num.intValue() == 8) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1141840fi7
    public final void LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeState state:");
        sb.append(i);
        C779860Ubl.LIZJ("RedPacketLandingManager", StringBuilderCache.release(sb));
    }

    public static boolean LJ(Integer num, String str, boolean z) {
        if (LIZLLL) {
            C1141860fi9.LJII("new_user_landing_on_dismiss", str, -99, -99, Boolean.FALSE, z, 0, 0, 0, 0, "");
            LIZLLL = false;
            if (LJ) {
                LJI.postDelayed(LJII, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
                return true;
            }
            LJIIIIZZ(num, str, z);
            return true;
        }
        LIZLLL = false;
        return false;
    }

    public static void LJFF(Boolean bool, String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            Intrinsics.checkNotNull(str2);
            LIZIZ = str2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dealRedPacketClick isFromJsb:");
        sb.append(bool);
        sb.append(" enterFrom:");
        sb.append(str);
        sb.append(" conformUrl:");
        sb.append(str2);
        C779860Ubl.LIZJ("RedPacketLandingManager", StringBuilderCache.release(sb));
    }

    public static void LJI(String str, C824140WEn c824140WEn, Integer num) {
        int iIntValue;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null && (currentActivity = ActivityStack.getValidTopActivity()) == null) {
            return;
        }
        if (AccountProxyService.userService().isAccountAssistRegister(AccountProxyService.userService().getCurUserId())) {
            GoldBoosterDowngradeImpl.LIZ().jumpToTaskPage("click_big_red_packet", null, null);
            C1141860fi9.LIZJ("account_assist_register", str);
            return;
        }
        Intent intent = new Intent(currentActivity, (Class<?>) RedPacketActivityNewStyle.class);
        intent.putExtra("theme", 2);
        intent.putExtra("from", str);
        intent.putExtra("url", LIZIZ);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        intent.putExtra("red_packet_style", iIntValue);
        intent.putExtra("ket_data_from_done_red_pack", C0WXH.LIZJ(c824140WEn));
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
    }

    public static void LJIIIIZZ(final Integer num, final String str, final boolean z) {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestBigRedPacket isRequest:");
        sb.append(LIZJ);
        sb.append(' ');
        sb.append(LIZIZ);
        C779860Ubl.LIZJ("RedPacketLandingManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start request isRequest:");
        sb2.append(LIZJ);
        String strRelease = StringBuilderCache.release(sb2);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        C1141860fi9.LJFF("new_user_landing_request_red_done", strRelease, str2, -99, -99, Boolean.FALSE, z, 0, 0, 0, 0, "", "");
        if (LIZJ) {
            return;
        }
        LIZJ = true;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        RedPackRequest.LIZ(LIZIZ, "new_user_red_envelope_simplified_path").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new Function1<C1139710feg<C824140WEn>, Unit>() { // from class: com.ss.android.ugc.aweme.goldbooster.popup.activity.manager.RedPacketLandingManager$requestBigRedPacketDone$request$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:66:0x0238  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C1139710feg<X.C824140WEn> r41) {
                /*
                    Method dump skipped, instructions count: 604
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.popup.activity.manager.RedPacketLandingManager$requestBigRedPacketDone$request$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, 70), new AConsumerS112S0100000_25((Function1) new ALambdaS9S1000100_25(jCurrentTimeMillis, str, 0), 70));
    }

    public static void LIZJ(Integer num, C856600XcF wrapper, String str, boolean z) {
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        if (LJII(num)) {
            LIZIZ();
            LJFF = wrapper;
            C1141860fi9.LJII("new_user_landing_to_show", str, -99, -99, Boolean.FALSE, z, 0, 0, 0, 0, "");
        }
    }

    public static void LIZLLL(Integer num, boolean z, String str, boolean z2) {
        QmiHandler.removeCallbacksAndMessages2(LJI, null);
        if (LJ) {
            String str2 = "";
            if (z) {
                LJIIIIZZ(num, str, z2);
                LJ = false;
                if (str != null) {
                    str2 = str;
                }
                C1141860fi9.LJII("new_user_landing_login_ok", str2, -99, -99, Boolean.FALSE, z2, 0, 0, 0, 0, "");
                return;
            }
            LIZIZ();
            LJ = false;
            if (str != null) {
                str2 = str;
            }
            C1141860fi9.LJII("new_user_landing_login_cancel", str2, -99, -99, Boolean.FALSE, z2, 0, 0, 0, 0, "");
            return;
        }
        LIZIZ();
    }
}
