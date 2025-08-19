package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.AbstractC933230aHe;
import X.AbstractRunnableC939990aSY;
import X.C1690660tzJ;
import X.C374220Ef3;
import X.C932210aG0;
import X.C932530aGW;
import X.C933160aHX;
import X.C933440aHz;
import X.InterfaceC931810aFM;
import X.InterfaceC931920aFX;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.viewholder.preload.LivePreviewWidgetPreloadHelper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.preload.TriggerType;
import com.ss.android.ugc.aweme.live.settings.LiveFeedMultiTabDreamOptConfig;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.xtab.newtab.common.LiveSubMultiTabExtensionsFactory;
import com.ss.android.ugc.aweme.xtab.newtab.commonui.LiveMultiTabViewPager;
import com.ss.android.ugc.aweme.xtab.newtab.component.FeedFullScreenComponent;
import com.ss.android.ugc.aweme.xtab.newtab.data.LiveSubMultiTabFeedFragmentPanel;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptEnhancedSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPreviewLifeCycleFix;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPreviewPlayerStallFixSetting;
import com.ss.android.ugc.aweme.xtab.newtab.fragment.LiveSubMultiTabFeedFragment;
import com.ss.android.ugc.aweme.xtab.newtab.fragment.LiveSubMultiTabPagerAdapter;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes16.dex */
public final class FeedFullScreenComponent extends AbstractC933230aHe {
    public final InterfaceC931920aFX c;
    public final String d;
    public LiveMultiTabViewPager e;
    public LiveSubMultiTabPagerAdapter f;
    public int g;
    public boolean h;
    public boolean i;

    public final void LJIJ() {
        TransmitHandler transmitHandler;
        LivePreviewWidgetPreloadHelper livePreviewWidgetPreloadHelper = LivePreviewWidgetPreloadHelper.LIZ;
        TriggerType triggerType = TriggerType.LIVETAB_ENTER;
        livePreviewWidgetPreloadHelper.getClass();
        LivePreviewWidgetPreloadHelper.LIZJ(triggerType, 0);
        if (LiveTabPerformanceOptSetting.LIZ(8192) && (transmitHandler = this.b) != null) {
            transmitHandler.postDelayed(new Runnable() { // from class: X.0aHn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C928840aAZ c928840aAZ;
                    if (!this.a.h) {
                        Set<String> set = C933560aIB.LIZ;
                        if (LiveFeedMultiTabDreamOptConfig.LIZ() && LiveTabPerformanceOptSetting.LIZ(8192) && !C933560aIB.LJIIIZ) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("preloadLiveTabCommonFeedViews caller:");
                            sb.append("feed_create");
                            C932530aGW.LJ("LiveTabPreloadManager", StringBuilderCache.release(sb));
                            if (C933560aIB.LJIIIIZZ == null) {
                                Activity mainActivity = ActivityStack.getMainActivity();
                                if (mainActivity == null) {
                                    c928840aAZ = null;
                                } else {
                                    c928840aAZ = new C928840aAZ(mainActivity);
                                }
                                C933560aIB.LJIIIIZZ = c928840aAZ;
                            }
                            C928840aAZ c928840aAZ2 = C933560aIB.LJIIIIZZ;
                            if (c928840aAZ2 != null) {
                                C932530aGW.LIZ("LiveTabAsyncInflater", "preloadLiveTabCommonFeedViews");
                                C673850QOm c673850QOmLJ = c928840aAZ2.LJ();
                                int iLIZ = LiveOuterService.LLLLLLIL().LJJJJI().LIZ("homepage_tablive");
                                ArrayList arrayList = new ArrayList();
                                if (iLIZ != 0) {
                                    arrayList.add(Integer.valueOf(iLIZ));
                                }
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    c673850QOmLJ.LIZ(((Number) it.next()).intValue(), LiveTabPerformanceOptEnhancedSetting.LIZ().LJFF());
                                }
                                c673850QOmLJ.LIZIZ.LIZLLL(c673850QOmLJ, 0L);
                            }
                            C933560aIB.LJIIIZ = true;
                        }
                        if (C933330aHo.LIZIZ) {
                            C932530aGW.LJ("LiveTabChannelSubFeedPreloadHelper", "preloadSubFeedPanel");
                            LiveSubMultiTabExtensionsFactory liveSubMultiTabExtensionsFactory = new LiveSubMultiTabExtensionsFactory();
                            C933330aHo.LIZ = new Pair<>(liveSubMultiTabExtensionsFactory, new LiveSubMultiTabFeedFragmentPanel(liveSubMultiTabExtensionsFactory));
                        }
                    }
                }
            }, LiveTabPerformanceOptSetting.LIZIZ().LIZ());
        }
    }

    public final void LJIJI() {
        if (!LiveTabPreviewPlayerStallFixSetting.LIZ() || C932210aG0.LIZLLL()) {
            LJI(false);
            LJIILLIIL(false);
            if (LiveTabPreviewLifeCycleFix.LIZ()) {
                LJII(new C1690660tzJ(10, 2, 0));
            }
        }
    }

    @Override // X.AbstractC933230aHe
    public final void LJIIIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedFullScreenComponent(InterfaceC931920aFX liveTabChannelContext) {
        super(liveTabChannelContext);
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        this.c = liveTabChannelContext;
        this.d = "FeedFullScreenComponent";
    }

    @Override // X.AbstractC933230aHe
    public final boolean LIZ(boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        LiveSubMultiTabPagerAdapter liveSubMultiTabPagerAdapter;
        LiveSubMultiTabFeedFragment liveSubMultiTabFeedFragmentLJJ;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL == null || (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) || (liveSubMultiTabPagerAdapter = this.f) == null || (liveSubMultiTabFeedFragmentLJJ = liveSubMultiTabPagerAdapter.LJJ(this.g)) == null || !liveSubMultiTabFeedFragmentLJJ.Ts(z)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC933230aHe
    public final void LJFF(boolean z) {
        LiveSubMultiTabFeedFragment liveSubMultiTabFeedFragmentLJJ;
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePageResume ");
        sb.append(z);
        C932530aGW.LJ(str, StringBuilderCache.release(sb));
        LiveSubMultiTabPagerAdapter liveSubMultiTabPagerAdapter = this.f;
        if (liveSubMultiTabPagerAdapter != null && (liveSubMultiTabFeedFragmentLJJ = liveSubMultiTabPagerAdapter.LJJ(this.g)) != null) {
            liveSubMultiTabFeedFragmentLJJ.handlePageResume(z);
        }
    }

    @Override // X.AbstractC933230aHe
    public final void LJI(boolean z) {
        LiveSubMultiTabFeedFragment liveSubMultiTabFeedFragmentLJJ;
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePageStop ");
        sb.append(z);
        C932530aGW.LJ(str, StringBuilderCache.release(sb));
        LiveSubMultiTabPagerAdapter liveSubMultiTabPagerAdapter = this.f;
        if (liveSubMultiTabPagerAdapter != null && (liveSubMultiTabFeedFragmentLJJ = liveSubMultiTabPagerAdapter.LJJ(this.g)) != null) {
            liveSubMultiTabFeedFragmentLJJ.handlePageStop(z);
        }
    }

    @Override // X.AbstractC933230aHe
    public final void LJII(C1690660tzJ c1690660tzJ) {
        LiveSubMultiTabFeedFragment liveSubMultiTabFeedFragmentLJJ;
        if (LiveTabPreviewLifeCycleFix.LIZ()) {
            String str = this.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handlePauseP ");
            sb.append(c1690660tzJ);
            C932530aGW.LJ(str, StringBuilderCache.release(sb));
            LiveSubMultiTabPagerAdapter liveSubMultiTabPagerAdapter = this.f;
            if (liveSubMultiTabPagerAdapter != null && (liveSubMultiTabFeedFragmentLJJ = liveSubMultiTabPagerAdapter.LJJ(this.g)) != null) {
                boolean zPush = SceneContextTracker.push(liveSubMultiTabFeedFragmentLJJ, "handlePauseP", "fragment");
                liveSubMultiTabFeedFragmentLJJ.handlePauseP(c1690660tzJ);
                SceneContextTracker.pop(zPush);
            }
        }
    }

    @Override // X.AbstractC933230aHe
    public final void LJIIIIZZ(C1690660tzJ c1690660tzJ) {
        LiveSubMultiTabFeedFragment liveSubMultiTabFeedFragmentLJJ;
        if (LiveTabPreviewLifeCycleFix.LIZ()) {
            String str = this.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleResumeP ");
            sb.append(c1690660tzJ);
            C932530aGW.LJ(str, StringBuilderCache.release(sb));
            LiveSubMultiTabPagerAdapter liveSubMultiTabPagerAdapter = this.f;
            if (liveSubMultiTabPagerAdapter != null && (liveSubMultiTabFeedFragmentLJJ = liveSubMultiTabPagerAdapter.LJJ(this.g)) != null) {
                boolean zPush = SceneContextTracker.push(liveSubMultiTabFeedFragmentLJJ, "handleResumeP", "fragment");
                liveSubMultiTabFeedFragmentLJJ.handleResumeP(c1690660tzJ);
                SceneContextTracker.pop(zPush);
            }
        }
    }

    @Override // X.AbstractC933230aHe
    public final void LJIILLIIL(boolean z) {
        LiveSubMultiTabFeedFragment liveSubMultiTabFeedFragmentLJJ;
        String str = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUserVisibleHint ");
        sb.append(z);
        C932530aGW.LJ(str, StringBuilderCache.release(sb));
        LiveSubMultiTabPagerAdapter liveSubMultiTabPagerAdapter = this.f;
        if (liveSubMultiTabPagerAdapter != null && (liveSubMultiTabFeedFragmentLJJ = liveSubMultiTabPagerAdapter.LJJ(this.g)) != null) {
            liveSubMultiTabFeedFragmentLJJ.setUserVisibleHint(z);
        }
    }

    @Override // X.AbstractC933230aHe
    public final void LJIILJJIL(View view, Bundle bundle) throws NoSuchMethodException, Resources.NotFoundException, SecurityException {
        LiveData liveData;
        InterfaceC931810aFM interfaceC931810aFM;
        Intrinsics.checkNotNullParameter(view, "view");
        this.e = (LiveMultiTabViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o3d);
        this.f = new LiveSubMultiTabPagerAdapter(this.c);
        LiveMultiTabViewPager liveMultiTabViewPager = this.e;
        if (liveMultiTabViewPager != null) {
            liveMultiTabViewPager.setCanHorizontalScroll(false);
            liveMultiTabViewPager.setAdapter(this.f);
            liveMultiTabViewPager.LIZJ(new ViewPager.OnPageChangeListener() { // from class: X.0aHd
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    MutableLiveData<Integer> mutableLiveData;
                    int iLJJII;
                    String str = this.a.d;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPageSelected ");
                    sb.append(i);
                    sb.append("， hasFirstPageSelected：");
                    sb.append(this.a.i);
                    C932530aGW.LJ(str, StringBuilderCache.release(sb));
                    FeedFullScreenComponent feedFullScreenComponent = this.a;
                    feedFullScreenComponent.getClass();
                    if (!LiveTabPerformanceOptEnhancedSetting.LIZ().LIZIZ() || feedFullScreenComponent.i) {
                        feedFullScreenComponent.LJIJI();
                    }
                    FeedFullScreenComponent feedFullScreenComponent2 = this.a;
                    feedFullScreenComponent2.g = i;
                    feedFullScreenComponent2.i = true;
                    if (!LiveTabPreviewPlayerStallFixSetting.LIZ() || C932210aG0.LIZLLL()) {
                        feedFullScreenComponent2.LJIILLIIL(true);
                        feedFullScreenComponent2.LJFF(false);
                        if (LiveTabPreviewLifeCycleFix.LIZ()) {
                            feedFullScreenComponent2.LJIIIIZZ(new C1690660tzJ(10, 2, 0));
                        }
                    }
                    LiveSubMultiTabPagerAdapter liveSubMultiTabPagerAdapter = this.a.f;
                    if (liveSubMultiTabPagerAdapter != null) {
                        liveSubMultiTabPagerAdapter.b = i;
                        liveSubMultiTabPagerAdapter.LJJIFFI().getClass();
                    }
                    LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = this.a.LIZLLL();
                    if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.l) != null) {
                        FeedFullScreenComponent feedFullScreenComponent3 = this.a;
                        LiveSubMultiTabPagerAdapter liveSubMultiTabPagerAdapter2 = feedFullScreenComponent3.f;
                        if (liveSubMultiTabPagerAdapter2 != null) {
                            iLJJII = liveSubMultiTabPagerAdapter2.LJJII(feedFullScreenComponent3.g);
                        } else {
                            iLJJII = -1;
                        }
                        mutableLiveData.setValue(Integer.valueOf(iLJJII));
                    }
                }
            });
            C933440aHz c933440aHzLIZJ = LIZJ();
            if (c933440aHzLIZJ != null) {
                C374220Ef3.LIZJ(c933440aHzLIZJ, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.FeedFullScreenComponent$onViewCreated$1$2
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C933160aHX) obj).LJFF;
                    }
                }, new FeedFullScreenComponent$onViewCreated$1$3(this, liveMultiTabViewPager, null));
            }
            C933440aHz c933440aHzLIZJ2 = LIZJ();
            if (c933440aHzLIZJ2 != null) {
                C374220Ef3.LIZJ(c933440aHzLIZJ2, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.FeedFullScreenComponent$onViewCreated$1$4
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return Boolean.valueOf(((C933160aHX) obj).LIZLLL);
                    }
                }, new FeedFullScreenComponent$onViewCreated$1$5(this, null));
            }
            C933440aHz c933440aHzLIZJ3 = LIZJ();
            if (c933440aHzLIZJ3 != null) {
                C374220Ef3.LIZ(c933440aHzLIZJ3, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.FeedFullScreenComponent$onViewCreated$1$6
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C933160aHX) obj).LJIIIZ;
                    }
                }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.FeedFullScreenComponent$onViewCreated$1$7
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C933160aHX) obj).LJI;
                    }
                }, new FeedFullScreenComponent$onViewCreated$1$8(this, liveMultiTabViewPager, null));
            }
        }
        if (!LiveTabPerformanceOptEnhancedSetting.LIZ().LJ()) {
            LJIJ();
            return;
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL == null || (liveData = (LiveData) liveTabFeedCommonViewModelLIZLLL.B.getValue()) == null || (interfaceC931810aFM = (InterfaceC931810aFM) liveData.getValue()) == null) {
            return;
        }
        interfaceC931810aFM.LIZ(new AbstractRunnableC939990aSY() { // from class: X.0aHf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.d.LJIJ();
            }

            {
                super("common_holder");
            }
        });
    }
}
