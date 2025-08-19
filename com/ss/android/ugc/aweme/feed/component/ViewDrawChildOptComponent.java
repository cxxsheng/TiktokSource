package com.ss.android.ugc.aweme.feed.component;

import X.C2234581CRh;
import X.C285500B0v;
import X.InterfaceC1659530tB6;
import X.InterfaceC285470B0s;
import android.os.Bundle;
import android.view.View;
import com.bytedance.highperformanceview.hpview.HPFrameLayout;
import com.ss.android.ugc.aweme.ad.feed.VideoViewHolderRootView;
import com.ss.android.ugc.aweme.experiment.ViewDrawChildOptExp;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.ui.AwemeIntroInfoLayout;
import com.ss.android.ugc.aweme.view.CheckDrawChildRelativeLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ViewDrawChildOptComponent extends AbsFeedComponent {
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ViewDrawChildOptComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewDrawChildOptComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(328));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(327));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 297));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (!ViewDrawChildOptExp.LIZJ) {
            return;
        }
        if (ViewDrawChildOptExp.LJFF) {
            InterfaceC285470B0s interfaceC285470B0s = (InterfaceC285470B0s) this.l.getValue();
            C285500B0v.setHookDrawChild(interfaceC285470B0s);
            HPFrameLayout.setHookDrawChild(interfaceC285470B0s);
            C2234581CRh.setHookDrawChild(interfaceC285470B0s);
            InterfaceC285470B0s hookDrawChild = (InterfaceC285470B0s) this.j.getValue();
            Intrinsics.checkNotNullParameter(hookDrawChild, "hookDrawChild");
            AwemeIntroInfoLayout.f = hookDrawChild;
            CheckDrawChildRelativeLayout.a = hookDrawChild;
            VideoViewHolderRootView.j = hookDrawChild;
            return;
        }
        if (ViewDrawChildOptExp.LIZLLL) {
            InterfaceC285470B0s interfaceC285470B0s2 = (InterfaceC285470B0s) this.j.getValue();
            C285500B0v.setHookDrawChild(interfaceC285470B0s2);
            HPFrameLayout.setHookDrawChild(interfaceC285470B0s2);
            C2234581CRh.setHookDrawChild(interfaceC285470B0s2);
            InterfaceC285470B0s hookDrawChild2 = (InterfaceC285470B0s) this.j.getValue();
            Intrinsics.checkNotNullParameter(hookDrawChild2, "hookDrawChild");
            AwemeIntroInfoLayout.f = hookDrawChild2;
            CheckDrawChildRelativeLayout.a = hookDrawChild2;
            VideoViewHolderRootView.j = hookDrawChild2;
            return;
        }
        if (!ViewDrawChildOptExp.LJ) {
            return;
        }
        InterfaceC285470B0s interfaceC285470B0s3 = (InterfaceC285470B0s) this.k.getValue();
        C285500B0v.setHookDrawChild(interfaceC285470B0s3);
        HPFrameLayout.setHookDrawChild(interfaceC285470B0s3);
        C2234581CRh.setHookDrawChild(interfaceC285470B0s3);
    }
}
