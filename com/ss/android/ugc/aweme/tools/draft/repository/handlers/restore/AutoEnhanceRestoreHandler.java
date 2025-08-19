package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C0SDR;
import X.C426490GhA;
import X.C429090GlM;
import X.C765300TtN;
import X.InterfaceC426510GhC;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AutoEnhanceRestoreHandler implements InterfaceC426510GhC {
    public Disposable LIZ;

    @Override // X.InterfaceC426510GhC
    public final void LIZJ() {
        LJ();
    }

    public final void LJ() {
        Disposable disposable;
        Disposable disposable2 = this.LIZ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LIZ) != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZLLL(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZ(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C429090GlM c429090GlM = C429090GlM.LJI;
        C0SDR c0sdr = C0SDR.LIZ;
        if (!C0SDR.LJFF()) {
            return C429090GlM.LJII;
        }
        return c429090GlM;
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(final C426490GhA params, final Function1<? super Integer, Unit> progressCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        LJ();
        DraftMobUtils.LJIILIIL(params.LIZ, false, "AutoEnhance", null);
        C429090GlM c429090GlM = (C429090GlM) Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.AutoEnhanceRestoreHandler$downloadResource$result$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<C429090GlM> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                this.LIZ.LIZ = DraftRepositoryUtilsKt.LJ(progressCallback, 60L, 1.5d, new ALambdaS534S0200000_9((SingleEmitter) emitter, (SingleEmitter<C429090GlM>) params, (C426490GhA) 43));
                C765300TtN c765300TtN = new C765300TtN();
                c765300TtN.LIZIZ();
                final AutoEnhanceRestoreHandler autoEnhanceRestoreHandler = this.LIZ;
                c765300TtN.LIZ(new IFoundationAVService.IFetchResourcesListener() { // from class: X.0TWI
                    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService.IFetchResourcesListener
                    public final void onFailed(Exception e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        autoEnhanceRestoreHandler.LJ();
                        emitter.onSuccess(C423290Gc0.LIZ(-401, String.valueOf(e.getMessage())));
                    }

                    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService.IFetchResourcesListener
                    public final void onSuccess(String[] requirements) {
                        Intrinsics.checkNotNullParameter(requirements, "requirements");
                        List requirement = ArraysKt___ArraysKt.toList(requirements);
                        Intrinsics.checkNotNullParameter(requirement, "requirement");
                        ((ArrayList) C0TI9.LIZ).addAll(requirement);
                        autoEnhanceRestoreHandler.LJ();
                        emitter.onSuccess(C429090GlM.LJI);
                    }
                });
            }
        }).blockingGet();
        DraftMobUtils.LJIILIIL(params.LIZ, true, "AutoEnhance", null);
        Intrinsics.checkNotNull(c429090GlM);
        return c429090GlM;
    }
}
