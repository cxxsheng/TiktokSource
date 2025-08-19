package com.ss.android.ugc.aweme.longvideoplus.ad.component;

import X.AnonymousClass1454;
import X.C1399350mPS;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.longvideoplus.settings.MLVideoMidAdsSetting;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MLVideoMidAdBusinessComponent extends AbsFeedComponent {
    public final Lazy j;
    public final Lazy k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MLVideoMidAdBusinessComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        if (!Intrinsics.areEqual(getEventType(), "homepage_hot")) {
            this.a.feedPlayerContext().removeObserverForever((C1399350mPS) this.k.getValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLVideoMidAdBusinessComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 335));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 466));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        if (Intrinsics.areEqual(getEventType(), "homepage_hot") && MLVideoMidAdsSetting.LIZ().LJII()) {
            Aweme item = this.a.feedDataContext().getItem(i + MLVideoMidAdsSetting.LIZ().LJIIIIZZ());
            if (item != null) {
                AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
                if (anonymousClass1454.LJIIJJI(item, getEventType()) && !anonymousClass1454.LJFF()) {
                    String eventType = this.a.getFeedParamP().getEventType();
                    String str = "";
                    if (eventType == null) {
                        eventType = "";
                    }
                    String previousPage = this.a.getFeedParamP().getPreviousPage();
                    if (previousPage != null) {
                        str = previousPage;
                    }
                    anonymousClass1454.LJ(item, eventType, str, (String) this.j.getValue(), false);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (!Intrinsics.areEqual(getEventType(), "homepage_hot")) {
            this.a.feedPlayerContext().observerForever((C1399350mPS) this.k.getValue());
        }
    }
}
