package com.ss.android.ugc.aweme.contact.permission.delegate;

import X.C1146020for;
import X.C1148410fsi;
import X.C1148430fsk;
import X.C19354910h6;
import X.C19440310us;
import X.C780060Uc5;
import X.InterfaceC19353310gq;
import X.InterfaceC19355810hF;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import android.app.Activity;
import com.GlobalProxyLancet;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes33.dex */
public final class ContactPermissionRequestAction {
    public final C19354910h6 LIZ;
    public boolean LIZIZ;

    public final void LIZIZ() {
        ContactPermissionDelegate.LIZ.getClass();
        boolean zLIZIZ = C19440310us.LIZIZ();
        C780060Uc5.LIZ("contacts_permission_v2", "start");
        if (zLIZIZ) {
            C780060Uc5.LIZ("contacts_permission_v2", "isCompletePermissionGranted skip");
            LIZ(true);
        } else {
            final C19354910h6 c19354910h6 = this.LIZ;
            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.contact.permission.delegate.ContactPermissionRequestAction$showDouyinDialog$1
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter<Boolean> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    C19354910h6 c19354910h62 = c19354910h6;
                    Activity activity = c19354910h62.LIZ;
                    C1146020for c1146020for = c19354910h62.LIZJ;
                    C780060Uc5.LIZ("contacts_permission_v2", "showDouyinDialog");
                    final ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(it, (ObservableEmitter<Boolean>) 161);
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(C1148430fsk.LIZ(activity, c1146020for, new C1148410fsi() { // from class: X.10h5
                        @Override // X.C1148410fsi
                        public final void LIZ() {
                            if (!booleanRef.element) {
                                aLambdaS869S0100000_38.invoke();
                            }
                        }

                        @Override // X.C1148410fsi
                        public final void LIZLLL() {
                            booleanRef.element = true;
                            aLambdaS869S0100000_38.invoke();
                        }

                        @Override // X.C1148410fsi
                        public final void LIZIZ() {
                            booleanRef.element = true;
                            C780060Uc5.LIZ("contacts_permission_v2", "douyinDialog click confirm");
                            it.onNext(Boolean.TRUE);
                            it.onComplete();
                        }
                    }));
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            observableCreate.doOnNext(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(153), 35)).flatMap(new AFunctionS470S0100000_38(new ALambdaS922S0100000_38(this, 243), 9)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 244), 35), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 245), 35));
        }
    }

    public ContactPermissionRequestAction(C19354910h6 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZ = request;
    }

    public final void LIZ(boolean z) {
        if (z) {
            InterfaceC19353310gq interfaceC19353310gq = this.LIZ.LJ;
            if (interfaceC19353310gq != null) {
                interfaceC19353310gq.onSuccess();
            }
        } else {
            InterfaceC19353310gq interfaceC19353310gq2 = this.LIZ.LJ;
            if (interfaceC19353310gq2 != null) {
                interfaceC19353310gq2.onFail();
            }
        }
        if (!this.LIZIZ) {
            C780060Uc5.LIZ("contacts_permission_v2", "onFlowFinish");
            InterfaceC19355810hF interfaceC19355810hF = this.LIZ.LJIIIIZZ;
            if (interfaceC19355810hF != null) {
                interfaceC19355810hF.LIZ();
            }
        }
    }
}
