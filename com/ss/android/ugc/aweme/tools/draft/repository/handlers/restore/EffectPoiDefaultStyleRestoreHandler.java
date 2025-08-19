package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C2268221DjV;
import X.C426490GhA;
import X.C429090GlM;
import X.InterfaceC426510GhC;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class EffectPoiDefaultStyleRestoreHandler implements InterfaceC426510GhC {
    @Override // X.InterfaceC426510GhC
    public final void LIZJ() {
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZ(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return C429090GlM.LJII;
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZLLL(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(C426490GhA params, final Function1<? super Integer, Unit> progressCallback) throws Throwable {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        DraftMobUtils.LJIILIIL(params.LIZ, false, "EffectPoiDefaultStyle", null);
        Throwable thBlockingGet = Completable.create(new CompletableOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.EffectPoiDefaultStyleRestoreHandler$downloadResource$throwable$1
            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                Disposable disposableLJ = DraftRepositoryUtilsKt.LJ(progressCallback, 60L, 1.5d, new ALambdaS849S0100000_18(emitter, 378));
                C2268221DjV.LIZ().LJIIZILJ().ce().LIZIZ(C2268221DjV.LIZIZ());
                disposableLJ.dispose();
                emitter.onComplete();
            }
        }).blockingGet();
        if (thBlockingGet != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thBlockingGet);
        }
        DraftMobUtils.LJIILIIL(params.LIZ, true, "EffectPoiDefaultStyle", thBlockingGet);
        return C429090GlM.LJI;
    }
}
