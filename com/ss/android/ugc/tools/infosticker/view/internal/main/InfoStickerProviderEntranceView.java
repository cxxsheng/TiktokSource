package com.ss.android.ugc.tools.infosticker.view.internal.main;

import X.InterfaceC1359470lN8;
import X.InterfaceC1363420lTV;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class InfoStickerProviderEntranceView {
    public final ViewGroup LIZ;
    public final Function0<InterfaceC1359470lN8<ProviderEffect>> LIZIZ;
    public final View LIZJ;
    public final PublishSubject<Boolean> LIZLLL;
    public final Lazy LJ;

    public final InterfaceC1359470lN8<ProviderEffect> LIZ() {
        return (InterfaceC1359470lN8) this.LJ.getValue();
    }

    public final Observable<Boolean> LIZIZ() {
        Observable<Boolean> observableHide = this.LIZLLL.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InfoStickerProviderEntranceView(ViewGroup contentView, Function0<? extends InterfaceC1359470lN8<ProviderEffect>> listViewProvider, View listViewContainer, Activity activity, String str, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(listViewProvider, "listViewProvider");
        Intrinsics.checkNotNullParameter(listViewContainer, "listViewContainer");
        this.LIZ = contentView;
        this.LIZIZ = listViewProvider;
        this.LIZJ = listViewContainer;
        Intrinsics.checkNotNullExpressionValue(PublishSubject.create(), "create(...)");
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZLLL = publishSubjectCreate;
        this.LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS860S0100000_29(this, 1268));
        new InterfaceC1363420lTV() { // from class: X.0lNT
            @Override // X.InterfaceC1363420lTV
            public final void keyBoardModify(int i) {
            }

            @Override // X.InterfaceC1363420lTV
            public final void keyBoardShow(int i) {
                this.a.LIZ().j1();
            }

            @Override // X.InterfaceC1363420lTV
            public final void keyBoardHide(int i) {
                this.a.LIZ().j1();
                this.a.getClass();
                Intrinsics.throwUninitializedPropertyAccessException("searchEditView");
                throw null;
            }
        };
        contentView.setVisibility(8);
    }
}
