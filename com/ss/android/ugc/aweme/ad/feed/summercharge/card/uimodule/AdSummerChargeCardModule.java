package com.ss.android.ugc.aweme.ad.feed.summercharge.card.uimodule;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.ss.android.ugc.aweme.ad.feed.summercharge.card.presenter.AdSummerChargeCardPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AdSummerChargeCardModule extends QUIModule {
    public final Lazy a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AdSummerChargeCardModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AdSummerChargeCardPresenter();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdSummerChargeCardModule(ViewStub containerStub) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(containerStub, "containerStub");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(containerStub, 139));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = (View) this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(view, "<get-container>(...)");
        return view;
    }
}
