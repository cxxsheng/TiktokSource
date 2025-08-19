package com.bytedance.android.shopping.verify.api;

import X.C01OC;
import X.C429801f3;
import X.C5667022s;
import X.C5668022t;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AuthImpl {
    public static final /* synthetic */ int LIZ = 0;

    public static Disposable LIZ(String str, String str2, final Function1 function1) {
        AuthApi.LIZ.getClass();
        AuthApi authApi = C5668022t.LIZIZ;
        if (authApi != null) {
            return SchedulerUtilKt.io2main(authApi.authorizeSmallShop(str, str2, 1L)).subscribe(new C5667022s(new Function1<C01OC, Unit>() { // from class: com.bytedance.android.shopping.verify.api.AuthImpl$authorizeSmallShop$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C01OC c01oc) {
                    boolean z;
                    C01OC c01oc2 = c01oc;
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        Integer numLIZ = c01oc2.LIZ();
                        if (numLIZ != null && numLIZ.intValue() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        function12.invoke(Boolean.valueOf(z));
                    }
                    return Unit.INSTANCE;
                }
            }), new C5667022s(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.verify.api.AuthImpl$authorizeSmallShop$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.FALSE);
                    }
                    return Unit.INSTANCE;
                }
            }));
        }
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
            return null;
        }
        return null;
    }

    public static Disposable LIZIZ(String str, String str2, final Function1 callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        AuthApi.LIZ.getClass();
        AuthApi authApi = C5668022t.LIZIZ;
        if (authApi != null) {
            return SchedulerUtilKt.io2main(authApi.getAuthStatus(str, str2)).subscribe(new C5667022s(new Function1<C429801f3, Unit>() { // from class: com.bytedance.android.shopping.verify.api.AuthImpl$getAuthStatus$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C429801f3 c429801f3) {
                    boolean z;
                    Function1<Boolean, Unit> function1 = callBack;
                    Long lLIZ = c429801f3.LIZ();
                    if (lLIZ != null && lLIZ.longValue() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    function1.invoke(Boolean.valueOf(z));
                    return Unit.INSTANCE;
                }
            }), new C5667022s(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.verify.api.AuthImpl$getAuthStatus$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    callBack.invoke(Boolean.FALSE);
                    return Unit.INSTANCE;
                }
            }));
        }
        callBack.invoke(Boolean.FALSE);
        return null;
    }
}
