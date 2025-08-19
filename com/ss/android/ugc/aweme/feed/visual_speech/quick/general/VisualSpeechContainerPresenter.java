package com.ss.android.ugc.aweme.feed.visual_speech.quick.general;

import X.C085X;
import X.C1214150hak;
import X.C13353054i;
import X.C19VF;
import X.C19VI;
import X.C19VN;
import X.C19VQ;
import X.C1CUO;
import X.InterfaceC2138408Jf;
import X.InterfaceC2138508Jg;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AObserverS401S0200000_44;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.visual_speech.constant.VisualSpeechPanelLifecycle;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.VisualSpeechPresenterParent;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.general.VisualSpeechContainerPresenter;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.widget.AnimatedConstraintLayout;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.widget.VisualSpeechCoordinatorLayout;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.views.AutoRTLImageView;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes40.dex */
public final class VisualSpeechContainerPresenter extends VisualSpeechPresenterParent {
    public AutoRTLImageView k;

    /* JADX WARN: Type inference failed for: r2v5, types: [T, android.view.View, com.ss.android.ugc.aweme.feed.visual_speech.ui.widget.VisualSpeechCoordinatorLayout, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.feed.visual_speech.quick.VisualSpeechPresenterParent
    public final void LJJIJIL(final C19VI panelParams) throws Resources.NotFoundException {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Float> mutableLiveData2;
        MutableLiveData<VisualSpeechPanelLifecycle> mutableLiveData3;
        QLiveData<Boolean> qLiveData;
        FragmentManager childFragmentManager;
        DuxTabLayout.Tab tabLJIIJ;
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        AnimatedConstraintLayout animatedConstraintLayout = (AnimatedConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.e6l);
        if (animatedConstraintLayout != null) {
            animatedConstraintLayout.setFixedHeightValue(panelParams.c);
            animatedConstraintLayout.setOnTranslationYChangeListener(new InterfaceC2138408Jf(this) { // from class: X.19Ut
                public final /* synthetic */ VisualSpeechContainerPresenter LIZIZ;

                {
                    this.LIZIZ = this;
                }

                @Override // X.InterfaceC2138408Jf
                public final void LIZ(float f) {
                    MutableLiveData<Integer> mutableLiveData4;
                    float f2 = panelParams.c - f;
                    C19VF c19vf = this.LIZIZ.i;
                    if (c19vf != null && (mutableLiveData4 = c19vf.h) != null) {
                        mutableLiveData4.setValue(Integer.valueOf((int) f2));
                    }
                    this.LIZIZ.LJJIJLIJ(f2 / r1.c, panelParams);
                }
            });
            animatedConstraintLayout.setTranslationYStartListener(new C085X() { // from class: X.19Uo
                @Override // X.C085X
                public final void LIZ(float f, float f2) {
                    MutableLiveData<Pair<Float, Float>> mutableLiveData4;
                    C19VF c19vf = this.LIZ.i;
                    if (c19vf != null && (mutableLiveData4 = c19vf.i) != null) {
                        mutableLiveData4.setValue(TuplesKt.to(Float.valueOf(f), Float.valueOf(f2)));
                    }
                }
            });
            animatedConstraintLayout.setOnStateChangeListener(new InterfaceC2138508Jg() { // from class: X.19VR
                @Override // X.InterfaceC2138508Jg
                public final void onStateChange(int i) {
                    MutableLiveData<Integer> mutableLiveData4;
                    C19VF c19vf = this.LIZ.i;
                    if (c19vf != null && (mutableLiveData4 = c19vf.j) != null) {
                        mutableLiveData4.setValue(Integer.valueOf(i));
                    }
                }
            });
            animatedConstraintLayout.setTopCorner(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            AnimatedConstraintLayout.E1(animatedConstraintLayout);
        }
        DuxTabLayout duxTabLayout = (DuxTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4x__res_0x7f0ac87c);
        duxTabLayout.setSelectedTabHorizontalPadding((int) UIUtils.dip2Px(getView().getContext(), 12.0f));
        ViewPager viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4ya_res_0x7f0ac87d);
        Fragment fragment = this.h;
        if (fragment != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
            final C19VN c19vn = new C19VN(this.g, this.i, childFragmentManager);
            viewPager.setAdapter(c19vn);
            viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.19VO
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    Integer numValueOf;
                    Integer numValueOf2;
                    Aweme aweme;
                    String searchId;
                    String aid;
                    Aweme aweme2;
                    String searchId2;
                    String aid2;
                    if (i >= 0 && i < c19vn.b.size()) {
                        C19VQ c19vq = c19vn.b.get(i);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onPageSelected: tabId: ");
                        String searchResultId = null;
                        if (c19vq != null) {
                            numValueOf = Integer.valueOf(c19vq.LIZ);
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        StringBuilderCache.release(sb);
                        if (c19vq != null) {
                            numValueOf2 = Integer.valueOf(c19vq.LIZ);
                        } else {
                            numValueOf2 = null;
                        }
                        String str = "";
                        if (numValueOf2 != null) {
                            if (numValueOf2.intValue() == 0) {
                                FragmentActivity fragmentActivityActivity = this.getQContext().activity();
                                C19VI c19vi = this.g;
                                if (c19vi != null) {
                                    aweme2 = c19vi.getAweme();
                                } else {
                                    aweme2 = null;
                                }
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("aweme_type", "video_total_text");
                                eventMapBuilderNewBuilder.appendParam("action_type", "click_abstract_tab");
                                eventMapBuilderNewBuilder.appendParam("enter_from", "general_search");
                                if (aweme2 != null && (aid2 = aweme2.getAid()) != null) {
                                    str = aid2;
                                }
                                eventMapBuilderNewBuilder.appendParam("group_id", str);
                                if (fragmentActivityActivity != null) {
                                    C1994307ko.b.getClass();
                                    searchId2 = C562730LvQ.LIZ(fragmentActivityActivity).getSearchId();
                                } else {
                                    searchId2 = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("search_id", searchId2);
                                if (fragmentActivityActivity != null) {
                                    C1994307ko.b.getClass();
                                    searchResultId = C562730LvQ.LIZ(fragmentActivityActivity).getSearchResultId();
                                }
                                eventMapBuilderNewBuilder.appendParam("search_result_id", searchResultId);
                                eventMapBuilderNewBuilder.appendParam("is_fullscreen", ProfileManager.VERSION);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker", "com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker", "reportClickTabAbstract", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", ProfileManager.VERSION);
                                return;
                            }
                            if (numValueOf2.intValue() != 2) {
                                return;
                            }
                            FragmentActivity fragmentActivityActivity2 = this.getQContext().activity();
                            C19VI c19vi2 = this.g;
                            if (c19vi2 != null) {
                                aweme = c19vi2.getAweme();
                            } else {
                                aweme = null;
                            }
                            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder2.appendParam("aweme_type", "video_total_text");
                            eventMapBuilderNewBuilder2.appendParam("action_type", "click_text_tab");
                            eventMapBuilderNewBuilder2.appendParam("enter_from", "general_search");
                            if (aweme != null && (aid = aweme.getAid()) != null) {
                                str = aid;
                            }
                            eventMapBuilderNewBuilder2.appendParam("group_id", str);
                            if (fragmentActivityActivity2 != null) {
                                C1994307ko.b.getClass();
                                searchId = C562730LvQ.LIZ(fragmentActivityActivity2).getSearchId();
                            } else {
                                searchId = null;
                            }
                            eventMapBuilderNewBuilder2.appendParam("search_id", searchId);
                            if (fragmentActivityActivity2 != null) {
                                C1994307ko.b.getClass();
                                searchResultId = C562730LvQ.LIZ(fragmentActivityActivity2).getSearchResultId();
                            }
                            eventMapBuilderNewBuilder2.appendParam("search_result_id", searchResultId);
                            eventMapBuilderNewBuilder2.appendParam("is_fullscreen", ProfileManager.VERSION);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker", "com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker", "reportClickTabVideoFullText", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", ProfileManager.VERSION);
                        }
                    }
                }
            });
            duxTabLayout.setupWithViewPager(viewPager);
            if (c19vn.getCount() == 1) {
                duxTabLayout.setTabTextSize(UIUtils.dip2Px(getView().getContext(), 17.0f));
                duxTabLayout.setSelectedTabIndicatorHeight(0);
            } else {
                ArrayList<C19VQ> arrayList = c19vn.b;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    C19VI c19vi = this.g;
                    if (c19vi != null && arrayList.get(i).LIZ == c19vi.l && (tabLJIIJ = duxTabLayout.LJIIJ(i)) != null) {
                        tabLJIIJ.LIZ();
                    }
                }
            }
            duxTabLayout.LIZIZ(new C1CUO() { // from class: X.19VS
                @Override // X.C1CUO
                public final void LIZ(DuxTabLayout.Tab tab) {
                }

                @Override // X.C1CUO
                public final void LIZIZ(DuxTabLayout.Tab tab) {
                }

                @Override // X.C1CUO
                public final void LIZJ(DuxTabLayout.Tab tab) {
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4x9_res_0x7f0ac878), new ACListenerS40S0100000_2(this, 2163));
        }
        this.k = (AutoRTLImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4x8_res_0x7f0ac877);
        int statusBarHeight = StatusBarUtil.getStatusBarHeight();
        AutoRTLImageView autoRTLImageView = this.k;
        C1214150hak.LJIIIIZZ(autoRTLImageView, C1214150hak.LIZLLL(autoRTLImageView) + statusBarHeight);
        AutoRTLImageView autoRTLImageView2 = this.k;
        if (autoRTLImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView2, new ACListenerS40S0100000_2(this, 2162));
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r2 = (VisualSpeechCoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.e7__res_0x7f0a25cb);
        objectRef.element = r2;
        Intrinsics.checkNotNull(r2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, new ACListenerS16S0200000_2((Object) r2, this, 555));
        Fragment fragment2 = this.h;
        if (fragment2 != null) {
            FeedItemFragmentVM feedItemFragmentVM = this.j;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
                LifecycleOwner viewLifecycleOwner = fragment2.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                qLiveData.observe(viewLifecycleOwner, new AObserverS401S0200000_44(panelParams, this, 1));
            }
            C19VF c19vf = this.i;
            if (c19vf != null && (mutableLiveData3 = c19vf.k) != null) {
                mutableLiveData3.observe(fragment2.getViewLifecycleOwner(), new C13353054i(new ALambdaS928S0100000_44(objectRef, (Ref.ObjectRef<VisualSpeechCoordinatorLayout>) 131)));
            }
            C19VF c19vf2 = this.i;
            if (c19vf2 != null && (mutableLiveData2 = c19vf2.g) != null) {
                mutableLiveData2.observe(fragment2.getViewLifecycleOwner(), new C13353054i(new ALambdaS517S0200000_44(this, panelParams, 28)));
            }
            C19VF c19vf3 = this.i;
            if (c19vf3 != null && (mutableLiveData = c19vf3.f) != null) {
                mutableLiveData.observe(fragment2.getViewLifecycleOwner(), new C13353054i(new ALambdaS492S0200000_19(panelParams, fragment2, 84)));
            }
        }
    }

    public final void LJJIJLIJ(float f, C19VI c19vi) {
        if (!Intrinsics.areEqual(c19vi.f, "auto_click_search_abstract") && !Intrinsics.areEqual(c19vi.f, "auto_click_search_full_text")) {
            return;
        }
        AutoRTLImageView autoRTLImageView = this.k;
        if (autoRTLImageView != null) {
            autoRTLImageView.setAlpha(f);
        }
        if (f == 0.0f) {
            AutoRTLImageView autoRTLImageView2 = this.k;
            if (autoRTLImageView2 != null) {
                autoRTLImageView2.setVisibility(8);
                return;
            }
            return;
        }
        AutoRTLImageView autoRTLImageView3 = this.k;
        if (autoRTLImageView3 == null) {
            return;
        }
        autoRTLImageView3.setVisibility(0);
    }
}
