package com.ss.android.ugc.gamora.recorder.aicreation;

import X.C0GR3;
import X.C0GRN;
import X.C0GRO;
import X.C0GWI;
import X.C0GWP;
import X.C0GX3;
import X.C2235351CUg;
import X.C420150GSs;
import X.C423540GcP;
import X.C423810Gcq;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC420160GSt;
import X.InterfaceC680210QfQ;
import X.InterfaceC688550Qss;
import X.InterfaceC744600T2p;
import Y.ACListenerS22S0200000_9;
import Y.ACListenerS40S0100000_2;
import android.content.ComponentCallbacks2;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.property.AICreationAddEnable;
import com.ss.android.ugc.aweme.rv.CategoryPagerAdapter;
import com.ss.android.ugc.aweme.rv.IRVFetcher;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.aicreation.AICategory;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationScene;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS1S4000000_9;
import kotlin.jvm.internal.ALambdaS21S2000000_9;
import kotlin.jvm.internal.ALambdaS2S3000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public final class AICreationScene extends UIScene<C420150GSs, C0GRN> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final InterfaceC420160GSt a;
    public final ObjectContainer b;
    public final IRVFetcher<AICategory, C0GWP> c;
    public ViewPager d;
    public StyleTabLayout e;
    public TextView f;
    public DmtStatusView g;
    public final C680150QfK h;
    public boolean i;
    public boolean j;
    public final List<String> k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13959m;
    public final Lazy n;
    public final C0GRO o;
    public final Lazy p;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TabDataStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TabDataStatus[] $VALUES;
        public static final TabDataStatus FAILURE;
        public static final TabDataStatus LOADING;
        public static final TabDataStatus SUCCESS;

        public static EnumEntries<TabDataStatus> getEntries() {
            return $ENTRIES;
        }

        public static TabDataStatus[] values() {
            return (TabDataStatus[]) $VALUES.clone();
        }

        static {
            TabDataStatus tabDataStatus = new TabDataStatus("LOADING", 0);
            LOADING = tabDataStatus;
            TabDataStatus tabDataStatus2 = new TabDataStatus("SUCCESS", 1);
            SUCCESS = tabDataStatus2;
            TabDataStatus tabDataStatus3 = new TabDataStatus("FAILURE", 2);
            FAILURE = tabDataStatus3;
            TabDataStatus[] tabDataStatusArr = {tabDataStatus, tabDataStatus2, tabDataStatus3};
            $VALUES = tabDataStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tabDataStatusArr);
        }

        public static TabDataStatus valueOf(String str) {
            return (TabDataStatus) Enum.valueOf(TabDataStatus.class, str);
        }

        public TabDataStatus(String str, int i) {
        }
    }

    public final CategoryPagerAdapter<AICategory, C423540GcP> LLJJIJIIJIL() {
        return (CategoryPagerAdapter) this.f13959m.getValue();
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.h.getValue(this, q[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AICreationScene.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        q = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        AICategory aICategory;
        C423540GcP c423540GcP;
        super.onStop();
        List<AICategory> second = getUiStates().getState().LIZIZ.getSecond();
        String mobName = null;
        if (second != null) {
            StyleTabLayout styleTabLayout = this.e;
            if (styleTabLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                styleTabLayout = null;
            }
            aICategory = (AICategory) CollectionsKt___CollectionsKt.getOrNull(second, styleTabLayout.getSelectedTabPosition());
        } else {
            aICategory = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop: category = ");
        if (aICategory != null) {
            mobName = aICategory.getMobName();
        }
        sb.append(mobName);
        StringBuilderCache.release(sb);
        if (aICategory != null && (c423540GcP = (C423540GcP) LLJJIJIIJIL().getHolderMap().get(aICategory)) != null) {
            c423540GcP.clearShownCards();
        }
        Iterator it = LLJJIJIIJIL().getHolderMap().entrySet().iterator();
        while (it.hasNext()) {
            ((C423540GcP) ((Map.Entry) it.next()).getValue()).tryStopCoverAnimation();
        }
    }

    @Override // com.bytedance.als.ui.UIScene, com.bytedance.scene.Scene
    public final void onResume() {
        AICategory aICategory;
        String mobName;
        C423540GcP c423540GcP;
        super.onResume();
        CreativeMonitorExperiment.LJII("enter_aigc_create_page", new ALambdaS2S3000000_9(getShortVideoContext().getEditReportModel().getShootEnterFrom(), getShortVideoContext().getEditReportModel().getShootWay(), getShortVideoContext().F, 9));
        if (this.i && !this.j) {
            List<AICategory> second = getUiStates().getState().LIZIZ.getSecond();
            String mobName2 = null;
            if (second != null) {
                StyleTabLayout styleTabLayout = this.e;
                if (styleTabLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    styleTabLayout = null;
                }
                aICategory = (AICategory) CollectionsKt___CollectionsKt.getOrNull(second, styleTabLayout.getSelectedTabPosition());
            } else {
                aICategory = null;
            }
            String shootEnterFrom = getShortVideoContext().getEditReportModel().getShootEnterFrom();
            String shootWay = getShortVideoContext().getEditReportModel().getShootWay();
            String str = getShortVideoContext().F;
            if (aICategory != null) {
                mobName = aICategory.getMobName();
            } else {
                mobName = null;
            }
            CreativeMonitorExperiment.LJII("enter_aigc_create_tab", new ALambdaS1S4000000_9(shootEnterFrom, shootWay, str, mobName, 12));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onResume: category = ");
            if (aICategory != null) {
                mobName2 = aICategory.getMobName();
            }
            sb.append(mobName2);
            StringBuilderCache.release(sb);
            if (aICategory != null && (c423540GcP = (C423540GcP) LLJJIJIIJIL().getHolderMap().get(aICategory)) != null) {
                c423540GcP.triggerMob();
            }
        }
        if (this.j) {
            this.j = false;
        }
        Iterator it = LLJJIJIIJIL().getHolderMap().entrySet().iterator();
        while (it.hasNext()) {
            ((C423540GcP) ((Map.Entry) it.next()).getValue()).tryStartCoverAnimation();
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        C0GX3 c0gx3;
        C0GX3 c0gx32;
        super.onActivityCreated(bundle);
        if (requireActivity() instanceof C0GX3) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            if ((componentCallbacks2RequireActivity instanceof C0GX3) && (c0gx32 = (C0GX3) componentCallbacks2RequireActivity) != null) {
                c0gx32.LJJLIL(this.o);
                return;
            }
            return;
        }
        Object objLJII = this.b.LJII(null, InterfaceC688550Qss.class);
        if (!(objLJII instanceof C0GX3) || (c0gx3 = (C0GX3) objLJII) == null) {
            return;
        }
        c0gx3.LJJLIL(this.o);
    }

    public final void LLJJIJIL(boolean z) {
        DmtStatusView dmtStatusView = null;
        if (z) {
            StyleTabLayout styleTabLayout = this.e;
            if (styleTabLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                styleTabLayout = null;
            }
            styleTabLayout.setVisibility(8);
            ViewPager viewPager = this.d;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager = null;
            }
            viewPager.setVisibility(8);
            DmtStatusView dmtStatusView2 = this.g;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView2;
            }
            dmtStatusView.showLoading();
            return;
        }
        StyleTabLayout styleTabLayout2 = this.e;
        if (styleTabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            styleTabLayout2 = null;
        }
        styleTabLayout2.setVisibility(0);
        ViewPager viewPager2 = this.d;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        viewPager2.setVisibility(0);
        DmtStatusView dmtStatusView3 = this.g;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView = dmtStatusView3;
        }
        dmtStatusView.reset(true);
    }

    public final void LLJJJ(boolean z) {
        DmtStatusView dmtStatusView = null;
        if (z) {
            StyleTabLayout styleTabLayout = this.e;
            if (styleTabLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                styleTabLayout = null;
            }
            styleTabLayout.setVisibility(8);
            ViewPager viewPager = this.d;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager = null;
            }
            viewPager.setVisibility(8);
            DmtStatusView dmtStatusView2 = this.g;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView2 = null;
            }
            dmtStatusView2.reset(false);
            DmtStatusView dmtStatusView3 = this.g;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView3;
            }
            dmtStatusView.showError(true);
            return;
        }
        StyleTabLayout styleTabLayout2 = this.e;
        if (styleTabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            styleTabLayout2 = null;
        }
        styleTabLayout2.setVisibility(0);
        ViewPager viewPager2 = this.d;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        viewPager2.setVisibility(0);
        DmtStatusView dmtStatusView4 = this.g;
        if (dmtStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView = dmtStatusView4;
        }
        dmtStatusView.reset(true);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        CreativeMonitorExperiment.LJII("enter_aigc_create_page_duration", new ALambdaS21S2000000_9(getShortVideoContext().getEditReportModel().getShootEnterFrom(), getShortVideoContext().getEditReportModel().getShootWay(), 30));
        View viewRequireViewById = requireViewById(R.id.viewpager);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        ViewPager viewPager = (ViewPager) viewRequireViewById;
        this.d = viewPager;
        StyleTabLayout styleTabLayout = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        viewPager.setAdapter(LLJJIJIIJIL());
        View viewRequireViewById2 = requireViewById(R.id.vm7);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.e = (StyleTabLayout) viewRequireViewById2;
        ViewPager viewPager2 = this.d;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        final StyleTabLayout styleTabLayout2 = this.e;
        if (styleTabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            styleTabLayout2 = null;
        }
        viewPager2.addOnPageChangeListener(new C2235351CUg(styleTabLayout2) { // from class: X.0GcK
            @Override // X.C2235351CUg, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                AICategory aICategory;
                final AICategory.Server server;
                String key;
                super.onPageSelected(i);
                List<AICategory> second = this.h.getUiStates().getState().LIZIZ.getSecond();
                ViewPager viewPager3 = null;
                if (second != null) {
                    aICategory = (AICategory) CollectionsKt___CollectionsKt.getOrNull(second, i);
                } else {
                    aICategory = null;
                }
                if (aICategory instanceof AICategory.Server) {
                    server = (AICategory.Server) aICategory;
                } else {
                    server = null;
                }
                if (!this.h.j) {
                    if (server != null) {
                        key = server.getKey();
                    } else {
                        key = null;
                    }
                    AICreationEffectDownloader.LIZ.getClass();
                    if (Intrinsics.areEqual(key, AICreationEffectDownloader.LIZJ)) {
                        this.h.getUiActions().LIZJ.invoke();
                    }
                }
                if (server != null && server.getMobName() != null) {
                    if (!((ArrayList) this.h.k).contains(server.getMobName())) {
                        ViewPager viewPager4 = this.h.d;
                        if (viewPager4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                        } else {
                            viewPager3 = viewPager4;
                        }
                        final AICreationScene aICreationScene = this.h;
                        TimonTransmit.android_view_View_postDelayed(viewPager3, new Runnable() { // from class: X.0GcM
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                RecyclerView recyclerView;
                                final C423540GcP c423540GcP = (C423540GcP) aICreationScene.LLJJIJIIJIL().getHolderMap().get(server);
                                if (c423540GcP != null && (recyclerView = c423540GcP.LJFF) != null) {
                                    final AICreationScene aICreationScene2 = aICreationScene;
                                    final AICategory.Server server2 = server;
                                    TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0GcN
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            c423540GcP.triggerMob();
                                            ((ArrayList) aICreationScene2.k).add(server2.getMobName());
                                        }
                                    }, 300L);
                                }
                            }
                        }, 300L);
                    }
                }
            }
        });
        View viewRequireViewById3 = requireViewById(R.id.anp);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById3, new ACListenerS40S0100000_2(this, 4437));
        View viewRequireViewById4 = requireViewById(R.id._32_res_0x7f0a0505);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.f = (TextView) viewRequireViewById4;
        if (AICreationAddEnable.LIZ()) {
            TextView textView = this.f;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addAiView");
                textView = null;
            }
            textView.setVisibility(0);
            TextView textView2 = this.f;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addAiView");
                textView2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS22S0200000_9(textView2, this, 33));
        } else {
            TextView textView3 = this.f;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addAiView");
                textView3 = null;
            }
            textView3.setVisibility(4);
            TextView textView4 = this.f;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addAiView");
                textView4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, null);
        }
        View viewRequireViewById5 = requireViewById(R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.g = (DmtStatusView) viewRequireViewById5;
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        builder.LIZLLL(R.drawable.__res_0x7f0840ac);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 4436));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView dmtStatusView = this.g;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        StyleTabLayout styleTabLayout3 = this.e;
        if (styleTabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            styleTabLayout3 = null;
        }
        ViewPager viewPager3 = this.d;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager3 = null;
        }
        styleTabLayout3.setupWithViewPager(viewPager3);
        StyleTabLayout styleTabLayout4 = this.e;
        if (styleTabLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        } else {
            styleTabLayout = styleTabLayout4;
        }
        InterfaceC744600T2p interfaceC744600T2p = new InterfaceC744600T2p() { // from class: X.0GcJ
            @Override // X.InterfaceC744600T2p
            public final void LIZIZ(C1374850llw tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZJ(C1374850llw tab) {
                TextView textView5;
                Intrinsics.checkNotNullParameter(tab, "tab");
                C2235331CUe c2235331CUe = tab.LJII;
                if (c2235331CUe != null && (textView5 = c2235331CUe.getTextView()) != null) {
                    C0X0R.LJFF(textView5, "PingFangSC-Medium");
                }
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZ(C1374850llw tab, boolean z) throws Resources.NotFoundException {
                AICategory aICategory;
                Intrinsics.checkNotNullParameter(tab, "tab");
                ViewPager viewPager4 = this.LIZ.d;
                String mobName = null;
                if (viewPager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager4 = null;
                }
                viewPager4.setCurrentItem(tab.LIZLLL, true);
                AICreationScene aICreationScene = this.LIZ;
                if (aICreationScene.i) {
                    String shootEnterFrom = aICreationScene.getShortVideoContext().getEditReportModel().getShootEnterFrom();
                    String shootWay = this.LIZ.getShortVideoContext().getEditReportModel().getShootWay();
                    String str = this.LIZ.getShortVideoContext().F;
                    List<AICategory> second = this.LIZ.getUiStates().getState().LIZIZ.getSecond();
                    if (second != null && (aICategory = (AICategory) CollectionsKt___CollectionsKt.getOrNull(second, tab.LIZLLL)) != null) {
                        mobName = aICategory.getMobName();
                    }
                    CreativeMonitorExperiment.LJII("enter_aigc_create_tab", new ALambdaS1S4000000_9(shootEnterFrom, shootWay, str, mobName, 12));
                }
            }
        };
        styleTabLayout.getClass();
        styleTabLayout.a = interfaceC744600T2p;
        getUiActions().LIZIZ.invoke();
        LLJJIJIL(true);
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AICreationScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C420150GSs) obj).LIZ);
            }
        }), new ALambdaS893S0100000_9(this, 1091));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AICreationScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C420150GSs) obj).LIZIZ;
            }
        }), new ALambdaS893S0100000_9(this, 1092));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AICreationScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C420150GSs) obj).LIZJ;
            }
        }), new ALambdaS893S0100000_9(this, 1093));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AICreationScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C420150GSs) obj).LIZLLL;
            }
        }), new ALambdaS893S0100000_9(this, 1094));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AICreationScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C420150GSs) obj).LJ;
            }
        }), new ALambdaS893S0100000_9(this, 1090));
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d02c6, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0GRO] */
    public AICreationScene(AICreationComponent aiCreationActionListener, ObjectContainer diContainer, C0GWI fetcher) {
        Intrinsics.checkNotNullParameter(aiCreationActionListener, "aiCreationActionListener");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        this.a = aiCreationActionListener;
        this.b = diContainer;
        this.c = fetcher;
        C423810Gcq.LIZ(33.0d);
        this.h = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.j = true;
        this.k = new ArrayList();
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 522));
        this.f13959m = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 521));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 523));
        this.o = new C0GR3() { // from class: X.0GRO
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4 && this.a.isVisible()) {
                    this.a.getUiActions().LIZ.invoke(Boolean.TRUE);
                    return true;
                }
                return false;
            }
        };
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 520));
    }
}
