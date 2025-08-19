package com.ss.android.ugc.aweme.openplatform.share;

import X.AbstractC1628680sNL;
import X.C0LFF;
import X.C0LH2;
import X.C544480LGx;
import X.InterfaceC544500LGz;
import X.InterfaceC833600WgF;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.service.business.PrivacyDialogBusinessService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ShareCheck {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.baidu.input", "com.touchtype.swiftkey.fileprovider", "com.baidu.input_huawei"});

    public static Dialog LIZ(Activity activity, Dialog dialog, final Function0 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            if (PrivacyDialogBusinessService.LIZJ().enable()) {
                return PrivacyDialogBusinessService.LIZJ().LIZ(activity, new InterfaceC833600WgF() { // from class: X.0LGQ
                    @Override // X.InterfaceC833600WgF
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void LIZIZ(Activity activity2) {
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void LIZJ() {
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void LIZLLL(boolean z, Activity activity2) {
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void LJ() {
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void LJFF(Activity activity2) {
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void LJI(Activity activity2) {
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void LJII() {
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void LJIIIZ(Activity activity2, int i) {
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void onReject() {
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void LJIIIIZZ(String type) {
                        Intrinsics.checkNotNullParameter(type, "type");
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void onDismiss(DialogInterface dialogInterface) {
                        DeviceidManager.INSTANCE.getValidDeviceIdAsync().observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS445S0100000_12((Function1) new ALambdaS937S0100000_53(callback, (Function0<Unit>) 83), 22)).subscribe();
                    }
                });
            }
            DialogInterface.OnDismissListener onDismissListener = new DialogInterface.OnDismissListener() { // from class: com.ss.android.ugc.aweme.openplatform.share.ShareCheck$checkPrivacyPolicy$dismissListener$1
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    DeviceidManager.INSTANCE.getValidDeviceIdAsync().observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS445S0100000_12((Function1) new ALambdaS937S0100000_53(callback, (Function0<Unit>) 84), 22)).subscribe();
                }
            };
            if (dialog == null) {
                Dialog dialogShowPrivacyPolicyDialog = MainServiceImpl.createIMainServicebyMonsterPlugin(false).showPrivacyPolicyDialog(activity, false);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogShowPrivacyPolicyDialog, onDismissListener);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogShowPrivacyPolicyDialog);
                return dialogShowPrivacyPolicyDialog;
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog, onDismissListener);
            return dialog;
        }
        callback.invoke();
        return null;
    }

    public static Flowable LIZIZ(C0LFF originSource, C544480LGx disposable, C0LH2 c0lh2) {
        Intrinsics.checkNotNullParameter(originSource, "originSource");
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        Flowable flowableLJIILL = Flowable.LJIL(originSource).LJIIL(new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12((InterfaceC544500LGz) c0lh2, (InterfaceC544500LGz) disposable, (AbstractC1628680sNL<C0LFF>) 203), 73)).LJIILL(new AFunctionS445S0100000_12((Function1) new ALambdaS485S0200000_12((InterfaceC544500LGz) c0lh2, (InterfaceC544500LGz) disposable, (AbstractC1628680sNL<C0LFF>) 207), 22)).observeOn(Schedulers.io()).LJIILL(new AFunctionS445S0100000_12((Function1) new ALambdaS485S0200000_12((InterfaceC544500LGz) c0lh2, (InterfaceC544500LGz) disposable, (AbstractC1628680sNL<C0LFF>) 208), 22)).LJIIL(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(c0lh2, 615), 73)).observeOn(Schedulers.io()).LJIILL(new AFunctionS445S0100000_12((Function1) new ALambdaS896S0100000_12(c0lh2, 616), 22)).LJIILL(new AFunctionS445S0100000_12((Function1) new ALambdaS485S0200000_12((AbstractC1628680sNL) disposable, (AbstractC1628680sNL<C0LFF>) c0lh2, (InterfaceC544500LGz) 210), 22)).observeOn(Schedulers.io()).LJIILL(new AFunctionS445S0100000_12((Function1) new ALambdaS485S0200000_12((InterfaceC544500LGz) c0lh2, (InterfaceC544500LGz) disposable, (AbstractC1628680sNL<C0LFF>) 211), 22)).observeOn(Schedulers.io()).LJIILL(new AFunctionS445S0100000_12((Function1) new ALambdaS485S0200000_12((InterfaceC544500LGz) c0lh2, (InterfaceC544500LGz) disposable, (AbstractC1628680sNL<C0LFF>) 213), 22)).observeOn(Schedulers.io()).LJIILL(new AFunctionS445S0100000_12((Function1) new ALambdaS485S0200000_12((InterfaceC544500LGz) c0lh2, (InterfaceC544500LGz) disposable, (AbstractC1628680sNL<C0LFF>) 214), 22)).LJIILL(new AFunctionS445S0100000_12((Function1) new ALambdaS485S0200000_12((InterfaceC544500LGz) c0lh2, (InterfaceC544500LGz) disposable, (AbstractC1628680sNL<C0LFF>) 202), 22));
        Intrinsics.checkNotNullExpressionValue(flowableLJIILL, "flatMap(...)");
        return flowableLJIILL;
    }
}
