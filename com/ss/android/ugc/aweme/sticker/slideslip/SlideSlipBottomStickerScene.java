package com.ss.android.ugc.aweme.sticker.slideslip;

import X.C05U6;
import X.C0GLR;
import X.C0QNC;
import X.C0ROC;
import X.C0RVP;
import X.C0UAZ;
import X.C1473905j4;
import X.C1773190w8Q;
import X.C1F98;
import X.C2289071Ec2;
import X.C2301231Eve;
import X.C2301241Evf;
import X.C2301271Evi;
import X.C2301281Evj;
import X.C2301291Evk;
import X.C2306291F9c;
import X.C2306511F9y;
import X.C684950Qn4;
import X.C703340Rbd;
import X.C706770RhA;
import X.C707190Rhq;
import X.C707340Ri5;
import X.C771660U8r;
import X.C772010UAa;
import X.InterfaceC21119517e2;
import X.InterfaceC699930RQu;
import X.InterpolatorC699070RNm;
import X.RunnableC2302011Ewu;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS66S0100000_29;
import Y.ATListenerS654S0100000_50;
import Y.AUListenerS213S0100000_29;
import Y.AUListenerS224S0200000_29;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.EffectPosition;
import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.sticker.image.TemplateItem;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerScene;
import com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.config.UIConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.CenterLayoutManager;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.FlingRecyclerView;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.HorizontalDecoration;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlideSlipAdapter;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipLoadNextStatus;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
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
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS252S0300000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS986S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class SlideSlipBottomStickerScene extends Scene implements C0GLR {
    public ViewGroup A;
    public View B;
    public View C;
    public boolean C1;
    public Animator C2;
    public Boolean C3;
    public TextView D;
    public ImageView E;
    public TextView F;
    public ImageView G;
    public boolean G2;
    public RunnableC2302011Ewu G3;
    public View H;
    public Pair<? extends Effect, Integer> H0;
    public float H1;
    public final AtomicBoolean H2;
    public String H3;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public View f12812J;
    public ImageView K;
    public CircleProcessView L;
    public boolean L0;
    public boolean L1;
    public FrameLayout M;
    public View N;

    /* renamed from: O, reason: collision with root package name */
    public View f12813O;
    public View P;
    public long P0;
    public final Lazy P1;
    public final TransmitHandler P2;
    public View Q;
    public FrameLayout R;
    public ImageView S;
    public ImageView T;
    public int T1;
    public final Lazy T2;
    public ViewGroup U;
    public ValueAnimator V;
    public int V0;
    public final Lazy V1;
    public final Lazy V2;
    public View W;

    /* renamed from: X, reason: collision with root package name */
    public C0ROC f12814X;

    /* renamed from: Y, reason: collision with root package name */
    public SlipEffect f12815Y;
    public SlipEffect Z;
    public final IActionConfig a;
    public final UIConfig b;
    public SlipBottomStatus b1;
    public final Lazy b2;
    public final C0RVP c;
    public final Function0<Unit> d;
    public final Function1<Effect, Unit> e;
    public final Function0<Unit> f;
    public Function1<? super List<View>, Unit> g;
    public boolean g1;
    public final Lazy g2;
    public View h;
    public FrameLayout i;
    public SlideScrollOptiFrameLayout j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f12816m;
    public FlingRecyclerView n;
    public View o;
    public long o3;
    public View p;
    public final Set<Effect> p1;
    public final Lazy p2;
    public View q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f12817t;
    public TextView u;
    public String u1;
    public final Lazy u2;
    public View v;
    public Long v1;
    public final Lazy v2;
    public ImageView w;
    public TextView x;
    public String x1;
    public int x2;
    public TextView y;
    public boolean y1;
    public Vibrator y2;
    public InterfaceC21119517e2<CommonUiState> z;

    public SlipEffect getCurrentChooseEffect() {
        return this.f12815Y;
    }

    public final SlipBottomStatus getCurrentPanelStatus() {
        return this.b1;
    }

    public final Pair<Effect, Integer> getLastRealUseEffectInfo() {
        return this.H0;
    }

    public final SlipEffect getLastScrollSlipEffectNormal() {
        return this.Z;
    }

    public final boolean ensureViewInitialized() {
        if (this.h != null) {
            return true;
        }
        return false;
    }

    public final Function2<Integer, SlipEffect, Unit> getOnItemClickListener() {
        return new ALambdaS986S0100000_50(this, 14);
    }

    public final RecyclerView.OnScrollListener getRvScrollListener() {
        return new AnonymousClass1();
    }

    public final Function0<Boolean> stickerViewOnShow() {
        return new ALambdaS881S0100000_50(this, 292);
    }

    public final void clearAllLoadEffectActions() {
        View view = this.h;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        TimonTransmit.android_view_View_removeCallbacks(view, this.G3);
    }

    public final CenterLayoutManager getCenterLayoutManager() {
        return (CenterLayoutManager) this.g2.getValue();
    }

    public final Runnable getDownEventRunnable() {
        return (Runnable) this.V2.getValue();
    }

    public final Set<String> getDownloadTaskStateCache() {
        return (Set) this.P1.getValue();
    }

    public final HorizontalDecoration getItemDecoration() {
        return (HorizontalDecoration) this.b2.getValue();
    }

    public View getSelectBorderView() {
        View view = this.f12812J;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectBorderView");
            return null;
        }
        return view;
    }

    public final SlideSlipAdapter getSlideSlipAdapter() {
        return (SlideSlipAdapter) this.V1.getValue();
    }

    public final int getSlideSlipBottomExposureHeight() {
        return ((Number) this.u2.getValue()).intValue();
    }

    public final int getSlideSlipBottomHeight() {
        return ((Number) this.p2.getValue()).intValue();
    }

    public final C2289071Ec2 getSnapHelper() {
        return (C2289071Ec2) this.v2.getValue();
    }

    public final C2306511F9y getTouchModel() {
        return (C2306511F9y) this.T2.getValue();
    }

    public final Pair<Effect, String> assembleCurrentEffectData() {
        Object obj = this.f12815Y;
        if (obj == null || !(obj instanceof C0QNC)) {
            return null;
        }
        C0QNC c0qnc = (C0QNC) obj;
        return TuplesKt.to(c0qnc.getEffect(), c0qnc.getTabName());
    }

    public final void cancelEffect() {
        if (this.f12815Y == null) {
            showOrHideProgressView(false, false);
            showOrHideMaskView(false);
            showOrHidePreprocessFailedView(false);
        } else {
            setCurrentChooseEffect(null);
            this.a.cancelEffect();
        }
    }

    @Override // X.C0GLR
    public int getCurrentChooseIndex() {
        if (this.f12815Y != null) {
            SlideSlipAdapter slideSlipAdapter = getSlideSlipAdapter();
            SlipEffect slipEffect = this.f12815Y;
            Intrinsics.checkNotNull(slipEffect);
            return slideSlipAdapter.LLLLL(slipEffect, false);
        }
        return -1;
    }

    public final CommonUiState getStateView() {
        if (!ensureViewInitialized()) {
            return CommonUiState.NONE;
        }
        InterfaceC21119517e2<CommonUiState> interfaceC21119517e2 = this.z;
        if (interfaceC21119517e2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            interfaceC21119517e2 = null;
        }
        return (CommonUiState) interfaceC21119517e2.getState();
    }

    public final boolean isStickerIconCancelRootVisible() {
        View view = this.C;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerIconCancelRoot");
            view = null;
        }
        if (view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void tryGetVibrate() {
        Activity activity;
        if (this.y2 == null && (activity = getActivity()) != null) {
            Object systemService = activity.getSystemService("vibrator");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            this.y2 = (Vibrator) systemService;
        }
    }

    @Override // com.bytedance.scene.Scene
    public void onDestroyView() {
        super.onDestroyView();
        this.g = null;
        QmiHandler.removeCallbacksAndMessages2(this.P2, null);
        this.d.invoke();
        Iterator<Effect> it = this.p1.iterator();
        while (it.hasNext()) {
            this.e.invoke(it.next());
        }
    }

    public final void onlyScrollToCancel() {
        Integer numValueOf = Integer.valueOf(getSlideSlipAdapter().LLLLIL());
        if (numValueOf.intValue() != -1 && 1 != 0) {
            onlyScroll(numValueOf.intValue(), getCurrentPanelStatus());
        }
    }

    public final void tryGetScrollOffset() {
        if (ensureViewInitialized()) {
            View view = this.h;
            View view2 = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view = null;
            }
            int iLJIIIZ = C706770RhA.LJIIIZ(view.getContext()) / 2;
            View view3 = this.h;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                view2 = view3;
            }
            Context context = view2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.x2 = iLJIIIZ - ((int) UIUtils.dip2Px(context, 30.0f));
        }
    }

    public final void vibrate() {
        if (!this.b.LJJJ.invoke().booleanValue()) {
            return;
        }
        if (this.y2 == null) {
            tryGetVibrate();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Vibrator vibrator = this.y2;
            if (vibrator != null) {
                vibrator.vibrate(VibrationEffect.createOneShot(35L, 100));
                return;
            }
            return;
        }
        Vibrator vibrator2 = this.y2;
        if (vibrator2 == null) {
            return;
        }
        vibrator2.vibrate(35L);
    }

    public void addStickerBarViewToSlide() {
        ViewParent parent;
        ViewGroup viewGroup;
        View viewZo;
        if (this.W == null) {
            C0ROC c0roc = this.f12814X;
            if (c0roc != null && (viewZo = c0roc.zo()) != null) {
                this.W = viewZo;
            } else {
                return;
            }
        }
        FrameLayout frameLayout = this.M;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerBarCanRemove");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        View view = this.W;
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        FrameLayout frameLayout3 = this.M;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerBarCanRemove");
        } else {
            frameLayout2 = frameLayout3;
        }
        frameLayout2.addView(this.W, new FrameLayout.LayoutParams(-2, -2));
    }

    public final void hotLoadNextPage() {
        C2301291Evk c2301291EvkLJJLJLI;
        if (!this.b.LJIJ.invoke().booleanValue() || this.a.h() || (c2301291EvkLJJLJLI = this.a.LJJLJLI()) == null || c2301291EvkLJJLJLI.LIZ == SlipLoadNextStatus.NONE) {
            return;
        }
        FlingRecyclerView flingRecyclerView = this.n;
        if (flingRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSlideSlip");
            flingRecyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = flingRecyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        if (getSlideSlipAdapter().getItemCount() - (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() + 1) <= this.b.LJIJJLI.invoke().intValue()) {
            this.a.LLILZ();
        }
    }

    public void initListener() {
        if (!ensureViewInitialized()) {
            return;
        }
        View view = this.s;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("favoriteView");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS66S0100000_29(this, 47));
        View view3 = this.v;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exploreView");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS41S0100000_3(this, 416));
        View view4 = this.B;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerIconCancel");
        } else {
            view2 = view4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS41S0100000_3(this, 417));
    }

    public final void onlyScrollToHotFirst() {
        Iterator it = ((ArrayList) getSlideSlipAdapter().l).iterator();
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
                    onlyScroll(((Number) pair.getSecond()).intValue(), getCurrentPanelStatus());
                    return;
                }
                return;
            }
            i = i2;
        }
    }

    public final void optiDoTrace() {
        LinearLayoutManager linearLayoutManager;
        int i;
        View view;
        FlingRecyclerView flingRecyclerView = this.n;
        if (flingRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSlideSlip");
            flingRecyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = flingRecyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                int iLLLLIL = getSlideSlipAdapter().LLLLIL();
                if (this.C3 == null) {
                    FlingRecyclerView flingRecyclerView2 = this.n;
                    if (flingRecyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvSlideSlip");
                        flingRecyclerView2 = null;
                    }
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = flingRecyclerView2.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                    if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
                        initIsIconHideByEdge(view);
                    }
                }
                boolean zAreEqual = Intrinsics.areEqual(this.C3, Boolean.TRUE);
                int i2 = iFindFirstVisibleItemPosition + (zAreEqual ? 1 : 0);
                int iMax = Math.max(iFindLastVisibleItemPosition - (zAreEqual ? 1 : 0), i2);
                if (i2 > iMax) {
                    return;
                }
                while (true) {
                    SlipEffect slipEffectLLLLJI = getSlideSlipAdapter().LLLLJI(i2);
                    if (slipEffectLLLLJI != null) {
                        if (iLLLLIL != -1) {
                            i = i2 - iLLLLIL;
                        } else {
                            i = i2 + 1;
                        }
                        this.a.LLLIILIL(Math.abs(i), slipEffectLLLLJI);
                    }
                    if (i2 != iMax) {
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public void returnStickerBarViewToStickerView() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        FrameLayout frameLayout = this.M;
        ViewParent parent = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerBarCanRemove");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        View view = this.W;
        if (view != null) {
            parent = view.getParent();
        }
        if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        View view2 = this.W;
        if (view2 != null && this.b.LJFF.invoke().booleanValue()) {
            view2.setBackground(view2.getContext().getResources().getDrawable(R.drawable.__res_0x7f080734));
            layoutParams.gravity = 17;
        }
        View view3 = this.W;
        if (view3 != null && (viewGroup = this.U) != null) {
            viewGroup.addView(view3, layoutParams);
        }
    }

    public final void doTrace() {
        LinearLayoutManager linearLayoutManager;
        int width;
        int iLJIIIZ;
        View view;
        String str;
        View view2;
        int right;
        SlipEffect slipEffectLLLLJI;
        int i;
        if (this.b.LJJJJI) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.o3 < 300) {
                return;
            } else {
                this.o3 = jCurrentTimeMillis;
            }
        }
        if (this.b.LJJJJ) {
            optiDoTrace();
            return;
        }
        FlingRecyclerView flingRecyclerView = this.n;
        if (flingRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSlideSlip");
            flingRecyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = flingRecyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1) {
                SlipBottomStatus currentPanelStatus = getCurrentPanelStatus();
                SlipBottomStatus slipBottomStatus = SlipBottomStatus.EXPOSURE;
                if (currentPanelStatus == slipBottomStatus) {
                    View view3 = this.q;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("exposureFakeLeftBlack");
                        view3 = null;
                    }
                    width = view3.getWidth();
                } else {
                    View view4 = this.s;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("favoriteView");
                        view4 = null;
                    }
                    width = view4.getWidth();
                }
                if (getCurrentPanelStatus() == slipBottomStatus) {
                    View view5 = this.h;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        view5 = null;
                    }
                    iLJIIIZ = C706770RhA.LJIIIZ(view5.getContext());
                    view = this.r;
                    if (view == null) {
                        str = "exposureFakeRightBlack";
                        Intrinsics.throwUninitializedPropertyAccessException(str);
                        view = null;
                    }
                } else {
                    View view6 = this.h;
                    if (view6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        view6 = null;
                    }
                    iLJIIIZ = C706770RhA.LJIIIZ(view6.getContext());
                    view = this.v;
                    if (view == null) {
                        str = "exploreView";
                        Intrinsics.throwUninitializedPropertyAccessException(str);
                        view = null;
                    }
                }
                int width2 = iLJIIIZ - view.getWidth();
                if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
                    return;
                }
                while (true) {
                    FlingRecyclerView flingRecyclerView2 = this.n;
                    if (flingRecyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvSlideSlip");
                        flingRecyclerView2 = null;
                    }
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = flingRecyclerView2.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                    if (viewHolderFindViewHolderForAdapterPosition != null && (view2 = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
                        int iLLLLIL = getSlideSlipAdapter().LLLLIL();
                        int left = view2.getLeft();
                        if (((width <= left && left <= width2) || (width <= (right = view2.getRight()) && right <= width2)) && (slipEffectLLLLJI = getSlideSlipAdapter().LLLLJI(iFindFirstVisibleItemPosition)) != null) {
                            if (iLLLLIL != -1) {
                                i = iFindFirstVisibleItemPosition - iLLLLIL;
                            } else {
                                i = iFindFirstVisibleItemPosition + 1;
                            }
                            this.a.LLLIILIL(Math.abs(i), slipEffectLLLLJI);
                        }
                    }
                    if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                        iFindFirstVisibleItemPosition++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void refreshItemDecorationOnConfigurationChanged() {
        /*
            r9 = this;
            com.ss.android.ugc.aweme.sticker.slideslip.rv.FlingRecyclerView r0 = r9.n
            if (r0 == 0) goto Lb5
            android.view.View r0 = r9.h
            java.lang.String r8 = "rootView"
            r7 = 0
            if (r0 != 0) goto Lf
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r0 = r7
        Lf:
            android.content.Context r0 = r0.getContext()
            int r5 = X.C706770RhA.LJIIIZ(r0)
            r4 = 2
            int r5 = r5 / r4
            float r3 = (float) r5
            android.view.View r0 = r9.h
            if (r0 != 0) goto L22
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r0 = r7
        L22:
            android.content.Context r0 = r0.getContext()
            java.lang.String r6 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            r2 = 1112014848(0x42480000, float:50.0)
            float r1 = com.ss.android.ugc.tools.utils.UIUtils.dip2Px(r0, r2)
            float r0 = (float) r4
            float r1 = r1 / r0
            float r3 = r3 - r1
            android.view.View r0 = r9.h
            if (r0 != 0) goto L3c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r0 = r7
        L3c:
            android.content.Context r0 = r0.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            float r0 = com.ss.android.ugc.tools.utils.UIUtils.dip2Px(r0, r2)
            int r0 = (int) r0
            int r0 = r0 / r4
            int r5 = r5 - r0
            android.view.View r0 = r9.h
            if (r0 != 0) goto L52
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r0 = r7
        L52:
            android.content.Context r1 = r0.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6)
            r0 = 1084227584(0x40a00000, float:5.0)
            float r0 = com.ss.android.ugc.tools.utils.UIUtils.dip2Px(r1, r0)
            int r0 = (int) r0
            int r5 = r5 - r0
            r9.x2 = r5
            com.ss.android.ugc.aweme.sticker.slideslip.rv.FlingRecyclerView r0 = r9.n
            java.lang.String r1 = "rvSlideSlip"
            if (r0 != 0) goto L6d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r7
        L6d:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
            if (r0 == 0) goto Lb6
            com.ss.android.ugc.aweme.sticker.slideslip.rv.FlingRecyclerView r0 = r9.n
            if (r0 != 0) goto L7b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r7
        L7b:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
            boolean r0 = r0 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto Lb6
            com.ss.android.ugc.aweme.sticker.slideslip.rv.FlingRecyclerView r0 = r9.n
            if (r0 != 0) goto L8b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r7
        L8b:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r0.getLayoutManager()
            java.lang.String r0 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            int r2 = r1.findFirstCompletelyVisibleItemPosition()
            int r0 = r1.findLastCompletelyVisibleItemPosition()
            int r2 = r2 + r0
            int r2 = r2 / r4
        La0:
            com.ss.android.ugc.aweme.sticker.slideslip.rv.HorizontalDecoration r1 = r9.getItemDecoration()
            int r0 = (int) r3
            r1.b = r0
            com.ss.android.ugc.aweme.sticker.slideslip.rv.SlideSlipAdapter r0 = r9.getSlideSlipAdapter()
            r0.notifyDataSetChanged()
            com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus r0 = r9.getCurrentPanelStatus()
            r9.onlyScroll(r2, r0)
        Lb5:
            return
        Lb6:
            com.ss.android.ugc.aweme.sticker.slideslip.rv.SlideSlipAdapter r2 = r9.getSlideSlipAdapter()
            com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect r1 = r9.f12815Y
            if (r1 != 0) goto Lc0
            X.0UAZ r1 = X.C0UAZ.LIZ
        Lc0:
            r0 = 0
            int r2 = r2.LLLLL(r1, r0)
            goto La0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerScene.refreshItemDecorationOnConfigurationChanged():void");
    }

    public final void initView() {
        int i;
        Drawable drawable;
        GradientDrawable gradientDrawable;
        if (!ensureViewInitialized()) {
            return;
        }
        FlingRecyclerView flingRecyclerView = this.n;
        ImageView imageView = null;
        if (flingRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSlideSlip");
            flingRecyclerView = null;
        }
        flingRecyclerView.setAdapter(getSlideSlipAdapter());
        flingRecyclerView.setLayoutManager(getCenterLayoutManager());
        FlingRecyclerView.LJIJJLI(flingRecyclerView, this.a, this.b, null, 4);
        getSnapHelper().attachToRecyclerView(flingRecyclerView);
        flingRecyclerView.addOnScrollListener(getRvScrollListener());
        flingRecyclerView.addItemDecoration(getItemDecoration());
        flingRecyclerView.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: X.1F9l
            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onRequestDisallowInterceptTouchEvent(boolean z) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onTouchEvent(RecyclerView rv, MotionEvent e) {
                Intrinsics.checkNotNullParameter(rv, "rv");
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent event) {
                String str;
                Intrinsics.checkNotNullParameter(rv, "rv");
                Intrinsics.checkNotNullParameter(event, "event");
                SlipBottomStatus currentPanelStatus = this.a.getCurrentPanelStatus();
                SlipBottomStatus slipBottomStatus = SlipBottomStatus.EXPOSURE;
                if (currentPanelStatus != slipBottomStatus) {
                    return false;
                }
                if (event.getAction() == 0) {
                    SlideSlipBottomStickerScene slideSlipBottomStickerScene = this.a;
                    event.getY();
                    slideSlipBottomStickerScene.getClass();
                    this.a.H1 = event.getX();
                } else {
                    if (event.getAction() != 2 || this.a.getCurrentPanelStatus() != slipBottomStatus || Math.abs(event.getX() - this.a.H1) < 20.0f) {
                        return false;
                    }
                    float x = event.getX();
                    SlideSlipBottomStickerScene slideSlipBottomStickerScene2 = this.a;
                    if (x - slideSlipBottomStickerScene2.H1 < 0.0f) {
                        str = "bottom_slide_left";
                    } else {
                        str = "bottom_slide_right";
                    }
                    slideSlipBottomStickerScene2.a.LLFFF(SlipBottomStatus.HORIZONTAL, str, true);
                    return false;
                }
                return false;
            }
        });
        TextView textView = this.y;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerNameView");
            textView = null;
        }
        if (this.b.LIZ.invoke().booleanValue()) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        if (this.b.LIZIZ.invoke().booleanValue()) {
            TextView textView2 = this.u;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("favoriteTextView");
                textView2 = null;
            }
            textView2.setVisibility(0);
            TextView textView3 = this.x;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exploreTextView");
                textView3 = null;
            }
            textView3.setVisibility(0);
        } else {
            TextView textView4 = this.u;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("favoriteTextView");
                textView4 = null;
            }
            textView4.setVisibility(8);
            TextView textView5 = this.x;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exploreTextView");
                textView5 = null;
            }
            textView5.setVisibility(8);
        }
        if (this.b.LJJIIJZLJL.invoke().booleanValue()) {
            TextView textView6 = this.D;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvStickerCancel");
                textView6 = null;
            }
            textView6.setVisibility(0);
        }
        if (this.b.LJJII.invoke().booleanValue()) {
            ImageView imageView2 = this.w;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exploreImageView");
                imageView2 = null;
            }
            imageView2.setImageResource(R.drawable.__res_0x7f080715);
            TextView textView7 = this.x;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exploreTextView");
                textView7 = null;
            }
            textView7.setText(R.string.__res_0x7f118457);
        } else {
            if (this.b.LJJIIZ.invoke().booleanValue()) {
                ImageView imageView3 = this.w;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("exploreImageView");
                    imageView3 = null;
                }
                imageView3.setImageResource(R.drawable.__res_0x7f08071d);
            } else {
                ImageView imageView4 = this.w;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("exploreImageView");
                    imageView4 = null;
                }
                imageView4.setImageResource(R.drawable.__res_0x7f08071c);
            }
            TextView textView8 = this.x;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exploreTextView");
                textView8 = null;
            }
            textView8.setText(R.string.__res_0x7f11845a);
        }
        if (this.b.LJJIII.invoke().booleanValue()) {
            View view = this.f12812J;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectBorderView");
                view = null;
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS654S0100000_50(this, 2));
        }
        CircleProcessView circleProcessView = this.L;
        if (circleProcessView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("circleProcessView");
            circleProcessView = null;
        }
        circleProcessView.setCircleWidth(4);
        CircleProcessView circleProcessView2 = this.L;
        if (circleProcessView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("circleProcessView");
            circleProcessView2 = null;
        }
        circleProcessView2.setRadius(26);
        if (this.b.LIZJ.invoke().booleanValue()) {
            ImageView imageView5 = this.T;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivRecordCancel");
                imageView5 = null;
            }
            imageView5.setImageResource(R.drawable.__res_0x7f080715);
            View view2 = this.B;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerIconCancel");
                view2 = null;
            }
            Drawable background = view2.getBackground();
            if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061a74));
            }
        }
        if (!this.b.LJIIJJI.invoke().booleanValue()) {
            View view3 = this.C;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerIconCancelRoot");
                view3 = null;
            }
            view3.setVisibility(8);
        }
        if (!this.b.LJIIL.invoke().booleanValue()) {
            View view4 = this.H;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelRoot");
                view4 = null;
            }
            view4.setVisibility(8);
        } else {
            TextView textView9 = this.F;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelText");
                textView9 = null;
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView9, new View.OnTouchListener() { // from class: X.1F9z
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view5, MotionEvent motionEvent) {
                    return true;
                }
            });
            ImageView imageView6 = this.G;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelIcon");
                imageView6 = null;
            }
            C05U6.LIZ(imageView6);
            ImageView imageView7 = this.G;
            if (imageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelIcon");
                imageView7 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView7, new ACListenerS41S0100000_3(this, 418));
        }
        if (this.b.LJIILIIL.invoke().booleanValue()) {
            SlideScrollOptiFrameLayout slideScrollOptiFrameLayout = this.j;
            if (slideScrollOptiFrameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootSlideSlipContainer");
                slideScrollOptiFrameLayout = null;
            }
            slideScrollOptiFrameLayout.setBackgroundResource(android.R.color.transparent);
            View view5 = this.k;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootSlideSlipContainerBg");
                view5 = null;
            }
            view5.setBackgroundResource(android.R.color.transparent);
        } else {
            View view6 = this.k;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootSlideSlipContainerBg");
                view6 = null;
            }
            Activity activity = getActivity();
            if (activity != null) {
                drawable = activity.getDrawable(R.drawable.__res_0x7f080d9c);
            } else {
                drawable = null;
            }
            view6.setBackgroundDrawable(drawable);
        }
        if (this.b.LJIILJJIL.invoke().booleanValue()) {
            View view7 = this.I;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llFakeShadow");
                view7 = null;
            }
            view7.setVisibility(8);
        }
        if (this.b.LJIILL.invoke().booleanValue()) {
            View view8 = this.s;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("favoriteView");
                view8 = null;
            }
            view8.setVisibility(8);
            View view9 = this.v;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exploreView");
                view9 = null;
            }
            view9.setVisibility(8);
        }
        Drawable drawableInvoke = this.b.LJJJLZIJ.invoke();
        if (drawableInvoke != null) {
            ImageView imageView8 = this.E;
            if (imageView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelLeftIcon");
                imageView8 = null;
            }
            imageView8.setVisibility(0);
            ImageView imageView9 = this.E;
            if (imageView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelLeftIcon");
                imageView9 = null;
            }
            imageView9.setImageDrawable(drawableInvoke);
            View view10 = this.H;
            if (view10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelRoot");
                view10 = null;
            }
            int paddingLeft = view10.getPaddingLeft();
            int paddingTop = view10.getPaddingTop();
            Context context = view10.getRootView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view10.setPadding(paddingLeft, paddingTop, (int) UIUtils.dip2Px(context, 10.0f), view10.getPaddingBottom());
        }
        if (!this.b.LJJJLL.invoke().booleanValue()) {
            ImageView imageView10 = this.G;
            if (imageView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelIcon");
                imageView10 = null;
            }
            imageView10.setVisibility(8);
        }
        Drawable drawableInvoke2 = this.b.LJJL.invoke();
        if (drawableInvoke2 != null) {
            ImageView imageView11 = this.S;
            if (imageView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("maskIconImageView");
            } else {
                imageView = imageView11;
            }
            imageView.setImageDrawable(drawableInvoke2);
        }
    }

    public final void setBubbleShow(boolean z) {
        this.L1 = z;
    }

    /* renamed from: com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerScene$getRvScrollListener$1, reason: invalid class name */
    /* loaded from: classes24.dex */
    public static final class AnonymousClass1 extends RecyclerView.OnScrollListener {
        public int a;
        public long b = -1;

        public AnonymousClass1() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
            SlipEffect slipEffect;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i);
            this.b = -1L;
            if (i == 0) {
                SlideSlipBottomStickerScene slideSlipBottomStickerScene = SlideSlipBottomStickerScene.this;
                if (slideSlipBottomStickerScene.L0) {
                    SlideSlipBottomStickerScene.getRvScrollListener$findViewAndApply(slideSlipBottomStickerScene, recyclerView, null, false);
                    SlideSlipBottomStickerScene.this.doTrace();
                    SlideSlipBottomStickerScene slideSlipBottomStickerScene2 = SlideSlipBottomStickerScene.this;
                    slideSlipBottomStickerScene2.L0 = false;
                    if (slideSlipBottomStickerScene2.b.LIZLLL.invoke().booleanValue()) {
                        SlideSlipBottomStickerScene slideSlipBottomStickerScene3 = SlideSlipBottomStickerScene.this;
                        slideSlipBottomStickerScene3.showStickerTool(true, true, slideSlipBottomStickerScene3.getCurrentPanelStatus());
                    }
                    SlideSlipBottomStickerScene slideSlipBottomStickerScene4 = SlideSlipBottomStickerScene.this;
                    UIConfig uIConfig = slideSlipBottomStickerScene4.b;
                    if (uIConfig.LJLI && (slipEffect = slideSlipBottomStickerScene4.f12815Y) != null && uIConfig.LJJJZ.invoke(Integer.valueOf(slideSlipBottomStickerScene4.getSlideSlipAdapter().LLLLL(slipEffect, true)), slipEffect).booleanValue()) {
                        SlideSlipBottomStickerScene.this.showOrHideMaskView(true);
                    }
                    SlideSlipBottomStickerScene.this.hotLoadNextPage();
                }
            } else if (2 == i) {
                SlideSlipBottomStickerScene slideSlipBottomStickerScene5 = SlideSlipBottomStickerScene.this;
                slideSlipBottomStickerScene5.L0 = true;
                slideSlipBottomStickerScene5.a.LJJLI();
            } else if (i == 1) {
                SlideSlipBottomStickerScene.this.P0 = System.currentTimeMillis();
                SlideSlipBottomStickerScene slideSlipBottomStickerScene6 = SlideSlipBottomStickerScene.this;
                slideSlipBottomStickerScene6.V0 = 0;
                slideSlipBottomStickerScene6.L0 = true;
                if (slideSlipBottomStickerScene6.b.LIZLLL.invoke().booleanValue()) {
                    SlideSlipBottomStickerScene slideSlipBottomStickerScene7 = SlideSlipBottomStickerScene.this;
                    slideSlipBottomStickerScene7.showStickerTool(false, true, slideSlipBottomStickerScene7.getCurrentPanelStatus());
                }
                SlideSlipBottomStickerScene slideSlipBottomStickerScene8 = SlideSlipBottomStickerScene.this;
                if (slideSlipBottomStickerScene8.b.LJLI) {
                    slideSlipBottomStickerScene8.showOrHideMaskView(false);
                    SlideSlipBottomStickerScene.this.showOrHidePreprocessFailedView(false);
                }
            }
            SlideSlipBottomStickerScene slideSlipBottomStickerScene9 = SlideSlipBottomStickerScene.this;
            if (slideSlipBottomStickerScene9.L0) {
                slideSlipBottomStickerScene9.showOrHideProgressView(false, false);
                SlideSlipBottomStickerScene.this.showOrHidePreprocessFailedView(false);
            } else {
                slideSlipBottomStickerScene9.P0 = -1L;
                slideSlipBottomStickerScene9.V0 = 0;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i, i2);
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            if (SlideSlipBottomStickerScene.this.b.LJJIJL.invoke().booleanValue() && SlideSlipBottomStickerScene.this.b.LJJJJL > 0) {
                if (Math.abs(i) < SlideSlipBottomStickerScene.this.b.LJJIJLIJ.invoke().floatValue()) {
                    if (this.b < 0) {
                        this.b = System.currentTimeMillis();
                    } else {
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
                        SlideSlipBottomStickerScene slideSlipBottomStickerScene = SlideSlipBottomStickerScene.this;
                        if (jCurrentTimeMillis > slideSlipBottomStickerScene.b.LJJJJL) {
                            SlideSlipBottomStickerScene.getRvScrollListener$findViewAndApply(slideSlipBottomStickerScene, recyclerView, new ALambdaS252S0300000_29(booleanRef, slideSlipBottomStickerScene, this, 28), true);
                            if (!SlideSlipBottomStickerScene.this.b.LJJLIIJ.invoke().booleanValue()) {
                                this.b = -1L;
                            }
                        }
                    }
                } else {
                    this.b = -1L;
                }
            } else if (SlideSlipBottomStickerScene.this.b.LJJIJL.invoke().booleanValue()) {
                if (Math.abs(i) < SlideSlipBottomStickerScene.this.b.LJJIJLIJ.invoke().floatValue()) {
                    SlideSlipBottomStickerScene.getRvScrollListener$findViewAndApply(SlideSlipBottomStickerScene.this, recyclerView, null, true);
                } else if (SlideSlipBottomStickerScene.this.b.LJJIL.invoke().intValue() != -1) {
                    int i3 = this.a + 1;
                    this.a = i3;
                    if (i3 >= SlideSlipBottomStickerScene.this.b.LJJIL.invoke().intValue()) {
                        SlideSlipBottomStickerScene.this.cancelEffect();
                        this.a = 0;
                    }
                }
            }
            SlideSlipBottomStickerScene slideSlipBottomStickerScene2 = SlideSlipBottomStickerScene.this;
            if (slideSlipBottomStickerScene2.L0) {
                slideSlipBottomStickerScene2.doTrace();
            }
        }
    }

    @Override // com.bytedance.scene.Scene
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        initView();
        initListener();
    }

    public final void onEffectDownloadFinish(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.a.onEffectDownloadFinish(effect);
    }

    @Override // X.C0GLR
    public void removeDownloadTaskStateCache(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        getDownloadTaskStateCache().remove(effectId);
    }

    @Override // X.C0GLR
    public void setCurrentChooseEffect(SlipEffect slipEffect) {
        this.f12815Y = slipEffect;
        if (slipEffect != null) {
            if ((slipEffect instanceof C0QNC) || (slipEffect instanceof C0UAZ)) {
                this.Z = slipEffect;
            }
        }
    }

    public void setSelectBorder(int i) {
        ImageView imageView = this.K;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectBorder");
            imageView = null;
        }
        imageView.setImageResource(i);
    }

    public final void switchSticker(boolean z) {
        SlipEffect slipEffect = this.f12815Y;
        if (slipEffect != null) {
            switchSticker$reallySwitchSticker(this, z, slipEffect);
        } else {
            switchSticker$reallySwitchSticker(this, z, C0UAZ.LIZ);
        }
    }

    public final void changeStickerCancelIconRootLayoutParams(Function1<? super View, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        View view = this.C;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerIconCancelRoot");
            view = null;
        }
        action.invoke(view);
    }

    public final void changeStickerUpLayoutParams(Function1<? super View, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        View view = this.l;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerToolUp");
            view = null;
        }
        action.invoke(view);
    }

    public final void provideRotateViews(Function1<? super List<View>, Unit> provide) {
        Intrinsics.checkNotNullParameter(provide, "provide");
        View view = this.B;
        if (view != null) {
            provide.invoke(CollectionsKt__CollectionsKt.mutableListOf(view));
        } else {
            this.g = provide;
        }
    }

    public final void setStickerView(C0ROC c0roc) {
        View viewZo;
        ViewParent parent;
        this.f12814X = c0roc;
        if (c0roc != null && (viewZo = c0roc.zo()) != null && (parent = viewZo.getParent()) != null) {
            this.U = (ViewGroup) parent;
        }
    }

    public final void dataReadyCallBack(List<? extends SlipEffect> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Function1<Integer, Unit> function1 = this.b.LJL;
        if (function1 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!(obj instanceof C2301231Eve)) {
                    arrayList.add(obj);
                }
            }
            function1.invoke(Integer.valueOf(arrayList.size()));
        }
    }

    public final void initIsIconHideByEdge(View view) {
        View view2;
        String str;
        boolean z;
        View view3 = null;
        if (getCurrentPanelStatus() == SlipBottomStatus.EXPOSURE) {
            view2 = this.q;
            if (view2 == null) {
                str = "exposureFakeLeftBlack";
                Intrinsics.throwUninitializedPropertyAccessException(str);
            }
            view3 = view2;
        } else {
            view2 = this.s;
            if (view2 == null) {
                str = "favoriteView";
                Intrinsics.throwUninitializedPropertyAccessException(str);
            }
            view3 = view2;
        }
        if (view3.getWidth() >= view.getWidth()) {
            z = true;
        } else {
            z = false;
        }
        this.C3 = Boolean.valueOf(z);
    }

    public final boolean noAnimator(int i) {
        FlingRecyclerView flingRecyclerView = this.n;
        LinearLayoutManager linearLayoutManager = null;
        if (flingRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSlideSlip");
            flingRecyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = flingRecyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        }
        if (linearLayoutManager == null) {
            return false;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        if (i != (linearLayoutManager.findLastVisibleItemPosition() + iFindFirstVisibleItemPosition) / 2 && iFindFirstVisibleItemPosition != 0) {
            return false;
        }
        return true;
    }

    public void setBottomMargin(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = this.h;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.bottomMargin = i;
            View view3 = this.h;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams);
            View view4 = this.h;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                view2 = view4;
            }
            view2.requestLayout();
        }
    }

    public void showOrHideMaskView(boolean z) {
        FrameLayout frameLayout = null;
        if (z) {
            FrameLayout frameLayout2 = this.R;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("maskIconContainer");
            } else {
                frameLayout = frameLayout2;
            }
            frameLayout.setVisibility(0);
            return;
        }
        FrameLayout frameLayout3 = this.R;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskIconContainer");
        } else {
            frameLayout = frameLayout3;
        }
        frameLayout.setVisibility(8);
    }

    public final void showOrHidePreprocessFailedView(boolean z) {
        if (z) {
            View view = this.f12813O;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.P;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = this.Q;
            if (view3 != null) {
                view3.setVisibility(0);
                return;
            }
            return;
        }
        View view4 = this.f12813O;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        View view5 = this.P;
        if (view5 != null) {
            view5.setVisibility(8);
        }
        View view6 = this.Q;
        if (view6 == null) {
            return;
        }
        view6.setVisibility(8);
    }

    public final void tryMemoryPreloadEffect(SlipEffect slipEffect) {
        if (getCurrentPanelStatus() == SlipBottomStatus.HORIZONTAL && (slipEffect instanceof C0QNC)) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EffectMemoryPreloader position:");
            sb.append(getSlideSlipAdapter().LLLLL(slipEffect, true) + 1);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            this.a.a0(C2306291F9c.LIZ(slipEffect));
        }
    }

    public void changeCencterTextView(String str) {
        TextView textView = null;
        if (this.b.LJIIL.invoke().booleanValue() && str != null && str.length() != 0 && !this.H2.get()) {
            if (!this.L1) {
                View view = this.H;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelRoot");
                    view = null;
                }
                view.setVisibility(0);
            }
            TextView textView2 = this.F;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelText");
            } else {
                textView = textView2;
            }
            textView.setText(str);
            return;
        }
        View view2 = this.H;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelRoot");
            view2 = null;
        }
        view2.setVisibility(8);
        TextView textView3 = this.F;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelText");
        } else {
            textView = textView3;
        }
        textView.setText("");
    }

    @Override // X.C0GLR
    public void changeSlipData(List<? extends SlipEffect> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        SlideSlipAdapter slideSlipAdapter = getSlideSlipAdapter();
        slideSlipAdapter.getClass();
        if (list.isEmpty()) {
            ((ArrayList) slideSlipAdapter.l).clear();
            slideSlipAdapter.notifyDataSetChanged();
            return;
        }
        List list2 = CollectionsKt___CollectionsKt.toList(slideSlipAdapter.l);
        ((ArrayList) slideSlipAdapter.l).clear();
        ((ArrayList) slideSlipAdapter.l).addAll(list);
        if (slideSlipAdapter.e.invoke().booleanValue()) {
            ((ArrayList) slideSlipAdapter.l).add(C772010UAa.LIZ);
        }
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof C2301231Eve) {
                    slideSlipAdapter.notifyDataSetChanged();
                    return;
                }
            }
        }
        DiffUtil.calculateDiff(new C1F98(list2, list), false).dispatchUpdatesTo(slideSlipAdapter);
    }

    public final void changeStateView(CommonUiState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (!ensureViewInitialized()) {
            return;
        }
        CommonUiState commonUiState = CommonUiState.ERROR;
        InterfaceC21119517e2<CommonUiState> interfaceC21119517e2 = null;
        if (state != commonUiState && state != CommonUiState.LOADING) {
            ViewGroup viewGroup = this.A;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateViewRoot");
                viewGroup = null;
            }
            viewGroup.setVisibility(8);
            View view = this.f12816m;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootSticker");
                view = null;
            }
            view.setVisibility(0);
            showStickerTool(true, false, getCurrentPanelStatus());
        } else {
            ViewGroup viewGroup2 = this.A;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateViewRoot");
                viewGroup2 = null;
            }
            viewGroup2.setVisibility(0);
            View view2 = this.f12816m;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootSticker");
                view2 = null;
            }
            view2.setVisibility(8);
            showStickerTool(false, false, getCurrentPanelStatus());
        }
        if (state == commonUiState) {
            CukaieManifest.LJFF().d("tools_slide_slip_bottom_state_error");
            C707190Rhq.LIZ(ExceptionsKt__ExceptionsKt.stackTraceToString(new Throwable()));
        }
        InterfaceC21119517e2<CommonUiState> interfaceC21119517e22 = this.z;
        if (interfaceC21119517e22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            interfaceC21119517e2 = interfaceC21119517e22;
        }
        interfaceC21119517e2.setState(state);
    }

    public final InterfaceC21119517e2<CommonUiState> provideStatusView(ViewGroup viewGroup) {
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(CommonUiState.LOADING, AFLambdaS387S0000000_29.get$arr$(199)), TuplesKt.to(CommonUiState.ERROR, new ALambdaS887S0100000_3(this, 1028)));
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C703340Rbd c703340Rbd = new C703340Rbd(context, mapMapOf, CommonUiState.NONE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c703340Rbd, new FrameLayout.LayoutParams(-1, -1));
        viewGroup.addView(c703340Rbd);
        return c703340Rbd;
    }

    public final void showOrHideCenterTextView(boolean z) {
        View view = null;
        if (this.b.LJIIL.invoke().booleanValue()) {
            TextView textView = this.F;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelText");
                textView = null;
            }
            CharSequence text = textView.getText();
            if (text != null && text.length() != 0 && !this.H2.get() && z) {
                View view2 = this.H;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelRoot");
                } else {
                    view = view2;
                }
                view.setVisibility(0);
                return;
            }
        }
        View view3 = this.H;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelRoot");
        } else {
            view = view3;
        }
        view.setVisibility(8);
    }

    public final void changeExposureFakeShadow(SlipBottomStatus slipBottomStatus) {
        View view = null;
        if (slipBottomStatus != SlipBottomStatus.EXPOSURE) {
            View view2 = this.p;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exposureFakeShadow");
            } else {
                view = view2;
            }
            view.setVisibility(8);
            return;
        }
        View view3 = this.p;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exposureFakeShadow");
            view3 = null;
        }
        view3.setVisibility(0);
        View view4 = this.q;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exposureFakeLeftBlack");
            view4 = null;
        }
        ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
        View view5 = this.r;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exposureFakeRightBlack");
            view5 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = view5.getLayoutParams();
        if (layoutParams != null && layoutParams2 != null) {
            if (this.b.LJJIFFI.invoke().booleanValue()) {
                View view6 = this.h;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view6 = null;
                }
                Context context = view6.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                layoutParams.width = (int) UIUtils.dip2Px(context, 12.0f);
                View view7 = this.h;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                } else {
                    view = view7;
                }
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                layoutParams2.width = (int) UIUtils.dip2Px(context2, 12.0f);
                return;
            }
            View view8 = this.h;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view8 = null;
            }
            Context context3 = view8.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            layoutParams.width = (int) UIUtils.dip2Px(context3, 52.0f);
            View view9 = this.h;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                view = view9;
            }
            Context context4 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            layoutParams2.width = (int) UIUtils.dip2Px(context4, 52.0f);
        }
    }

    public final void updatePreprocessDataWithVideoTemplate(TaskStatus taskStatus) {
        String templateId;
        Status status;
        String templateId2;
        Object next;
        GenericTemplate genericTemplate;
        String template_id;
        String templateId3;
        CKGenericTemplateModel genericTemplateModel;
        Effect effectLIZ = null;
        if (taskStatus != null) {
            templateId = taskStatus.getTemplateId();
        } else {
            templateId = null;
        }
        this.H3 = templateId;
        SlideSlipAdapter slideSlipAdapter = getSlideSlipAdapter();
        if (!((ArrayList) slideSlipAdapter.l).isEmpty() && taskStatus != null && (templateId2 = taskStatus.getTemplateId()) != null && templateId2.length() != 0) {
            Iterator it = ((ArrayList) slideSlipAdapter.l).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(C2306291F9c.LIZ((SlipEffect) next));
                    if (genericTemplate2 != null && (genericTemplateModel = genericTemplate2.getGenericTemplateModel()) != null) {
                        template_id = genericTemplateModel.getTemplate_id();
                    } else {
                        template_id = null;
                    }
                    if (taskStatus != null) {
                        templateId3 = taskStatus.getTemplateId();
                    } else {
                        templateId3 = null;
                    }
                    if (Intrinsics.areEqual(template_id, templateId3)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SlipEffect slipEffect = (SlipEffect) next;
            if (slipEffect != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(C2306291F9c.LIZ(slipEffect))) != null) {
                genericTemplate.setTask(taskStatus);
            }
        }
        SlipEffect slipEffect2 = this.f12815Y;
        if (slipEffect2 != null && taskStatus != null && (C2306291F9c.LIZ(slipEffect2) instanceof GenericTemplate)) {
            if (taskStatus.isRefreshState()) {
                showOrHidePreprocessFailedView(true);
            }
            if (taskStatus.getStatus().compareTo(Status.PREPROCESS_START) <= 0) {
                showOrHidePreprocessFailedView(false);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePreprocessStatus: task=");
        if (taskStatus != null) {
            status = taskStatus.getStatus();
        } else {
            status = null;
        }
        sb.append(status);
        sb.append(" currentChooseEffect=");
        SlipEffect slipEffect3 = this.f12815Y;
        if (slipEffect3 != null) {
            effectLIZ = C2306291F9c.LIZ(slipEffect3);
        }
        sb.append(effectLIZ);
        StringBuilderCache.release(sb);
    }

    @Override // X.C0RVP
    public void onDownloading(Effect effect, Bundle bundle) {
        truUpdateDownloadProgress(0, effect);
        this.c.onDownloading(effect, null);
        this.p1.add(effect);
    }

    public final boolean isRepeatShowOrHide(View view, boolean z) {
        if (z) {
            if (view.getVisibility() == 0) {
                return true;
            }
            return false;
        }
        if (view.getVisibility() == 8) {
            return true;
        }
        return false;
    }

    public final void postDelay(long j, Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (!ensureViewInitialized()) {
            return;
        }
        View view = this.h;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        TimonTransmit.android_view_View_postDelayed(view, runnable, j);
    }

    public final void setLastRealUseEffectInfo(Effect effect, int i) {
        if (i == EffectPosition.CrossIcon.getValue()) {
            return;
        }
        this.H0 = TuplesKt.to(effect, Integer.valueOf(i));
    }

    public final void sendDownEventToRecyclerView(float f, float f2) {
        FlingRecyclerView flingRecyclerView = null;
        QmiHandler.removeCallbacksAndMessages2(this.P2, null);
        getTouchModel().LIZIZ = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, f, f2, 0);
        FlingRecyclerView flingRecyclerView2 = this.n;
        if (flingRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSlideSlip");
        } else {
            flingRecyclerView = flingRecyclerView2;
        }
        flingRecyclerView.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    @Override // X.C0GLR
    public void updateIndexedData(SlipEffect item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        SlideSlipAdapter slideSlipAdapter = getSlideSlipAdapter();
        slideSlipAdapter.getClass();
        if (i >= 0 && i < ((ArrayList) slideSlipAdapter.l).size()) {
            ((ArrayList) slideSlipAdapter.l).set(i, item);
            slideSlipAdapter.notifyItemChanged(i);
        }
    }

    public final void changeFavoriteIcon(boolean z, boolean z2) {
        int i;
        int i2;
        if (this.b.LJJJJIZL && this.G2 == z) {
            return;
        }
        this.G2 = z;
        if (!ensureViewInitialized()) {
            return;
        }
        int i3 = R.string.__res_0x7f1115d0;
        TextView textView = null;
        if (z2) {
            ImageView imageView = this.f12817t;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("favoriteIcon");
                imageView = null;
            }
            Resources resources = getResources();
            if (z) {
                i2 = R.string.__res_0x7f1115d0;
            } else {
                i2 = R.string.__res_0x7f110fb7;
            }
            C1473905j4.LIZ(imageView, resources.getString(i2));
        }
        ImageView imageView2 = this.f12817t;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("favoriteIcon");
            imageView2 = null;
        }
        if (z) {
            i = R.drawable.__res_0x7f0805fc;
        } else {
            i = R.drawable.__res_0x7f0805fb;
        }
        imageView2.setImageResource(i);
        TextView textView2 = this.u;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("favoriteTextView");
        } else {
            textView = textView2;
        }
        if (!z) {
            i3 = R.string.__res_0x7f118616;
        }
        textView.setText(i3);
    }

    @Override // X.C0GLR
    public void hideCenterEffectTitle(int i, boolean z) {
        boolean z2;
        if (!this.b.LJIIL.invoke().booleanValue()) {
            return;
        }
        AtomicBoolean atomicBoolean = this.H2;
        boolean z3 = true;
        if (!z) {
            z2 = true;
        } else {
            z2 = false;
        }
        atomicBoolean.set(z2);
        TextView textView = this.F;
        View view = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelText");
            textView = null;
        }
        CharSequence text = textView.getText();
        if (text != null && text.length() != 0) {
            z3 = false;
        }
        if (!z3 && z) {
            View view2 = this.H;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelRoot");
            } else {
                view = view2;
            }
            view.setVisibility(0);
            return;
        }
        View view3 = this.H;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerCenterCancelRoot");
        } else {
            view = view3;
        }
        view.setVisibility(8);
    }

    public final boolean needGenericTemplateUpdate(Effect effect, Effect effect2) {
        String template_id;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        CKGenericTemplateModel genericTemplateModel2;
        if (!GenericTemplateExtKt.isGenericTemplate(effect) || !GenericTemplateExtKt.isGenericTemplate(effect2)) {
            return false;
        }
        GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect);
        String template_id2 = null;
        if (genericTemplate2 != null && (genericTemplateModel2 = genericTemplate2.getGenericTemplateModel()) != null) {
            template_id = genericTemplateModel2.getTemplate_id();
        } else {
            template_id = null;
        }
        if (effect2 != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect2)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
            template_id2 = genericTemplateModel.getTemplate_id();
        }
        if (!Intrinsics.areEqual(template_id, template_id2) || template_id == null || template_id.length() == 0) {
            return false;
        }
        return true;
    }

    public final boolean needImageTemplateUpdate(Effect effect, Effect effect2) {
        String string;
        ImageEffect imageEffectLIZ;
        TemplateItem templateItem;
        Long lLIZJ;
        TemplateItem templateItem2;
        Long lLIZJ2;
        boolean z = effect instanceof ImageEffect;
        if (!z && (effect2 instanceof ImageEffect)) {
            return true;
        }
        if (!z || !(effect2 instanceof ImageEffect)) {
            return false;
        }
        ImageEffect imageEffectLIZ2 = C771660U8r.LIZ(effect);
        String string2 = null;
        if (imageEffectLIZ2 != null && (templateItem2 = imageEffectLIZ2.getTemplateItem()) != null && (lLIZJ2 = templateItem2.LIZJ()) != null) {
            string = lLIZJ2.toString();
        } else {
            string = null;
        }
        if (effect2 != null && (imageEffectLIZ = C771660U8r.LIZ(effect2)) != null && (templateItem = imageEffectLIZ.getTemplateItem()) != null && (lLIZJ = templateItem.LIZJ()) != null) {
            string2 = lLIZJ.toString();
        }
        if (Intrinsics.areEqual(string, string2) && string != null && string.length() != 0) {
            return true;
        }
        return false;
    }

    @Override // X.C0RVP
    public void onSuccess(Effect effect, Bundle bundle) {
        TemplateItem templateItem;
        Long lLIZJ;
        String string;
        CKGenericTemplateModel genericTemplateModel;
        String template_id;
        if (effect != null) {
            if (GenericTemplateExtKt.isGenericTemplate(effect)) {
                GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
                if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (template_id = genericTemplateModel.getTemplate_id()) != null) {
                    getDownloadTaskStateCache().remove(template_id);
                }
            } else if (effect instanceof ImageEffect) {
                ImageEffect imageEffectLIZ = C771660U8r.LIZ(effect);
                if (imageEffectLIZ != null && (templateItem = imageEffectLIZ.getTemplateItem()) != null && (lLIZJ = templateItem.LIZJ()) != null && (string = lLIZJ.toString()) != null) {
                    getDownloadTaskStateCache().remove(string);
                }
            } else {
                getDownloadTaskStateCache().remove(effect.getEffectId());
            }
        }
        truUpdateDownloadProgress(100, effect);
        this.c.onSuccess(effect, null);
        this.p1.remove(effect);
    }

    public final void showOrHideProgressView(boolean z, boolean z2) {
        CircleProcessView circleProcessView = null;
        if (z) {
            showOrHidePreprocessFailedView(false);
            CircleProcessView circleProcessView2 = this.L;
            if (circleProcessView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("circleProcessView");
                circleProcessView2 = null;
            }
            circleProcessView2.setVisibility(0);
            View view = this.N;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("downloadBgView");
                view = null;
            }
            view.setVisibility(0);
        } else {
            CircleProcessView circleProcessView3 = this.L;
            if (circleProcessView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("circleProcessView");
                circleProcessView3 = null;
            }
            circleProcessView3.setVisibility(8);
            View view2 = this.N;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("downloadBgView");
                view2 = null;
            }
            view2.setVisibility(8);
        }
        if (z2) {
            CircleProcessView circleProcessView4 = this.L;
            if (circleProcessView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("circleProcessView");
            } else {
                circleProcessView = circleProcessView4;
            }
            circleProcessView.setProcessValue(0);
        }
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
            int iLLLLL = getSlideSlipAdapter().LLLLL(slipEffect, false);
            if (slipEffect2 == null || (iLLLLIL = getSlideSlipAdapter().LLLLL(slipEffect2, false)) == -1) {
                iLLLLIL = getSlideSlipAdapter().LLLLIL();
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
            SlideSlipAdapter slideSlipAdapter = getSlideSlipAdapter();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(slideSlipAdapter.LLLLJI(((IntIterator) it).nextInt()));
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
                SlideSlipAdapter slideSlipAdapter2 = getSlideSlipAdapter();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect");
                arrayList5.add(Integer.valueOf(slideSlipAdapter2.LLLLL((SlipEffect) obj, true) + 1));
            }
            iActionConfig.LJI(arrayList3, arrayList4, arrayList5);
        }
    }

    public final void truUpdateDownloadProgress(int i, Effect effect) {
        String effectId;
        if (this.L0) {
            return;
        }
        Pair<Effect, String> pairAssembleCurrentEffectData = assembleCurrentEffectData();
        CircleProcessView circleProcessView = null;
        if (pairAssembleCurrentEffectData != null) {
            String effectId2 = pairAssembleCurrentEffectData.getFirst().getEffectId();
            if (effect != null) {
                effectId = effect.getEffectId();
            } else {
                effectId = null;
            }
            if ((Intrinsics.areEqual(effectId2, effectId) && pairAssembleCurrentEffectData.getFirst().getEffectId().length() > 0) || needImageTemplateUpdate(pairAssembleCurrentEffectData.getFirst(), effect) || needGenericTemplateUpdate(pairAssembleCurrentEffectData.getFirst(), effect)) {
                if (i == 100) {
                    showOrHideProgressView(false, false);
                    SlipEffect slipEffect = this.f12815Y;
                    if (slipEffect != null) {
                        showOrHideMaskView(this.b.LJJJZ.invoke(Integer.valueOf(getSlideSlipAdapter().LLLLL(slipEffect, true)), slipEffect).booleanValue());
                    }
                    this.a.LLLLLZ();
                    return;
                }
                showOrHideProgressView(true, false);
                showOrHideMaskView(false);
                CircleProcessView circleProcessView2 = this.L;
                if (circleProcessView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("circleProcessView");
                } else {
                    circleProcessView = circleProcessView2;
                }
                circleProcessView.setProcessValue(i);
                return;
            }
            return;
        }
        showOrHideProgressView(false, false);
        showOrHidePreprocessFailedView(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0020  */
    @Override // X.C0GLR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateSlideToolView(com.ss.android.ugc.effectmanager.effect.model.Effect r7, boolean r8) {
        /*
            r6 = this;
            r2 = 0
            if (r8 == 0) goto L18
            if (r7 == 0) goto L3f
            kotlin.Pair r0 = r6.assembleCurrentEffectData()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r0.getFirst()
        Lf:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 != 0) goto L1a
            return
        L16:
            r0 = r2
            goto Lf
        L18:
            if (r7 == 0) goto L3f
        L1a:
            java.lang.String r0 = r7.getParent()
            if (r0 == 0) goto L3f
            java.lang.String r1 = r7.getParent()
            kotlin.Pair r0 = r6.assembleCurrentEffectData()
            if (r0 == 0) goto L3d
            java.lang.Object r0 = r0.getFirst()
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r0
            if (r0 == 0) goto L3d
            java.lang.String r0 = r0.getEffectId()
        L36:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L3f
            return
        L3d:
            r0 = r2
            goto L36
        L3f:
            java.lang.String r5 = "stickerNameView"
            java.lang.String r4 = ""
            r3 = 0
            if (r7 == 0) goto Lc8
            java.lang.String r0 = r7.getName()
            boolean r1 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.isGenericTemplate(r7)
            if (r1 == 0) goto L75
            com.ss.android.ugc.aweme.sticker.template.GenericTemplate r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.toGenericTemplate(r7)
            if (r0 == 0) goto L62
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r0.getGenericTemplateModel()
            if (r0 == 0) goto L62
            java.lang.String r0 = r0.getTitle()
            if (r0 != 0) goto L75
        L62:
            com.ss.android.ugc.aweme.sticker.template.GenericTemplate r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.toGenericTemplate(r7)
            if (r0 == 0) goto L74
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r0.getGenericTemplateModel()
            if (r0 == 0) goto L74
            java.lang.String r0 = r0.getDesc()
            if (r0 != 0) goto L75
        L74:
            r0 = r4
        L75:
            boolean r1 = r7 instanceof com.ss.android.ugc.aweme.sticker.image.ImageEffect
            if (r1 == 0) goto L8d
            com.ss.android.ugc.aweme.sticker.image.ImageEffect r0 = X.C771660U8r.LIZ(r7)
            if (r0 == 0) goto L8c
            com.ss.android.ugc.aweme.sticker.image.TemplateItem r0 = r0.getTemplateItem()
            if (r0 == 0) goto L8c
            java.lang.String r0 = r0.LIZLLL()
            if (r0 == 0) goto L8c
            r4 = r0
        L8c:
            r0 = r4
        L8d:
            android.widget.TextView r1 = r6.y
            if (r1 != 0) goto Lc6
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
        L94:
            r2.setText(r0)
            com.ss.android.ugc.aweme.sticker.slideslip.config.UIConfig r1 = r6.b
            kotlin.jvm.functions.Function1<com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.String> r1 = r1.LJLIIIL
            if (r1 == 0) goto Lb9
            java.lang.Object r2 = r1.invoke(r7)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto Lb9
            int r1 = r2.length()
            if (r1 <= 0) goto Lb9
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        Lb9:
            r6.changeCencterTextView(r0)
            com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig r0 = r6.a
            boolean r0 = r0.h0(r7)
            r6.changeFavoriteIcon(r0, r3)
            return
        Lc6:
            r2 = r1
            goto L94
        Lc8:
            android.widget.TextView r0 = r6.y
            if (r0 != 0) goto Ld0
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r0 = r2
        Ld0:
            r0.setText(r4)
            r6.changeCencterTextView(r2)
            r6.showOrHideProgressView(r3, r3)
            r6.changeFavoriteIcon(r3, r3)
            r6.showOrHidePreprocessFailedView(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerScene.updateSlideToolView(com.ss.android.ugc.effectmanager.effect.model.Effect, boolean):void");
    }

    public static final int scrollGeneralEntrance$findIndex(List<? extends SlipEffect> list, SlipEffect slipEffect) {
        boolean z;
        Effect effectLIZ;
        Long lLIZJ;
        Effect effectLIZ2;
        ImageEffect imageEffectLIZ;
        TemplateItem templateItem;
        TemplateItem templateItem2;
        Effect effectLIZ3;
        String template_id;
        String template_id2;
        Effect effectLIZ4;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        CKGenericTemplateModel genericTemplateModel2;
        String effectId;
        Effect effectLIZ5;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            SlipEffect slipEffect2 = (SlipEffect) obj;
            if (((slipEffect2 instanceof C0UAZ) && (slipEffect instanceof C0UAZ)) || ((slipEffect2 instanceof C2301291Evk) && (slipEffect instanceof C2301291Evk))) {
                return i;
            }
            if (C2306291F9c.LIZ(slipEffect2).getEffectId().length() > 0) {
                z = true;
            } else {
                z = false;
            }
            Long lLIZJ2 = null;
            if (z) {
                String effectId2 = C2306291F9c.LIZ(slipEffect2).getEffectId();
                if (slipEffect != null && (effectLIZ5 = C2306291F9c.LIZ(slipEffect)) != null) {
                    effectId = effectLIZ5.getEffectId();
                } else {
                    effectId = null;
                }
                if (Intrinsics.areEqual(effectId2, effectId) && !(slipEffect2 instanceof SlipEffect.SlipAIResult)) {
                    return i;
                }
            }
            if (GenericTemplateExtKt.isGenericTemplate(C2306291F9c.LIZ(slipEffect2))) {
                if (slipEffect != null) {
                    effectLIZ3 = C2306291F9c.LIZ(slipEffect);
                } else {
                    effectLIZ3 = null;
                }
                if (GenericTemplateExtKt.isGenericTemplate(effectLIZ3)) {
                    GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(C2306291F9c.LIZ(slipEffect2));
                    if (genericTemplate2 != null && (genericTemplateModel2 = genericTemplate2.getGenericTemplateModel()) != null) {
                        template_id = genericTemplateModel2.getTemplate_id();
                    } else {
                        template_id = null;
                    }
                    if (slipEffect != null && (effectLIZ4 = C2306291F9c.LIZ(slipEffect)) != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effectLIZ4)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
                        template_id2 = genericTemplateModel.getTemplate_id();
                    } else {
                        template_id2 = null;
                    }
                    if (Intrinsics.areEqual(template_id, template_id2)) {
                        return i;
                    }
                }
            }
            if (C2306291F9c.LIZ(slipEffect2) instanceof ImageEffect) {
                if (slipEffect != null) {
                    effectLIZ = C2306291F9c.LIZ(slipEffect);
                } else {
                    effectLIZ = null;
                }
                if (effectLIZ instanceof ImageEffect) {
                    ImageEffect imageEffectLIZ2 = C771660U8r.LIZ(C2306291F9c.LIZ(slipEffect2));
                    if (imageEffectLIZ2 != null && (templateItem2 = imageEffectLIZ2.getTemplateItem()) != null) {
                        lLIZJ = templateItem2.LIZJ();
                    } else {
                        lLIZJ = null;
                    }
                    if (slipEffect != null && (effectLIZ2 = C2306291F9c.LIZ(slipEffect)) != null && (imageEffectLIZ = C771660U8r.LIZ(effectLIZ2)) != null && (templateItem = imageEffectLIZ.getTemplateItem()) != null) {
                        lLIZJ2 = templateItem.LIZJ();
                    }
                    if (Intrinsics.areEqual(lLIZJ, lLIZJ2)) {
                        return i;
                    }
                }
            }
            if ((slipEffect2 instanceof SlipEffect.SlipAIResult) && Intrinsics.areEqual(slipEffect2, slipEffect)) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void changeItemDecorationDistance(com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerScene.changeItemDecorationDistance(com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus, boolean):void");
    }

    public final void changeViewStatusByPanelOpenOrClose(SlipBottomStatus slipBottomStatus, boolean z) {
        changeItemDecorationDistance(slipBottomStatus, z);
        int i = C684950Qn4.LIZ[slipBottomStatus.ordinal()];
        int i2 = 8;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    View view2 = this.h;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        view2 = null;
                    }
                    view2.setVisibility(8);
                    SlideScrollOptiFrameLayout slideScrollOptiFrameLayout = this.j;
                    if (slideScrollOptiFrameLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootSlideSlipContainer");
                        slideScrollOptiFrameLayout = null;
                    }
                    slideScrollOptiFrameLayout.setVisibility(8);
                    View view3 = this.f12816m;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootSticker");
                        view3 = null;
                    }
                    view3.setVisibility(8);
                    View view4 = this.B;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stickerIconCancel");
                        view4 = null;
                    }
                    view4.setVisibility(8);
                    View view5 = this.f12812J;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("selectBorderView");
                    } else {
                        view = view5;
                    }
                    view.setVisibility(8);
                    showStickerTool(false, false, slipBottomStatus);
                    returnStickerBarViewToStickerView();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                View view6 = this.h;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view6 = null;
                }
                view6.setVisibility(0);
                SlideScrollOptiFrameLayout slideScrollOptiFrameLayout2 = this.j;
                if (slideScrollOptiFrameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootSlideSlipContainer");
                    slideScrollOptiFrameLayout2 = null;
                }
                slideScrollOptiFrameLayout2.setVisibility(0);
                View view7 = this.f12816m;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootSticker");
                    view7 = null;
                }
                view7.setVisibility(0);
                View view8 = this.B;
                if (view8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerIconCancel");
                    view8 = null;
                }
                if (!this.b.LJLIIL.invoke().booleanValue() && !this.b.LJLILLLLZI.invoke().booleanValue()) {
                    i2 = 0;
                }
                view8.setVisibility(i2);
                View view9 = this.f12812J;
                if (view9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectBorderView");
                } else {
                    view = view9;
                }
                view.setVisibility(0);
                showStickerTool(true, false, slipBottomStatus);
                addStickerBarViewToSlide();
            }
        } else {
            View view10 = this.h;
            if (view10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view10 = null;
            }
            view10.setVisibility(0);
            SlideScrollOptiFrameLayout slideScrollOptiFrameLayout3 = this.j;
            if (slideScrollOptiFrameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootSlideSlipContainer");
                slideScrollOptiFrameLayout3 = null;
            }
            slideScrollOptiFrameLayout3.setVisibility(0);
            View view11 = this.f12816m;
            if (view11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootSticker");
                view11 = null;
            }
            view11.setVisibility(0);
            View view12 = this.B;
            if (view12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerIconCancel");
                view12 = null;
            }
            view12.setVisibility(8);
            View view13 = this.f12812J;
            if (view13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectBorderView");
            } else {
                view = view13;
            }
            view.setVisibility(8);
            showStickerTool(false, false, slipBottomStatus);
            returnStickerBarViewToStickerView();
        }
        this.b1 = slipBottomStatus;
    }

    public final void onlyScroll(int i, SlipBottomStatus slipBottomStatus) {
        double d;
        Number numberValueOf;
        View view = this.h;
        if (view != null && this.n != null) {
            FlingRecyclerView flingRecyclerView = null;
            float fLJIIIZ = C706770RhA.LJIIIZ(view.getContext()) / 2;
            View view2 = this.h;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view2 = null;
            }
            Context context = view2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            float f = 2;
            float fDip2Px = fLJIIIZ - (UIUtils.dip2Px(context, 50.0f) / f);
            View view3 = this.h;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view3 = null;
            }
            Context context2 = view3.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            float fDip2Px2 = UIUtils.dip2Px(context2, 50.0f);
            View view4 = this.h;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view4 = null;
            }
            Intrinsics.checkNotNullExpressionValue(view4.getContext(), "getContext(...)");
            if (i <= Math.ceil(fDip2Px / (fDip2Px2 + (UIUtils.dip2Px(r0, 5.0f) * f))) - 1) {
                if (slipBottomStatus == SlipBottomStatus.HORIZONTAL) {
                    numberValueOf = Float.valueOf(fDip2Px);
                } else {
                    View view5 = this.h;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        view5 = null;
                    }
                    float fLJIIIZ2 = C706770RhA.LJIIIZ(view5.getContext());
                    View view6 = this.h;
                    if (view6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        view6 = null;
                    }
                    Context context3 = view6.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    float fDip2Px3 = fLJIIIZ2 + (UIUtils.dip2Px(context3, 5.0f) * f);
                    View view7 = this.h;
                    if (view7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        view7 = null;
                    }
                    Context context4 = view7.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    float fDip2Px4 = UIUtils.dip2Px(context4, 50.0f);
                    View view8 = this.h;
                    if (view8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        view8 = null;
                    }
                    Intrinsics.checkNotNullExpressionValue(view8.getContext(), "getContext(...)");
                    double dCeil = Math.ceil(fDip2Px3 / (fDip2Px4 + (UIUtils.dip2Px(r0, 5.0f) * f)));
                    if (this.b.LJJIFFI.invoke().booleanValue()) {
                        d = 2;
                    } else {
                        d = 2;
                        dCeil -= d;
                    }
                    int i2 = (int) (dCeil / d);
                    float f2 = i2;
                    View view9 = this.h;
                    if (view9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        view9 = null;
                    }
                    Context context5 = view9.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    float fDip2Px5 = f2 * UIUtils.dip2Px(context5, 50.0f);
                    float f3 = i2 * 2;
                    View view10 = this.h;
                    if (view10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        view10 = null;
                    }
                    Context context6 = view10.getContext();
                    Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                    int iDip2Px = (int) (fDip2Px - (fDip2Px5 + (f3 * UIUtils.dip2Px(context6, 5.0f))));
                    this.T1 = iDip2Px;
                    numberValueOf = Integer.valueOf(iDip2Px);
                }
                int i3 = getItemDecoration().b;
                if (!(numberValueOf instanceof Integer) || i3 != numberValueOf.intValue()) {
                    getItemDecoration().b = numberValueOf.intValue();
                    FlingRecyclerView flingRecyclerView2 = this.n;
                    if (flingRecyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvSlideSlip");
                        flingRecyclerView2 = null;
                    }
                    flingRecyclerView2.invalidateItemDecorations();
                }
            }
            if (this.x2 <= 0) {
                tryGetScrollOffset();
            }
            FlingRecyclerView flingRecyclerView3 = this.n;
            if (flingRecyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvSlideSlip");
            } else {
                flingRecyclerView = flingRecyclerView3;
            }
            RecyclerView.LayoutManager layoutManager = flingRecyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, this.x2);
            SlipEffect slipEffectLLLLJI = getSlideSlipAdapter().LLLLJI(i);
            if (slipEffectLLLLJI != null) {
                showOrHideMaskView(this.b.LJJJZ.invoke(Integer.valueOf(i), slipEffectLLLLJI).booleanValue());
            }
            postDelay(500L, new Runnable() { // from class: X.1Ewt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.doTrace();
                }
            });
        }
    }

    @Override // X.C0RVP
    public void onProgress(Effect effect, int i, Bundle bundle) {
        truUpdateDownloadProgress(i, effect);
        this.c.onProgress(effect, i, null);
    }

    public static final void switchSticker$reallySwitchSticker(SlideSlipBottomStickerScene slideSlipBottomStickerScene, boolean z, SlipEffect slipEffect) {
        slideSlipBottomStickerScene.C1 = true;
        int iLLLLL = slideSlipBottomStickerScene.getSlideSlipAdapter().LLLLL(slipEffect, false);
        FlingRecyclerView flingRecyclerView = null;
        if (z) {
            int i = iLLLLL + 1;
            if (i < slideSlipBottomStickerScene.getSlideSlipAdapter().getItemCount()) {
                FlingRecyclerView flingRecyclerView2 = slideSlipBottomStickerScene.n;
                if (flingRecyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvSlideSlip");
                } else {
                    flingRecyclerView = flingRecyclerView2;
                }
                flingRecyclerView.smoothScrollToPosition(i);
                return;
            }
            return;
        }
        int i2 = iLLLLL - 1;
        if (i2 < 0) {
            return;
        }
        FlingRecyclerView flingRecyclerView3 = slideSlipBottomStickerScene.n;
        if (flingRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSlideSlip");
        } else {
            flingRecyclerView = flingRecyclerView3;
        }
        flingRecyclerView.smoothScrollToPosition(i2);
    }

    @Override // X.C0RVP
    public void onFailed(Effect effect, ExceptionResult exceptionResult, Bundle bundle) {
        TemplateItem templateItem;
        Long lLIZJ;
        String string;
        CKGenericTemplateModel genericTemplateModel;
        String template_id;
        if (effect != null) {
            if (GenericTemplateExtKt.isGenericTemplate(effect)) {
                GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
                if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (template_id = genericTemplateModel.getTemplate_id()) != null) {
                    getDownloadTaskStateCache().remove(template_id);
                }
            } else if (effect instanceof ImageEffect) {
                ImageEffect imageEffectLIZ = C771660U8r.LIZ(effect);
                if (imageEffectLIZ != null && (templateItem = imageEffectLIZ.getTemplateItem()) != null && (lLIZJ = templateItem.LIZJ()) != null && (string = lLIZJ.toString()) != null) {
                    getDownloadTaskStateCache().remove(string);
                }
            } else {
                getDownloadTaskStateCache().remove(effect.getEffectId());
            }
        }
        truUpdateDownloadProgress(0, effect);
        this.c.onFailed(effect, exceptionResult, null);
        this.p1.remove(effect);
    }

    public final void showStickerTool(boolean z, boolean z2, SlipBottomStatus slipBottomStatus) {
        View view;
        Effect effectLIZ;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        changeExposureFakeShadow(slipBottomStatus);
        if (slipBottomStatus == SlipBottomStatus.EXPOSURE) {
            z = false;
        }
        String template_id = null;
        if (this.b.LJJIIJ.invoke().booleanValue()) {
            View view2 = this.o;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootToolsContainer");
                view2 = null;
            }
            if (isRepeatShowOrHide(view2, z)) {
                return;
            }
        }
        if (z2) {
            if (z) {
                ValueAnimator valueAnimator3 = this.V;
                if (valueAnimator3 != null && valueAnimator3.isRunning() && (valueAnimator2 = this.V) != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.V = valueAnimatorOfFloat;
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 100));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0lIE
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        View view3 = this.a.o;
                        View view4 = null;
                        if (view3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rootToolsContainer");
                            view3 = null;
                        }
                        view3.setAlpha(0.0f);
                        View view5 = this.a.o;
                        if (view5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rootToolsContainer");
                        } else {
                            view4 = view5;
                        }
                        view4.setVisibility(0);
                    }
                });
                valueAnimatorOfFloat.setInterpolator(new InterpolatorC699070RNm(0.25d, 0.1d, 0.25d));
                valueAnimatorOfFloat.setDuration(200L);
                valueAnimatorOfFloat.start();
                return;
            }
            ValueAnimator valueAnimator4 = this.V;
            if (valueAnimator4 != null && valueAnimator4.isRunning() && (valueAnimator = this.V) != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.V = valueAnimatorOfFloat2;
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS213S0100000_29(this, 101));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0lIq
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
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view3 = this.a.o;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootToolsContainer");
                        view3 = null;
                    }
                    view3.setVisibility(8);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.showOrHideProgressView(false, false);
                    this.a.showOrHideMaskView(false);
                    this.a.showOrHidePreprocessFailedView(false);
                }
            });
            valueAnimatorOfFloat2.setInterpolator(new InterpolatorC699070RNm(0.25d, 0.1d, 0.25d));
            valueAnimatorOfFloat2.setDuration(200L);
            valueAnimatorOfFloat2.start();
            return;
        }
        if (z) {
            View view3 = this.o;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootToolsContainer");
                view3 = null;
            }
            view3.setAlpha(1.0f);
            View view4 = this.o;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootToolsContainer");
                view4 = null;
            }
            view4.setVisibility(0);
            String str = this.H3;
            SlipEffect slipEffect = this.f12815Y;
            if (slipEffect != null && (effectLIZ = C2306291F9c.LIZ(slipEffect)) != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effectLIZ)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
                template_id = genericTemplateModel.getTemplate_id();
            }
            if (!Intrinsics.areEqual(str, template_id) || (view = this.f12813O) == null) {
                return;
            }
            view.setVisibility(0);
            return;
        }
        View view5 = this.o;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootToolsContainer");
            view5 = null;
        }
        view5.setVisibility(8);
        View view6 = this.f12813O;
        if (view6 != null) {
            view6.setVisibility(8);
        }
        showOrHideProgressView(false, false);
    }

    public final void startPanelAnimation(int i, final SlipBottomStatus slipBottomStatus, final boolean z) {
        boolean z2;
        int slideSlipBottomHeight;
        Integer numValueOf;
        Integer numValueOf2;
        final boolean z3;
        float f;
        float f2;
        float f3;
        SlideScrollOptiFrameLayout slideScrollOptiFrameLayout = this.j;
        SlideScrollOptiFrameLayout slideScrollOptiFrameLayout2 = null;
        if (slideScrollOptiFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootSlideSlipContainer");
            slideScrollOptiFrameLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = slideScrollOptiFrameLayout.getLayoutParams();
        SlideScrollOptiFrameLayout slideScrollOptiFrameLayout3 = this.j;
        if (slideScrollOptiFrameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootSlideSlipContainer");
            slideScrollOptiFrameLayout3 = null;
        }
        slideScrollOptiFrameLayout3.clearAnimation();
        Animator animator = this.C2;
        if (animator != null) {
            animator.cancel();
        }
        SlipBottomStatus slipBottomStatus2 = SlipBottomStatus.HORIZONTAL;
        final boolean z4 = false;
        if (slipBottomStatus == slipBottomStatus2) {
            z2 = true;
        } else {
            z2 = false;
        }
        hideCenterEffectTitle(-1, z2);
        if (i != -1) {
            if (i != 0) {
                float f4 = 0.0f;
                if (i != 1) {
                    if (i == 2) {
                        if (slipBottomStatus != SlipBottomStatus.GONE) {
                            z4 = true;
                            f3 = 0.0f;
                            f4 = 1.0f;
                        } else {
                            f3 = 1.0f;
                        }
                        AlphaAnimation alphaAnimation = new AlphaAnimation(f3, f4);
                        alphaAnimation.setDuration(200L);
                        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.1F9x
                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationRepeat(Animation animation) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationStart(Animation animation) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationEnd(Animation animation) {
                                if (!z4) {
                                    this.changeViewStatusByPanelOpenOrClose(slipBottomStatus, z);
                                } else {
                                    this.doTrace();
                                }
                            }
                        });
                        SlideScrollOptiFrameLayout slideScrollOptiFrameLayout4 = this.j;
                        if (slideScrollOptiFrameLayout4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rootSlideSlipContainer");
                        } else {
                            slideScrollOptiFrameLayout2 = slideScrollOptiFrameLayout4;
                        }
                        slideScrollOptiFrameLayout2.startAnimation(alphaAnimation);
                        if (z4) {
                            changeViewStatusByPanelOpenOrClose(slipBottomStatus, z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (slipBottomStatus != SlipBottomStatus.GONE) {
                    z4 = true;
                    f = 0.0f;
                    f2 = 1.0f;
                } else {
                    f = 1.0f;
                    f2 = 0.0f;
                }
                View view = this.h;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view = null;
                }
                float fLJIIIZ = C706770RhA.LJIIIZ(view.getContext()) / 2.0f;
                View view2 = this.h;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view2 = null;
                }
                Context context = view2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2, fLJIIIZ, UIUtils.dip2Px(context, 35.0f));
                scaleAnimation.setDuration(200L);
                scaleAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.1F9w
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        if (!z4) {
                            this.changeViewStatusByPanelOpenOrClose(slipBottomStatus, z);
                        } else {
                            this.doTrace();
                        }
                    }
                });
                SlideScrollOptiFrameLayout slideScrollOptiFrameLayout5 = this.j;
                if (slideScrollOptiFrameLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootSlideSlipContainer");
                } else {
                    slideScrollOptiFrameLayout2 = slideScrollOptiFrameLayout5;
                }
                slideScrollOptiFrameLayout2.startAnimation(scaleAnimation);
                if (!z4) {
                    return;
                }
                changeViewStatusByPanelOpenOrClose(slipBottomStatus, z);
                return;
            }
            if (slipBottomStatus == slipBottomStatus2) {
                if (this.b1 == SlipBottomStatus.EXPOSURE) {
                    numValueOf = Integer.valueOf(getSlideSlipBottomExposureHeight());
                } else {
                    numValueOf = 1;
                }
                numValueOf2 = Integer.valueOf(getSlideSlipBottomHeight());
            } else {
                if (this.b1 == slipBottomStatus2) {
                    numValueOf = Integer.valueOf(getSlideSlipBottomHeight());
                    if (slipBottomStatus == SlipBottomStatus.EXPOSURE) {
                        numValueOf2 = Integer.valueOf(getSlideSlipBottomExposureHeight());
                    } else {
                        numValueOf2 = 1;
                    }
                }
                startPanelAnimation(-1, slipBottomStatus, z);
                return;
            }
            if (numValueOf != null && numValueOf2 != null) {
                if (slipBottomStatus != SlipBottomStatus.GONE) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                layoutParams.height = numValueOf.intValue();
                SlideScrollOptiFrameLayout slideScrollOptiFrameLayout6 = this.j;
                if (slideScrollOptiFrameLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootSlideSlipContainer");
                } else {
                    slideScrollOptiFrameLayout2 = slideScrollOptiFrameLayout6;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(slideScrollOptiFrameLayout2, layoutParams);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(numValueOf.intValue(), numValueOf2.intValue());
                valueAnimatorOfInt.setDuration(200L);
                valueAnimatorOfInt.setInterpolator(new InterpolatorC699070RNm(0.25d, 0.1d, 0.25d));
                valueAnimatorOfInt.addUpdateListener(new AUListenerS224S0200000_29(this, layoutParams, 9));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.1F9u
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
                        if (!z3) {
                            this.changeViewStatusByPanelOpenOrClose(slipBottomStatus, z);
                        } else {
                            this.doTrace();
                        }
                    }
                });
                valueAnimatorOfInt.start();
                this.C2 = valueAnimatorOfInt;
                if (!z3) {
                    return;
                }
                changeViewStatusByPanelOpenOrClose(slipBottomStatus, z);
                return;
            }
            startPanelAnimation(-1, slipBottomStatus, z);
            return;
        }
        if (slipBottomStatus == SlipBottomStatus.EXPOSURE) {
            slideSlipBottomHeight = getSlideSlipBottomExposureHeight();
        } else {
            slideSlipBottomHeight = getSlideSlipBottomHeight();
        }
        layoutParams.height = slideSlipBottomHeight;
        SlideScrollOptiFrameLayout slideScrollOptiFrameLayout7 = this.j;
        if (slideScrollOptiFrameLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootSlideSlipContainer");
        } else {
            slideScrollOptiFrameLayout2 = slideScrollOptiFrameLayout7;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(slideScrollOptiFrameLayout2, layoutParams);
        changeViewStatusByPanelOpenOrClose(slipBottomStatus, z);
    }

    @Override // com.bytedance.scene.Scene
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (this.b.LJJLJ.invoke().booleanValue()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0296, container, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0347, container, false);
        }
        this.f12813O = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jj__res_0x7f0a416a);
        this.P = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.geq);
        this.Q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fdz);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wh1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wit);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = (SlideScrollOptiFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wiu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wiv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f12816m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wp__res_0x7f0a94ab);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.n = (FlingRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y5i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f12812J = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xn7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.K = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wi5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.h3z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.h3v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.h3x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.whx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1_v_res_0x7f0ab7b3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.u = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wib);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mf9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.w = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xrv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.x = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y4w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        this.y = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wiy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        this.A = viewGroup;
        View view = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateViewRoot");
            viewGroup = null;
        }
        this.z = provideStatusView(viewGroup);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mza);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
        this.f12817t = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yj0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y5e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "findViewById(...)");
        this.B = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ger);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, "findViewById(...)");
        this.L = (CircleProcessView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y5u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23, "findViewById(...)");
        this.M = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gdl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24, "findViewById(...)");
        this.N = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y5f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25, "findViewById(...)");
        this.C = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ljw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26, "findViewById(...)");
        this.E = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1u__res_0x7f0ab51a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27, "findViewById(...)");
        this.F = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ljv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28, "findViewById(...)");
        this.G = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.whe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29, "findViewById(...)");
        this.H = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ph7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30, "findViewById(...)");
        this.I = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nfa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31, "findViewById(...)");
        this.T = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3aw_res_0x7f0abe7c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32, "findViewById(...)");
        this.D = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yjy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33, "findViewById(...)");
        this.R = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yjz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34, "findViewById(...)");
        this.S = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34;
        Function1<? super List<View>, Unit> function1 = this.g;
        if (function1 != null) {
            View[] viewArr = new View[1];
            View view2 = this.B;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerIconCancel");
            } else {
                view = view2;
            }
            viewArr[0] = view;
            function1.invoke(CollectionsKt__CollectionsKt.mutableListOf(viewArr));
        }
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "also(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static final void getRvScrollListener$findViewAndApply(SlideSlipBottomStickerScene slideSlipBottomStickerScene, RecyclerView recyclerView, Function1<? super Boolean, Unit> function1, boolean z) {
        Object tag;
        String str;
        View viewFindSnapView = slideSlipBottomStickerScene.getSnapHelper().findSnapView(recyclerView.getLayoutManager());
        if (viewFindSnapView != null && (tag = viewFindSnapView.getTag()) != null) {
            FlingRecyclerView flingRecyclerView = null;
            if (tag instanceof SlipEffect) {
                if (slideSlipBottomStickerScene.C1) {
                    str = "pan_screen";
                } else if (!slideSlipBottomStickerScene.g1 && !slideSlipBottomStickerScene.y1) {
                    str = "slide";
                } else {
                    str = slideSlipBottomStickerScene.x1;
                }
                if (tag instanceof C2301291Evk) {
                    Iterator it = CollectionsKt__ReversedViewsKt.asReversedMutable(slideSlipBottomStickerScene.getSlideSlipAdapter().l).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        SlipEffect slipEffect = (SlipEffect) it.next();
                        if (!(slipEffect instanceof C2301291Evk)) {
                            if (slipEffect != null) {
                                int iLLLLL = slideSlipBottomStickerScene.getSlideSlipAdapter().LLLLL(slipEffect, false);
                                if (Intrinsics.areEqual(slideSlipBottomStickerScene.f12815Y, slipEffect)) {
                                    FlingRecyclerView flingRecyclerView2 = slideSlipBottomStickerScene.n;
                                    if (flingRecyclerView2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("rvSlideSlip");
                                    } else {
                                        flingRecyclerView = flingRecyclerView2;
                                    }
                                    flingRecyclerView.smoothScrollToPosition(iLLLLL);
                                } else {
                                    slideSlipBottomStickerScene.smoothScroll(iLLLLL, false, true, slipEffect, null, false, "");
                                }
                            }
                        }
                    }
                    if (((C2301291Evk) tag).LIZ == SlipLoadNextStatus.ERROR) {
                        C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                        Activity activity = slideSlipBottomStickerScene.getActivity();
                        c1773190w8Q.getClass();
                        C1773190w8Q.LIZ(R.string.__res_0x7f11845c, 0, activity).LIZ();
                        return;
                    }
                    return;
                }
                if (!(tag instanceof SlipEffect)) {
                    return;
                }
                if (z && !slideSlipBottomStickerScene.b.LJJLIIIJLLLLLLLZ.invoke().booleanValue() && GenericTemplateExtKt.isTemplateTypeOfGeneric(C2306291F9c.LIZ((SlipEffect) tag))) {
                    return;
                }
                SlipEffect slipEffect2 = (SlipEffect) tag;
                slideSlipBottomStickerScene.dealChooseEffect(slipEffect2, null, str, function1, z);
                slideSlipBottomStickerScene.tryMemoryPreloadEffect(slipEffect2);
            }
        }
    }

    @Override // X.C0GLR
    public void closeSlideSlip(int i, SlipBottomStatus status, Function0 animationEnd, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(animationEnd, "animationEnd");
        if (!ensureViewInitialized()) {
            return;
        }
        SlipBottomStatus slipBottomStatus = C707340Ri5.LIZ;
        C707340Ri5.LIZ = status;
        Pair<String, String> pair = this.b.LJJIIZI;
        if (pair != null) {
            View view = this.h;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view = null;
            }
            C1473905j4.LIZ(view, pair.getSecond());
        }
        if (z) {
            setCurrentChooseEffect(null);
            changeCencterTextView(null);
        }
        startPanelAnimation(i, status, false);
        this.a.LLLLZI(false, null, 0.0f, 0, 0);
        this.L1 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d3  */
    @Override // X.C0GLR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void dealChooseEffect(com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect r27, com.ss.android.ugc.effectmanager.effect.model.Effect r28, java.lang.String r29, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r30, boolean r31) {
        /*
            Method dump skipped, instructions count: 767
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerScene.dealChooseEffect(com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect, com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.String, kotlin.jvm.functions.Function1, boolean):void");
    }

    @Override // X.C0GLR
    public void showSlideSlip(boolean z, int i, SlipBottomStatus status, boolean z2, boolean z3, Function0<Unit> animationEnd) {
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
        Pair<String, String> pair = this.b.LJJIIZI;
        if (pair != null) {
            View view = this.h;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view = null;
            }
            C1473905j4.LIZ(view, pair.getFirst());
        }
        startPanelAnimation(i, status, z2);
        if (z) {
            setCurrentChooseEffect(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SlideSlipBottomStickerScene(IActionConfig actionConfig, UIConfig uiConfig, C0RVP stickerDownloadDelegate, Function0<Unit> cancelPendingDownload, Function1<? super Effect, Unit> cancelDownload, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(actionConfig, "actionConfig");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(stickerDownloadDelegate, "stickerDownloadDelegate");
        Intrinsics.checkNotNullParameter(cancelPendingDownload, "cancelPendingDownload");
        Intrinsics.checkNotNullParameter(cancelDownload, "cancelDownload");
        this.a = actionConfig;
        this.b = uiConfig;
        this.c = stickerDownloadDelegate;
        this.d = cancelPendingDownload;
        this.e = cancelDownload;
        this.f = function0;
        this.H0 = TuplesKt.to(null, -1);
        this.P0 = -1L;
        this.b1 = SlipBottomStatus.GONE;
        this.p1 = new LinkedHashSet();
        this.x1 = "";
        this.P1 = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(626));
        this.V1 = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 291));
        this.b2 = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 737));
        this.g2 = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 288));
        this.p2 = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 739));
        this.u2 = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 738));
        this.v2 = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(167));
        this.H2 = new AtomicBoolean(false);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SlideSlipBottomStickerScene_<init>_mHandler");
        this.P2 = transmitHandler;
        this.T2 = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(468));
        this.V2 = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 289));
        this.o3 = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void reallySmoothScroll(int i, boolean z, SlipEffect slipEffect, Effect effect, boolean z2, String str) {
        List<String> children;
        Object tag;
        View viewFindViewByPosition;
        FlingRecyclerView flingRecyclerView = null;
        if (z) {
            onlyScroll(i, getCurrentPanelStatus());
            dealChooseEffect(slipEffect, effect, str, null, false);
        } else {
            if (!this.g1) {
                this.y1 = true;
            }
            this.x1 = str;
            if (this.b.LJ.invoke().booleanValue() && z2 && (slipEffect instanceof C0QNC) && (children = ((C0QNC) slipEffect).getEffect().getChildren()) != null && !children.isEmpty()) {
                C2289071Ec2 snapHelper = getSnapHelper();
                FlingRecyclerView flingRecyclerView2 = this.n;
                if (flingRecyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvSlideSlip");
                    flingRecyclerView2 = null;
                }
                View viewFindSnapView = snapHelper.findSnapView(flingRecyclerView2.getLayoutManager());
                if (viewFindSnapView != null && (tag = viewFindSnapView.getTag()) != null && (tag instanceof SlipEffect) && getSlideSlipAdapter().LLLLL((SlipEffect) tag, false) == i) {
                    dealChooseEffect(slipEffect, null, "", null, false);
                }
            }
            FlingRecyclerView flingRecyclerView3 = this.n;
            if (flingRecyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvSlideSlip");
                flingRecyclerView3 = null;
            }
            flingRecyclerView3.smoothScrollToPosition(i);
            if (!this.b.LJJIII.invoke().booleanValue() && Intrinsics.areEqual(this.f12815Y, slipEffect)) {
                this.a.s(slipEffect instanceof C0UAZ);
            }
        }
        FlingRecyclerView flingRecyclerView4 = this.n;
        if (flingRecyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSlideSlip");
        } else {
            flingRecyclerView = flingRecyclerView4;
        }
        RecyclerView.LayoutManager layoutManager = flingRecyclerView.getLayoutManager();
        if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(i)) != null) {
            viewFindViewByPosition.setFocusable(true);
            viewFindViewByPosition.sendAccessibilityEvent(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1Ewu, java.lang.Runnable] */
    public final void smoothScroll(final int i, boolean z, final boolean z2, final SlipEffect slipEffect, final Effect effect, final boolean z3, final String str) {
        ?? r2 = new Runnable() { // from class: X.1Ewu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.reallySmoothScroll(i, z2, slipEffect, effect, z3, str);
            }
        };
        View view = this.h;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        TimonTransmit.android_view_View_removeCallbacks(view, this.G3);
        clearAllLoadEffectActions();
        this.G3 = r2;
        if (z) {
            int i2 = this.b.LJJJLIIL;
            if (i2 < 0) {
                r2.run();
                return;
            } else {
                postDelay(i2, r2);
                return;
            }
        }
        r2.run();
    }

    @Override // X.C0GLR
    public void scrollGeneralEntrance(List<? extends SlipEffect> list, SlipEffect slipEffect, Effect effect, int i, boolean z, boolean z2, String chooseMethod, boolean z3) {
        int iScrollGeneralEntrance$findIndex;
        int size;
        int iScrollGeneralEntrance$findIndex2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(chooseMethod, "chooseMethod");
        if (!ensureViewInitialized()) {
            return;
        }
        if (i != -1) {
            if (i >= 0) {
                if (z2) {
                    onlyScroll(i, getCurrentPanelStatus());
                    return;
                } else {
                    if (list.size() <= i) {
                        return;
                    }
                    smoothScroll(i, z3, true, list.get(i), effect, false, chooseMethod);
                    return;
                }
            }
            return;
        }
        if (z2) {
            if (slipEffect == null || (iScrollGeneralEntrance$findIndex2 = scrollGeneralEntrance$findIndex(list, slipEffect)) < 0) {
                return;
            }
            onlyScroll(iScrollGeneralEntrance$findIndex2, getCurrentPanelStatus());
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
            smoothScroll(size, z3, true, list.get(size), effect, false, chooseMethod);
            return;
        }
        if (slipEffect == null || (iScrollGeneralEntrance$findIndex = scrollGeneralEntrance$findIndex(list, slipEffect)) < 0) {
            return;
        }
        smoothScroll(iScrollGeneralEntrance$findIndex, z3, true, slipEffect, effect, true, chooseMethod);
    }
}
