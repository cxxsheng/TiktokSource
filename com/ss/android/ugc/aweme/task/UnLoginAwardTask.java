package com.ss.android.ugc.aweme.task;

import X.C1143800flH;
import X.C1143870flO;
import Y.AConsumerS112S0100000_25;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster.ExtKt;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.EntranceComponents;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperator;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.OperateLevel;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.LottieData;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.TipsData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.task.UnLoginAwardTask;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class UnLoginAwardTask {
    public static final TransmitHandler LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static int LJ;
    public static boolean LJFF;
    public static final IOperator LJI;
    public static Disposable LJII;
    public static boolean LJIIIIZZ;
    public static boolean LJIIIZ;
    public static volatile boolean LJIIJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UnLoginAwardTask_<clinit>_handler");
        LIZ = transmitHandler;
        OperateLevel.Companion.getClass();
        LJI = ExtKt.LIZJ(OperateLevel.LJII);
    }

    public static void LIZ() {
        if (!LJIIJ) {
            LJIIJ = true;
            C1143870flO c1143870flOLIZ = C1143870flO.LIZ();
            Boolean bool = Boolean.FALSE;
            LIZJ = c1143870flOLIZ.LIZIZ("key_enable_entrance_toast", bool);
            boolean zLIZIZ = C1143870flO.LIZ().LIZIZ("key_has_show_coin_tips", bool);
            LJIIIIZZ = zLIZIZ;
            C1143870flO.LIZ().LIZLLL("key_has_show_coin_tips", zLIZIZ);
            LIZLLL = C1143870flO.LIZ().LIZIZ("key_enable_entrance_award", bool);
            LJ = C1143870flO.LIZ().LIZ.getInt("key_toast_times", 0);
            AccountService.LIZLLL().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0flI
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final /* synthetic */ AccountListenerParam getListenerParam() {
                    return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final String getListenerTag() {
                    return "UnLoginAwardTask";
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final void onAccountResult(int i, boolean z, int i2, User user) {
                    if (z && AccountProxyService.userService().isLogin()) {
                        C1143800flH c1143800flH = new C1143800flH();
                        c1143800flH.LJI();
                        UnLoginAwardTask.LIZJ(c1143800flH);
                    }
                }
            });
            LJII = PendantConfigImpl.LIZ().videoTaskDone().subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(546), 111));
        }
    }

    public static void LIZJ(final C1143800flH unLoginAward) {
        Intrinsics.checkNotNullParameter(unLoginAward, "unLoginAward");
        if (AccountProxyService.userService().isLogin()) {
            unLoginAward.LJI();
        }
        if (unLoginAward.LIZ()) {
            if (unLoginAward.LJFF()) {
                LJI.operate(new LottieData(AFLambdaS383S0000000_25.get$arr$(548)));
                LIZIZ(2, "first_show");
            } else if (!TextUtils.isEmpty(unLoginAward.LIZIZ())) {
                TransmitHandler transmitHandler = LIZ;
                transmitHandler.post(new Runnable() { // from class: com.ss.android.ugc.aweme.task.UnLoginAwardTask$updateStatus$2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        UnLoginAwardTask.LJI.operate(new TipsData(new ALambdaS909S0100000_25(unLoginAward, 193)));
                        UnLoginAwardTask.LIZIZ(unLoginAward.LIZJ(), "first_show");
                    }
                });
                transmitHandler.postDelayed(new Runnable() { // from class: X.0flL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        UnLoginAwardTask.LJI.recoverDefault(EntranceComponents.Tips);
                    }
                }, unLoginAward.LJ() * 1000);
                LJ++;
                C1143870flO.LIZ().LIZJ("key_toast_times", LJ);
                if (LJ <= 1) {
                    if (!AccountProxyService.userService().isLogin()) {
                        LIZLLL = true;
                        C1143870flO.LIZ().LIZLLL("key_enable_entrance_award", true);
                    }
                    if (!LJFF) {
                        C1143870flO.LIZ().LIZLLL("key_enable_entrance_toast", true);
                    }
                    transmitHandler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.task.UnLoginAwardTask$showSecondToast$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            if (UnLoginAwardTask.LIZIZ && UnLoginAwardTask.LIZLLL && !UnLoginAwardTask.LJFF) {
                                UnLoginAwardTask.LIZIZ(0, "normal_show");
                                UnLoginAwardTask.LIZJ = true;
                                UnLoginAwardTask.LJI.operate(new TipsData(AFLambdaS383S0000000_25.get$arr$(547)));
                            }
                        }
                    }, 60000L);
                }
            }
            if (LIZLLL) {
                LJI.operate(new IconData(new ALambdaS909S0100000_25(unLoginAward, 194)));
            }
            if (LIZJ) {
                LJI.operate(new TipsData(AFLambdaS383S0000000_25.get$arr$(549)));
            }
        } else if (LIZIZ != unLoginAward.LIZ()) {
            LIZIZ = unLoginAward.LIZ();
            IOperator iOperator = LJI;
            iOperator.recoverDefault(EntranceComponents.Icon);
            iOperator.recoverDefault(EntranceComponents.Tips);
            if (LIZLLL) {
                LIZLLL = false;
                C1143870flO.LIZ().LIZLLL("key_enable_entrance_award", false);
            }
            LJFF = true;
            if (LIZJ) {
                LIZJ = false;
                C1143870flO.LIZ().LIZLLL("key_enable_entrance_toast", false);
            }
        }
        LIZIZ = unLoginAward.LIZ();
    }

    public static void LIZIZ(int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("show_type", str);
        jSONObject.put("type", i);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("guide_log_pop_show", jSONObject, "com.ss.android.ugc.aweme.task.UnLoginAwardTask", "com.ss.android.ugc.aweme.task.UnLoginAwardTask", "reportToastShow", "(Ljava/lang/String;I)V", "0");
    }
}
