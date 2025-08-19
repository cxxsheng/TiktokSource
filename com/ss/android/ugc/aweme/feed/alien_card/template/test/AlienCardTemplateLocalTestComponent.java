package com.ss.android.ugc.aweme.feed.alien_card.template.test;

import X.C03EO;
import X.C1226170hu8;
import X.C1226190huA;
import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AlienCardTemplateLocalTestComponent extends AbsFeedComponent {
    public C1226170hu8 j;
    public final Lazy k;
    public C1226190huA l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9791m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "AlienCardTemplateLocalTestComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        C1226170hu8 c1226170hu8 = this.j;
        if (c1226170hu8 != null) {
            c1226170hu8.LJFF(this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlienCardTemplateLocalTestComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(282));
        this.f9791m = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(feedContext, 189));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        PopupWindow popupWindow;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        C1226170hu8 c1226170hu8 = this.j;
        if (c1226170hu8 != null && (popupWindow = c1226170hu8.LIZIZ) != null && popupWindow.isShowing()) {
            PopupWindow popupWindow2 = c1226170hu8.LIZIZ;
            if (popupWindow2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow2);
            }
            c1226170hu8.LIZIZ = null;
            c1226170hu8.LIZJ = null;
            c1226170hu8.LIZLLL = null;
            c1226170hu8.LJ = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0192  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleResumeP(X.C1690660tzJ r15) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.alien_card.template.test.AlienCardTemplateLocalTestComponent.handleResumeP(X.0tzJ):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment;
        MutableLiveData<String> mutableLiveData;
        MutableLiveData<String> mutableLiveData2;
        MutableLiveData<String> mutableLiveData3;
        if (((Boolean) this.f9791m.getValue()).booleanValue() && (fragment = getFragment()) != null) {
            C1226190huA c1226190huA = (C1226190huA) ViewModelProviders.of(fragment).get(C1226190huA.class);
            this.l = c1226190huA;
            if (c1226190huA != null && (mutableLiveData3 = c1226190huA.a) != null) {
                mutableLiveData3.observe(fragment, new C03EO(new ALambdaS910S0100000_26(this, 116)));
            }
            C1226190huA c1226190huA2 = this.l;
            if (c1226190huA2 != null && (mutableLiveData2 = c1226190huA2.b) != null) {
                mutableLiveData2.observe(fragment, new C03EO(new ALambdaS910S0100000_26(this, 117)));
            }
            C1226190huA c1226190huA3 = this.l;
            if (c1226190huA3 != null && (mutableLiveData = c1226190huA3.c) != null) {
                mutableLiveData.observe(fragment, new C03EO(new ALambdaS910S0100000_26(this, 118)));
            }
        }
    }
}
