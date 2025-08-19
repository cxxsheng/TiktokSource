package com.ss.android.ugc.aweme.detail.ultra.component.arch;

import X.C03BA;
import X.C0LOB;
import X.C0M1U;
import X.C0YWG;
import X.InterfaceC549570LaC;
import X.InterfaceC551280Lcx;
import X.InterfaceC551290Lcy;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.analysis.Analysis;
import com.ss.android.ugc.aweme.analysis.AnalysisProvider;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MobComponent extends C0LOB implements AnalysisProvider, InterfaceC551280Lcx, InterfaceC551290Lcy {
    public final Lazy b = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 192));
    public boolean c;

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        return false;
    }

    @Override // X.InterfaceC551290Lcy
    public final void onDestroyView() {
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.analysis.AnalysisProvider
    public final Analysis getAnalysis() {
        Analysis analysis = new Analysis();
        analysis.setLabelName("others_homepage");
        return analysis;
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        AnalysisStayTimeFragmentComponent.IEvent iEventInvoke;
        if (LJIILL().getConfig().LIZLLL.LIZ) {
            this.c = true;
            this.b.getValue();
        }
        Function1<InterfaceC549570LaC, AnalysisStayTimeFragmentComponent.IEvent> function1 = LJIILL().getConfig().LIZLLL.LIZIZ;
        if (function1 != null && (iEventInvoke = function1.invoke(LJIILL())) != null) {
            this.c = true;
            AnalysisStayTimeFragmentComponent analysisStayTimeFragmentComponent = (AnalysisStayTimeFragmentComponent) this.b.getValue();
            if (analysisStayTimeFragmentComponent != null) {
                analysisStayTimeFragmentComponent.e = iEventInvoke;
            }
        }
        FragmentActivity context = LJIILL().getActivity();
        HashMap<String, String> logExtra = LJIILL().LJJIL().getLogExtra();
        Intrinsics.checkNotNullExpressionValue(logExtra, "getLogExtra(...)");
        Intrinsics.checkNotNullParameter(context, "context");
        C0YWG.LIZ(context).a.putAll(logExtra);
        ((ArrayList) ((C0M1U) ViewModelProviders.of(LJIILL().getActivity()).get(C0M1U.class)).a).add(new C03BA() { // from class: X.0LzX
            @Override // X.C03BA
            public final void LIZ(C03B7 trackParams, Aweme aweme, IFeedViewHolder videoViewHolder) {
                Intrinsics.checkNotNullParameter(trackParams, "trackParams");
                Intrinsics.checkNotNullParameter(videoViewHolder, "videoViewHolder");
                this.LIZ.LJIILL().getConfig().LIZLLL.LIZJ.invoke(this.LIZ.LJIILL(), trackParams, aweme, videoViewHolder);
            }
        });
    }

    @Override // X.InterfaceC551290Lcy
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.InterfaceC551290Lcy
    public final void setUserVisibleHint(boolean z) {
        AnalysisStayTimeFragmentComponent analysisStayTimeFragmentComponent;
        if (this.c && (analysisStayTimeFragmentComponent = (AnalysisStayTimeFragmentComponent) this.b.getValue()) != null) {
            analysisStayTimeFragmentComponent.LIZIZ(z);
        }
    }

    @Override // X.InterfaceC551290Lcy
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
