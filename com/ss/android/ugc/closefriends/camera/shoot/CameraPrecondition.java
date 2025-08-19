package com.ss.android.ugc.closefriends.camera.shoot;

import X.C1777830wFu;
import X.C1795780wir;
import X.C2260251DSa;
import X.InterfaceC1772660w7Z;
import Y.ACListenerS557S0100000_35;
import Y.AFunctionS467S0100000_35;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService;
import com.ss.android.ugc.tools.CukaieManifest;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CameraPrecondition {
    public static Observable LIZ(final FragmentActivity activity, final String permission, final String message) {
        Observable observableCreate;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(message, "message");
        if (C1795780wir.LIZ().LJII().LIZLLL(CukaieManifest.LIZ(), permission)) {
            observableCreate = Observable.just(Unit.INSTANCE);
            Intrinsics.checkNotNull(observableCreate);
        } else {
            observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.closefriends.camera.shoot.CameraPrecondition$preparePermission$permission$1
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter<Unit> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    IMomentPrivacyPermissionService iMomentPrivacyPermissionServiceLJII = C1795780wir.LIZ().LJII();
                    final FragmentActivity fragmentActivity = activity;
                    final String str = permission;
                    final String str2 = message;
                    iMomentPrivacyPermissionServiceLJII.LJIIL(fragmentActivity, str, new Function3<Boolean, List<? extends String>, List<? extends String>, Unit>() { // from class: com.ss.android.ugc.closefriends.camera.shoot.CameraPrecondition$preparePermission$permission$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, List<? extends String> list, List<? extends String> list2) {
                            boolean zBooleanValue = bool.booleanValue();
                            Intrinsics.checkNotNullParameter(list, "<unused var>");
                            Intrinsics.checkNotNullParameter(list2, "<unused var>");
                            if (zBooleanValue) {
                                emitter.onNext(Unit.INSTANCE);
                                emitter.onComplete();
                            } else {
                                if (!C1795780wir.LIZ().LJII().LIZ(fragmentActivity, str)) {
                                    InterfaceC1772660w7Z uiService = C1795780wir.LIZ().getUiService();
                                    FragmentActivity fragmentActivity2 = fragmentActivity;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(uiService.LIZ(new C2260251DSa(fragmentActivity2, str2, fragmentActivity2.getString(R.string.__res_0x7f112e5a), fragmentActivity.getString(R.string.__res_0x7f112e5f), new ACListenerS557S0100000_35(fragmentActivity, 1), C1777830wFu.LIZ)));
                                }
                                emitter.onError(new RuntimeException("permission deny"));
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            });
            Intrinsics.checkNotNull(observableCreate);
        }
        final Observable observableDefer = Observable.defer(new Callable() { // from class: X.01Wp
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Observable.just(Unit.INSTANCE);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableDefer, "defer(...)");
        Observable observableFlatMap = observableCreate.flatMap(new AFunctionS467S0100000_35(new Function1<Unit, ObservableSource<? extends Unit>>() { // from class: com.ss.android.ugc.closefriends.camera.shoot.CameraPrecondition$preparePermission$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ObservableSource<? extends Unit> invoke(Unit unit) {
                Unit it = unit;
                Intrinsics.checkNotNullParameter(it, "it");
                return observableDefer;
            }
        }, 5));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }
}
