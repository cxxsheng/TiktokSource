package com.ss.android.ugc.aweme.mate.obd.utils;

import X.C03WM;
import X.C03XM;
import X.C1292780jdZ;
import X.C19389610mh;
import Y.AConsumerS125S0100000_38;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.mate.obd.utils.MateObdStateUtils;
import com.ss.android.ugc.aweme.mate.repo.MateReportRepo;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MateObdStateUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(441));
    public static CompositeDisposable LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;

    static {
        AccountProxyService.userService().addUserChangeListener(new C03XM() { // from class: X.03kE
            @Override // X.C03XM, com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "MateObdStateUtils";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                MateObdStateUtils.LIZ();
            }

            @Override // X.C03XM, com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                MateObdStateUtils.LIZ();
            }

            @Override // X.C03XM, com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                MateObdStateUtils.LIZ();
            }
        });
    }

    public static void LIZ() {
        C19389610mh.LIZ("clear cache show flag on user changed");
        LIZJ = false;
        LIZLLL = false;
        LJ = false;
        CompositeDisposable compositeDisposable = LIZIZ;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        LIZIZ = null;
    }

    public static Keva LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mate_obd_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
    }

    public static boolean LIZJ() {
        if (LIZJ || !C1292780jdZ.LIZ() || !LIZIZ().getBoolean("key_obd_show_tab", false)) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL() {
        if (!LIZJ && !LJ && C1292780jdZ.LIZ() && LIZIZ().getBoolean("key_obd_show_publish", true)) {
            return true;
        }
        return false;
    }

    public static void LJFF(int i) {
        if (LIZIZ().getInt("key_obd_state", 3) != i && i != 3) {
            LIZIZ().storeInt("key_obd_state", i);
            PublishSubject publishSubject = (PublishSubject) LIZ.getValue();
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            publishSubject.onNext(Boolean.valueOf(z));
        }
    }

    public static void LJ(int i, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        int i2 = 1;
        if (i != 1) {
            int i3 = 2;
            if (i != 2) {
                i3 = 3;
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            i2 = 15;
                        } else {
                            i2 = 14;
                        }
                    } else {
                        LJ = true;
                        i2 = 13;
                    }
                }
            } else {
                LIZLLL = true;
            }
            i2 = i3;
        } else {
            LIZJ = true;
        }
        if (LIZIZ == null) {
            LIZIZ = new CompositeDisposable();
        }
        Disposable disposableSubscribe = RxExtKt.LIZ(MateReportRepo.LIZ.LIZ(new C03WM(i2, null))).subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(278), 104), new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(279), 104));
        CompositeDisposable compositeDisposable = LIZIZ;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }
}
