package com.ss.android.ugc.aweme.mix.recommend.component;

import X.C094Z;
import X.C0LMC;
import X.C1351240l9r;
import X.C20279914Gs;
import X.C554090LhU;
import X.C846803Cl;
import X.InterfaceC1659530tB6;
import X.InterfaceC21624819dL;
import X.InterfaceC555720Lk7;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.mix.recommend.component.CompilationRecommendPageComponent;
import com.ss.android.ugc.aweme.mix.recommend.component.GuideStatus;
import com.ss.android.ugc.aweme.mix.recommend.fragment.RelatedCompilationPageFragment;
import com.ss.android.ugc.aweme.mix.recommend.model.RecommendPageSwipeGuideManage;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public final class CompilationRecommendPageComponent extends AbsFeedComponent {
    public final Lazy j;
    public final Lazy k;
    public VerticalViewPager l;

    /* renamed from: m, reason: collision with root package name */
    public View f11301m;
    public GuideStatus n;
    public Job o;
    public boolean p;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "CompilationRecommendPageComponent";
    }

    public final void LJL() {
        VerticalViewPager verticalViewPager = this.l;
        if (verticalViewPager != null) {
            verticalViewPager.setPadding(0, 0, 0, 0);
            verticalViewPager.setClipToPadding(true);
            verticalViewPager.setPageMargin(0);
        }
        LJLIL();
        View view = this.f11301m;
        if (view != null) {
            view.setVisibility(8);
        }
        this.n = GuideStatus.HIDE;
    }

    public final void LJLIL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
        VerticalViewPager verticalViewPager = this.l;
        if (verticalViewPager != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(verticalViewPager, 0)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.setClipToOutline(false);
        }
        VerticalViewPager verticalViewPager2 = this.l;
        if (verticalViewPager2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(verticalViewPager2, 1)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setClipToOutline(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        MutableLiveData<Pair<Boolean, String>> mutableLiveData;
        super.onResume();
        C846803Cl c846803Cl = (C846803Cl) this.j.getValue();
        if (c846803Cl != null && (mutableLiveData = c846803Cl.b) != null) {
            mutableLiveData.setValue(TuplesKt.to(Boolean.FALSE, ""));
        }
        this.a.feedPlayerContext().LJIIJ().setSpeed(1.0f);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        Context context;
        IFeedViewHolder currentViewHolder;
        IFeedPlayerView feedPlayerView;
        View videoView;
        VerticalViewPager verticalViewPager;
        VideoItemParams videoItemParams;
        C20279914Gs c20279914Gs;
        LifecycleCoroutineScope lifecycleScope;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
        if ((LJJLIL() == 0 || LJJLIL() == 1) && this.p && (context = getContext()) != null && (currentViewHolder = getCurrentViewHolder()) != null && (feedPlayerView = currentViewHolder.getFeedPlayerView()) != null && (videoView = feedPlayerView.getVideoView()) != null && (verticalViewPager = this.l) != null) {
            if (LJJLIL() == 0) {
                this.p = false;
            }
            IFeedViewHolder currentViewHolder2 = getCurrentViewHolder();
            if (currentViewHolder2 != null && (videoItemParams = currentViewHolder2.getVideoItemParams()) != null && (c20279914Gs = videoItemParams.mFeedAllScreenHelper) != null) {
                c20279914Gs.LJIJJ(context, getCurrentAweme(), videoView, null, verticalViewPager.getHeight(), verticalViewPager.getWidth(), "compilation_recommend");
            }
        }
        Job jobLaunchWhenResumed = null;
        if (LJJLIL() < 1 && this.n == GuideStatus.DEFAULT && ((Keva) RecommendPageSwipeGuideManage.LIZ.getValue()).getInt("key_recommend_page_guide_show", 0) < 3) {
            View view = this.f11301m;
            if (view == null || view.getVisibility() != 0) {
                VerticalViewPager verticalViewPager2 = this.l;
                if (verticalViewPager2 != null) {
                    verticalViewPager2.setClipToPadding(false);
                    this.n = GuideStatus.SHOW;
                    verticalViewPager2.setPadding(0, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                RecommendPageSwipeGuideManage.LIZ("key_recommend_page_guide_show", false);
                View view2 = this.f11301m;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }
            VerticalViewPager verticalViewPager3 = this.l;
            if (verticalViewPager3 != null) {
                verticalViewPager3.setPageMargin(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            VerticalViewPager verticalViewPager4 = this.l;
            if (verticalViewPager4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(verticalViewPager4, 0)) != null) {
                ViewExtensionsKt.clipCorner(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            VerticalViewPager verticalViewPager5 = this.l;
            if (verticalViewPager5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(verticalViewPager5, 1)) != null) {
                ViewExtensionsKt.clipCorner(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            Fragment fragment = getFragment();
            if (fragment != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) != null) {
                jobLaunchWhenResumed = lifecycleScope.launchWhenResumed(new CompilationRecommendPageComponent$startTimer$1(this, null));
            }
            this.o = jobLaunchWhenResumed;
            this.p = true;
        } else if (this.n == GuideStatus.SHOW) {
            Job job = this.o;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            LJL();
        }
        if (LJJLIL() != 0) {
            RecommendPageSwipeGuideManage.LIZ("key_recommend_page_guide_show", true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompilationRecommendPageComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 345));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 625));
        this.n = GuideStatus.DEFAULT;
    }

    public final void LJJZ(String str) {
        String mixId;
        Aweme aweme;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "compilation_play");
        C846803Cl c846803Cl = (C846803Cl) this.j.getValue();
        String str2 = null;
        if (c846803Cl != null && (aweme = c846803Cl.a) != null) {
            mixId = aweme.getMixId();
        } else {
            mixId = null;
        }
        eventMapBuilderNewBuilder.appendParam("compilation_id", mixId);
        MixStruct mixStructYk1 = ((C554090LhU) this.k.getValue()).Yk1();
        if (mixStructYk1 != null) {
            str2 = mixStructYk1.mixId;
        }
        eventMapBuilderNewBuilder.appendParam("pre_compilation_id", str2);
        eventMapBuilderNewBuilder.appendParam("compilation_more_rank", LJJLIL());
        eventMapBuilderNewBuilder.appendParam("exit_method", str);
        eventMapBuilderNewBuilder.appendParam("previous_page", "compilation_play");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_more_compilation_tab", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.recommend.component.CompilationRecommendPageComponent", "com.ss.android.ugc.aweme.mix.recommend.component.CompilationRecommendPageComponent", "onExitMoreCompilation", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView;
        C1351240l9r c1351240l9r;
        C0LMC c0lmc;
        VerticalViewPager verticalViewPager = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ppt);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.f11301m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ppu);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        C094Z.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 12, 12, 1.15f, 1.3f);
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ppv);
        } else {
            textView = null;
        }
        C094Z.LIZLLL(textView, 12.0f, 1.15f, 1.3f);
        if (view != null) {
            verticalViewPager = (VerticalViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.viewpager);
        }
        this.l = verticalViewPager;
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        VerticalViewPager verticalViewPager2 = this.l;
        if (verticalViewPager2 != null) {
            verticalViewPager2.LJIIIIZZ(new InterfaceC21624819dL() { // from class: X.0Lk4
                @Override // X.InterfaceC21624819dL
                public final void LIZ(Float f, Float f2, Integer num) {
                    VerticalViewPager verticalViewPager3;
                    VerticalViewPager verticalViewPager4;
                    VerticalViewPager verticalViewPager5;
                    if (num != null) {
                        if (num.intValue() == 0) {
                            Ref.FloatRef floatRef2 = floatRef;
                            Intrinsics.checkNotNull(f2);
                            floatRef2.element = f2.floatValue();
                            return;
                        }
                        if (num.intValue() == 1) {
                            if (this.LJJLIL() == 0 && ((((verticalViewPager4 = this.l) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(verticalViewPager4) == 0) || ((verticalViewPager5 = this.l) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(verticalViewPager5) == MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))) && f2.floatValue() - floatRef.element > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))) {
                                this.LJJZ("slide_down");
                                this.LJJLIIJ().finish();
                            }
                            if (this.LJJLIL() == 0 && ((verticalViewPager3 = this.l) == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(verticalViewPager3) > 0)) {
                                float f3 = floatRef.element;
                                Intrinsics.checkNotNull(f2);
                                if (f3 - f2.floatValue() > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                                    CompilationRecommendPageComponent compilationRecommendPageComponent = this;
                                    if (compilationRecommendPageComponent.n == GuideStatus.SHOW) {
                                        compilationRecommendPageComponent.LJL();
                                    }
                                }
                            }
                            floatRef.element = 0.0f;
                            return;
                        }
                        num.intValue();
                    }
                }
            });
        }
        Fragment fragmentP = this.a.getFragmentP();
        if ((fragmentP instanceof RelatedCompilationPageFragment) && (c1351240l9r = (C1351240l9r) fragmentP) != null && (c0lmc = c1351240l9r.u) != null) {
            c0lmc.f1648Y = new InterfaceC555720Lk7() { // from class: X.0Lk6
                @Override // X.InterfaceC555720Lk7
                public final void onBackPressed() {
                    this.LIZ.LJJZ("other");
                }
            };
        }
    }
}
