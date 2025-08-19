package com.ss.android.ugc.aweme.sticker.slideslip.refactor;

import X.C0GLR;
import X.C0QNC;
import X.C0RVP;
import X.C0UAZ;
import X.C1473905j4;
import X.C1773190w8Q;
import X.C1F98;
import X.C2301131EvU;
import X.C2301191Eva;
import X.C2301231Eve;
import X.C2301241Evf;
import X.C2301271Evi;
import X.C2301281Evj;
import X.C2301291Evk;
import X.C2306291F9c;
import X.C684960Qn5;
import X.C703340Rbd;
import X.C706770RhA;
import X.C707190Rhq;
import X.C707340Ri5;
import X.C772600UCh;
import X.InterfaceC699930RQu;
import X.InterpolatorC699070RNm;
import X.RunnableC2306371F9k;
import Y.AUListenerS224S0200000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideScrollOptiFrameLayout;
import com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.FlingRecyclerView;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.HorizontalDecoration;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipLoadNextStatus;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.smartscan.stickerdock.CircleProcessView;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public class BaseSlideScene extends Scene implements C0GLR {
    public static final /* synthetic */ int R = 0;
    public boolean A;
    public boolean B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public int f12818J;
    public Vibrator K;
    public Animator L;
    public final AtomicBoolean M;
    public long N;

    /* renamed from: O, reason: collision with root package name */
    public long f12819O;
    public Boolean P;
    public RunnableC2306371F9k Q;
    public final IActionConfig a;
    public final C2301191Eva b;
    public final C0RVP c;
    public Function1<? super List<View>, Unit> d;
    public View e;
    public FrameLayout f;
    public SlideScrollOptiFrameLayout g;
    public View h;
    public View i;
    public FlingRecyclerView j;
    public C703340Rbd k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public CircleProcessView f12820m;
    public View n;
    public ValueAnimator o;
    public SlipEffect p;
    public boolean q;
    public long r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public SlipBottomStatus f12821t;
    public boolean u;
    public final Set<Effect> v;
    public String w;
    public Long x;
    public String y;
    public boolean z;

    public int LLJLLIL() {
        throw null;
    }

    public int LLJLLL() {
        return R.layout.__res_0x7f0d0272;
    }

    public int LLLIIL() {
        return 0;
    }

    public void LLLILZLLLI(int i) {
    }

    public void LLLL(boolean z) {
    }

    public void LLLLIILL(boolean z) {
    }

    public void LLLLLL(int i, Effect effect) {
        throw null;
    }

    public void addStickerBarViewToSlide() {
    }

    public void changeCencterTextView(String str) {
    }

    @Override // X.C0GLR
    public int getCurrentChooseIndex() {
        return -1;
    }

    @Override // X.C0GLR
    public void hideCenterEffectTitle(int i, boolean z) {
    }

    public void initListener() {
        throw null;
    }

    public void returnStickerBarViewToStickerView() {
    }

    public void showStickerTool(boolean z, boolean z2, SlipBottomStatus slipBottomStatus) {
        throw null;
    }

    public final boolean ensureViewInitialized() {
        if (this.e != null) {
            return true;
        }
        return false;
    }

    public LinearLayoutManager LLJLIL() {
        return (LinearLayoutManager) this.G.getValue();
    }

    public final SlideScrollOptiFrameLayout LLJZIJLIL() {
        SlideScrollOptiFrameLayout slideScrollOptiFrameLayout = this.g;
        if (slideScrollOptiFrameLayout != null) {
            return slideScrollOptiFrameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootSlideSlipContainer");
        return null;
    }

    public final View LLL() {
        View view = this.e;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    public final FlingRecyclerView LLLFF() {
        FlingRecyclerView flingRecyclerView = this.j;
        if (flingRecyclerView != null) {
            return flingRecyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rvSlideSlip");
        return null;
    }

    public final NewSlideSlipAdapter LLLII() {
        return (NewSlideSlipAdapter) this.D.getValue();
    }

    public SnapHelper LLLIIIIL() {
        return (SnapHelper) this.I.getValue();
    }

    public final Set<String> getDownloadTaskStateCache() {
        return (Set) this.C.getValue();
    }

    public final HorizontalDecoration getItemDecoration() {
        return (HorizontalDecoration) this.E.getValue();
    }

    public final Pair<Effect, String> assembleCurrentEffectData() {
        Object obj = this.p;
        if (obj == null || !(obj instanceof C0QNC)) {
            return null;
        }
        C0QNC c0qnc = (C0QNC) obj;
        return TuplesKt.to(c0qnc.getEffect(), c0qnc.getTabName());
    }

    @Override // com.bytedance.scene.Scene
    public void onDestroyView() {
        super.onDestroyView();
        this.a.LLLILZJ();
        Iterator<Effect> it = this.v.iterator();
        while (it.hasNext()) {
            this.a.l(it.next());
        }
    }

    public void LLLIILIL() {
        if (!ensureViewInitialized()) {
            return;
        }
        FlingRecyclerView flingRecyclerViewLLLFF = LLLFF();
        flingRecyclerViewLLLFF.setAdapter(LLLII());
        flingRecyclerViewLLLFF.setLayoutManager(LLJLIL());
        FlingRecyclerView.LJIJJLI(flingRecyclerViewLLLFF, this.a, null, this.b, 2);
        LLLIIIIL().attachToRecyclerView(flingRecyclerViewLLLFF);
        flingRecyclerViewLLLFF.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene$getRvScrollListener$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, i);
                this.a.LLLIZZ(recyclerView, i);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, i, i2);
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                if (this.a.b.LIZIZ.LJFF.invoke().booleanValue() && this.a.b.LIZIZ.LJIILJJIL > 0) {
                    if (Math.abs(i) < this.a.b.LIZIZ.LJI.invoke().floatValue()) {
                        BaseSlideScene baseSlideScene = this.a;
                        if (baseSlideScene.N < 0) {
                            baseSlideScene.N = System.currentTimeMillis();
                        } else {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            BaseSlideScene baseSlideScene2 = this.a;
                            if (jCurrentTimeMillis - baseSlideScene2.N > baseSlideScene2.b.LIZIZ.LJIILJJIL) {
                                baseSlideScene2.LLJJL(recyclerView, new ALambdaS522S0200000_50(booleanRef, baseSlideScene2, 53), true);
                                if (!this.a.b.LIZIZ.LJIJI.invoke().booleanValue()) {
                                    this.a.N = -1L;
                                }
                            }
                        }
                    } else {
                        this.a.N = -1L;
                    }
                }
                BaseSlideScene baseSlideScene3 = this.a;
                if (baseSlideScene3.q) {
                    baseSlideScene3.doTrace();
                }
            }
        });
        flingRecyclerViewLLLFF.addItemDecoration(getItemDecoration());
        if (this.b.LIZIZ.LJ.invoke().booleanValue()) {
            flingRecyclerViewLLLFF.addItemDecoration((RecyclerView.ItemDecoration) this.F.getValue());
        }
        flingRecyclerViewLLLFF.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: X.0lYk
            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent event) {
                Intrinsics.checkNotNullParameter(rv, "rv");
                Intrinsics.checkNotNullParameter(event, "event");
                return false;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onRequestDisallowInterceptTouchEvent(boolean z) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onTouchEvent(RecyclerView rv, MotionEvent e) {
                Intrinsics.checkNotNullParameter(rv, "rv");
                Intrinsics.checkNotNullParameter(e, "e");
            }
        });
        CircleProcessView circleProcessView = this.f12820m;
        if (circleProcessView != null) {
            circleProcessView.setCircleWidth(4);
        }
        CircleProcessView circleProcessView2 = this.f12820m;
        if (circleProcessView2 != null) {
            circleProcessView2.setRadius(26);
        }
    }

    public final void hotLoadNextPage() {
        C2301291Evk c2301291EvkLJJLJLI;
        if (!ensureViewInitialized() || !this.b.LIZ.LIZJ.invoke().booleanValue() || this.a.h() || (c2301291EvkLJJLJLI = this.a.LJJLJLI()) == null || c2301291EvkLJJLJLI.LIZ == SlipLoadNextStatus.NONE) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = LLLFF().getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        if (LLLII().getItemCount() - (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() + 1) <= this.b.LIZ.LJFF.invoke().intValue()) {
            this.a.LLILZ();
        }
    }

    public final void onlyScrollToHotFirst() {
        Iterator it = ((ArrayList) LLLII().d).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if ((next instanceof C0QNC) && !(next instanceof C2301281Evj) && !(next instanceof C2301271Evi) && !(next instanceof C2301241Evf)) {
                Pair pair = TuplesKt.to(next, Integer.valueOf(i));
                if (pair != null) {
                    LLLJIL(this, ((Number) pair.getSecond()).intValue());
                    return;
                }
                return;
            }
            i = i2;
        }
    }

    public final void vibrate() {
        Activity activity;
        if (!this.b.LIZIZ.LJIIIZ.invoke().booleanValue()) {
            return;
        }
        if (this.K == null && (activity = getActivity()) != null) {
            Object systemService = activity.getSystemService("vibrator");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            this.K = (Vibrator) systemService;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Vibrator vibrator = this.K;
            if (vibrator != null) {
                vibrator.vibrate(VibrationEffect.createOneShot(35L, 100));
                return;
            }
            return;
        }
        Vibrator vibrator2 = this.K;
        if (vibrator2 == null) {
            return;
        }
        vibrator2.vibrate(35L);
    }

    public final void doTrace() {
        LinearLayoutManager linearLayoutManager;
        View view;
        int right;
        SlipEffect slipEffectLLLLJI;
        int i;
        LinearLayoutManager linearLayoutManager2;
        int i2;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        View view2;
        if (this.b.LIZIZ.LJIIL) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f12819O < 300) {
                return;
            } else {
                this.f12819O = jCurrentTimeMillis;
            }
        }
        boolean z = false;
        if (this.b.LIZIZ.LJIIJJI) {
            RecyclerView.LayoutManager layoutManager = LLLFF().getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager) != null) {
                int iFindFirstVisibleItemPosition = linearLayoutManager2.findFirstVisibleItemPosition();
                int iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
                if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                    int iLLLLIL = LLLII().LLLLIL();
                    if (this.P == null && (viewHolderFindViewHolderForAdapterPosition = LLLFF().findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition)) != null && (view2 = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
                        if (LLLIIL() >= view2.getWidth()) {
                            z = true;
                        }
                        this.P = Boolean.valueOf(z);
                    }
                    boolean zAreEqual = Intrinsics.areEqual(this.P, Boolean.TRUE);
                    int i3 = iFindFirstVisibleItemPosition + (zAreEqual ? 1 : 0);
                    int iMax = Math.max(iFindLastVisibleItemPosition - (zAreEqual ? 1 : 0), i3);
                    if (i3 > iMax) {
                        return;
                    }
                    while (true) {
                        SlipEffect slipEffectLLLLJI2 = LLLII().LLLLJI(i3);
                        if (slipEffectLLLLJI2 != null) {
                            if (iLLLLIL != -1) {
                                i2 = i3 - iLLLLIL;
                            } else {
                                i2 = i3 + 1;
                            }
                            this.a.LLLIILIL(Math.abs(i2), slipEffectLLLLJI2);
                        }
                        if (i3 != iMax) {
                            i3++;
                        } else {
                            return;
                        }
                    }
                }
            }
        } else {
            RecyclerView.LayoutManager layoutManager2 = LLLFF().getLayoutManager();
            if ((layoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager2) != null) {
                int iFindFirstVisibleItemPosition2 = linearLayoutManager.findFirstVisibleItemPosition();
                int iFindLastVisibleItemPosition2 = linearLayoutManager.findLastVisibleItemPosition();
                if (iFindFirstVisibleItemPosition2 != -1 && iFindLastVisibleItemPosition2 != -1) {
                    int iLLLIIL = LLLIIL();
                    int iLLJLLIL = LLJLLIL();
                    if (iFindFirstVisibleItemPosition2 > iFindLastVisibleItemPosition2) {
                        return;
                    }
                    while (true) {
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = LLLFF().findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition2);
                        if (viewHolderFindViewHolderForAdapterPosition2 != null && (view = viewHolderFindViewHolderForAdapterPosition2.itemView) != null) {
                            int iLLLLIL2 = LLLII().LLLLIL();
                            int left = view.getLeft();
                            if (((iLLLIIL <= left && left <= iLLJLLIL) || (iLLLIIL <= (right = view.getRight()) && right <= iLLJLLIL)) && (slipEffectLLLLJI = LLLII().LLLLJI(iFindFirstVisibleItemPosition2)) != null) {
                                if (iLLLLIL2 != -1) {
                                    i = iFindFirstVisibleItemPosition2 - iLLLLIL2;
                                } else {
                                    i = iFindFirstVisibleItemPosition2 + 1;
                                }
                                this.a.LLLIILIL(Math.abs(i), slipEffectLLLLJI);
                            }
                        }
                        if (iFindFirstVisibleItemPosition2 != iFindLastVisibleItemPosition2) {
                            iFindFirstVisibleItemPosition2++;
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    public boolean LLLLLILLIL(SlipEffect data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return true;
    }

    @Override // X.C0GLR
    public void removeDownloadTaskStateCache(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
    }

    public void setCurrentChooseEffect(SlipEffect slipEffect) {
        this.p = slipEffect;
        this.a.LLLJL(slipEffect);
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        LLLIILIL();
        initListener();
    }

    public final void switchSticker(boolean z) {
        SlipEffect slipEffect = this.p;
        if (slipEffect != null) {
            LLLLLJLJLL(this, z, slipEffect);
        } else {
            LLLLLJLJLL(this, z, C0UAZ.LIZ);
        }
    }

    public final void tryMemoryPreloadEffect(SlipEffect slipEffect) {
        if (this.f12821t == SlipBottomStatus.HORIZONTAL && (slipEffect instanceof C0QNC)) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EffectMemoryPreloader position:");
            sb.append(LLLII().LLLLL(slipEffect, true) + 1);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            this.a.a0(C2306291F9c.LIZ(slipEffect));
        }
    }

    public final void LLLJL(Configuration configuration) {
        int iLJIIIZ;
        if (this.j != null) {
            if (configuration != null) {
                iLJIIIZ = (int) UIUtils.dip2Px(configuration.screenWidthDp);
            } else {
                iLJIIIZ = C706770RhA.LJIIIZ(LLL().getContext());
            }
            int i = iLJIIIZ / 2;
            float fDip2Px = i - (UIUtils.dip2Px(50.0f) / 2);
            this.f12818J = (i - (((int) UIUtils.dip2Px(50.0f)) / 2)) - ((int) UIUtils.dip2Px(5.0f));
            NewSlideSlipAdapter newSlideSlipAdapterLLLII = LLLII();
            SlipEffect slipEffect = this.p;
            if (slipEffect == null) {
                slipEffect = C0UAZ.LIZ;
            }
            int iLLLLL = newSlideSlipAdapterLLLII.LLLLL(slipEffect, false);
            getItemDecoration().b = (int) fDip2Px;
            LLLII().notifyDataSetChanged();
            LLLJIL(this, iLLLLL);
        }
    }

    @Override // X.C0GLR
    public final void changeSlipData(List<? extends SlipEffect> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        NewSlideSlipAdapter newSlideSlipAdapterLLLII = LLLII();
        newSlideSlipAdapterLLLII.getClass();
        if (list.isEmpty()) {
            ((ArrayList) newSlideSlipAdapterLLLII.d).clear();
            newSlideSlipAdapterLLLII.notifyDataSetChanged();
            return;
        }
        List list2 = CollectionsKt___CollectionsKt.toList(newSlideSlipAdapterLLLII.d);
        ((ArrayList) newSlideSlipAdapterLLLII.d).clear();
        ((ArrayList) newSlideSlipAdapterLLLII.d).addAll(list);
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof C2301231Eve) {
                    newSlideSlipAdapterLLLII.notifyDataSetChanged();
                    return;
                }
            }
        }
        DiffUtil.calculateDiff(new C1F98(list2, list), false).dispatchUpdatesTo(newSlideSlipAdapterLLLII);
    }

    public void LLLILZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.e = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wh1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wit);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        SlideScrollOptiFrameLayout slideScrollOptiFrameLayout = (SlideScrollOptiFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(slideScrollOptiFrameLayout, "<set-?>");
        this.g = slideScrollOptiFrameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wiu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wiv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wp__res_0x7f0a94ab);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        FlingRecyclerView flingRecyclerView = (FlingRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Intrinsics.checkNotNullParameter(flingRecyclerView, "<set-?>");
        this.j = flingRecyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wiy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.l = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateViewRoot");
            viewGroup = null;
        }
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(CommonUiState.LOADING, AFLambdaS387S0000000_29.get$arr$(CameraPositionSearchWaitTime.DEFAULT)), TuplesKt.to(CommonUiState.ERROR, new ALambdaS887S0100000_3(this, 1029)));
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C703340Rbd c703340Rbd = new C703340Rbd(context, mapMapOf, CommonUiState.NONE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c703340Rbd, new FrameLayout.LayoutParams(-1, -1));
        viewGroup.addView(c703340Rbd);
        this.k = c703340Rbd;
        this.f12820m = (CircleProcessView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ger);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gdl);
    }

    public void LLJJIJIL(int i, SlipEffect data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public void LLLILZJ(int i, SlipEffect data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.C0GLR
    public void updateIndexedData(SlipEffect item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.C0RVP
    public final void onDownloading(Effect effect, Bundle bundle) {
        LLLLLL(0, effect);
        this.c.onDownloading(effect, null);
        this.v.add(effect);
    }

    public void onSuccess(Effect effect, Bundle bundle) {
        if (effect != null) {
            getDownloadTaskStateCache().remove(effect.getEffectId());
        }
        LLLLLL(100, effect);
        this.c.onSuccess(effect, null);
        this.v.remove(effect);
    }

    public final void postDelay(long j, Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (!ensureViewInitialized()) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(LLL(), runnable, j);
    }

    public void showOrHideProgressView(boolean z, boolean z2) {
        CircleProcessView circleProcessView;
        if (z) {
            CircleProcessView circleProcessView2 = this.f12820m;
            if (circleProcessView2 != null) {
                circleProcessView2.setVisibility(0);
            }
            View view = this.n;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            CircleProcessView circleProcessView3 = this.f12820m;
            if (circleProcessView3 != null) {
                circleProcessView3.setVisibility(8);
            }
            View view2 = this.n;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        if (z2 && (circleProcessView = this.f12820m) != null) {
            circleProcessView.setProcessValue(0);
        }
    }

    public final void LLJJIJIIJIL(CommonUiState state, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (!ensureViewInitialized()) {
            return;
        }
        CommonUiState commonUiState = CommonUiState.ERROR;
        C703340Rbd c703340Rbd = null;
        if (state != commonUiState && state != CommonUiState.LOADING) {
            ViewGroup viewGroup = this.l;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateViewRoot");
                viewGroup = null;
            }
            viewGroup.setVisibility(8);
            View view = this.i;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootSticker");
                view = null;
            }
            view.setVisibility(0);
            LLLLIILLL(this, true, null, 6);
        } else {
            ViewGroup viewGroup2 = this.l;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateViewRoot");
                viewGroup2 = null;
            }
            viewGroup2.setVisibility(0);
            View view2 = this.i;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootSticker");
                view2 = null;
            }
            view2.setVisibility(8);
            LLLLIILLL(this, false, null, 6);
        }
        if (state == commonUiState) {
            CukaieManifest.LJFF().d("tools_slide_slip_bottom_state_error");
            C707190Rhq.LIZ(ExceptionsKt__ExceptionsKt.stackTraceToString(new Throwable()));
        }
        C703340Rbd c703340Rbd2 = this.k;
        if (c703340Rbd2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            c703340Rbd = c703340Rbd2;
        }
        c703340Rbd.setState((Enum) state);
        if (function0 != null) {
            function0.invoke();
        }
    }

    public int LLJJJIL(List<? extends SlipEffect> list, SlipEffect slipEffect) {
        String effectId;
        Effect effectLIZ;
        Intrinsics.checkNotNullParameter(list, "list");
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            SlipEffect slipEffect2 = (SlipEffect) obj;
            if (((slipEffect2 instanceof C0UAZ) && (slipEffect instanceof C0UAZ)) || (((slipEffect2 instanceof C2301291Evk) && (slipEffect instanceof C2301291Evk)) || ((slipEffect2 instanceof C772600UCh) && (slipEffect instanceof C772600UCh)))) {
                return i;
            }
            if (C2306291F9c.LIZ(slipEffect2).getEffectId().length() > 0) {
                String effectId2 = C2306291F9c.LIZ(slipEffect2).getEffectId();
                if (slipEffect != null && (effectLIZ = C2306291F9c.LIZ(slipEffect)) != null) {
                    effectId = effectLIZ.getEffectId();
                } else {
                    effectId = null;
                }
                if (Intrinsics.areEqual(effectId2, effectId)) {
                    return i;
                }
            }
            i = i2;
        }
        return -1;
    }

    public void LLLIZZ(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.N = -1L;
        if (i == 0) {
            if (this.q) {
                LLJJL(recyclerView, null, false);
                doTrace();
                this.q = false;
                hotLoadNextPage();
            }
        } else if (2 == i) {
            this.q = true;
            this.a.LJJLI();
        } else if (i == 1) {
            this.r = System.currentTimeMillis();
            this.s = 0;
            this.q = true;
        }
        if (this.q) {
            showOrHideProgressView(false, false);
        } else {
            this.r = -1L;
            this.s = 0;
        }
    }

    public static void LLLJIL(final BaseSlideScene baseSlideScene, int i) {
        int i2;
        if (baseSlideScene.e != null && baseSlideScene.j != null) {
            float fLJIIIZ = (C706770RhA.LJIIIZ(baseSlideScene.LLL().getContext()) / 2) - (UIUtils.dip2Px(50.0f) / 2);
            if (i <= Math.ceil(fLJIIIZ / (UIUtils.dip2Px(50.0f) + (UIUtils.dip2Px(5.0f) * r2))) - 1 && baseSlideScene.getItemDecoration().b != (i2 = (int) fLJIIIZ)) {
                baseSlideScene.getItemDecoration().b = i2;
                baseSlideScene.LLLFF().invalidateItemDecorations();
            }
            if (baseSlideScene.f12818J <= 0 && baseSlideScene.ensureViewInitialized()) {
                baseSlideScene.f12818J = (C706770RhA.LJIIIZ(baseSlideScene.LLL().getContext()) / 2) - ((((int) UIUtils.dip2Px(50.0f)) / 2) + ((int) UIUtils.dip2Px(5.0f)));
            }
            RecyclerView.LayoutManager layoutManager = baseSlideScene.LLLFF().getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, baseSlideScene.f12818J);
            baseSlideScene.LLLILZLLLI(i);
            baseSlideScene.postDelay(500L, new Runnable() { // from class: X.1Ewy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.doTrace();
                }
            });
        }
    }

    public final void changeViewStatusByPanelOpenOrClose(SlipBottomStatus slipBottomStatus, boolean z) {
        Number numberValueOf;
        if (!ensureViewInitialized()) {
            return;
        }
        if (ensureViewInitialized() && slipBottomStatus != this.f12821t) {
            if (slipBottomStatus == SlipBottomStatus.HORIZONTAL) {
                float fLJIIIZ = C706770RhA.LJIIIZ(LLL().getContext()) / 2;
                Context context = LLL().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                numberValueOf = Float.valueOf(fLJIIIZ - (UIUtils.dip2Px(context, 50.0f) / 2));
            } else {
                numberValueOf = 0;
            }
            int iIntValue = numberValueOf.intValue();
            if (getItemDecoration().b != iIntValue) {
                getItemDecoration().b = iIntValue;
                LLLFF().invalidateItemDecorations();
            }
        }
        int i = C684960Qn5.LIZ[slipBottomStatus.ordinal()];
        View view = null;
        if (i != 1) {
            if (i == 2) {
                LLL().setVisibility(8);
                LLJZIJLIL().setVisibility(8);
                View view2 = this.i;
                if (view2 != null) {
                    view = view2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("rootSticker");
                }
                view.setVisibility(8);
                LLLLIILL(false);
                LLLL(false);
                LLLLIILLL(this, false, slipBottomStatus, 2);
                returnStickerBarViewToStickerView();
            }
        } else {
            LLL().setVisibility(0);
            LLJZIJLIL().setVisibility(0);
            View view3 = this.i;
            if (view3 != null) {
                view = view3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("rootSticker");
            }
            view.setVisibility(0);
            LLLL(true);
            LLLLIILL(true);
            LLLLIILLL(this, true, slipBottomStatus, 2);
            addStickerBarViewToSlide();
        }
        this.f12821t = slipBottomStatus;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List] */
    public final void mobPropSkip(SlipEffect slipEffect, SlipEffect slipEffect2) {
        int iLLLLIL;
        int i;
        if (slipEffect != null) {
            boolean z = false;
            int iLLLLL = LLLII().LLLLL(slipEffect, false);
            if (slipEffect2 == null || (iLLLLIL = LLLII().LLLLL(slipEffect2, false)) == -1) {
                iLLLLIL = LLLII().LLLLIL();
            }
            if (iLLLLIL > iLLLLL) {
                z = true;
                i = iLLLLL + 1;
                iLLLLL = iLLLLIL;
            } else {
                i = iLLLLIL + 1;
            }
            if (i >= iLLLLL) {
                return;
            }
            IntRange intRangeUntil = RangesKt___RangesKt.until(i, iLLLLL);
            NewSlideSlipAdapter newSlideSlipAdapterLLLII = LLLII();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(newSlideSlipAdapterLLLII.LLLLJI(((IntIterator) it).nextInt()));
            }
            ?? arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (next instanceof C0QNC) {
                    arrayList2.add(next);
                }
            }
            if (z) {
                arrayList2 = CollectionsKt__ReversedViewsKt.asReversed(arrayList2);
            }
            IActionConfig iActionConfig = this.a;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((C0QNC) it3.next()).getEffect());
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                arrayList4.add(((C0QNC) it4.next()).getTabName());
            }
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            for (Object obj : arrayList2) {
                NewSlideSlipAdapter newSlideSlipAdapterLLLII2 = LLLII();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect");
                arrayList5.add(Integer.valueOf(newSlideSlipAdapterLLLII2.LLLLL((SlipEffect) obj, true) + 1));
            }
            iActionConfig.LJI(arrayList3, arrayList4, arrayList5);
        }
    }

    public void LLJJJ(int i, SlipEffect data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public void onProgress(Effect effect, int i, Bundle bundle) {
        LLLLLL(i, effect);
        this.c.onProgress(effect, i, null);
    }

    @Override // com.bytedance.scene.Scene
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, LLJLLL(), container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        LLLILZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "also(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.C0RVP
    public void onFailed(Effect effect, ExceptionResult exceptionResult, Bundle bundle) {
        if (effect != null) {
            getDownloadTaskStateCache().remove(effect.getEffectId());
        }
        LLLLLL(0, effect);
        this.c.onFailed(effect, exceptionResult, null);
        this.v.remove(effect);
    }

    public static final void LLLLLJLJLL(BaseSlideScene baseSlideScene, boolean z, SlipEffect slipEffect) {
        baseSlideScene.A = true;
        int iLLLLL = baseSlideScene.LLLII().LLLLL(slipEffect, false);
        if (z) {
            int i = iLLLLL + 1;
            if (i < baseSlideScene.LLLII().getItemCount()) {
                baseSlideScene.LLLFF().smoothScrollToPosition(i);
                return;
            }
            return;
        }
        int i2 = iLLLLL - 1;
        if (i2 < 0) {
            return;
        }
        baseSlideScene.LLLFF().smoothScrollToPosition(i2);
    }

    public BaseSlideScene(IActionConfig actionConfig, C2301191Eva slideConfig, C0RVP stickerDownloadDelegate) {
        Intrinsics.checkNotNullParameter(actionConfig, "actionConfig");
        Intrinsics.checkNotNullParameter(slideConfig, "slideConfig");
        Intrinsics.checkNotNullParameter(stickerDownloadDelegate, "stickerDownloadDelegate");
        this.a = actionConfig;
        this.b = slideConfig;
        this.c = stickerDownloadDelegate;
        this.r = -1L;
        this.f12821t = SlipBottomStatus.GONE;
        this.v = new LinkedHashSet();
        this.y = "";
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(628));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 294));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 740));
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(180));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 293));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 741));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 296));
        this.M = new AtomicBoolean(false);
        this.N = -1L;
        this.f12819O = -1L;
    }

    public final void LLJJL(RecyclerView recyclerView, Function1<? super Boolean, Unit> function1, boolean z) {
        View viewFindSnapView;
        Object tag;
        String str;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (ensureViewInitialized() && (viewFindSnapView = LLLIIIIL().findSnapView(recyclerView.getLayoutManager())) != null && (tag = viewFindSnapView.getTag()) != null && (tag instanceof SlipEffect)) {
            if (this.A) {
                str = "pan_screen";
            } else if (!this.u && !this.z) {
                str = "slide";
            } else {
                str = this.y;
            }
            if (tag instanceof C2301291Evk) {
                Iterator it = CollectionsKt__ReversedViewsKt.asReversedMutable(LLLII().d).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    SlipEffect slipEffect = (SlipEffect) it.next();
                    if (!(slipEffect instanceof C2301291Evk)) {
                        if (slipEffect != null) {
                            int iLLLLL = LLLII().LLLLL(slipEffect, false);
                            if (Intrinsics.areEqual(this.p, slipEffect)) {
                                LLLFF().smoothScrollToPosition(iLLLLL);
                            } else {
                                LLLLIL(this, iLLLLL, false, false, slipEffect, null, false, null, 118);
                            }
                        }
                    }
                }
                if (((C2301291Evk) tag).LIZ == SlipLoadNextStatus.ERROR) {
                    C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                    Activity activity = getActivity();
                    c1773190w8Q.getClass();
                    C1773190w8Q.LIZ(R.string.__res_0x7f11845c, 0, activity).LIZ();
                    return;
                }
                return;
            }
            if (!(tag instanceof SlipEffect)) {
                return;
            }
            if (z && !LLLLLILLIL((SlipEffect) tag)) {
                return;
            }
            SlipEffect slipEffect2 = (SlipEffect) tag;
            dealChooseEffect(slipEffect2, null, str, function1, z);
            tryMemoryPreloadEffect(slipEffect2);
        }
    }

    public static void LLLLIILLL(BaseSlideScene baseSlideScene, boolean z, SlipBottomStatus slipBottomStatus, int i) {
        if ((i & 4) != 0) {
            slipBottomStatus = baseSlideScene.f12821t;
        }
        baseSlideScene.showStickerTool(z, false, slipBottomStatus);
    }

    @Override // X.C0GLR
    public final void closeSlideSlip(int i, SlipBottomStatus status, Function0 animationEnd, boolean z, boolean z2) {
        Pair<String, String> pair;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(animationEnd, "animationEnd");
        if (!ensureViewInitialized()) {
            return;
        }
        SlipBottomStatus slipBottomStatus = C707340Ri5.LIZ;
        C707340Ri5.LIZ = status;
        C2301131EvU c2301131EvU = this.b.LIZIZ;
        if (c2301131EvU != null && (pair = c2301131EvU.LIZ) != null) {
            C1473905j4.LIZ(LLL(), pair.getSecond());
        }
        if (z) {
            setCurrentChooseEffect(null);
            changeCencterTextView(null);
        }
        LLLLJ(i, status, animationEnd, false, z2);
        this.a.LLLLZI(false, null, 0.0f, 0, 0);
        this.B = false;
    }

    public final void LLLLJ(int i, final SlipBottomStatus slipBottomStatus, final Function0 function0, final boolean z, boolean z2) {
        boolean z3;
        Integer numValueOf;
        Integer numValueOf2;
        final boolean z4;
        final boolean z5;
        float f;
        final boolean z6;
        float f2;
        float f3;
        final boolean z7;
        float f4;
        if (!ensureViewInitialized()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = LLJZIJLIL().getLayoutParams();
        LLJZIJLIL().clearAnimation();
        Animator animator = this.L;
        if (animator != null) {
            animator.cancel();
        }
        SlipBottomStatus slipBottomStatus2 = SlipBottomStatus.HORIZONTAL;
        if (slipBottomStatus == slipBottomStatus2) {
            z3 = true;
        } else {
            z3 = false;
        }
        hideCenterEffectTitle(i, z3);
        if (i != -1) {
            if (i != 0) {
                float f5 = 1.0f;
                if (i != 1) {
                    if (i == 2) {
                        if (slipBottomStatus != SlipBottomStatus.GONE) {
                            z7 = true;
                            f4 = 0.0f;
                        } else {
                            z7 = false;
                            f4 = 1.0f;
                            f5 = 0.0f;
                        }
                        AlphaAnimation alphaAnimation = new AlphaAnimation(f4, f5);
                        alphaAnimation.setDuration(200L);
                        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.1F9s
                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationRepeat(Animation animation) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationStart(Animation animation) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationEnd(Animation animation) {
                                if (!z7) {
                                    this.changeViewStatusByPanelOpenOrClose(slipBottomStatus, z);
                                } else {
                                    this.doTrace();
                                }
                                function0.invoke();
                            }
                        });
                        LLJZIJLIL().startAnimation(alphaAnimation);
                        if (z7) {
                            changeViewStatusByPanelOpenOrClose(slipBottomStatus, z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (z2) {
                    if (!ensureViewInitialized()) {
                        return;
                    }
                    if (slipBottomStatus != SlipBottomStatus.GONE) {
                        z6 = true;
                        f2 = 0.0f;
                        f3 = 1.0f;
                    } else {
                        z6 = false;
                        f2 = 1.0f;
                        f3 = 0.0f;
                    }
                    Context context = LLL().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ScaleAnimation scaleAnimation = new ScaleAnimation(f2, f3, f2, f3, C706770RhA.LJIIIZ(LLL().getContext()) / 2.0f, UIUtils.dip2Px(context, 35.0f));
                    scaleAnimation.setDuration(200L);
                    scaleAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.1F9p
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationRepeat(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            if (!z6) {
                                this.changeViewStatusByPanelOpenOrClose(slipBottomStatus, z);
                            } else {
                                this.doTrace();
                            }
                            function0.invoke();
                        }
                    });
                    LLJZIJLIL().startAnimation(scaleAnimation);
                    if (!z6) {
                        return;
                    }
                    changeViewStatusByPanelOpenOrClose(slipBottomStatus, z);
                    return;
                }
                if (!ensureViewInitialized()) {
                    return;
                }
                if (slipBottomStatus != SlipBottomStatus.GONE) {
                    z5 = true;
                    f = 0.0f;
                } else {
                    z5 = false;
                    f = 1.0f;
                    f5 = 0.0f;
                }
                LLJZIJLIL().setPivotX(C706770RhA.LJIIIZ(LLL().getContext()) / 2.0f);
                SlideScrollOptiFrameLayout slideScrollOptiFrameLayoutLLJZIJLIL = LLJZIJLIL();
                Context context2 = LLL().getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                slideScrollOptiFrameLayoutLLJZIJLIL.setPivotY(UIUtils.dip2Px(context2, 35.0f));
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(LLJZIJLIL(), "scaleX", f, f5);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(LLJZIJLIL(), "scaleY", f, f5);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                animatorSet.setDuration(200L);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1F9r
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationStart(animation);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        if (!z5) {
                            this.changeViewStatusByPanelOpenOrClose(slipBottomStatus, z);
                        } else {
                            this.doTrace();
                        }
                        function0.invoke();
                    }
                });
                animatorSet.start();
                if (!z5) {
                    return;
                }
                changeViewStatusByPanelOpenOrClose(slipBottomStatus, z);
                return;
            }
            if (slipBottomStatus == slipBottomStatus2) {
                numValueOf = 1;
                numValueOf2 = Integer.valueOf(((Number) this.H.getValue()).intValue());
            } else {
                if (this.f12821t == slipBottomStatus2) {
                    numValueOf = Integer.valueOf(((Number) this.H.getValue()).intValue());
                    numValueOf2 = 1;
                }
                LLLLJ(-1, slipBottomStatus, function0, z, true);
                return;
            }
            if (numValueOf != null && numValueOf2 != null) {
                if (slipBottomStatus != SlipBottomStatus.GONE) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                layoutParams.height = numValueOf.intValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LLJZIJLIL(), layoutParams);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(numValueOf.intValue(), numValueOf2.intValue());
                valueAnimatorOfInt.setDuration(200L);
                valueAnimatorOfInt.setInterpolator(new InterpolatorC699070RNm(0.25d, 0.1d, 0.25d));
                valueAnimatorOfInt.addUpdateListener(new AUListenerS224S0200000_29(this, layoutParams, 10));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.1F9q
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (!z4) {
                            this.changeViewStatusByPanelOpenOrClose(slipBottomStatus, z);
                        } else {
                            this.doTrace();
                        }
                        function0.invoke();
                    }
                });
                valueAnimatorOfInt.start();
                this.L = valueAnimatorOfInt;
                if (!z4) {
                    return;
                }
                changeViewStatusByPanelOpenOrClose(slipBottomStatus, z);
                return;
            }
            LLLLJ(-1, slipBottomStatus, function0, z, true);
            return;
        }
        layoutParams.height = ((Number) this.H.getValue()).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LLJZIJLIL(), layoutParams);
        changeViewStatusByPanelOpenOrClose(slipBottomStatus, z);
        function0.invoke();
    }

    @Override // X.C0GLR
    public final void showSlideSlip(boolean z, int i, SlipBottomStatus status, boolean z2, boolean z3, Function0<Unit> animationEnd) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(animationEnd, "animationEnd");
        if (!ensureViewInitialized()) {
            return;
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlideSlipBottomStickerScene.showSlideSlip:animationType:");
        sb.append(i);
        sb.append(";status:");
        sb.append(status);
        sb.append(";inDragging:");
        sb.append(z2);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        SlipBottomStatus slipBottomStatus = C707340Ri5.LIZ;
        C707340Ri5.LIZ = status;
        Pair<String, String> pair = this.b.LIZIZ.LIZ;
        if (pair != null) {
            C1473905j4.LIZ(LLL(), pair.getFirst());
        }
        LLLLJ(i, status, animationEnd, z2, z3);
        if (z) {
            setCurrentChooseEffect(null);
        }
    }

    @Override // X.C0GLR
    public final void scrollGeneralEntrance(List<? extends SlipEffect> list, SlipEffect slipEffect, Effect effect, int i, boolean z, boolean z2, String chooseMethod, boolean z3) {
        int iLLJJJIL;
        int size;
        int iLLJJJIL2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(chooseMethod, "chooseMethod");
        if (!ensureViewInitialized()) {
            return;
        }
        if (i != -1) {
            if (i >= 0) {
                if (z2) {
                    LLLJIL(this, i);
                    return;
                } else {
                    if (list.size() <= i) {
                        return;
                    }
                    LLLLIL(this, i, z3, false, list.get(i), effect, false, chooseMethod, 36);
                    return;
                }
            }
            return;
        }
        if (z2) {
            if (slipEffect == null || (iLLJJJIL2 = LLJJJIL(list, slipEffect)) < 0) {
                return;
            }
            LLLJIL(this, iLLJJJIL2);
            return;
        }
        if (z) {
            if (list.size() % 2 == 0) {
                size = (list.size() / 2) - 1;
            } else {
                size = list.size() / 2;
            }
            if (size < 0) {
                return;
            }
            LLLLIL(this, size, z3, false, list.get(size), effect, false, chooseMethod, 36);
            return;
        }
        if (slipEffect == null || (iLLJJJIL = LLJJJIL(list, slipEffect)) < 0) {
            return;
        }
        LLLLIL(this, iLLJJJIL, z3, false, slipEffect, effect, true, chooseMethod, 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1F9k, java.lang.Runnable] */
    public static void LLLLIL(final BaseSlideScene baseSlideScene, final int i, boolean z, boolean z2, final SlipEffect slipEffect, Effect effect, boolean z3, String str, int i2) {
        final boolean z4 = z3;
        final String str2 = str;
        final Effect effect2 = effect;
        final boolean z5 = z2;
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            z5 = true;
        }
        if ((i2 & 16) != 0) {
            effect2 = null;
        }
        if ((i2 & 32) != 0) {
            z4 = false;
        }
        if ((i2 & 64) != 0) {
            str2 = "";
        }
        if (baseSlideScene.ensureViewInitialized()) {
            ?? r2 = new Runnable() { // from class: X.1F9k
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewFindViewByPosition;
                    BaseSlideScene baseSlideScene2 = this.a;
                    int i3 = i;
                    boolean z6 = z5;
                    SlipEffect slipEffect2 = slipEffect;
                    Effect effect3 = effect2;
                    boolean z7 = z4;
                    String str3 = str2;
                    if (baseSlideScene2.ensureViewInitialized()) {
                        if (z6) {
                            BaseSlideScene.LLLJIL(baseSlideScene2, i3);
                            baseSlideScene2.dealChooseEffect(slipEffect2, effect3, str3, null, false);
                        } else {
                            if (!baseSlideScene2.u) {
                                baseSlideScene2.z = true;
                            }
                            baseSlideScene2.y = str3;
                            baseSlideScene2.LLJJJ(i3, slipEffect2, z7);
                            baseSlideScene2.LLLFF().smoothScrollToPosition(i3);
                            if (Intrinsics.areEqual(baseSlideScene2.p, slipEffect2)) {
                                baseSlideScene2.a.s(slipEffect2 instanceof C0UAZ);
                            }
                        }
                        RecyclerView.LayoutManager layoutManager = baseSlideScene2.LLLFF().getLayoutManager();
                        if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(i3)) != null) {
                            viewFindViewByPosition.setFocusable(true);
                            viewFindViewByPosition.sendAccessibilityEvent(8);
                        }
                    }
                }
            };
            TimonTransmit.android_view_View_removeCallbacks(baseSlideScene.LLL(), baseSlideScene.Q);
            TimonTransmit.android_view_View_removeCallbacks(baseSlideScene.LLL(), baseSlideScene.Q);
            baseSlideScene.Q = r2;
            if (z) {
                int i3 = baseSlideScene.b.LIZIZ.LJIIZILJ;
                if (i3 < 0) {
                    r2.run();
                    return;
                } else {
                    baseSlideScene.postDelay(i3, r2);
                    return;
                }
            }
            r2.run();
        }
    }
}
