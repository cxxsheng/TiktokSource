package com.ss.android.ugc.aweme.feed.pioneer.component;

import X.C039G;
import X.C0O4K;
import X.C14GE;
import X.InterfaceC20205513v0;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes36.dex */
public final class FollowFeedPullToRefreshComponent extends AbsFollowPageComponent {
    public static final /* synthetic */ Collection d;

    static {
        ArrayList arrayList = new ArrayList(1);
        d = arrayList;
        arrayList.add(new C0O4K(101, 0, FollowPageState.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowFeedPullToRefreshComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i, Bundle bundle, C039G c039g) {
        InterfaceC20205513v0 interfaceC20205513v0;
        TextView titleView;
        InterfaceC20205513v0 interfaceC20205513v02;
        TextView textViewYF0;
        InterfaceC20205513v0 interfaceC20205513v03;
        DoubleColorBallAnimationView loadingView;
        InterfaceC20205513v0 interfaceC20205513v04;
        View viewH21;
        Fragment fragment;
        View view;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout;
        if (i == 101 && (interfaceC20205513v0 = (InterfaceC20205513v0) LJIIJ(InterfaceC20205513v0.class)) != null && (titleView = interfaceC20205513v0.getTitleView()) != null && (interfaceC20205513v02 = (InterfaceC20205513v0) LJIIJ(InterfaceC20205513v0.class)) != null && (textViewYF0 = interfaceC20205513v02.yF0()) != null && (interfaceC20205513v03 = (InterfaceC20205513v0) LJIIJ(InterfaceC20205513v0.class)) != null && (loadingView = interfaceC20205513v03.getLoadingView()) != null && (interfaceC20205513v04 = (InterfaceC20205513v0) LJIIJ(InterfaceC20205513v0.class)) != null && (viewH21 = interfaceC20205513v04.h21()) != null && (fragment = this.b) != null && (view = fragment.getView()) != null && (doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s73)) != null) {
            doubleBallSwipeRefreshLayout.setOnSwipeChangeListener(new C14GE(titleView, textViewYF0, loadingView, viewH21));
        }
    }
}
