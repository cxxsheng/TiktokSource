package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.component;

import X.C21629419e5;
import X.InterfaceC1659530tB6;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PerfomanceComponent extends AbsFeedComponent implements AmeSSActivity.IOnActivityResultListener {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PerfomanceComponent";
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity.IOnActivityResultListener
    public final void onActivityResult(int i, int i2, Intent intent) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent
    public void onInternalEvent(C21629419e5 c21629419e5) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent, X.InterfaceC2238708j8
    public /* bridge */ /* synthetic */ void onInternalEvent(Object obj) {
        onInternalEvent((C21629419e5) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerfomanceComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }
}
