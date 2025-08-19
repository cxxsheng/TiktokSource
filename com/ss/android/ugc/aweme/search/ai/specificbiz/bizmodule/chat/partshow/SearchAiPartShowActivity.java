package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.partshow;

import X.AbstractC1204530hLE;
import X.AbstractC1204590hLK;
import X.C0XN7;
import X.C1200530hEm;
import X.C1201570hGS;
import X.C1202540hI1;
import X.C1202560hI3;
import X.C1202610hI8;
import X.C1204600hLL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C942103fU;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.commonbiz.ui.sheet.AiBottomSheetBehavior;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.AiSevenSplitAdaptCutoutModeExt;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.partshow.behavior.AiNestedBottomSheetBehavior;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.partshow.behavior.HorizontalInterceptBottomSheetBehavior;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.SearchAiActivity;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageClickEvent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiPartShowActivity extends SearchAiActivity {
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 516));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12007m = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 517));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 519));

    public final SearchAiSevenSplitUIModule c4() {
        return (SearchAiSevenSplitUIModule) this.n.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        SearchAiSevenSplitUIModule searchAiSevenSplitUIModuleC4 = c4();
        if (searchAiSevenSplitUIModuleC4.LJIIJ) {
            searchAiSevenSplitUIModuleC4.LJIIJ = false;
            searchAiSevenSplitUIModuleC4.LJIIIIZZ("onPanelShow", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("total_height", Float.valueOf(searchAiSevenSplitUIModuleC4.LIZ(0.0f)))));
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.SearchAiActivity, com.ss.android.ugc.aweme.search.ui.SearchBusinessBaseActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.par11.SearchAiPartShowActivity", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_partshow_SearchAiPartShowActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.par11.SearchAiPartShowActivity", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_partshow_SearchAiPartShowActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.SearchAiActivity, android.app.Activity
    public final void onEnterAnimationComplete() {
        C1202560hI3 c1202560hI3Yk1;
        C1202540hI1 c1202540hI1;
        View view;
        boolean zPush = SceneContextTracker.push(this, "onEnterAnimationComplete", "activity");
        super.onEnterAnimationComplete();
        SearchAiSevenSplitUIModule searchAiSevenSplitUIModuleC4 = c4();
        if (!searchAiSevenSplitUIModuleC4.LIZJ()) {
            searchAiSevenSplitUIModuleC4.LIZ.getWindow().setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(searchAiSevenSplitUIModuleC4.LIZ, R.color.__res_0x7f061793));
        }
        C1200530hEm c1200530hEmLJI = searchAiSevenSplitUIModuleC4.LJI();
        if (c1200530hEmLJI != null && (c1202560hI3Yk1 = c1200530hEmLJI.Yk1()) != null && (c1202540hI1 = c1202560hI3Yk1.LIZIZ) != null && c1202540hI1.LJIIJ && (view = searchAiSevenSplitUIModuleC4.LJIIIIZZ) != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(searchAiSevenSplitUIModuleC4.LIZ, R.color.__res_0x7f061793));
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.SearchAiActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        C1202560hI3 c1202560hI3Yk1;
        C1202540hI1 c1202540hI1;
        VideoItemParams videoItemParams;
        super.onPause();
        SearchAiSevenSplitUIModule searchAiSevenSplitUIModuleC4 = c4();
        if (searchAiSevenSplitUIModuleC4.LIZ.isFinishing()) {
            C1204600hLL.LIZIZ = null;
            return;
        }
        C1200530hEm c1200530hEmLJI = searchAiSevenSplitUIModuleC4.LJI();
        if (c1200530hEmLJI == null || (c1202560hI3Yk1 = c1200530hEmLJI.Yk1()) == null || (c1202540hI1 = c1202560hI3Yk1.LIZIZ) == null || !c1202540hI1.LJIIIZ || searchAiSevenSplitUIModuleC4.LIZJ()) {
            return;
        }
        Object obj = C1204600hLL.LIZIZ;
        if (!(obj instanceof VideoItemParams) || (videoItemParams = (VideoItemParams) obj) == null) {
            return;
        }
        videoItemParams.mFeedContext.feedPlayerContext().LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.SearchAiActivity, com.ss.android.ugc.aweme.search.ui.SearchBusinessBaseActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        C1202560hI3 c1202560hI3Yk1;
        C1202540hI1 c1202540hI1;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        SearchAiSevenSplitUIModule searchAiSevenSplitUIModuleC4 = c4();
        if (searchAiSevenSplitUIModuleC4.LJIIJJI) {
            searchAiSevenSplitUIModuleC4.LJIIJJI = false;
            return;
        }
        C1200530hEm c1200530hEmLJI = searchAiSevenSplitUIModuleC4.LJI();
        if (c1200530hEmLJI == null || (c1202560hI3Yk1 = c1200530hEmLJI.Yk1()) == null || (c1202540hI1 = c1202560hI3Yk1.LIZIZ) == null || !c1202540hI1.LJIIIZ || searchAiSevenSplitUIModuleC4.LIZJ()) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchAiSevenSplitUIModule_onResume");
        transmitHandler.post(new Runnable() { // from class: X.0hLH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VideoItemParams videoItemParams;
                NextLiveData<C0UUZ> nextLiveData = C1204600hLL.LIZ;
                Object obj = C1204600hLL.LIZIZ;
                if ((obj instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) obj) != null) {
                    videoItemParams.mFeedContext.feedPlayerContext().LJJIL(videoItemParams.getAweme());
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.SearchAiActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        String enterFrom;
        String enterFromSecond;
        String enterType;
        String groupId;
        C1202560hI3 c1202560hI3Yk1;
        EnterMobParams enterMobParams;
        C1202560hI3 c1202560hI3Yk12;
        EnterMobParams enterMobParams2;
        C1202560hI3 c1202560hI3Yk13;
        EnterMobParams enterMobParams3;
        C1202560hI3 c1202560hI3Yk14;
        EnterMobParams enterMobParams4;
        super.finish();
        SearchAiSevenSplitUIModule searchAiSevenSplitUIModuleC4 = c4();
        searchAiSevenSplitUIModuleC4.LIZ.getWindow().setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(searchAiSevenSplitUIModuleC4.LIZ, R.color.transparent));
        View view = searchAiSevenSplitUIModuleC4.LJIIIIZZ;
        if (view != null) {
            view.setBackgroundColor(0);
        }
        if (!searchAiSevenSplitUIModuleC4.LIZJ()) {
            searchAiSevenSplitUIModuleC4.LJIIIIZZ("onPanelClose", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("total_height", Float.valueOf(searchAiSevenSplitUIModuleC4.LIZ(0.0f)))));
            SearchAiPageClickEvent searchAiPageClickEvent = new SearchAiPageClickEvent();
            C1200530hEm c1200530hEmLJI = searchAiSevenSplitUIModuleC4.LJI();
            String str = null;
            if (c1200530hEmLJI != null && (c1202560hI3Yk14 = c1200530hEmLJI.Yk1()) != null && (enterMobParams4 = c1202560hI3Yk14.LIZ) != null) {
                enterFrom = enterMobParams4.getEnterFrom();
            } else {
                enterFrom = null;
            }
            searchAiPageClickEvent.LJJIJIIJI(enterFrom);
            C1200530hEm c1200530hEmLJI2 = searchAiSevenSplitUIModuleC4.LJI();
            if (c1200530hEmLJI2 != null && (c1202560hI3Yk13 = c1200530hEmLJI2.Yk1()) != null && (enterMobParams3 = c1202560hI3Yk13.LIZ) != null) {
                enterFromSecond = enterMobParams3.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            searchAiPageClickEvent.LJJJLL(enterFromSecond);
            C1200530hEm c1200530hEmLJI3 = searchAiSevenSplitUIModuleC4.LJI();
            if (c1200530hEmLJI3 != null && (c1202560hI3Yk12 = c1200530hEmLJI3.Yk1()) != null && (enterMobParams2 = c1202560hI3Yk12.LIZ) != null) {
                enterType = enterMobParams2.getEnterType();
            } else {
                enterType = null;
            }
            searchAiPageClickEvent.LJJJZ(enterType);
            C1200530hEm c1200530hEmLJI4 = searchAiSevenSplitUIModuleC4.LJI();
            if (c1200530hEmLJI4 != null && (c1202560hI3Yk1 = c1200530hEmLJI4.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
                groupId = enterMobParams.getGroupId();
            } else {
                groupId = null;
            }
            searchAiPageClickEvent.LJJIJIL(groupId);
            searchAiPageClickEvent.LJLJLLL("ai_chat");
            searchAiPageClickEvent.LJLJL("click_back");
            C1201570hGS c1201570hGS = (C1201570hGS) searchAiSevenSplitUIModuleC4.LJIIZILJ.getValue();
            if (c1201570hGS != null) {
                str = c1201570hGS.c;
            }
            searchAiPageClickEvent.LJJZ(str);
            searchAiPageClickEvent.post();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.SearchAiActivity
    public final View Y3() throws Throwable {
        boolean z;
        int i;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        View viewY3 = super.Y3();
        final HorizontalInterceptBottomSheetBehavior horizontalInterceptBottomSheetBehavior = null;
        AiNestedBottomSheetBehavior aiNestedBottomSheetBehavior = null;
        if (viewY3 != null) {
            final SearchAiSevenSplitUIModule searchAiSevenSplitUIModuleC4 = c4();
            searchAiSevenSplitUIModuleC4.getClass();
            C1202610hI8 c1202610hI8 = searchAiSevenSplitUIModuleC4.LIZIZ;
            if (c1202610hI8 != null && c1202610hI8.LJIILL == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(searchAiSevenSplitUIModuleC4.LIZ), R.layout.__res_0x7f0d2ed2, null, false);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null && (viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.b_1)) != null) {
                    viewGroup3.addView(viewY3);
                    searchAiSevenSplitUIModuleC4.LJII(viewGroup);
                    int iLIZ = (int) searchAiSevenSplitUIModuleC4.LIZ(0.0f);
                    AbstractC1204530hLE.LJFF(iLIZ, viewGroup);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ehu);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(null);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
                        if (behavior instanceof AiBottomSheetBehavior) {
                            AiBottomSheetBehavior aiBottomSheetBehavior = (AiBottomSheetBehavior) behavior;
                            if ((aiBottomSheetBehavior instanceof AiNestedBottomSheetBehavior) && (aiNestedBottomSheetBehavior = (AiNestedBottomSheetBehavior) aiBottomSheetBehavior) != null) {
                                aiNestedBottomSheetBehavior.K = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.kha);
                            }
                            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
                            final CoordinatorLayout.LayoutParams layoutParams3 = (CoordinatorLayout.LayoutParams) layoutParams2;
                            layoutParams3.setBehavior(aiNestedBottomSheetBehavior);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams3);
                            if (aiNestedBottomSheetBehavior != null) {
                                aiNestedBottomSheetBehavior.setPeekHeight(iLIZ);
                                aiNestedBottomSheetBehavior.f12001m = false;
                                aiNestedBottomSheetBehavior.setFitToContents(false);
                                aiNestedBottomSheetBehavior.k = true;
                                aiNestedBottomSheetBehavior.M = searchAiSevenSplitUIModuleC4.LIZLLL;
                                aiNestedBottomSheetBehavior.E = true;
                                aiNestedBottomSheetBehavior.f12000J = 1;
                                AbstractC1204590hLK abstractC1204590hLK = new AbstractC1204590hLK() { // from class: X.0hLG
                                    @Override // X.AbstractC1204590hLK
                                    public final void LIZ(View bottomSheet, float f) {
                                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                        if (f >= 0.0f) {
                                            AbstractC1204530hLE.LJFF((int) searchAiSevenSplitUIModuleC4.LIZ(f), bottomSheet);
                                        }
                                        searchAiSevenSplitUIModuleC4.LIZLLL(bottomSheet, f);
                                    }

                                    @Override // X.AbstractC1204590hLK
                                    public final void LIZIZ(View bottomSheet, int i2) {
                                        MutableLiveData<Boolean> mutableLiveData;
                                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                        if (i2 == 3) {
                                            C1204110hKY c1204110hKYLIZIZ = searchAiSevenSplitUIModuleC4.LIZIZ();
                                            if (c1204110hKYLIZIZ != null && (mutableLiveData = c1204110hKYLIZIZ.a) != null) {
                                                mutableLiveData.setValue(Boolean.TRUE);
                                            }
                                            if (C942103fU.LIZ) {
                                                layoutParams3.setBehavior(null);
                                            }
                                        }
                                        searchAiSevenSplitUIModuleC4.LJ(bottomSheet, i2);
                                    }
                                };
                                aiNestedBottomSheetBehavior.x.clear();
                                aiNestedBottomSheetBehavior.x.add(abstractC1204590hLK);
                            }
                            return viewGroup;
                        }
                        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
                    }
                    throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
                }
            } else {
                if (C942103fU.LIZ) {
                    i = R.layout.__res_0x7f0d2ed1;
                } else {
                    i = R.layout.__res_0x7f0d2ed0;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(searchAiSevenSplitUIModuleC4.LIZ), i, null, false);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.b_1)) != null) {
                    viewGroup2.addView(viewY3);
                    searchAiSevenSplitUIModuleC4.LJII(viewGroup);
                    int iLIZ2 = (int) searchAiSevenSplitUIModuleC4.LIZ(0.0f);
                    AbstractC1204530hLE.LJFF(iLIZ2, viewGroup);
                    final ViewGroup viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ehu);
                    viewGroup4.setBackground(null);
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewGroup4);
                    if ((bottomSheetBehaviorFrom instanceof HorizontalInterceptBottomSheetBehavior) && (horizontalInterceptBottomSheetBehavior = (HorizontalInterceptBottomSheetBehavior) bottomSheetBehaviorFrom) != null) {
                        horizontalInterceptBottomSheetBehavior.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.kha);
                        Intrinsics.checkNotNull(viewGroup4);
                        horizontalInterceptBottomSheetBehavior.d = new C0XN7() { // from class: X.05Vv
                            @Override // X.C0XN7
                            public final void LIZJ() {
                            }

                            @Override // X.C0XN7
                            public final void LIZ(float f) {
                                if (f > ScreenUtils.getScreenWidth(searchAiSevenSplitUIModuleC4.LIZ) / 2) {
                                    searchAiSevenSplitUIModuleC4.LIZ.finish();
                                    return;
                                }
                                ViewGroup viewGroup5 = viewGroup4;
                                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup5, "translationY", viewGroup5.getTranslationY(), 0.0f);
                                objectAnimatorOfFloat.setDuration(200L);
                                objectAnimatorOfFloat.start();
                            }

                            @Override // X.C0XN7
                            public final void LIZIZ(float f, float f2) {
                                if (Math.abs(f) > Math.abs(f2) && f > 0.0f) {
                                    viewGroup4.setTranslationY(f);
                                }
                            }
                        };
                    }
                    ViewGroup.LayoutParams layoutParams4 = viewGroup4.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
                    final CoordinatorLayout.LayoutParams layoutParams5 = (CoordinatorLayout.LayoutParams) layoutParams4;
                    layoutParams5.setBehavior(horizontalInterceptBottomSheetBehavior);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup4, layoutParams5);
                    if (horizontalInterceptBottomSheetBehavior != null) {
                        horizontalInterceptBottomSheetBehavior.setPeekHeight(iLIZ2);
                        horizontalInterceptBottomSheetBehavior.setSkipCollapsed(true);
                        horizontalInterceptBottomSheetBehavior.setFitToContents(false);
                        horizontalInterceptBottomSheetBehavior.setHideable(true);
                        horizontalInterceptBottomSheetBehavior.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0hLF
                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onSlide(View bottomSheet, float f) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                if (f >= 0.0f) {
                                    AbstractC1204530hLE.LJFF((int) searchAiSevenSplitUIModuleC4.LIZ(f), bottomSheet);
                                }
                                searchAiSevenSplitUIModuleC4.LIZLLL(bottomSheet, f);
                            }

                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onStateChanged(View bottomSheet, int i2) {
                                MutableLiveData<Boolean> mutableLiveData;
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                if (i2 != 1) {
                                    if (i2 != 3) {
                                        if (i2 == 6) {
                                            horizontalInterceptBottomSheetBehavior.setState(4);
                                        }
                                    } else {
                                        C1204110hKY c1204110hKYLIZIZ = searchAiSevenSplitUIModuleC4.LIZIZ();
                                        if (c1204110hKYLIZIZ != null && (mutableLiveData = c1204110hKYLIZIZ.a) != null) {
                                            mutableLiveData.setValue(Boolean.TRUE);
                                        }
                                        horizontalInterceptBottomSheetBehavior.d = null;
                                        boolean z2 = C942103fU.LIZ;
                                        if (C942103fU.LIZ) {
                                            layoutParams5.setBehavior(null);
                                        }
                                    }
                                } else if (searchAiSevenSplitUIModuleC4.LIZJ()) {
                                    horizontalInterceptBottomSheetBehavior.setState(3);
                                }
                                searchAiSevenSplitUIModuleC4.LJ(bottomSheet, i2);
                            }
                        });
                        return viewGroup;
                    }
                    return viewGroup;
                }
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.SearchAiActivity, com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        VideoItemParams videoItemParams;
        super.onNewIntent(intent);
        c4().getClass();
        Object obj = C1204600hLL.LIZIZ;
        if ((obj instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) obj) != null) {
            videoItemParams.mFeedContext.feedPlayerContext().LJJIII();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.SearchAiActivity, com.ss.android.ugc.aweme.search.ui.SearchBusinessBaseActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = SearchAiPartShowActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        getTheme().applyStyle(R.style.__res_0x7f120265, true);
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 28 && ((Boolean) AiSevenSplitAdaptCutoutModeExt.LIZ.getValue()).booleanValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: X.0hLJ
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    Intrinsics.checkNotNullParameter(insets, "insets");
                    return insets;
                }
            });
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SearchAiPartShowActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
