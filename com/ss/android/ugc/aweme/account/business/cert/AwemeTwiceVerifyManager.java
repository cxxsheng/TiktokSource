package com.ss.android.ugc.aweme.account.business.cert;

import X.C802840VUp;
import X.C811140Vl7;
import X.C811150Vl8;
import X.C811160Vl9;
import X.InterfaceC801120VNz;
import X.InterfaceC811170VlA;
import Y.AConsumerS106S0100000_19;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.PopupWindow;
import android.widget.TextView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.twice_verify.TwiceVerifyDialog;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AwemeTwiceVerifyService;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S2300000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS70S1000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AwemeTwiceVerifyManager implements AwemeTwiceVerifyService {
    public static final AwemeTwiceVerifyManager LIZ = new AwemeTwiceVerifyManager();
    public static PopupWindow LIZIZ;

    /* renamed from: com.ss.android.ugc.aweme.account.business.cert.AwemeTwiceVerifyManager$1, reason: invalid class name */
    public static final class AnonymousClass1 implements InterfaceC811170VlA {
        @Override // X.InterfaceC811170VlA
        public final String host() {
            String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
            return API_URL_PREFIX_SI;
        }

        @Override // X.InterfaceC811170VlA
        public final void dismissLoading() {
            CrashlyticsWrapper.log(3, "AwemeTwiceVerifyManager", "TwiceVerifyManager dismissLoading");
            AwemeTwiceVerifyManager awemeTwiceVerifyManager = AwemeTwiceVerifyManager.LIZ;
            PopupWindow popupWindow = AwemeTwiceVerifyManager.LIZIZ;
            if (popupWindow != null) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.cer.AwemeTwiceVerifyManager$1", "disloa", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                }
                AwemeTwiceVerifyManager awemeTwiceVerifyManager2 = AwemeTwiceVerifyManager.LIZ;
                AwemeTwiceVerifyManager.LIZIZ = null;
                return;
            }
            CrashlyticsWrapper.log(6, "AwemeTwiceVerifyManager", "TwiceVerifyManager dismissLoading");
        }

        @Override // X.InterfaceC811170VlA
        public final void LIZ(C811160Vl9 c811160Vl9) {
            CrashlyticsWrapper.log(3, "AwemeTwiceVerifyManager", "TwiceVerifyManager showCertLiveVerify");
            LIZLLL("2", "account_verify_native_2", c811160Vl9);
        }

        @Override // X.InterfaceC811170VlA
        public final void LIZIZ(C811150Vl8 c811150Vl8) {
            CrashlyticsWrapper.log(3, "AwemeTwiceVerifyManager", "TwiceVerifyManager showCertVerify");
            LIZLLL(ProfileManager.VERSION, "account_verify_native", c811150Vl8);
        }

        public static void LIZJ(InterfaceC801120VNz interfaceC801120VNz) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity == null) {
                if (interfaceC801120VNz != null) {
                    interfaceC801120VNz.onFailed(-1, "PluginNotInstall currentActivity is null");
                    return;
                }
                return;
            }
            AwemeTwiceVerifyManager.LIZ.LIZIZ(currentActivity, "block-sms", "fallback").subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(interfaceC801120VNz, 83), 40), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(interfaceC801120VNz, 84), 40));
        }

        @Override // X.InterfaceC811170VlA
        public final void showLoading(String str) {
            Window window;
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TwiceVerifyManager showLoading");
            sb.append(str);
            CrashlyticsWrapper.log(3, "AwemeTwiceVerifyManager", StringBuilderCache.release(sb));
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null && (window = currentActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                View viewInflate = LayoutInflater.from(currentActivity).inflate(R.layout.__res_0x7f0d03c2, (ViewGroup) null);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f1q);
                textView.setVisibility(0);
                textView.setText(str);
                PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
                popupWindow.setWidth(-1);
                popupWindow.setHeight(-1);
                popupWindow.setBackgroundDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(currentActivity.getResources(), R.color.transparent)));
                popupWindow.setContentView(viewInflate);
                popupWindow.setTouchable(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 0, 0, 0);
                AwemeTwiceVerifyManager.LIZIZ = popupWindow;
            }
        }

        public final void LIZLLL(final String str, final String str2, final InterfaceC801120VNz interfaceC801120VNz) {
            AwemeTwiceVerifyManager awemeTwiceVerifyManager = AwemeTwiceVerifyManager.LIZ;
            if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                Task.call(new Callable() { // from class: X.0VTa
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        this.a.LIZLLL(str, str2, interfaceC801120VNz);
                        return null;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return;
            }
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity == null) {
                return;
            }
            Observable.just("").subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS10S2300000_19(str, str2, currentActivity, this, interfaceC801120VNz, 1), 40), new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(this, interfaceC801120VNz, 16), 40));
        }
    }

    static {
        C811140Vl7.LIZJ().LIZIZ = new AnonymousClass1();
        C802840VUp c802840VUp = new C802840VUp();
        c802840VUp.LIZ = -1;
        C811140Vl7.LIZJ().LIZLLL = c802840VUp;
    }

    @Override // com.ss.android.ugc.aweme.account.service.AwemeTwiceVerifyService
    public final Single LIZ(Activity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("decisionConfig:");
        sb.append(str);
        sb.append(" fromModule:");
        sb.append("live");
        CrashlyticsWrapper.log(3, "AwemeTwiceVerifyManager", StringBuilderCache.release(sb));
        return LIZJ(activity, str, "live", false);
    }

    @Override // com.ss.android.ugc.aweme.account.service.AwemeTwiceVerifyService
    public final Single<String> LIZIZ(Activity activity, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("decisionConfig:");
        sb.append(str);
        sb.append(" fromModule:");
        sb.append(str2);
        CrashlyticsWrapper.log(3, "AwemeTwiceVerifyManager", StringBuilderCache.release(sb));
        return LIZJ(activity, str, str2, true);
    }

    public static Single LIZJ(final Activity activity, final String str, String str2, final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("decisionConfig:");
        sb.append(str);
        sb.append(" fromModule:");
        sb.append(str2);
        final String strRelease = StringBuilderCache.release(sb);
        Single singleDoOnError = Single.create(new SingleOnSubscribe() { // from class: X.0BdY
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v0, types: [X.0Bnf, X.0Bng] */
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<String> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                final String str3 = strRelease;
                ?? r5 = new InterfaceC303130Bng() { // from class: X.0Bnf
                    @Override // X.InterfaceC303130Bng
                    public final void onSuccess(String str4) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("verify success: ");
                        sb2.append(str3);
                        CrashlyticsWrapper.log(4, "AwemeTwiceVerifyManager", StringBuilderCache.release(sb2));
                        if (!it.isDisposed()) {
                            SingleEmitter<String> singleEmitter = it;
                            if (str4 == null) {
                                str4 = "success";
                            }
                            singleEmitter.onSuccess(str4);
                        }
                    }

                    @Override // X.InterfaceC303130Bng
                    public final void onError(int i, String str4) {
                        if (!it.isDisposed()) {
                            SingleEmitter<String> singleEmitter = it;
                            ApiServerException apiServerException = new ApiServerException(i);
                            apiServerException.setErrorMsg(str4);
                            singleEmitter.onError(apiServerException);
                        }
                    }
                };
                if (z) {
                    C811140Vl7 c811140Vl7LIZJ = C811140Vl7.LIZJ();
                    Activity activity2 = activity;
                    String str4 = str;
                    c811140Vl7LIZJ.LIZ();
                    c811140Vl7LIZJ.LIZ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new TwiceVerifyDialog(activity2, new C296840BdX(c811140Vl7LIZJ, activity2, str4, r5)));
                    return;
                }
                C811140Vl7 c811140Vl7LIZJ2 = C811140Vl7.LIZJ();
                Activity activity3 = activity;
                String str5 = str;
                c811140Vl7LIZJ2.LIZ();
                c811140Vl7LIZJ2.LIZLLL(activity3, str5, null, r5);
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).doOnError(new AConsumerS106S0100000_19((Function1) new ALambdaS70S1000000_19(strRelease, 32), 40));
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "doOnError(...)");
        return singleDoOnError;
    }
}
