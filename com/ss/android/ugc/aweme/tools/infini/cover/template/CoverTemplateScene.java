package com.ss.android.ugc.aweme.tools.infini.cover.template;

import X.C05YM;
import X.C0K3S;
import X.C0RSX;
import X.C0TRM;
import X.C0U9G;
import X.C0U9H;
import X.C0U9J;
import X.C0U9P;
import X.C0U9R;
import X.C0XNL;
import X.C1369710lde;
import X.C1374850llw;
import X.C1DRD;
import X.C2268221DjV;
import X.C693630R2o;
import X.C771720U8x;
import X.InterfaceC744600T2p;
import Y.ACListenerS545S0100000_18;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.VideoCoverEditCoverTemplateHistoryAB;
import com.ss.android.ugc.aweme.setting.CoverDiagnoseExperienceKt;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.setting.CoverTemplateRecommendExperience;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.tools.infini.cover.template.CoverNewTemplateListAdapter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.style.StyleImageView;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes11.dex */
public final class CoverTemplateScene extends UIScene<C0U9R, C0U9J> implements C05YM, View.OnClickListener {
    public FrameLayout a;
    public ViewGroup b;
    public ViewPager c;
    public StyleTabLayout d;
    public View e;
    public DmtStatusView f;
    public View g;
    public StyleImageView h;
    public StyleImageView i;
    public Button j;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f13256m;
    public final MutableLiveData<Pair<Integer, Integer>> k = new MutableLiveData<>(new Pair(-1, -1));
    public boolean n = true;

    @Override // X.C05YM
    public final List<C0U9H> getTabList() {
        C771720U8x c771720U8xPeekContent;
        C693630R2o<C771720U8x> c693630R2o = getUiStates().getState().LIZ;
        if (c693630R2o != null && (c771720U8xPeekContent = c693630R2o.peekContent()) != null) {
            return c771720U8xPeekContent.LIZ;
        }
        return null;
    }

    public final void LLJJL() {
        C0U9G c0u9gInvoke = getUiActions().LIZLLL.invoke();
        boolean z = false;
        if (c0u9gInvoke != null && c0u9gInvoke.LIZJ) {
            z = true;
        }
        StyleImageView styleImageView = null;
        if (z) {
            StyleImageView styleImageView2 = this.h;
            if (styleImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clearTemplateBtn");
            } else {
                styleImageView = styleImageView2;
            }
            styleImageView.setImageResource(R.drawable.__res_0x7f0832ec);
            return;
        }
        StyleImageView styleImageView3 = this.h;
        if (styleImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearTemplateBtn");
        } else {
            styleImageView = styleImageView3;
        }
        styleImageView.setImageResource(R.drawable.__res_0x7f08344a);
    }

    public final void LLJJJIL() {
        View view = this.e;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            view = null;
        }
        if (view.getVisibility() == 0) {
            return;
        }
        View view3 = this.e;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            view3 = null;
        }
        view3.setVisibility(0);
        DmtStatusView dmtStatusView = this.f;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingIconView");
            dmtStatusView = null;
        }
        DmtStatusView.Builder builder = new DmtStatusView.Builder(onGetSceneContext());
        builder.useDefaultLoadingView();
        dmtStatusView.setBuilder(builder);
        DmtStatusView dmtStatusView2 = this.f;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingIconView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.showLoading();
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateContent");
            viewGroup = null;
        }
        viewGroup.setVisibility(8);
        View view4 = this.g;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorView");
        } else {
            view2 = view4;
        }
        view2.setVisibility(8);
    }

    public final void F21() {
        C0U9P c0u9p;
        boolean zBooleanValue;
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateContent");
            viewGroup = null;
        }
        viewGroup.setVisibility(0);
        View view = this.g;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorView");
            view = null;
        }
        view.setVisibility(8);
        View view2 = this.e;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            view2 = null;
        }
        view2.setVisibility(8);
        if (!this.l) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C0U9P c0u9p2 = new C0U9P((FragmentActivity) activity, this, this.k, getUiActions().LJIIJ.invoke().booleanValue(), new ALambdaS955S0100000_18(this, 28));
            ViewPager viewPager = this.c;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager = null;
            }
            viewPager.setAdapter(c0u9p2);
            ViewPager viewPager2 = this.c;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager2 = null;
            }
            viewPager2.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0U9Q
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    C771720U8x c771720U8xPeekContent;
                    List<C0U9H> list;
                    C0U9H c0u9h;
                    C0U9P c0u9p3;
                    HashMap<Integer, RecyclerView> map;
                    RecyclerView recyclerView;
                    StyleTabLayout styleTabLayout = this.a.d;
                    RecyclerView.Adapter adapter = null;
                    if (styleTabLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                        styleTabLayout = null;
                    }
                    StyleTabLayout styleTabLayout2 = this.a.d;
                    if (styleTabLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                        styleTabLayout2 = null;
                    }
                    styleTabLayout.selectTab(styleTabLayout2.getTabAt(i));
                    C693630R2o<C771720U8x> c693630R2o = this.a.getUiStates().getState().LIZ;
                    if (c693630R2o != null && (c771720U8xPeekContent = c693630R2o.peekContent()) != null && (list = c771720U8xPeekContent.LIZ) != null && (c0u9h = list.get(i)) != null) {
                        if (c0u9h.LIZJ != null && (!r0.isEmpty())) {
                            ViewPager viewPager3 = this.a.c;
                            if (viewPager3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                                viewPager3 = null;
                            }
                            PagerAdapter adapter2 = viewPager3.getAdapter();
                            if ((adapter2 instanceof C0U9P) && (c0u9p3 = (C0U9P) adapter2) != null && (map = c0u9p3.f) != null && (recyclerView = map.get(Integer.valueOf(i))) != null) {
                                adapter = recyclerView.getAdapter();
                            }
                            boolean z = adapter instanceof CoverNewTemplateListAdapter;
                            if (z) {
                                CoverNewTemplateListAdapter coverNewTemplateListAdapter = (CoverNewTemplateListAdapter) adapter;
                                if ((coverNewTemplateListAdapter == null || coverNewTemplateListAdapter.f == null) && z) {
                                    CoverNewTemplateListAdapter coverNewTemplateListAdapter2 = (CoverNewTemplateListAdapter) adapter;
                                    if (coverNewTemplateListAdapter2 != null) {
                                        coverNewTemplateListAdapter2.setData(c0u9h.LIZJ);
                                    }
                                    if (z && adapter != null) {
                                        adapter.notifyDataSetChanged();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        this.a.getUiActions().LJFF.invoke(c0u9h, null, this.a.f13256m);
                    }
                }
            });
        }
        this.l = true;
        ViewPager viewPager3 = this.c;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager3 = null;
        }
        PagerAdapter adapter = viewPager3.getAdapter();
        if ((adapter instanceof C0U9P) && (c0u9p = (C0U9P) adapter) != null && getUiActions().LJIIJ.invoke().booleanValue() != c0u9p.d && c0u9p.d != (zBooleanValue = getUiActions().LJIIJ.invoke().booleanValue())) {
            c0u9p.d = zBooleanValue;
            c0u9p.f.clear();
            c0u9p.notifyDataSetChanged();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJJIJIIJIL(this, view);
        } else {
            OperateMonitor.onClick(view, CoverTemplateScene.class.getName());
            LLJJIJIIJIL(this, view);
        }
    }

    public final void LLJJJ(Boolean bool) {
        FragmentActivity fragmentActivity;
        LLJJJIL();
        if (CoverTemplateRecommendExperience.INSTANCE.enable() && C0TRM.LJIJI() && getUiStates().getState().LJI) {
            Activity activity = getActivity();
            if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
                CoverDiagnoseExperienceKt.recommendCoverTemplateLog("loadTemplateData >>> waiting to upload data");
                ((EffectTextViewModel) ViewModelProviders.of(fragmentActivity).get(EffectTextViewModel.class)).h.observe(fragmentActivity, new C0K3S(new ALambdaS902S0100000_18(this, 535)));
                return;
            }
            return;
        }
        getUiActions().LIZ.invoke(null);
    }

    public final void LLJJIJIL(List list) {
        StyleTabLayout styleTabLayout = this.d;
        StyleTabLayout styleTabLayout2 = null;
        if (styleTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            styleTabLayout = null;
        }
        styleTabLayout.removeAllTabs();
        StyleTabLayout styleTabLayout3 = this.d;
        if (styleTabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            styleTabLayout3 = null;
        }
        styleTabLayout3.a = null;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0U9H c0u9h = (C0U9H) it.next();
            StyleTabLayout styleTabLayout4 = this.d;
            if (styleTabLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                styleTabLayout4 = null;
            }
            StyleTabLayout styleTabLayout5 = this.d;
            if (styleTabLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                styleTabLayout5 = null;
            }
            C1374850llw c1374850llwNewTab = styleTabLayout5.newTab();
            Context contextOnGetSceneContext = onGetSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextOnGetSceneContext, "onGetSceneContext(...)");
            C1369710lde c1369710lde = new C1369710lde(contextOnGetSceneContext, 0);
            c1369710lde.setText(c0u9h.LIZIZ);
            float fFontScale = 15.0f / C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale();
            c1369710lde.f = fFontScale;
            c1369710lde.g = fFontScale;
            C2268221DjV.LIZ().LJJLIIIJLJLI().LJFF(c1369710lde, "NO_ZOOM_ALL");
            c1374850llwNewTab.LJ = c1369710lde;
            c1374850llwNewTab.LIZJ();
            styleTabLayout4.addTab(c1374850llwNewTab);
        }
        StyleTabLayout styleTabLayout6 = this.d;
        if (styleTabLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            styleTabLayout6 = null;
        }
        InterfaceC744600T2p interfaceC744600T2p = new InterfaceC744600T2p() { // from class: X.0U9S
            @Override // X.InterfaceC744600T2p
            public final void LIZIZ(C1374850llw c1374850llw) {
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZJ(C1374850llw c1374850llw) {
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZ(C1374850llw c1374850llw, boolean z) throws Resources.NotFoundException {
                int i;
                int i2 = 0;
                if (!z) {
                    ViewPager viewPager = this.LIZ.c;
                    if (viewPager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                        viewPager = null;
                    }
                    if (c1374850llw != null) {
                        i = c1374850llw.LIZLLL;
                    } else {
                        i = 0;
                    }
                    viewPager.setCurrentItem(i);
                }
                Function2<Integer, Boolean, Unit> function2 = this.LIZ.getUiActions().LJIIIIZZ;
                if (c1374850llw != null) {
                    i2 = c1374850llw.LIZLLL;
                }
                function2.invoke(Integer.valueOf(i2), Boolean.FALSE);
            }
        };
        styleTabLayout6.getClass();
        styleTabLayout6.a = interfaceC744600T2p;
        if (!VideoCoverEditCoverTemplateHistoryAB.LIZ() || !getUiActions().LJIIJJI.invoke().booleanValue()) {
            StyleTabLayout styleTabLayout7 = this.d;
            if (styleTabLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                styleTabLayout7 = null;
            }
            StyleTabLayout styleTabLayout8 = this.d;
            if (styleTabLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            } else {
                styleTabLayout2 = styleTabLayout8;
            }
            styleTabLayout7.selectTab(styleTabLayout2.getTabAt(0));
        }
        LLJJL();
    }

    @Override // X.C05YM
    public final void LJIJJ(int i, int i2) {
        C0U9G c0u9gInvoke = getUiActions().LIZJ.invoke(Integer.valueOf(i), Integer.valueOf(i2));
        if (c0u9gInvoke != null && c0u9gInvoke.LIZJ) {
            return;
        }
        getUiActions().LIZIZ.invoke(c0u9gInvoke, Integer.valueOf(i), Integer.valueOf(i2));
        LLJJL();
    }

    public static void LLJJIJIIJIL(CoverTemplateScene coverTemplateScene, View view) {
        String simpleName;
        Activity activity;
        coverTemplateScene.getClass();
        if (view != null) {
            int id = view.getId();
            if (id == R.id.z_x_res_0x7f0aab36) {
                coverTemplateScene.LLJJJ(Boolean.TRUE);
            } else if (id == R.id.z___res_0x7f0aab1d && coverTemplateScene.getUiActions().LIZLLL.invoke() != null && (activity = coverTemplateScene.getActivity()) != null) {
                C1DRD c1drd = new C1DRD();
                c1drd.LIZ.LIZIZ = activity.getString(R.string.__res_0x7f117193);
                c1drd.LIZIZ(activity.getString(R.string.__res_0x7f117192), new ACListenerS545S0100000_18(coverTemplateScene, 17));
                c1drd.LIZ(activity.getString(R.string.__res_0x7f114dbc), new DialogInterface.OnClickListener() { // from class: X.0U9X
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                    }
                });
                CreativeStyleDialogFactory.LIZ(activity, 1901, c1drd).show();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(coverTemplateScene.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.tem.CoverTemplateScene", "com_ss_android_ugc_aweme_tools_infini_cover_template_CoverTemplateScene_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.z_5_res_0x7f0aab3e);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.a = (FrameLayout) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.z_p_res_0x7f0aab2e);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.b = (ViewGroup) viewRequireViewById2;
        Intrinsics.checkNotNullExpressionValue(requireViewById(R.id.zt9), "requireViewById(...)");
        View viewRequireViewById3 = requireViewById(R.id.z_y_res_0x7f0aab37);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.d = (StyleTabLayout) viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id.z_z_res_0x7f0aab38);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.c = (ViewPager) viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id.z_s_res_0x7f0aab31);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.e = viewRequireViewById5;
        View viewRequireViewById6 = requireViewById(R.id.z_u_res_0x7f0aab33);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.f = (DmtStatusView) viewRequireViewById6;
        View viewRequireViewById7 = requireViewById(R.id.z_r_res_0x7f0aab30);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        this.g = viewRequireViewById7;
        View viewRequireViewById8 = requireViewById(R.id.z_x_res_0x7f0aab36);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        this.j = (Button) viewRequireViewById8;
        View viewRequireViewById9 = requireViewById(R.id.z___res_0x7f0aab1d);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById9, "requireViewById(...)");
        this.h = (StyleImageView) viewRequireViewById9;
        View viewRequireViewById10 = requireViewById(R.id.z_a_res_0x7f0aab1f);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById10, "requireViewById(...)");
        this.i = (StyleImageView) viewRequireViewById10;
        FrameLayout frameLayout = this.a;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateRoot");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new View.OnClickListener() { // from class: X.04k1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1225004k1.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1225004k1 viewOnClickListenerC1225004k1, View view2) {
                String simpleName;
                viewOnClickListenerC1225004k1.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1225004k1.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.tem.CoverTemplateScene$initView$1", "com_ss_android_ugc_aweme_tools_infini_cover_template_CoverTemplateScene$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        C0RSX c0rsxLJJLIIIJLJLI = C2268221DjV.LIZ().LJJLIIIJLJLI();
        FrameLayout frameLayout3 = this.a;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateRoot");
            frameLayout3 = null;
        }
        c0rsxLJJLIIIJLJLI.LJFF(frameLayout3, "NO_VIEW_ZOOM");
        C0RSX c0rsxLJJLIIIJLJLI2 = C2268221DjV.LIZ().LJJLIIIJLJLI();
        ViewPager viewPager = this.c;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        c0rsxLJJLIIIJLJLI2.LJFF(viewPager, "NO_VIEW_ZOOM");
        Button button = this.j;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryBtn");
            button = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, this);
        StyleImageView styleImageView = this.h;
        if (styleImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearTemplateBtn");
            styleImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleImageView, this);
        StyleImageView styleImageView2 = this.i;
        if (styleImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmTemplateBtn");
            styleImageView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleImageView2, this);
        StyleImageView styleImageView3 = this.i;
        if (styleImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmTemplateBtn");
            styleImageView3 = null;
        }
        styleImageView3.setVisibility(8);
        if (CoverFusionExperiment.INSTANCE.coverEditEnable()) {
            FrameLayout frameLayout4 = this.a;
            if (frameLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templateRoot");
            } else {
                frameLayout2 = frameLayout4;
            }
            frameLayout2.setBackgroundResource(R.drawable.__res_0x7f080ae1);
        }
        LLJJJIL();
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.template.CoverTemplateScene$initEvent$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0U9R) obj).LIZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 531), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.template.CoverTemplateScene$initEvent$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0U9R) obj).LIZJ;
            }
        }, null, new ALambdaS902S0100000_18(this, 532), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.template.CoverTemplateScene$initEvent$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0U9R) obj).LIZLLL;
            }
        }, null, new ALambdaS902S0100000_18(this, 533), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.template.CoverTemplateScene$initEvent$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0U9R) obj).LJII;
            }
        }, null, new ALambdaS902S0100000_18(this, 534), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.template.CoverTemplateScene$initEvent$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0U9R) obj).LJ;
            }
        }, null, new ALambdaS896S0100000_12(this, 1050), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.template.CoverTemplateScene$initEvent$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0U9R) obj).LJFF;
            }
        }, null, new ALambdaS902S0100000_18(this, 530), 2, null);
        LLJJJ(Boolean.FALSE);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0ab0, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
