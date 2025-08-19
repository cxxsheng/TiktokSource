package com.bytedance.ies.ugc.aweme.commercialize.splash.component;

import X.C039G;
import X.C03HC;
import X.C0O4K;
import X.C849503Dm;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledFrameLayout;
import com.ss.android.ugc.aweme.services.HomePageUIService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS917S0100000_33;

/* loaded from: classes12.dex */
public final class MFPageChangeComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public VisibilityControlledFrameLayout a;

    static {
        ArrayList arrayList = new ArrayList(2);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFPageChangeComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        VisibilityControlledFrameLayout visibilityControlledFrameLayout;
        View view;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            Fragment fragment = getFragment();
            if (fragment != null) {
                Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                C03HC.LIZ().LIZIZ.observe(fragment, new C849503Dm(new ALambdaS917S0100000_33(this, 24)), false);
                return;
            }
            return;
        }
        if (i == 102) {
            Fragment fragment2 = getFragment();
            if (fragment2 != null && (view = fragment2.getView()) != null) {
                visibilityControlledFrameLayout = (VisibilityControlledFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, HomePageUIService.INSTANCE.getTitleBarContainerResId());
            } else {
                visibilityControlledFrameLayout = null;
            }
            this.a = visibilityControlledFrameLayout;
        }
    }
}
