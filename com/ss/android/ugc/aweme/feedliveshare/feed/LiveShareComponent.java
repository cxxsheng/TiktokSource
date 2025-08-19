package com.ss.android.ugc.aweme.feedliveshare.feed;

import X.C1328480kZ9;
import X.C148R;
import X.C1654210t2W;
import X.C1669200tQh;
import X.C202565147s;
import X.InterfaceC1656260t5p;
import X.InterfaceC1659530tB6;
import X.InterfaceC1669210tQi;
import X.InterfaceC20107113f8;
import X.InterfaceC20107713fE;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LiveShareComponent extends AbsFeedComponent implements OnPreRenderListener {
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LiveShareComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZ(InterfaceC1656260t5p.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        Fragment fragment = getFragment();
        if (fragment != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(fragment);
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC20107113f8.class, (C202565147s) this.k.getValue());
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC20107713fE.class, (C1669200tQh) this.l.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
    public final void onPreRenderReady(String str) {
        C148R c148r;
        ActivityResultCaller fragment = getFragment();
        if ((fragment instanceof C148R) && (c148r = (C148R) fragment) != null) {
            c148r.onPreRenderReady(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LJ(InterfaceC1656260t5p.class, (C1654210t2W) this.j.getValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveShareComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 454));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(431));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 455));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment = getFragment();
        if (fragment != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(fragment);
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC20107113f8.class, (C202565147s) this.k.getValue());
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC20107713fE.class, (C1669200tQh) this.l.getValue());
        }
    }
}
