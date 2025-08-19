package com.ss.android.ugc.aweme.c2recommend.component.feed;

import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class C2PreviewEntrancePlayerControllerComponent extends AbsFeedComponent {
    public final String j;
    public final Lazy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8829m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "C2PreviewEntrancePlayerControllerComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2PreviewEntrancePlayerControllerComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = "C2PreviewPlayerOpt";
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 114));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        LifecycleCoroutineScope lifecycleScope;
        Fragment fragment = getFragment();
        if (fragment != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) != null) {
            lifecycleScope.launchWhenCreated(new C2PreviewEntrancePlayerControllerComponent$observePreviewState$1(this, null));
        }
    }
}
