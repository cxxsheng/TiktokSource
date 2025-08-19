package com.bytedance.ies.ugc.aweme.learning.feed.scrollplay;

import X.AbstractC20184113rY;
import X.InterfaceViewOnAttachStateChangeListenerC20176513qK;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public abstract class MediaPlayMob implements InterfaceViewOnAttachStateChangeListenerC20176513qK {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS320S0000000_22.get$arr$(588));

    public abstract boolean LIZIZ();

    public abstract void LIZJ();

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, X.InterfaceC20184713re
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, X.InterfaceC20184713re
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC20184713re
    public final View LJJLIIIJLLLLLLLZ() {
        return null;
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK
    public final boolean S3() {
        return true;
    }

    public abstract AbstractC20184113rY getDataProvider();

    public final Aweme LIZ() {
        return getDataProvider().LIZLLL;
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, X.InterfaceC20184713re
    public void releaseMedia() {
        getDataProvider().getClass();
        getDataProvider().getClass();
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK
    public final void yu() {
        if (LIZIZ()) {
            LIZJ();
        }
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }
}
