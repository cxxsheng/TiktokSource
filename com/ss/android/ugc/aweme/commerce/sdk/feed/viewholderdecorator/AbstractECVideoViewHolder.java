package com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator;

import X.C0UZ6;
import X.InterfaceC1668770tQ0;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class AbstractECVideoViewHolder implements InterfaceC1668770tQ0 {
    public Function1<? super Boolean, Unit> LIZ = AFLambdaS382S0000000_24.get$arr$(68);

    @Override // X.InterfaceC1668770tQ0
    public void LIZIZ(float f) {
    }

    @Override // X.InterfaceC1668770tQ0
    public void LIZJ(int i, Aweme aweme) {
    }

    @Override // X.InterfaceC1668770tQ0
    public void LJ(int i) {
    }

    @Override // X.InterfaceC1668770tQ0
    public void LJFF() {
    }

    @Override // X.InterfaceC1668770tQ0
    public void LJI() {
    }

    @Override // X.InterfaceC1668770tQ0
    public void doAdaptation() {
    }

    @Override // X.InterfaceC1668770tQ0
    public void enterDislikeMode(boolean z) {
    }

    @Override // X.InterfaceC1668770tQ0
    public void onViewHolderUnSelected() {
    }

    @Override // X.InterfaceC1668770tQ0
    public void openCleanMode(boolean z) {
    }

    @Override // X.InterfaceC1668770tQ0
    public final void LIZLLL(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
    }

    @Override // X.InterfaceC1668770tQ0
    public void LJIIIIZZ(View view, C0UZ6 feedStarAtlasVisible) {
        Intrinsics.checkNotNullParameter(feedStarAtlasVisible, "feedStarAtlasVisible");
    }
}
