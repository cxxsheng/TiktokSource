package com.ss.android.ugc.aweme.commerce.sdk.anchor;

import X.C1013620cNJ;
import X.InterfaceC1013660cNN;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ECAnchorComponent extends AbsFeedComponent implements IRouteListener {
    public static WeakReference<InterfaceC1013660cNN> j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ECAnchorComponent";
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void onFailed(String tabId, String url, IRouteListener.FailType type) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECAnchorComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        LifecycleOwner viewLifecycleOwner;
        IHomePageRouteService iHomePageRouteServiceLJIIIIZZ = HomePageRouteServiceImpl.LJIIIIZZ();
        Fragment fragment = getFragment();
        if (fragment != null) {
            viewLifecycleOwner = fragment.getViewLifecycleOwner();
        } else {
            viewLifecycleOwner = null;
        }
        iHomePageRouteServiceLJIIIIZZ.LJFF(viewLifecycleOwner, this);
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void onSuccess(String tabId, IRouteListener.SuccessType type) {
        WeakReference<InterfaceC1013660cNN> weakReference;
        InterfaceC1013660cNN interfaceC1013660cNN;
        String aid;
        IHomePageRouteService iHomePageRouteServiceLJIIIIZZ;
        Bundle routeParams;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(tabId, "homepage_hot") && (weakReference = j) != null && (interfaceC1013660cNN = weakReference.get()) != null) {
            String awemeId = interfaceC1013660cNN.getAwemeId();
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(awemeId, aid) && (iHomePageRouteServiceLJIIIIZZ = HomePageRouteServiceImpl.LJIIIIZZ()) != null && (routeParams = iHomePageRouteServiceLJIIIIZZ.getRouteParams()) != null && Intrinsics.areEqual(routeParams.getString("call_commerce_anchor"), ProfileManager.VERSION)) {
                interfaceC1013660cNN.LIZJ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void Lx(Bundle bundle, String str, String str2) {
        C1013620cNJ.LIZ(str, str2, bundle);
    }
}
