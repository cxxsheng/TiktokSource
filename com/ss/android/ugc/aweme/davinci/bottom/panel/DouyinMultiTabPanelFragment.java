package com.ss.android.ugc.aweme.davinci.bottom.panel;

import X.AnonymousClass0583;
import X.C0SOS;
import X.C723060SHt;
import X.C723210SIi;
import X.C724320SMp;
import X.C724710SOc;
import X.C724740SOf;
import X.C726140STp;
import X.InterfaceC2318311Fi6;
import X.InterfaceC726420SUr;
import Y.ACListenerS40S0100000_2;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinMultiTabPanelFragment;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.editor.base.EditorSDK;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import com.ss.ugc.android.editor.base.theme.resource.Position;
import com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public abstract class DouyinMultiTabPanelFragment<VM extends BaseEditorViewModel> extends DouyinResourcePanelFragment<VM> {
    public AnonymousClass0583 r;
    public final InterfaceC726420SUr w;
    public C724710SOc x;
    public boolean y;
    public int z;
    public Map<Integer, View> q = new LinkedHashMap();
    public final ArrayList<Fragment> s = new ArrayList<>();

    /* renamed from: t, reason: collision with root package name */
    public boolean f9298t = true;
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17((DouyinMultiTabPanelFragment) this, 44));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17((DouyinMultiTabPanelFragment) this, 43));

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final void PV() {
    }

    public abstract Fragment YV(C724320SMp c724320SMp);

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment
    public final int getContentViewLayoutId() {
        return R.layout.__res_0x7f0d01e9;
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/davinci/bottom/panel/DouyinMultiTabPanelFragment";
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DouyinMultiTabPanelFragment";
    }

    public abstract void onPageSelected(int i);

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public void _$_clearFindViewByIdCache() {
        this.q.clear();
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        InterfaceC726420SUr interfaceC726420SUr = this.w;
        if (interfaceC726420SUr != null) {
            interfaceC726420SUr.LJ(null);
        }
        this.x = null;
        super.onDestroy();
    }

    public DouyinMultiTabPanelFragment() {
        Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
        this.w = C723210SIi.LIZ().LIZ().LIZ;
        this.z = -1;
    }

    public final void VV() {
        String str;
        C0SOS c0sos = this.d;
        if (c0sos != null && this.w != null && (str = c0sos.LIZ) != null && !StringsKt__StringsKt.isBlank(str)) {
            if (Intrinsics.areEqual(str, "text")) {
                ArrayList arrayListLIZIZ = this.w.LIZIZ();
                hideLoadingView();
                WV(arrayListLIZIZ);
            } else {
                this.w.LJ(this.x);
                this.w.LJIIJ(str);
            }
        }
    }

    public final void hideLoadingView() {
        _$_findCachedViewById(R.id.pws).setVisibility(8);
        ((ImageView) _$_findCachedViewById(R.id.pwu)).setVisibility(8);
        _$_findCachedViewById(R.id.hu__res_0x7f0a369e).setVisibility(8);
        _$_findCachedViewById(R.id._4lz_res_0x7f0ac68a).setVisibility(0);
        AnonymousClass0583 anonymousClass0583 = this.r;
        if (anonymousClass0583 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resourceMultiTab");
            anonymousClass0583 = null;
        }
        anonymousClass0583.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment
    public View _$_findCachedViewById(int i) {
        if (this.q == null) {
            this.q = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.q.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.q.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void WV(final List<C724320SMp> list) throws Resources.NotFoundException {
        Function0<Unit> function0;
        C724740SOf c724740SOf;
        final C0SOS c0sos = this.d;
        if (c0sos != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                this.s.add(YV((C724320SMp) it.next()));
            }
            final FragmentActivity activity = getActivity();
            if (activity != null) {
                FragmentManager childFragmentManager = getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                C726140STp c726140STp = new C726140STp(childFragmentManager, activity, this.s, list);
                AnonymousClass0583 anonymousClass0583 = this.r;
                AnonymousClass0583 anonymousClass05832 = null;
                if (anonymousClass0583 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resourceMultiTab");
                    anonymousClass0583 = null;
                }
                anonymousClass0583.LIZIZ(c0sos.LIZIZ);
                AnonymousClass0583 anonymousClass05833 = this.r;
                if (anonymousClass05833 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resourceMultiTab");
                    anonymousClass05833 = null;
                }
                C0SOS c0sos2 = this.d;
                if (c0sos2 != null && (c724740SOf = c0sos2.LIZIZ) != null) {
                    function0 = c724740SOf.LJFF;
                } else {
                    function0 = null;
                }
                anonymousClass05833.setNullItemClick(function0);
                AnonymousClass0583 anonymousClass05834 = this.r;
                if (anonymousClass05834 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resourceMultiTab");
                } else {
                    anonymousClass05832 = anonymousClass05834;
                }
                final TabLayout tabLayout = anonymousClass05832.getTabLayout();
                if (tabLayout != null) {
                    tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener(this) { // from class: X.0SOb
                        public final /* synthetic */ DouyinMultiTabPanelFragment<VM> a;

                        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                        public final void onTabReselected(final TabLayout.Tab tab) {
                            String str;
                            if (tab != null) {
                                int position = tab.getPosition();
                                this.a.z = position;
                                List<C724320SMp> list2 = list;
                                FragmentActivity fragmentActivity = activity;
                                C0SOS c0sos3 = c0sos;
                                TabLayout tabLayout2 = tabLayout;
                                if (position >= 0 && position < list2.size() && (str = list2.get(position).LIZ) != null && !StringsKt__StringsKt.isBlank(str)) {
                                    final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, c0sos3.LIZIZ.LIZLLL);
                                    TimonTransmit.android_view_View_post(tabLayout2, new Runnable() { // from class: X.0O2m
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                            TextView textView;
                                            View customView = tab.getCustomView();
                                            if (customView != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.x_g_res_0x7f0a9eb0)) != null) {
                                                textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                                            }
                                            View customView2 = tab.getCustomView();
                                            if (customView2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView2, R.id._4ow_res_0x7f0ac6ff)) != null) {
                                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                                            }
                                        }
                                    });
                                }
                                this.a.XV(false);
                            }
                        }

                        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                        public final void onTabSelected(final TabLayout.Tab tab) {
                            String str;
                            if (tab != null) {
                                int position = tab.getPosition();
                                DouyinMultiTabPanelFragment<VM> douyinMultiTabPanelFragment = this.a;
                                douyinMultiTabPanelFragment.z = position;
                                List<C724320SMp> list2 = list;
                                FragmentActivity fragmentActivity = activity;
                                C0SOS c0sos3 = c0sos;
                                TabLayout tabLayout2 = tabLayout;
                                if (position >= 0 && position < list2.size() && (str = list2.get(position).LIZ) != null && !StringsKt__StringsKt.isBlank(str)) {
                                    final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, c0sos3.LIZIZ.LIZLLL);
                                    TimonTransmit.android_view_View_post(tabLayout2, new Runnable() { // from class: X.0O2n
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                            TextView textView;
                                            View customView = tab.getCustomView();
                                            if (customView != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.x_g_res_0x7f0a9eb0)) != null) {
                                                textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                                            }
                                            View customView2 = tab.getCustomView();
                                            if (customView2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView2, R.id._4ow_res_0x7f0ac6ff)) != null) {
                                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                                            }
                                        }
                                    });
                                    douyinMultiTabPanelFragment.onPageSelected(tab.getPosition());
                                    InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) douyinMultiTabPanelFragment.u.getValue();
                                    if (interfaceC744940T3x != null) {
                                        boolean z = douyinMultiTabPanelFragment.f9298t;
                                        String str2 = list2.get(position).LIZ;
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        AdvancedEditMobHelperKt.LJJIIZI(z, interfaceC744940T3x, str2, C711600Rox.LIZ((NLEEditorContext) douyinMultiTabPanelFragment.v.getValue()));
                                    }
                                }
                                this.a.f9298t = false;
                            }
                        }

                        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                        public final void onTabUnselected(TabLayout.Tab tab) {
                            TextView textView;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            if (tab != null) {
                                List<C724320SMp> list2 = list;
                                FragmentActivity fragmentActivity = activity;
                                C0SOS c0sos3 = c0sos;
                                String str = list2.get(tab.getPosition()).LIZ;
                                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                                    View customView = tab.getCustomView();
                                    if (customView != null) {
                                        textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.x_g_res_0x7f0a9eb0);
                                    } else {
                                        textView = null;
                                    }
                                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, c0sos3.LIZIZ.LIZJ);
                                    if (textView != null) {
                                        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                                    }
                                    View customView2 = tab.getCustomView();
                                    if (customView2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView2, R.id._4ow_res_0x7f0ac6ff)) != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
                                    }
                                }
                            }
                        }

                        {
                            this.a = this;
                        }
                    });
                    ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.v5t);
                    viewPager.setAdapter(c726140STp);
                    int i = 0;
                    if (!list.isEmpty()) {
                        C723060SHt c723060SHt = TransitionViewModel.Companion;
                        FragmentActivity fragmentActivityRequireActivity = requireActivity();
                        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                        c723060SHt.getClass();
                        String saveTab = C723060SHt.LIZ(fragmentActivityRequireActivity).getSaveTab();
                        int i2 = 0;
                        int i3 = 0;
                        for (Object obj : list) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            if (Intrinsics.areEqual(((C724320SMp) obj).LIZIZ, saveTab)) {
                                i2 = i3;
                            }
                            i3 = i4;
                        }
                        viewPager.setCurrentItem(i2);
                    }
                    tabLayout.setupWithViewPager(viewPager);
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        it2.next();
                        int i5 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        TabLayout.Tab tabAt = tabLayout.getTabAt(i);
                        if (tabAt != null) {
                            tabAt.setCustomView(c726140STp.LJJ(i, c0sos.LIZIZ.LIZJ));
                        }
                        i = i5;
                    }
                }
            }
        }
    }

    public final void XV(boolean z) {
        boolean z2;
        TabLayout.Tab tabAt;
        View customView;
        int i;
        C724740SOf c724740SOf;
        AnonymousClass0583 anonymousClass0583 = null;
        if (z) {
            AnonymousClass0583 anonymousClass05832 = this.r;
            if (anonymousClass05832 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resourceMultiTab");
                anonymousClass05832 = null;
            }
            ImageView nullButton = anonymousClass05832.getNullButton();
            if (nullButton != null) {
                nullButton.setImageResource(R.drawable.__res_0x7f080327);
            }
            AnonymousClass0583 anonymousClass05833 = this.r;
            if (anonymousClass05833 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resourceMultiTab");
            } else {
                anonymousClass0583 = anonymousClass05833;
            }
            TabLayout tabLayout = anonymousClass0583.getTabLayout();
            if (tabLayout != null && (tabAt = tabLayout.getTabAt(this.z)) != null && (customView = tabAt.getCustomView()) != null) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.x_g_res_0x7f0a9eb0);
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    C0SOS c0sos = this.d;
                    if (c0sos != null && (c724740SOf = c0sos.LIZIZ) != null) {
                        i = c724740SOf.LIZJ;
                    } else {
                        i = R.color.__res_0x7f0602e3;
                    }
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, i);
                    if (textView != null) {
                        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id._4ow_res_0x7f0ac6ff);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
                    }
                }
            }
            z2 = true;
        } else {
            AnonymousClass0583 anonymousClass05834 = this.r;
            if (anonymousClass05834 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resourceMultiTab");
            } else {
                anonymousClass0583 = anonymousClass05834;
            }
            ImageView nullButton2 = anonymousClass0583.getNullButton();
            if (nullButton2 != null) {
                nullButton2.setImageResource(R.drawable.__res_0x7f080328);
            }
            z2 = false;
        }
        this.y = z2;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0SOc] */
    @Override // com.ss.android.ugc.aweme.davinci.bottom.panel.DouyinResourcePanelFragment, com.ss.ugc.android.editor.components.base.resourcepanel.BaseResourcePanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C0SOS c0sos = this.d;
            if (c0sos != null) {
                this.r = new AnonymousClass0583(activity);
                AnonymousClass0583 anonymousClass0583 = null;
                if (c0sos.LIZIZ.LJ == Position.UP) {
                    ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id._4lz_res_0x7f0ac68a);
                    AnonymousClass0583 anonymousClass05832 = this.r;
                    if (anonymousClass05832 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("resourceMultiTab");
                    } else {
                        anonymousClass0583 = anonymousClass05832;
                    }
                    viewGroup.addView(anonymousClass0583, 0);
                } else {
                    ViewGroup viewGroup2 = (ViewGroup) _$_findCachedViewById(R.id._4lz_res_0x7f0ac68a);
                    AnonymousClass0583 anonymousClass05833 = this.r;
                    if (anonymousClass05833 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("resourceMultiTab");
                    } else {
                        anonymousClass0583 = anonymousClass05833;
                    }
                    viewGroup2.addView(anonymousClass0583, 1);
                }
                this.x = new InterfaceC2318311Fi6<C724320SMp>(this) { // from class: X.0SOc
                    public final /* synthetic */ DouyinMultiTabPanelFragment<VM> LIZ;

                    @Override // X.InterfaceC2318311Fi6
                    public final void onStart() {
                        final DouyinMultiTabPanelFragment<VM> douyinMultiTabPanelFragment = this.LIZ;
                        douyinMultiTabPanelFragment._$_findCachedViewById(R.id.pws).setVisibility(0);
                        douyinMultiTabPanelFragment._$_findCachedViewById(R.id.hu__res_0x7f0a369e).setVisibility(8);
                        douyinMultiTabPanelFragment._$_findCachedViewById(R.id._4lz_res_0x7f0ac68a).setVisibility(8);
                        AnonymousClass0583 anonymousClass05834 = douyinMultiTabPanelFragment.r;
                        if (anonymousClass05834 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("resourceMultiTab");
                            anonymousClass05834 = null;
                        }
                        anonymousClass05834.setVisibility(8);
                        ((ImageView) douyinMultiTabPanelFragment._$_findCachedViewById(R.id.pwu)).setVisibility(0);
                        LottieCompositionFactory.fromAsset(douyinMultiTabPanelFragment.getContext(), ThemeStore.LJIIIIZZ().LJ).addListener(new LottieListener() { // from class: X.0SOg
                            @Override // com.airbnb.lottie.LottieListener
                            public final void onResult(Object obj) {
                                LottieComposition lottieComposition = (LottieComposition) obj;
                                LottieAnimationView lottieAnimationView = (LottieAnimationView) douyinMultiTabPanelFragment._$_findCachedViewById(R.id.pwu);
                                if (lottieAnimationView != null) {
                                    lottieAnimationView.setComposition(lottieComposition);
                                }
                                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) douyinMultiTabPanelFragment._$_findCachedViewById(R.id.pwu);
                                if (lottieAnimationView2 != null) {
                                    lottieAnimationView2.playAnimation();
                                }
                            }
                        });
                        this.LIZ.IV();
                    }

                    {
                        this.LIZ = this;
                    }

                    @Override // X.InterfaceC2318311Fi6
                    public final void onSuccess(List<? extends C724320SMp> dataList) throws Resources.NotFoundException {
                        Intrinsics.checkNotNullParameter(dataList, "dataList");
                        this.LIZ.hideLoadingView();
                        View view_$_findCachedViewById = this.LIZ._$_findCachedViewById(R.id.a19);
                        if (view_$_findCachedViewById != null) {
                            view_$_findCachedViewById.setVisibility(0);
                        }
                        this.LIZ.WV(dataList);
                    }

                    @Override // X.InterfaceC2318311Fi6
                    public final void LIZ(C0SV4 exceptionResult) {
                        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                        this.LIZ.IV();
                        this.LIZ.hideLoadingView();
                        DouyinMultiTabPanelFragment<VM> douyinMultiTabPanelFragment = this.LIZ;
                        douyinMultiTabPanelFragment._$_findCachedViewById(R.id.pws).setVisibility(8);
                        douyinMultiTabPanelFragment._$_findCachedViewById(R.id.hu__res_0x7f0a369e).setVisibility(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(douyinMultiTabPanelFragment._$_findCachedViewById(R.id.hu__res_0x7f0a369e), new ACListenerS40S0100000_2(douyinMultiTabPanelFragment, 1827));
                        douyinMultiTabPanelFragment._$_findCachedViewById(R.id._4lz_res_0x7f0ac68a).setVisibility(8);
                        AnonymousClass0583 anonymousClass05834 = douyinMultiTabPanelFragment.r;
                        if (anonymousClass05834 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("resourceMultiTab");
                            anonymousClass05834 = null;
                        }
                        anonymousClass05834.setVisibility(8);
                        String string = this.LIZ.getString(R.string.__res_0x7f11037c);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        C0SU7.LIZJ(string);
                    }
                };
                VV();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.hu__res_0x7f0a369e), new ACListenerS40S0100000_2(this, 1826));
        }
    }
}
