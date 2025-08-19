package com.ss.android.ugc.aweme.friends.friendlist.v2;

import X.AnonymousClass1137;
import X.C19362310iI;
import X.C1DCZ;
import X.InterfaceC381930ErU;
import Y.AConsumerS125S0100000_38;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.friends.friendlist.repository.FriendListRepository;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS105S0110000_38;
import kotlin.jvm.internal.ALambdaS59S1000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FriendListDataLayer implements InterfaceC381930ErU {
    public static final FriendListDataLayer LIZ = new FriendListDataLayer();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(332));

    @Override // X.InterfaceC381930ErU
    public final void LIZIZ() {
        File fileLIZJ = FriendListFileCache.LIZJ();
        if (fileLIZJ != null && fileLIZJ.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZJ);
        }
    }

    @Override // X.InterfaceC381930ErU
    public final List<String> LIZLLL() {
        Object objCreateFailure;
        try {
            objCreateFailure = FriendListFileCache.LIZLLL();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fri.fri3.v2.fri14", "gfri1idlibaff", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        List<String> list = (List) objCreateFailure;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // X.InterfaceC381930ErU
    public final boolean LIZ(String str) {
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            return C1DCZ.LIZIZ.LIZ().LIZIZ("default", str);
        }
        return C1DCZ.LIZIZ.LIZ().LIZ(str);
    }

    @Override // X.InterfaceC381930ErU
    public final Observable LIZJ(boolean z, AnonymousClass1137 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String curUserId = AccountProxyService.userService().getCurUserId();
        LIZIZ.getValue().getClass();
        Observable observableDoOnNext = FriendListRepository.LJJ(request).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS59S1000000_8(curUserId, 2), 88)).doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS105S0110000_38(z, request, 5), 88));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }
}
