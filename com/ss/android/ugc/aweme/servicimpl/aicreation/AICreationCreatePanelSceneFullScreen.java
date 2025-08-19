package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.C0GDR;
import X.C0GQU;
import X.C0GV2;
import X.C0GV9;
import X.C1369710lde;
import X.C1374850llw;
import X.C423380Gc9;
import X.InterfaceC744600T2p;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationComponent;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes2.dex */
public final class AICreationCreatePanelSceneFullScreen extends UIScene<C0GV9, C0GV2> {
    public final AICreationComponent a;
    public final C0GDR b;
    public final C0GQU c;
    public final LifecycleOwner d;
    public StyleTabLayout e;
    public final ArrayList<String> f;
    public ViewPager g;
    public final Lazy h;

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        super.onActivityCreated(bundle);
        View viewFindViewById = findViewById(R.id.back_btn);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS16S0200000_2(viewFindViewById, this, 997));
        }
        View viewRequireViewById = requireViewById(R.id.viewpager);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        ViewPager viewPager = (ViewPager) viewRequireViewById;
        this.g = viewPager;
        StyleTabLayout styleTabLayout = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        viewPager.setAdapter(new PagerAdapter() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelSceneFullScreen$initViewPager$1
            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return this.a.f.size();
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final CharSequence getPageTitle(int i) {
                return this.a.f.get(i);
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final boolean isViewFromObject(View view, Object object) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(object, "object");
                return Intrinsics.areEqual(view, object);
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final Object instantiateItem(ViewGroup container, int i) throws Throwable {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                Intrinsics.checkNotNullParameter(container, "container");
                if (i == 0) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) this.a.h.getValue(), R.layout.__res_0x7f0d02be, container, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    AICreationCreatePanelSceneFullScreen aICreationCreatePanelSceneFullScreen = this.a;
                    new C423380Gc9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, aICreationCreatePanelSceneFullScreen.a, aICreationCreatePanelSceneFullScreen.b, aICreationCreatePanelSceneFullScreen.c, new ALambdaS840S0100000_9(aICreationCreatePanelSceneFullScreen, 104));
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) this.a.h.getValue(), R.layout.__res_0x7f0d02bd, container, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    new AICreationCreatePanelCreateEffectHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a.getUiStates(), this.a.getUiActions(), this.a.d);
                }
                container.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        });
        View viewRequireViewById2 = requireViewById(R.id.vm7);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        StyleTabLayout styleTabLayout2 = (StyleTabLayout) viewRequireViewById2;
        this.e = styleTabLayout2;
        if (styleTabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            styleTabLayout2 = null;
        }
        ViewPager viewPager2 = this.g;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        styleTabLayout2.setupWithViewPager(viewPager2);
        StyleTabLayout styleTabLayout3 = this.e;
        if (styleTabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            styleTabLayout3 = null;
        }
        InterfaceC744600T2p interfaceC744600T2p = new InterfaceC744600T2p() { // from class: X.0GcB
            @Override // X.InterfaceC744600T2p
            public final void LIZIZ(C1374850llw c1374850llw) {
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZJ(C1374850llw c1374850llw) {
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZ(C1374850llw tab, boolean z) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(tab, "tab");
                ViewPager viewPager3 = this.LIZ.g;
                if (viewPager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager3 = null;
                }
                viewPager3.setCurrentItem(tab.LIZLLL, true);
            }
        };
        styleTabLayout3.getClass();
        styleTabLayout3.a = interfaceC744600T2p;
        StyleTabLayout styleTabLayout4 = this.e;
        if (styleTabLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            styleTabLayout4 = null;
        }
        styleTabLayout4.removeAllTabs();
        Iterator<String> it = this.f.iterator();
        int i = 0;
        while (it.hasNext()) {
            String next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = next;
            ViewPager viewPager3 = this.g;
            if (viewPager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager3 = null;
            }
            Context context = viewPager3.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1369710lde c1369710lde = new C1369710lde(context, 0);
            c1369710lde.setText(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1369710lde, new ACListenerS7S0101000_2(i, this, 47));
            StyleTabLayout styleTabLayout5 = this.e;
            if (styleTabLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                styleTabLayout5 = null;
            }
            StyleTabLayout styleTabLayout6 = this.e;
            if (styleTabLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                styleTabLayout6 = null;
            }
            C1374850llw c1374850llwNewTab = styleTabLayout6.newTab();
            c1374850llwNewTab.LJ = c1369710lde;
            c1374850llwNewTab.LIZJ();
            styleTabLayout5.addTab(c1374850llwNewTab);
            i = i2;
        }
        StyleTabLayout styleTabLayout7 = this.e;
        if (styleTabLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        } else {
            styleTabLayout = styleTabLayout7;
        }
        C1374850llw tabAt = styleTabLayout.getTabAt(1);
        if (tabAt != null) {
            tabAt.LIZIZ();
        }
        getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelSceneFullScreen$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C0GV9) obj).LJIIIZ);
            }
        }).observe(this, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 329));
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AIGCMobUtils.LJJJJLI(getUiStates().getState().LJFF.LIZIZ, getUiStates().getState().LJFF.LIZLLL, getUiStates().getState().LJFF.LIZJ, getUiStates().getState().LJFF.LJII, getUiStates().getState().LJFF.LJIIIIZZ, getUiStates().getState().LJFF.LJIIIZ, getUiStates().getState().LJFF.LJIIJ);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d02c2, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public AICreationCreatePanelSceneFullScreen(AICreationComponent aiCreationApi, C0GDR effectPlatform, C0GQU mob, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(aiCreationApi, "aiCreationApi");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(mob, "mob");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = aiCreationApi;
        this.b = effectPlatform;
        this.c = mob;
        this.d = lifecycleOwner;
        this.f = CollectionsKt__CollectionsKt.arrayListOf("历史创建", "创建AI效果");
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 105));
    }
}
