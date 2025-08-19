package com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.recently.fetcher;

import X.C413880G4p;
import X.InterfaceC406160FpT;
import X.InterfaceC414400G6p;
import Y.AObjectS149S0100000_9;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SlidePanelRecentlyUsedFetcher implements InterfaceC406160FpT {
    public final Lazy<InterfaceC414400G6p> LIZ;
    public final List<String> LIZIZ;
    public Disposable LIZJ;
    public BehaviorSubject<CategoryEffectModel> LIZLLL;
    public final AObjectS149S0100000_9 LJ;

    @Override // X.InterfaceC406160FpT
    public final void LIZ() {
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZ.isInitialized();
    }

    @Override // X.InterfaceC413460G2z
    public final Observable<CategoryEffectModel> LIZLLL(C413880G4p request) {
        Intrinsics.checkNotNullParameter(request, "request");
        List<String> list = this.LIZIZ;
        if (list != null && !list.isEmpty()) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS534S0200000_9(this, request, 38));
            Observable<CategoryEffectModel> observableHide = this.LIZLLL.hide();
            Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
            return observableHide;
        }
        Observable<CategoryEffectModel> observableCache = this.LIZLLL.cache();
        Intrinsics.checkNotNullExpressionValue(observableCache, "cache(...)");
        return observableCache;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SlidePanelRecentlyUsedFetcher(Lazy<? extends InterfaceC414400G6p> editor, List<String> recentlyUsedEffectList) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(recentlyUsedEffectList, "recentlyUsedEffectList");
        this.LIZ = editor;
        this.LIZIZ = recentlyUsedEffectList;
        BehaviorSubject<CategoryEffectModel> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LIZLLL = behaviorSubjectCreate;
        this.LJ = new AObjectS149S0100000_9(this, 21);
    }
}
