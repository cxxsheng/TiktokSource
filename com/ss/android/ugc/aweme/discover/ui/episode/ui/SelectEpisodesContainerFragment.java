package com.ss.android.ugc.aweme.discover.ui.episode.ui;

import X.C1217580hgH;
import X.C1217590hgI;
import X.C283620AxJ;
import X.InterfaceC1217560hgF;
import X.InterfaceC1217630hgM;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.model.EpisodeData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SelectEpisodesContainerFragment extends C1217580hgH implements InterfaceC1217560hgF, InterfaceC1217630hgM {
    public static int D;
    public int A;
    public boolean B;
    public final Function1<? super Integer, ? extends C1217580hgH> C = new ALambdaS910S0100000_26(this, 83);

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1217560hgF f9498t;
    public InterfaceC1217630hgM u;
    public int v;
    public C283620AxJ<C1217580hgH> w;
    public DmtTabLayout x;
    public ViewPager y;
    public View z;

    @Override // X.InterfaceC1217630hgM
    public final void f5() {
    }

    @Override // X.C1217580hgH, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/episode/ui/SelectEpisodesContainerFragment";
    }

    @Override // X.C1217580hgH, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SelectEpisodesContainerFragment";
    }

    static {
        new C1217590hgI();
        D = 50;
    }

    @Override // X.C1217580hgH, X.InterfaceC1217870hgk
    public final RecyclerView al() {
        C1217580hgH c1217580hgH;
        C283620AxJ<C1217580hgH> c283620AxJ = this.w;
        if (c283620AxJ != null && (c1217580hgH = (C1217580hgH) c283620AxJ.j) != null) {
            return c1217580hgH.al();
        }
        return null;
    }

    @Override // X.C1217580hgH, X.InterfaceC1217870hgk
    public final boolean ZK(MotionEvent ev) {
        int height;
        Intrinsics.checkNotNullParameter(ev, "ev");
        float y = ev.getY();
        DmtTabLayout dmtTabLayout = this.x;
        if (dmtTabLayout != null) {
            height = dmtTabLayout.getHeight();
        } else {
            height = 0;
        }
        if (y >= height) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1217560hgF
    public final void Sb(int i, EpisodeData episodeData) {
        Intrinsics.checkNotNullParameter(episodeData, "episodeData");
        InterfaceC1217560hgF interfaceC1217560hgF = this.f9498t;
        if (interfaceC1217560hgF != null) {
            interfaceC1217560hgF.Sb(i, episodeData);
        }
    }

    @Override // X.InterfaceC1217560hgF
    public final void h5(int i, EpisodeData episodeData) {
        Intrinsics.checkNotNullParameter(episodeData, "episodeData");
        InterfaceC1217560hgF interfaceC1217560hgF = this.f9498t;
        if (interfaceC1217560hgF != null) {
            interfaceC1217560hgF.h5(i, episodeData);
        }
    }

    @Override // X.C1217580hgH, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initPresenter();
        this.x = (DmtTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wn6);
        this.y = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.znt);
        this.z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._31__res_0x7f0ac2d0);
        int i2 = this.v;
        int i3 = D;
        int i4 = i2 / i3;
        if (i2 % i3 == 0) {
            i = 0;
        } else {
            i = 1;
        }
        this.A = i4 + i;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C283620AxJ<C1217580hgH> c283620AxJ = new C283620AxJ<>(childFragmentManager, context, this.A, this.v, this.C);
        this.w = c283620AxJ;
        ViewPager viewPager = this.y;
        if (viewPager != null) {
            viewPager.setAdapter(c283620AxJ);
        }
        ViewPager viewPager2 = this.y;
        if (viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(1);
        }
        ViewPager viewPager3 = this.y;
        if (viewPager3 != null) {
            viewPager3.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0hgK
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i5) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i5, float f, int i6) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i5) {
                    InterfaceC1217630hgM interfaceC1217630hgM = this.a.u;
                    if (interfaceC1217630hgM != null) {
                        interfaceC1217630hgM.f5();
                    }
                }
            });
        }
        DmtTabLayout dmtTabLayout = this.x;
        if (dmtTabLayout != null) {
            if (this.v <= D) {
                dmtTabLayout.setVisibility(8);
                Function1<? super Boolean, Unit> function1 = this.r;
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                }
                View view2 = this.z;
                if (view2 != null) {
                    view2.setVisibility(8);
                    return;
                }
                return;
            }
            dmtTabLayout.setVisibility(0);
            Function1<? super Boolean, Unit> function12 = this.r;
            if (function12 != null) {
                function12.invoke(Boolean.TRUE);
            }
            View view3 = this.z;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            dmtTabLayout.setCustomTabViewResId(R.layout.__res_0x7f0d2fcd);
            dmtTabLayout.setTabMode(0);
            dmtTabLayout.setAutoFillWhenScrollable(true);
            dmtTabLayout.LJIJJ(UnitUtils.dp2px(16.0d), UnitUtils.dp2px(16.0d));
            dmtTabLayout.setupWithViewPager(this.y);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ff4, viewGroup, false);
    }
}
