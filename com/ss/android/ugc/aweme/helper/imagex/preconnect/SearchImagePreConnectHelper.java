package com.ss.android.ugc.aweme.helper.imagex.preconnect;

import X.C899240Z9j;
import Y.AConsumerS108S0100000_21;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.helper.ab.SearchHostPreConnectOpt;
import com.ss.android.ugc.aweme.helper.ab.SearchImagePreConnectOpt;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes15.dex */
public final class SearchImagePreConnectHelper {
    public static long LIZ;
    public static long LIZIZ;

    public static void LIZIZ(int i) {
        Lazy lazy = SearchHostPreConnectOpt.LIZIZ;
        if (((C899240Z9j) lazy.getValue()).LIZ()) {
            LIZ(i, ((C899240Z9j) lazy.getValue()).LIZLLL(), ((C899240Z9j) lazy.getValue()).LIZJ(), ((C899240Z9j) lazy.getValue()).LIZIZ(), false);
        }
        Lazy lazy2 = SearchImagePreConnectOpt.LIZIZ;
        if (((C899240Z9j) lazy2.getValue()).LIZ()) {
            LIZ(i, ((C899240Z9j) lazy2.getValue()).LIZLLL(), ((C899240Z9j) lazy2.getValue()).LIZJ(), ((C899240Z9j) lazy2.getValue()).LIZIZ(), true);
        }
    }

    public static void LIZ(int i, String str, Long l, final List list, boolean z) {
        long j;
        long jLongValue;
        if (str != null && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) String.valueOf(i), false, 2, (Object) null)) {
            return;
        }
        if (z) {
            j = LIZIZ;
        } else {
            j = LIZ;
        }
        if (l != null) {
            jLongValue = l.longValue() * 1000;
        } else {
            jLongValue = Long.MAX_VALUE;
        }
        if (j > 0 && System.currentTimeMillis() - j < jLongValue) {
            return;
        }
        if (z) {
            LIZIZ = System.currentTimeMillis();
        } else {
            LIZ = System.currentTimeMillis();
        }
        Single.just(0).observeOn(Schedulers.io()).subscribe(new AConsumerS108S0100000_21(new ALambdaS888S0100000_4(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.helper.imagex.preconnect.SearchImagePreConnectHelper$doPreConnectHost$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Object objCreateFailure;
                List<String> list2 = list;
                if (list2 != null) {
                    for (String url : list2) {
                        SearchImagePreConnectHelper$doPreConnectHost$1$1$1 searchImagePreConnectHelper$doPreConnectHost$1$1$1 = (SearchImagePreConnectHelper$doPreConnectHost$1$1$1) new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.helper.imagex.preconnect.SearchImagePreConnectHelper$doPreConnectHost$1$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                bool.booleanValue();
                                return Unit.INSTANCE;
                            }
                        };
                        Intrinsics.checkNotNullParameter(url, "url");
                        try {
                            TTNetInit.preconnectUrl(url);
                            if (searchImagePreConnectHelper$doPreConnectHost$1$1$1 != null) {
                                searchImagePreConnectHelper$doPreConnectHost$1$1$1.invoke(Boolean.TRUE);
                            }
                            objCreateFailure = 0;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pre15.sea393", "pre1con9ur", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            if (searchImagePreConnectHelper$doPreConnectHost$1$1$1 != null) {
                                searchImagePreConnectHelper$doPreConnectHost$1$1$1.invoke(Boolean.FALSE);
                            }
                            thM1869exceptionOrNullimpl.toString();
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, (Function0<Unit>) 253), 11), new AConsumerS108S0100000_21(AFLambdaS379S0000000_21.get$arr$(50), 11));
    }
}
