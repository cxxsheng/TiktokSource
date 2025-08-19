package com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.favorite.fetcher;

import X.C0G7E;
import X.C413880G4p;
import X.InterfaceC406110FpO;
import Y.AObjectS149S0100000_9;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FavoriteStickerFetcher implements InterfaceC406110FpO {
    public final Lazy<C0G7E> LIZ;
    public Disposable LIZIZ;
    public BehaviorSubject<CategoryEffectModel> LIZJ;
    public final AObjectS149S0100000_9 LIZLLL;

    @Override // X.InterfaceC406110FpO
    public final void LIZ() {
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        if (this.LIZ.isInitialized()) {
            this.LIZ.getValue().LJIJJLI().e.removeObserver(this.LIZLLL);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FavoriteStickerFetcher(Lazy<? extends C0G7E> editor) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.LIZ = editor;
        BehaviorSubject<CategoryEffectModel> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LIZJ = behaviorSubjectCreate;
        this.LIZLLL = new AObjectS149S0100000_9(this, 20);
    }

    @Override // X.InterfaceC413460G2z
    public final Observable<CategoryEffectModel> LIZLLL(C413880G4p request) {
        Intrinsics.checkNotNullParameter(request, "request");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS534S0200000_9(this, request, 37));
        Observable<CategoryEffectModel> observableHide = this.LIZJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }
}
