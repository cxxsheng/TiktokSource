package com.ss.android.ugc.aweme.watchlater.quick.presenter;

import X.AbstractC564900Lyv;
import X.C0BIQ;
import X.C1214150hak;
import X.C1499105n8;
import X.C1501105nS;
import X.C1987907jm;
import X.C565130LzI;
import X.C979103lS;
import X.InterfaceC2287851Ea4;
import X.RunnableC565100LzF;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS116S0300000_2;
import Y.AObjectS151S0100000_13;
import Y.AUListenerS212S0200000_6;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState;
import com.ss.android.ugc.aweme.watchlater.quick.presenter.WatchLaterPageAnimationPresenter;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class WatchLaterPageAnimationPresenter extends AbstractWatchLaterPresenter {
    public ValueAnimator k;
    public RunnableC565100LzF l;
    public boolean n;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 737));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 736));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 349));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 738));

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS151S0100000_13 f13703m = new AObjectS151S0100000_13(this, 114);

    public final View a0() {
        return (View) this.h.getValue();
    }

    public final View b0() {
        return (View) this.g.getValue();
    }

    public final DmtStatusView getStatusView() {
        return (DmtStatusView) this.j.getValue();
    }

    public final void e0() {
        View view = (View) this.i.getValue();
        if (view != null) {
            ViewExtensionsKt.LJIIIIZZ(view);
        }
        View view2 = (View) this.i.getValue();
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 4394));
        }
        TextView textView = (TextView) this.i.getValue();
        if (textView != null) {
            C1501105nS.LIZJ(textView, 14.0f, 0.0f, 6);
        }
    }

    public final void i0() {
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            statusView.reset();
        }
        View viewA0 = a0();
        if (viewA0 != null) {
            ViewExtensionsKt.makeGone(viewA0);
        }
        View view = (View) this.i.getValue();
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        View viewB0 = b0();
        if (viewB0 != null) {
            C1214150hak.LJIIIIZZ(viewB0, 0);
        }
        View viewB02 = b0();
        if (viewB02 != null) {
            viewB02.setTranslationY(0.0f);
        }
    }

    public final void c0() {
        SmartRefreshLayout smartRefreshLayout;
        InterfaceC2287851Ea4 refreshFooter;
        View view;
        List<Aweme> listZk1;
        WatchLaterRecommendVM watchLaterRecommendVMX;
        SmartRefreshLayout smartRefreshLayout2;
        InterfaceC2287851Ea4 refreshFooter2;
        View view2;
        WatchLaterRecommendVM watchLaterRecommendVMX2 = X();
        if (watchLaterRecommendVMX2 == null || (listZk1 = watchLaterRecommendVMX2.Zk1()) == null || listZk1.isEmpty() || ((watchLaterRecommendVMX = X()) != null && !watchLaterRecommendVMX.a)) {
            C2Feed c2FeedV = V();
            if (c2FeedV != null && (smartRefreshLayout = c2FeedV.f) != null && (refreshFooter = smartRefreshLayout.getRefreshFooter()) != null && (view = refreshFooter.getView()) != null) {
                ViewExtensionsKt.LJIIIIZZ(view);
                return;
            }
            return;
        }
        C2Feed c2FeedV2 = V();
        if (c2FeedV2 == null || (smartRefreshLayout2 = c2FeedV2.f) == null || (refreshFooter2 = smartRefreshLayout2.getRefreshFooter()) == null || (view2 = refreshFooter2.getView()) == null) {
            return;
        }
        ViewExtensionsKt.makeGone(view2);
    }

    public final void d0() {
        int height = getView().getHeight();
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            ValueAnimator valueAnimator = this.k;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
            }
            this.n = false;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 250, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            valueAnimatorOfInt.setDuration(400L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS212S0200000_6(statusView, this, 7));
            this.k = valueAnimatorOfInt;
        }
    }

    public final void f0() {
        DuxTextView duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        List<Aweme> listEmptyList;
        WatchLaterRecommendVM watchLaterRecommendVMX;
        MutableLiveData<List<Aweme>> mutableLiveData;
        View viewA0 = a0();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (viewA0 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewA0, R.id.kod);
        } else {
            duxTextView = null;
        }
        View viewA02 = a0();
        if (viewA02 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewA02, R.id.t1i);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        WatchLaterRecommendVM watchLaterRecommendVMX2 = X();
        if (watchLaterRecommendVMX2 == null || (listEmptyList = watchLaterRecommendVMX2.Zk1()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        View viewA03 = a0();
        if (viewA03 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewA03, R.id.cjk);
        }
        View viewA04 = a0();
        if (viewA04 != null) {
            ViewExtensionsKt.LJIIIIZZ(viewA04);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 4395));
        }
        if (listEmptyList.isEmpty()) {
            if (duxTextView != null) {
                ViewExtensionsKt.makeGone(duxTextView);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            ComponentActivity componentActivity = (ComponentActivity) this.c.getValue();
            if (componentActivity != null && (watchLaterRecommendVMX = X()) != null && (mutableLiveData = watchLaterRecommendVMX.d) != null) {
                mutableLiveData.observe(componentActivity, new AObjectS116S0300000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, duxTextView, this, 2));
                return;
            }
            return;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        if (duxTextView != null) {
            ViewExtensionsKt.LJIIIIZZ(duxTextView);
        }
        boolean zIsPersonalRecommendOn = ComplianceBusinessServiceImpl.LIZ().isPersonalRecommendOn();
        if (!C1987907jm.LIZIZ && !zIsPersonalRecommendOn) {
            if (duxTextView == null) {
                return;
            }
            duxTextView.setText("推荐可以添加至稍后再看的视频");
        } else {
            if (duxTextView == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(listEmptyList.size());
            sb.append("条未看完视频，可添加至稍后再看");
            duxTextView.setText(StringBuilderCache.release(sb));
        }
    }

    public final void Y(boolean z) {
        int i;
        int size;
        WatchLaterRecommendVM watchLaterRecommendVMX;
        Set<String> setKl1;
        if (z) {
            WatchLaterDataFlow watchLaterDataFlowW = W();
            if (watchLaterDataFlowW != null) {
                i = watchLaterDataFlowW.y;
            } else {
                i = 0;
            }
            WatchLaterDataFlow watchLaterDataFlowW2 = W();
            if (watchLaterDataFlowW2 != null && (setKl1 = watchLaterDataFlowW2.kl1()) != null) {
                size = setKl1.size();
            } else {
                size = 0;
            }
            int i2 = i - size;
            if (i2 >= 0 && i2 < 4 && (watchLaterRecommendVMX = X()) != null && watchLaterRecommendVMX.a) {
                WatchLaterRecommendVM watchLaterRecommendVMX2 = X();
                if (watchLaterRecommendVMX2 != null) {
                    watchLaterRecommendVMX2.b = Boolean.TRUE;
                }
                BuildersKt__Builders_commonKt.launch$default(C565130LzI.LIZ(getQContext()), null, null, new WatchLaterPageAnimationPresenter$checkWatchLaterListRefreshStatus$1(this, i2, null), 3, null);
                return;
            }
            WatchLaterRecommendVM watchLaterRecommendVMX3 = X();
            if (watchLaterRecommendVMX3 != null) {
                watchLaterRecommendVMX3.b = Boolean.FALSE;
            }
            WatchLaterRecommendVM watchLaterRecommendVMX4 = X();
            if (watchLaterRecommendVMX4 == null) {
                return;
            }
            watchLaterRecommendVMX4.a = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.quick.presenter.AbstractWatchLaterPresenter
    public final void T(FragmentActivity act) {
        WatchLaterDataFlow watchLaterDataFlowW;
        WatchLaterDataFlow watchLaterDataFlowW2;
        AbstractC564900Lyv<T, K>.b bVar;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Integer> nextLiveData2;
        AbstractC564900Lyv<T, K>.b bVar2;
        NextLiveData<Boolean> nextLiveData3;
        AbstractC564900Lyv<T, K>.b bVar3;
        NextLiveData<Boolean> nextLiveData4;
        AbstractC564900Lyv<T, K>.b bVar4;
        NextLiveData<Boolean> nextLiveData5;
        NextLiveData<Integer> nextLiveData6;
        NextLiveData<Integer> nextLiveData7;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(act, "act");
        C2Feed c2FeedV = V();
        if (c2FeedV != null && (recyclerView = c2FeedV.getRecyclerView()) != null) {
            DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator() { // from class: X.05ny
                public final List<RecyclerView.ViewHolder> LJIIL = new ArrayList();

                @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
                public final boolean isRunning() {
                    if (((ArrayList) this.LJIIL).isEmpty() && !super.isRunning()) {
                        return false;
                    }
                    return true;
                }

                @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
                public final void endAnimations() {
                    int size = ((ArrayList) this.LJIIL).size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i = size - 1;
                            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) ((ArrayList) this.LJIIL).get(size);
                            if (viewHolder instanceof C1498605n3) {
                                viewHolder.itemView.setTranslationX(0.0f);
                            }
                            dispatchAddFinished(viewHolder);
                            ((ArrayList) this.LJIIL).remove(size);
                            if (i < 0) {
                                break;
                            } else {
                                size = i;
                            }
                        }
                    }
                    super.endAnimations();
                }

                @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
                public final void runPendingAnimations() {
                    int size;
                    super.runPendingAnimations();
                    if (((ArrayList) this.LJIIL).isEmpty() || this.LJIIL.size() - 1 < 0) {
                        return;
                    }
                    while (true) {
                        int i = size - 1;
                        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) ((ArrayList) this.LJIIL).get(size);
                        if (viewHolder instanceof C1498605n3) {
                            View itemView = viewHolder.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                            final C1498605n3 c1498605n3 = (C1498605n3) viewHolder;
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1498605n3.itemView, "translationX", 0.0f);
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.play(objectAnimatorOfFloat);
                            animatorSet.setDuration(getAddDuration());
                            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.05o0
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    dispatchAddStarting(c1498605n3);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    C1504305ny c1504305ny = this.a;
                                    C1498605n3 c1498605n32 = c1498605n3;
                                    c1504305ny.getClass();
                                    if (c1498605n32 instanceof C1498605n3) {
                                        c1498605n32.itemView.setTranslationX(0.0f);
                                    }
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    animation.getListeners().remove(this);
                                    C1504305ny c1504305ny = this.a;
                                    C1498605n3 c1498605n32 = c1498605n3;
                                    c1504305ny.getClass();
                                    if (c1498605n32 instanceof C1498605n3) {
                                        c1498605n32.itemView.setTranslationX(0.0f);
                                    }
                                    dispatchAddFinished(c1498605n3);
                                    C1504305ny c1504305ny2 = this.a;
                                    if (!c1504305ny2.isRunning()) {
                                        c1504305ny2.dispatchAnimationsFinished();
                                    }
                                }
                            });
                            animatorSet.start();
                            ((ArrayList) this.LJIIL).remove(size);
                        }
                        if (i >= 0) {
                            size = i;
                        } else {
                            return;
                        }
                    }
                }

                @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
                public final void endAnimation(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    holder.itemView.animate().cancel();
                    if (((ArrayList) this.LJIIL).remove(holder)) {
                        dispatchAddFinished(holder);
                        if (holder instanceof C1498605n3) {
                            holder.itemView.setTranslationX(0.0f);
                        }
                    }
                    super.endAnimation(holder);
                }

                @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
                public final boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
                    C2ItemViewHolder c2ItemViewHolder;
                    NextLiveData<C1499305nA> nextLiveData8;
                    C1499305nA value;
                    String aid;
                    C1B9D c1b9d;
                    Aweme aweme;
                    if ((viewHolder instanceof C1498605n3) && (c2ItemViewHolder = (C2ItemViewHolder) viewHolder) != null) {
                        C1499105n8 c1499105n8 = ((C1498605n3) viewHolder).h;
                        if (c1499105n8 != null && (nextLiveData8 = c1499105n8.f1189m) != null && (value = nextLiveData8.getValue()) != null) {
                            C2Model mCurrentData = c2ItemViewHolder.getMCurrentData();
                            if (!(mCurrentData instanceof C565010Lz6) || (c1b9d = (C1B9D) mCurrentData) == null || (aweme = c1b9d.b) == null || (aid = aweme.getAid()) == null) {
                                aid = "";
                            }
                            if (value.LIZ) {
                                Iterator<T> it = value.LIZIZ.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    Object next = it.next();
                                    if (Intrinsics.areEqual(aid, ((Aweme) next).getAid())) {
                                        if (next != null) {
                                            c2ItemViewHolder.itemView.setTranslationX(r1.getRootView().getWidth());
                                            ((ArrayList) this.LJIIL).add(viewHolder);
                                            return true;
                                        }
                                    }
                                }
                            }
                            super.animateAdd(viewHolder);
                            return true;
                        }
                        return super.animateAdd(viewHolder);
                    }
                    return super.animateAdd(viewHolder);
                }
            };
            defaultItemAnimator.setAddDuration(500L);
            recyclerView.setItemAnimator(defaultItemAnimator);
        }
        C1499105n8 c1499105n8U = U();
        if (c1499105n8U != null && (nextLiveData7 = c1499105n8U.h) != null) {
            nextLiveData7.observe(act, new C0BIQ(new ALambdaS897S0100000_13(this, 673)));
        }
        C1499105n8 c1499105n8U2 = U();
        if (c1499105n8U2 != null && (nextLiveData6 = c1499105n8U2.n) != null) {
            nextLiveData6.observe(act, new C0BIQ(new ALambdaS897S0100000_13(this, 674)));
        }
        WatchLaterDataFlow watchLaterDataFlowW3 = W();
        if ((watchLaterDataFlowW3 != null && (bVar4 = watchLaterDataFlowW3.p) != null && (nextLiveData5 = bVar4.LIZ.i) != null && Intrinsics.areEqual(nextLiveData5.getValue(), Boolean.TRUE)) || (((watchLaterDataFlowW = W()) != null && (bVar3 = watchLaterDataFlowW.p) != null && (nextLiveData4 = bVar3.LIZ.k) != null && Intrinsics.areEqual(nextLiveData4.getValue(), Boolean.TRUE)) || ((watchLaterDataFlowW2 = W()) != null && (bVar2 = watchLaterDataFlowW2.p) != null && (nextLiveData3 = bVar2.LIZ.f1661m) != null && Intrinsics.areEqual(nextLiveData3.getValue(), Boolean.TRUE)))) {
            Y(true);
            return;
        }
        C1499105n8 c1499105n8U3 = U();
        if (c1499105n8U3 != null && (nextLiveData2 = c1499105n8U3.h) != null) {
            nextLiveData2.setValue(0);
        }
        WatchLaterDataFlow watchLaterDataFlowW4 = W();
        if (watchLaterDataFlowW4 == null || (bVar = watchLaterDataFlowW4.p) == null || (nextLiveData = bVar.LIZ.i) == null) {
            return;
        }
        C979103lS.LIZ(nextLiveData, act, this.f13703m);
    }

    public final void Z(int i) {
        C2FeedState c2FeedState;
        C2Feed c2FeedV;
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            statusView.showEmpty();
        }
        View view = getView();
        if (view != null) {
            int height = view.getHeight();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareAnimation: originheight ");
            sb.append(height);
            CrashlyticsWrapper.log("WatchLaterListPage", StringBuilderCache.release(sb));
            View viewB0 = b0();
            if (viewB0 != null) {
                C1214150hak.LJIIIIZZ(viewB0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 250, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            View viewB02 = b0();
            if (viewB02 != null) {
                viewB02.setTranslationY(height - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 250, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        C2Feed c2FeedV2 = V();
        if (c2FeedV2 != null) {
            c2FeedState = c2FeedV2.p;
        } else {
            c2FeedState = null;
        }
        if (c2FeedState == C2FeedState.EMPTY && (c2FeedV = V()) != null) {
            c2FeedV.LJJIII(C2FeedState.INITIAL);
        }
        if (i <= 0) {
            DmtStatusView statusView2 = getStatusView();
            if (statusView2 != null) {
                statusView2.showEmpty();
            }
            d0();
            ValueAnimator valueAnimator = this.k;
            if (valueAnimator != null) {
                valueAnimator.setStartDelay(400L);
            }
            ValueAnimator valueAnimator2 = this.k;
            if (valueAnimator2 != null) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new Animator.AnimatorListener() { // from class: X.0LzG
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        WatchLaterPageAnimationPresenter watchLaterPageAnimationPresenter = this.a;
                        watchLaterPageAnimationPresenter.n = true;
                        ValueAnimator valueAnimator3 = watchLaterPageAnimationPresenter.k;
                        if (valueAnimator3 != null) {
                            valueAnimator3.removeAllListeners();
                        }
                        WatchLaterPageAnimationPresenter watchLaterPageAnimationPresenter2 = this.a;
                        watchLaterPageAnimationPresenter2.k = null;
                        RunnableC565100LzF runnableC565100LzF = watchLaterPageAnimationPresenter2.l;
                        if (runnableC565100LzF != null) {
                            runnableC565100LzF.run();
                        }
                    }
                });
            }
            ValueAnimator valueAnimator3 = this.k;
            if (valueAnimator3 != null) {
                valueAnimator3.start();
            }
        }
    }
}
