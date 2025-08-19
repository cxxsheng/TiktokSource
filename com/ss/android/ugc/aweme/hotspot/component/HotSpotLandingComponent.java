package com.ss.android.ugc.aweme.hotspot.component;

import X.C039G;
import X.C0O4K;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotXTabExtensionsFactory;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class HotSpotLandingComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(642));

    static {
        ArrayList arrayList = new ArrayList(1);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE_VIEW, false, "onCreateView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "HotSpotLandingComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        final HotSpotXTabExtensionsFactory hotSpotXTabExtensionsFactory;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            FullFeedExtensionsFactory fullFeedExtensionsFactory = (FullFeedExtensionsFactory) this.a.getValue();
            if ((fullFeedExtensionsFactory instanceof HotSpotXTabExtensionsFactory) && (hotSpotXTabExtensionsFactory = (HotSpotXTabExtensionsFactory) fullFeedExtensionsFactory) != null) {
                hotSpotXTabExtensionsFactory.c.addRouteListener(new IRouteListener() { // from class: X.1B1R
                    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
                    public final void onFailed(String tabId, String url, IRouteListener.FailType type) {
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(type, "type");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
                    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onSuccess(java.lang.String r10, com.ss.android.ugc.aweme.homepage.land.router.IRouteListener.SuccessType r11) {
                        /*
                            Method dump skipped, instructions count: 342
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1B1R.onSuccess(java.lang.String, com.ss.android.ugc.aweme.homepage.land.router.IRouteListener$SuccessType):void");
                    }

                    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
                    public final void Lx(Bundle bundle2, String str, String str2) {
                        C1013620cNJ.LIZ(str, str2, bundle2);
                    }
                });
            }
        }
    }
}
