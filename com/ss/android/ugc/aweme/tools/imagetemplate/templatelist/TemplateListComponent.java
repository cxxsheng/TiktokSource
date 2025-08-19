package com.ss.android.ugc.aweme.tools.imagetemplate.templatelist;

import X.AbstractC2274651Dts;
import X.C0U52;
import X.C0U5C;
import X.C0U5M;
import X.C0U5O;
import X.C0U5V;
import X.C1343790kxq;
import X.C1369710lde;
import X.C1374850llw;
import X.C1774010w9k;
import X.C1774020w9l;
import X.C544310LGg;
import X.C770840U5n;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import Y.AUListenerS24S0101000_18;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.imgtemplate.TemplateListCallback;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tools.imagetemplate.templatelist.TemplateListScene;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.MobHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import com.ss.android.ugc.tools.view.widget.ScrollCenterLayoutManager;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class TemplateListComponent extends LogicComponent<C0U5O> implements C0U5O, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final ImageTemplateParams d;
    public TemplateListCallback e;
    public final Lazy f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0U5O
    public final void Eb0() {
        s0().Eb0();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        if (this.d.getDefaultIsShow()) {
            show();
        }
    }

    public final TemplateListScene s0() {
        return (TemplateListScene) this.f.getValue();
    }

    @Override // X.C0U5O
    public final void T31() {
        C0U5V c0u5v;
        TemplateListScene templateListSceneS0 = s0();
        TemplateListViewModel templateListViewModel = templateListSceneS0.c;
        RecyclerView.Adapter adapter = null;
        templateListViewModel.b.setPrevEditDataPath(null);
        templateListViewModel.b.setImgTemplateId(null);
        templateListViewModel.b.setMediaId(null);
        C0U5M.LJ = -1;
        C0U5M.LIZLLL = null;
        RecyclerView recyclerView = templateListSceneS0.g;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        }
        if ((adapter instanceof C0U5V) && (c0u5v = (C0U5V) adapter) != null) {
            c0u5v.c = -1;
        }
    }

    @Override // X.C0U5O
    public final void loadError() {
        TemplateListScene templateListSceneS0 = s0();
        View view = templateListSceneS0.k;
        DmtStatusView dmtStatusView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorView");
            view = null;
        }
        view.setVisibility(0);
        ViewGroup viewGroup = templateListSceneS0.e;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateContent");
            viewGroup = null;
        }
        viewGroup.setVisibility(8);
        View view2 = templateListSceneS0.i;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            view2 = null;
        }
        view2.setVisibility(8);
        DmtStatusView dmtStatusView2 = templateListSceneS0.j;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingIconView");
        } else {
            dmtStatusView = dmtStatusView2;
        }
        dmtStatusView.reset();
    }

    @Override // X.C0U5O
    public final void hide() {
        if (this.b.isShowing(s0())) {
            TemplateListCallback templateListCallback = this.e;
            if (templateListCallback != null) {
                templateListCallback.LIZ(false);
            }
            final TemplateListScene templateListSceneS0 = s0();
            final AbstractC2274651Dts parentScene = this.b;
            templateListSceneS0.getClass();
            Intrinsics.checkNotNullParameter(parentScene, "parentScene");
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            duration.setInterpolator(new C1774020w9l());
            duration.addUpdateListener(new AUListenerS24S0101000_18(templateListSceneS0, templateListSceneS0.LLJJIJIL().getMeasuredHeight(), 0));
            TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0U5g
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    parentScene.hide(templateListSceneS0);
                }
            });
            duration.start();
        }
    }

    @Override // X.C0U5O
    public final void qZ0() {
        C770840U5n c770840U5nLIZJ;
        C1343790kxq c1343790kxqLIZ;
        User userLIZ;
        TemplateListScene templateListSceneS0 = s0();
        templateListSceneS0.getClass();
        try {
            AvatarImageWithVerify avatarImageWithVerify = templateListSceneS0.p;
            UrlModel avatarMedium = null;
            if (avatarImageWithVerify == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templateActorIcon");
                avatarImageWithVerify = null;
            }
            templateListSceneS0.c.getClass();
            C0U52 c0u52 = C0U5M.LIZLLL;
            if (c0u52 != null && (c770840U5nLIZJ = c0u52.LIZJ()) != null && (c1343790kxqLIZ = c770840U5nLIZJ.LIZ()) != null && (userLIZ = c1343790kxqLIZ.LIZ()) != null) {
                avatarMedium = userLIZ.getAvatarMedium();
            }
            avatarImageWithVerify.LJFF(avatarMedium);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ima1.tem3.TemplateListScene", "refseltemi", "java/lang/Throwable", ProfileManager.VERSION);
            C544310LGg.LIZJ.LJII(th);
        }
    }

    @Override // X.C0U5O
    public final void show() throws Resources.NotFoundException {
        if (!this.b.isAdded(s0())) {
            TemplateListCallback templateListCallback = this.e;
            if (templateListCallback != null) {
                templateListCallback.LIZ(true);
            }
            this.b.add(this.c, s0(), "TemplateListScene");
        }
        if (!this.b.isShowing(s0())) {
            TemplateListCallback templateListCallback2 = this.e;
            if (templateListCallback2 != null) {
                templateListCallback2.LIZ(true);
            }
            final TemplateListScene templateListSceneS0 = s0();
            final AbstractC2274651Dts parentScene = this.b;
            templateListSceneS0.getClass();
            Intrinsics.checkNotNullParameter(parentScene, "parentScene");
            BottomSheetBehavior.from(templateListSceneS0.LLJJIJIL()).setState(3);
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            duration.setInterpolator(new C1774010w9k());
            duration.addUpdateListener(new AUListenerS24S0101000_18(templateListSceneS0, templateListSceneS0.LLJJIJIL().getMeasuredHeight(), 1));
            TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0U5h
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    parentScene.show(templateListSceneS0);
                }
            });
            duration.start();
            s0().Eb0();
            s0().LLJLLL();
        }
    }

    @Override // X.C0U5O
    public final void F21() {
        String strLIZIZ;
        RecyclerView recyclerView;
        final TemplateListScene templateListSceneS0 = s0();
        templateListSceneS0.LLJLLIL();
        templateListSceneS0.c.getClass();
        ArrayList<C0U5C> arrayList = C0U5M.LIZ;
        StyleTabLayout styleTabLayout = null;
        if (arrayList != null) {
            templateListSceneS0.c.getClass();
            if (arrayList.size() > 0) {
                templateListSceneS0.c.getClass();
                int size = arrayList.size();
                for (final int i = 0; i < size; i++) {
                    StyleTabLayout styleTabLayout2 = templateListSceneS0.f;
                    if (styleTabLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                        styleTabLayout2 = null;
                    }
                    StyleTabLayout styleTabLayout3 = templateListSceneS0.f;
                    if (styleTabLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                        styleTabLayout3 = null;
                    }
                    C1374850llw c1374850llwNewTab = styleTabLayout3.newTab();
                    Context contextOnGetSceneContext = templateListSceneS0.onGetSceneContext();
                    Intrinsics.checkNotNullExpressionValue(contextOnGetSceneContext, "onGetSceneContext(...)");
                    C1369710lde c1369710lde = new C1369710lde(contextOnGetSceneContext, 0);
                    templateListSceneS0.c.getClass();
                    c1369710lde.setText(C0U5M.LIZ.get(i).LIZIZ());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1369710lde, new View.OnClickListener() { // from class: X.0U5U
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, C0U5U.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(C0U5U c0u5u, View view) {
                            String strLIZIZ2;
                            RecyclerView.LayoutManager layoutManager;
                            LinearLayoutManager linearLayoutManager;
                            TemplateListScene templateListScene = templateListSceneS0;
                            templateListScene.f13126t = true;
                            StyleTabLayout styleTabLayout4 = templateListScene.f;
                            String simpleName = null;
                            if (styleTabLayout4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                styleTabLayout4 = null;
                            }
                            StyleTabLayout styleTabLayout5 = templateListSceneS0.f;
                            if (styleTabLayout5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                styleTabLayout5 = null;
                            }
                            styleTabLayout4.selectTab(styleTabLayout5.getTabAt(i));
                            templateListSceneS0.c.getClass();
                            ArrayList<Integer> arrayList2 = C0U5M.LIZJ;
                            if (arrayList2 != null) {
                                templateListSceneS0.c.getClass();
                                if (arrayList2.size() > i) {
                                    RecyclerView recyclerView2 = templateListSceneS0.g;
                                    if (recyclerView2 != null) {
                                        layoutManager = recyclerView2.getLayoutManager();
                                    } else {
                                        layoutManager = null;
                                    }
                                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                                        templateListSceneS0.c.getClass();
                                        Integer num = arrayList2.get(i);
                                        Intrinsics.checkNotNullExpressionValue(num, "get(...)");
                                        linearLayoutManager.scrollToPositionWithOffset(num.intValue(), 0);
                                    }
                                }
                            }
                            templateListSceneS0.c.getClass();
                            ArrayList<C0U5C> arrayList3 = C0U5M.LIZ;
                            int size2 = arrayList3.size();
                            StyleTabLayout styleTabLayout6 = templateListSceneS0.f;
                            if (styleTabLayout6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                styleTabLayout6 = null;
                            }
                            if (size2 > styleTabLayout6.getSelectedTabPosition()) {
                                TemplateListScene templateListScene2 = templateListSceneS0;
                                ImageTemplateParams imageTemplateParams = templateListScene2.c.b;
                                StyleTabLayout styleTabLayout7 = templateListScene2.f;
                                if (styleTabLayout7 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                    styleTabLayout7 = null;
                                }
                                C0U5C c0u5c = arrayList3.get(styleTabLayout7.getSelectedTabPosition());
                                if (c0u5c == null || (strLIZIZ2 = c0u5c.LIZIZ()) == null) {
                                    strLIZIZ2 = "";
                                }
                                MobHelper.LJFF(imageTemplateParams, strLIZIZ2, false);
                            }
                            templateListSceneS0.u.clear();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(c0u5u.toString());
                                    sb.append(',');
                                    if (view != null) {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.tem3.TemplateListScene$initTab$1$1", "com_ss_android_ugc_aweme_tools_imagetemplate_templatelist_TemplateListScene$initTab$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    c1374850llwNewTab.LJ = c1369710lde;
                    c1374850llwNewTab.LIZJ();
                    styleTabLayout2.addTab(c1374850llwNewTab);
                }
                StyleTabLayout styleTabLayout4 = templateListSceneS0.f;
                if (styleTabLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    styleTabLayout4 = null;
                }
                StyleTabLayout styleTabLayout5 = templateListSceneS0.f;
                if (styleTabLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    styleTabLayout5 = null;
                }
                styleTabLayout4.selectTab(styleTabLayout5.getTabAt(0));
                templateListSceneS0.LLJLLL();
            }
        }
        final ScrollCenterLayoutManager scrollCenterLayoutManager = new ScrollCenterLayoutManager(templateListSceneS0.requireSceneContext());
        RecyclerView recyclerView2 = templateListSceneS0.g;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(scrollCenterLayoutManager);
            templateListSceneS0.c.getClass();
            recyclerView2.setAdapter(new C0U5V(templateListSceneS0, C0U5M.LIZIZ));
            recyclerView2.setHasFixedSize(true);
            recyclerView2.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0U5W
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView3, int i2) {
                    Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                    super.onScrollStateChanged(recyclerView3, i2);
                    if (i2 == 0) {
                        templateListSceneS0.f13126t = false;
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView3, int i2, int i3) {
                    String strLIZIZ2;
                    String strLIZIZ3;
                    String strLIZIZ4;
                    Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                    super.onScrolled(recyclerView3, i2, i3);
                    if (templateListSceneS0.f13126t) {
                        return;
                    }
                    int iFindFirstCompletelyVisibleItemPosition = scrollCenterLayoutManager.findFirstCompletelyVisibleItemPosition();
                    templateListSceneS0.c.getClass();
                    int size2 = C0U5M.LIZJ.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        templateListSceneS0.c.getClass();
                        String str = "";
                        StyleTabLayout styleTabLayout6 = null;
                        if (iFindFirstCompletelyVisibleItemPosition < C0U5M.LIZJ.get(i4).intValue()) {
                            if (i4 == 0) {
                                StyleTabLayout styleTabLayout7 = templateListSceneS0.f;
                                if (styleTabLayout7 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                    styleTabLayout7 = null;
                                }
                                if (i4 != styleTabLayout7.getSelectedTabPosition()) {
                                    StyleTabLayout styleTabLayout8 = templateListSceneS0.f;
                                    if (styleTabLayout8 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                        styleTabLayout8 = null;
                                    }
                                    StyleTabLayout styleTabLayout9 = templateListSceneS0.f;
                                    if (styleTabLayout9 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                        styleTabLayout9 = null;
                                    }
                                    styleTabLayout8.selectTab(styleTabLayout9.getTabAt(i4));
                                    templateListSceneS0.c.getClass();
                                    ArrayList<C0U5C> arrayList2 = C0U5M.LIZ;
                                    int size3 = arrayList2.size();
                                    StyleTabLayout styleTabLayout10 = templateListSceneS0.f;
                                    if (styleTabLayout10 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                        styleTabLayout10 = null;
                                    }
                                    if (size3 > styleTabLayout10.getSelectedTabPosition()) {
                                        TemplateListScene templateListScene = templateListSceneS0;
                                        ImageTemplateParams imageTemplateParams = templateListScene.c.b;
                                        StyleTabLayout styleTabLayout11 = templateListScene.f;
                                        if (styleTabLayout11 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                        } else {
                                            styleTabLayout6 = styleTabLayout11;
                                        }
                                        C0U5C c0u5c = arrayList2.get(styleTabLayout6.getSelectedTabPosition());
                                        if (c0u5c != null && (strLIZIZ3 = c0u5c.LIZIZ()) != null) {
                                            str = strLIZIZ3;
                                        }
                                        MobHelper.LJFF(imageTemplateParams, str, true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            int i5 = i4 - 1;
                            StyleTabLayout styleTabLayout12 = templateListSceneS0.f;
                            if (styleTabLayout12 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                styleTabLayout12 = null;
                            }
                            if (i5 == styleTabLayout12.getSelectedTabPosition()) {
                                return;
                            }
                            StyleTabLayout styleTabLayout13 = templateListSceneS0.f;
                            if (styleTabLayout13 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                styleTabLayout13 = null;
                            }
                            StyleTabLayout styleTabLayout14 = templateListSceneS0.f;
                            if (styleTabLayout14 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                styleTabLayout14 = null;
                            }
                            styleTabLayout13.selectTab(styleTabLayout14.getTabAt(i5));
                            templateListSceneS0.c.getClass();
                            ArrayList<C0U5C> arrayList3 = C0U5M.LIZ;
                            int size4 = arrayList3.size();
                            StyleTabLayout styleTabLayout15 = templateListSceneS0.f;
                            if (styleTabLayout15 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                styleTabLayout15 = null;
                            }
                            if (size4 <= styleTabLayout15.getSelectedTabPosition()) {
                                return;
                            }
                            TemplateListScene templateListScene2 = templateListSceneS0;
                            ImageTemplateParams imageTemplateParams2 = templateListScene2.c.b;
                            StyleTabLayout styleTabLayout16 = templateListScene2.f;
                            if (styleTabLayout16 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                            } else {
                                styleTabLayout6 = styleTabLayout16;
                            }
                            C0U5C c0u5c2 = arrayList3.get(styleTabLayout6.getSelectedTabPosition());
                            if (c0u5c2 != null && (strLIZIZ2 = c0u5c2.LIZIZ()) != null) {
                                str = strLIZIZ2;
                            }
                            MobHelper.LJFF(imageTemplateParams2, str, true);
                            return;
                        }
                        StyleTabLayout styleTabLayout17 = templateListSceneS0.f;
                        if (styleTabLayout17 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                            styleTabLayout17 = null;
                        }
                        StyleTabLayout styleTabLayout18 = templateListSceneS0.f;
                        if (styleTabLayout18 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                            styleTabLayout18 = null;
                        }
                        styleTabLayout17.selectTab(styleTabLayout18.getTabAt(i4));
                        StyleTabLayout styleTabLayout19 = templateListSceneS0.f;
                        if (styleTabLayout19 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                            styleTabLayout19 = null;
                        }
                        if (styleTabLayout19.getSelectedTabPosition() >= 0) {
                            templateListSceneS0.c.getClass();
                            ArrayList<C0U5C> arrayList4 = C0U5M.LIZ;
                            int size5 = arrayList4.size();
                            StyleTabLayout styleTabLayout20 = templateListSceneS0.f;
                            if (styleTabLayout20 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                styleTabLayout20 = null;
                            }
                            if (size5 > styleTabLayout20.getSelectedTabPosition()) {
                                TemplateListScene templateListScene3 = templateListSceneS0;
                                ImageTemplateParams imageTemplateParams3 = templateListScene3.c.b;
                                StyleTabLayout styleTabLayout21 = templateListScene3.f;
                                if (styleTabLayout21 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                } else {
                                    styleTabLayout6 = styleTabLayout21;
                                }
                                C0U5C c0u5c3 = arrayList4.get(styleTabLayout6.getSelectedTabPosition());
                                if (c0u5c3 != null && (strLIZIZ4 = c0u5c3.LIZIZ()) != null) {
                                    str = strLIZIZ4;
                                }
                                MobHelper.LJFF(imageTemplateParams3, str, true);
                            }
                        }
                    }
                }
            });
        }
        templateListSceneS0.c.getClass();
        if (TemplateListViewModel.LJ()) {
            if (!TextUtils.isEmpty(templateListSceneS0.c.b.getPrevEditDataPath()) && (recyclerView = templateListSceneS0.g) != null) {
                Intrinsics.checkNotNull(recyclerView);
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.imagetemplate.templatelist.TemplateListScene.TemplateListAdapter");
                templateListSceneS0.c.getClass();
                ((C0U5V) adapter).c = C0U5M.LJ;
            } else {
                templateListSceneS0.c.getClass();
                templateListSceneS0.LLJJL(C0U5M.LJ, true);
            }
            templateListSceneS0.c.getClass();
            ArrayList<C0U5C> arrayList2 = C0U5M.LIZ;
            int size2 = arrayList2.size();
            StyleTabLayout styleTabLayout6 = templateListSceneS0.f;
            if (styleTabLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                styleTabLayout6 = null;
            }
            if (size2 > styleTabLayout6.getSelectedTabPosition()) {
                ImageTemplateParams imageTemplateParams = templateListSceneS0.c.b;
                StyleTabLayout styleTabLayout7 = templateListSceneS0.f;
                if (styleTabLayout7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                } else {
                    styleTabLayout = styleTabLayout7;
                }
                C0U5C c0u5c = arrayList2.get(styleTabLayout.getSelectedTabPosition());
                if (c0u5c == null || (strLIZIZ = c0u5c.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                MobHelper.LJFF(imageTemplateParams, strLIZIZ, true);
            }
        }
    }

    public TemplateListComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, int i, ImageTemplateParams params, TemplateListCallback templateListCallback) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = diContainer;
        this.b = parentScene;
        this.c = i;
        this.d = params;
        this.e = templateListCallback;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 395));
    }
}
