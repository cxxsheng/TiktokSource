package com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui;

import X.C08PN;
import X.C0SOF;
import X.C0XNL;
import X.C1380850lvc;
import X.C1380910lvi;
import X.C1380970lvo;
import X.C1386110m46;
import X.C1386130m48;
import X.C425310GfG;
import X.C760580Tll;
import X.InterfaceC1380900lvh;
import X.InterfaceC1381030lvu;
import X.InterfaceC1381110lw2;
import X.InterfaceC1386040m3z;
import X.InterfaceC1386140m49;
import X.InterfaceC1386190m4E;
import X.InterfaceC1386200m4F;
import X.InterfaceC741680SwN;
import X.InterfaceC764660TsL;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS29S0300000_29;
import Y.ASListenerS19S0100000_29;
import Y.ATListenerS635S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.fdleak.BuildConfig;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterialOptiUIScroll;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterialOptiUIShowFooter;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniVideoTransNoteData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer;
import com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailRecyclerView;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class InfiniThumbnailContainer extends FrameLayout {
    public boolean A;
    public final LinearSnapHelper B;
    public float C;
    public float D;
    public float E;
    public float F;
    public boolean G;
    public InterfaceC1381110lw2 H;
    public final ItemTouchHelper I;

    /* renamed from: J, reason: collision with root package name */
    public final C1380910lvi f13545J;
    public Runnable K;
    public boolean L;
    public InterfaceC741680SwN M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public C08PN f13546O;
    public InterfaceC1381030lvu P;
    public InterfaceC1380900lvh Q;
    public boolean a;
    public boolean b;
    public float c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public Function0<? extends Activity> j;
    public MutableLiveData<Float> k;
    public LifecycleOwner l;

    /* renamed from: m, reason: collision with root package name */
    public InfiniThumbnailRecyclerView f13547m;
    public FrameLayout n;
    public View o;
    public ViewGroup p;
    public final Lazy q;
    public C1380970lvo r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1386040m3z f13548t;
    public final Rect u;
    public int v;
    public int w;
    public InterfaceC764660TsL x;
    public Vibrator y;
    public boolean z;

    public final boolean getAutoPlay() {
        return this.b;
    }

    public final boolean getCanTouch() {
        return this.d;
    }

    public final boolean getDisableDelete() {
        return this.A;
    }

    public final InterfaceC764660TsL getFoldStateListener() {
        return this.x;
    }

    public final boolean getKeepCheck() {
        return this.G;
    }

    public final LifecycleOwner getLifeOwner() {
        return this.l;
    }

    public final float getMInitialMotionX() {
        return this.D;
    }

    public final float getMInitialMotionY() {
        return this.F;
    }

    public final float getMLastMotionX() {
        return this.C;
    }

    public final float getMLastMotionY() {
        return this.E;
    }

    public final C08PN getOnActionCallback() {
        return this.f13546O;
    }

    public final InterfaceC1381030lvu getOnBubbleCallback() {
        return this.P;
    }

    public final InterfaceC1380900lvh getOnImageItemSwapListener() {
        return this.Q;
    }

    public final MutableLiveData<Float> getPackProgress() {
        return this.k;
    }

    public final Function0<Activity> getRequireActivity() {
        return this.j;
    }

    public final boolean getShowDeleteBtn() {
        return this.f;
    }

    public final float getStartMargin() {
        return this.c;
    }

    public final InterfaceC1381110lw2 getTipListener() {
        return this.H;
    }

    public final boolean getTouchByUser() {
        return this.e;
    }

    public final Vibrator getVibrator() {
        return this.y;
    }

    public final C1380850lvc getAdapter() {
        return getImagesAdapter();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes11.dex */
    public static final class DeleteWay {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DeleteWay[] $VALUES;
        public static final DeleteWay CLICK_BTN;
        public static final DeleteWay DRAG;

        public static EnumEntries<DeleteWay> getEntries() {
            return $ENTRIES;
        }

        public static DeleteWay[] values() {
            return (DeleteWay[]) $VALUES.clone();
        }

        static {
            DeleteWay deleteWay = new DeleteWay("DRAG", 0);
            DRAG = deleteWay;
            DeleteWay deleteWay2 = new DeleteWay("CLICK_BTN", 1);
            CLICK_BTN = deleteWay2;
            DeleteWay[] deleteWayArr = {deleteWay, deleteWay2};
            $VALUES = deleteWayArr;
            $ENTRIES = EnumEntriesKt.enumEntries(deleteWayArr);
        }

        public static DeleteWay valueOf(String str) {
            return (DeleteWay) Enum.valueOf(DeleteWay.class, str);
        }

        public DeleteWay(String str, int i) {
        }
    }

    private final int getMTouchSlop() {
        return ((Number) this.s.getValue()).intValue();
    }

    public final FrameLayout getFakeItemContainer() {
        FrameLayout frameLayout = this.n;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fakeItemContainer");
        return null;
    }

    public final C1380850lvc getImagesAdapter() {
        return (C1380850lvc) this.q.getValue();
    }

    public final void LJIIIIZZ() {
        try {
            Result.m1866constructorimpl(Boolean.valueOf(performHapticFeedback(1, 2)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.thu.w.ui.inf92", "vib", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        ConstraintLayout.LayoutParams layoutParams;
        super.onFinishInflate();
        C1380910lvi c1380910lvi = this.f13545J;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fvn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        c1380910lvi.getClass();
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        c1380910lvi.LIZ = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lh7);
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNull(viewGroup);
        this.r = new C1380970lvo(viewGroup, (int) UIUtils.dip2Px(100.0f), new InfiniThumbnailContainer$onFinishInflate$1$1(this));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "apply(...)");
        this.p = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lit);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f13547m = (InfiniThumbnailRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        InfiniThumbnailRecyclerView infiniThumbnailRecyclerView = null;
        if (QuickSwitchEditMultiMaterial.LIZ()) {
            InfiniThumbnailRecyclerView infiniThumbnailRecyclerView2 = this.f13547m;
            if (infiniThumbnailRecyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                infiniThumbnailRecyclerView2 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = infiniThumbnailRecyclerView2.getLayoutParams();
            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.startToStart = 0;
                layoutParams.endToEnd = 0;
                layoutParams.horizontalBias = 0.5f;
                layoutParams.setMargins(0, DuxUnitExtensionKt.dp2px(1), 0, 0);
                InfiniThumbnailRecyclerView infiniThumbnailRecyclerView3 = this.f13547m;
                if (infiniThumbnailRecyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                    infiniThumbnailRecyclerView3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(infiniThumbnailRecyclerView3, layoutParams);
            }
            LinearSnapHelper linearSnapHelper = this.B;
            InfiniThumbnailRecyclerView infiniThumbnailRecyclerView4 = this.f13547m;
            if (infiniThumbnailRecyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                infiniThumbnailRecyclerView4 = null;
            }
            linearSnapHelper.attachToRecyclerView(infiniThumbnailRecyclerView4);
            InfiniThumbnailRecyclerView infiniThumbnailRecyclerView5 = this.f13547m;
            if (infiniThumbnailRecyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                infiniThumbnailRecyclerView5 = null;
            }
            infiniThumbnailRecyclerView5.setFadingEdgeLength(0);
        }
        if (QuickSwitchEditMultiMaterialOptiUIScroll.LIZ()) {
            InfiniThumbnailRecyclerView infiniThumbnailRecyclerView6 = this.f13547m;
            if (infiniThumbnailRecyclerView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                infiniThumbnailRecyclerView6 = null;
            }
            infiniThumbnailRecyclerView6.addOnScrollListener(new ASListenerS19S0100000_29(this, 22));
            InfiniThumbnailRecyclerView infiniThumbnailRecyclerView7 = this.f13547m;
            if (infiniThumbnailRecyclerView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                infiniThumbnailRecyclerView7 = null;
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(infiniThumbnailRecyclerView7, new ATListenerS635S0100000_29(this, 18));
        }
        InfiniThumbnailRecyclerView infiniThumbnailRecyclerView8 = this.f13547m;
        if (infiniThumbnailRecyclerView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            infiniThumbnailRecyclerView = infiniThumbnailRecyclerView8;
        }
        if (infiniThumbnailRecyclerView.getItemAnimator() instanceof DefaultItemAnimator) {
            RecyclerView.ItemAnimator itemAnimator = infiniThumbnailRecyclerView.getItemAnimator();
            Intrinsics.checkNotNull(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.DefaultItemAnimator");
            ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        }
        infiniThumbnailRecyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0lvk
            public final int a;
            public final int b;

            {
                int iDip2Px;
                if (QuickSwitchEditMultiMaterial.LIZ()) {
                    iDip2Px = 0;
                } else {
                    Context context = this.c.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    iDip2Px = (int) UIUtils.dip2Px(context, 2.0f);
                }
                this.a = iDip2Px;
                Context context2 = this.c.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                this.b = (int) UIUtils.dip2Px(context2, 4.0f);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) == -1) {
                    return;
                }
                Context context = this.c.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int iDip2Px = (int) UIUtils.dip2Px(context, this.c.getStartMargin());
                int childLayoutPosition = parent.getChildLayoutPosition(view);
                int i = this.a;
                if (childLayoutPosition != 0) {
                    iDip2Px = i;
                }
                if (childLayoutPosition == this.c.getImagesAdapter().getItemCount() - 1) {
                    i = this.b;
                }
                outRect.set(iDip2Px, 0, i, 0);
            }
        });
        infiniThumbnailRecyclerView.setAdapter(getImagesAdapter());
        infiniThumbnailRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.I.attachToRecyclerView(infiniThumbnailRecyclerView);
        infiniThumbnailRecyclerView.addOnScrollListener(new ASListenerS19S0100000_29(this, 23));
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0lvm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InfiniThumbnailContainer infiniThumbnailContainer = this.a;
                infiniThumbnailContainer.u.set(0, UIUtils.getScreenHeight(infiniThumbnailContainer.getContext()) - ((int) UIUtils.dip2Px(210.0f)), this.a.getRight() - ((int) UIUtils.dip2Px(56.0f)), UIUtils.getScreenHeight(this.a.getContext()));
            }
        });
    }

    public final void setDisableDelete(boolean z) {
        this.A = z;
    }

    public final void setFoldStateListener(InterfaceC764660TsL interfaceC764660TsL) {
        this.x = interfaceC764660TsL;
    }

    public final void setInsideEdge(boolean z) {
        this.h = z;
    }

    public final void setItemSize(int i) {
        this.w = i;
    }

    public final void setKeepCheck(boolean z) {
        this.G = z;
    }

    public final void setLifeOwner(LifecycleOwner lifecycleOwner) {
        this.l = lifecycleOwner;
    }

    public final void setMInitialMotionX(float f) {
        this.D = f;
    }

    public final void setMInitialMotionY(float f) {
        this.F = f;
    }

    public final void setMLastMotionX(float f) {
        this.C = f;
    }

    public final void setMLastMotionY(float f) {
        this.E = f;
    }

    public final void setOnActionCallback(C08PN c08pn) {
        this.f13546O = c08pn;
    }

    public final void setOnBubbleCallback(InterfaceC1381030lvu interfaceC1381030lvu) {
        this.P = interfaceC1381030lvu;
    }

    public final void setOnImageItemSwapListener(InterfaceC1380900lvh interfaceC1380900lvh) {
        this.Q = interfaceC1380900lvh;
    }

    public final void setRequireActivity(Function0<? extends Activity> function0) {
        this.j = function0;
    }

    public final void setSelectFrameMode(boolean z) {
        this.i = z;
    }

    public final void setSetAlpha(boolean z) {
        this.g = z;
    }

    public final void setShowDeleteBtn(boolean z) {
        this.f = z;
    }

    public final void setStartMargin(float f) {
        this.c = f;
    }

    public final void setTipListener(InterfaceC1381110lw2 interfaceC1381110lw2) {
        this.H = interfaceC1381110lw2;
    }

    public final void setTouchByUser(boolean z) {
        this.e = z;
    }

    public final void setVibrator(Vibrator vibrator) {
        this.y = vibrator;
    }

    public final void setFakeItemContainer(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.n = frameLayout;
    }

    public final void setMinImageCount(int i) {
        if (i < 1) {
            return;
        }
        this.v = i;
    }

    public final void setPackProgress(MutableLiveData<Float> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.k = mutableLiveData;
    }

    public final void setCanTouch(boolean z) {
        this.d = z;
        InfiniThumbnailRecyclerView infiniThumbnailRecyclerView = this.f13547m;
        if (infiniThumbnailRecyclerView != null) {
            infiniThumbnailRecyclerView.setCanTouch(z);
        }
    }

    public final void LIZ(final InterfaceC741680SwN interfaceC741680SwN) {
        Runnable runnable = this.K;
        if (runnable != null) {
            TimonTransmit.android_view_View_removeCallbacks(this, runnable);
        }
        Runnable runnable2 = new Runnable() { // from class: X.0lvs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJI(interfaceC741680SwN, false);
            }
        };
        this.K = runnable2;
        TimonTransmit.android_view_View_postDelayed(this, runnable2, 900L);
    }

    public final void LIZIZ(boolean z) {
        getImagesAdapter().setShowFooter(z);
        if (((Boolean) QuickSwitchEditMultiMaterialOptiUIShowFooter.LIZ.getValue()).booleanValue()) {
            getImagesAdapter().notifyDataSetChanged();
        }
    }

    public final View LIZJ(InterfaceC741680SwN interfaceC741680SwN) {
        int iIndexOf = ((ArrayList) getImagesAdapter().a).indexOf(interfaceC741680SwN);
        InfiniThumbnailRecyclerView infiniThumbnailRecyclerView = this.f13547m;
        if (infiniThumbnailRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            infiniThumbnailRecyclerView = null;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = infiniThumbnailRecyclerView.findViewHolderForLayoutPosition(iIndexOf);
        if (viewHolderFindViewHolderForLayoutPosition == null) {
            return null;
        }
        return viewHolderFindViewHolderForLayoutPosition.itemView;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.thu.w.ui.inf92", "com_ss_android_ugc_aweme_tools_infini_thumb_widget_ui_InfiniThumbnailContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAutoPlay(boolean z) {
        Integer numValueOf;
        this.b = z;
        InterfaceC741680SwN interfaceC741680SwN = this.M;
        if (interfaceC741680SwN != null && (numValueOf = Integer.valueOf(((ArrayList) getImagesAdapter().a).indexOf(interfaceC741680SwN))) != null) {
            getAdapter().notifyItemChanged(numValueOf.intValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, android.view.View] */
    public final void LJ(final int i) {
        ?? FindViewByPosition;
        InfiniThumbnailRecyclerView infiniThumbnailRecyclerView = null;
        if (QuickSwitchEditMultiMaterial.LIZ()) {
            InfiniThumbnailRecyclerView infiniThumbnailRecyclerView2 = this.f13547m;
            if (infiniThumbnailRecyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                infiniThumbnailRecyclerView2 = null;
            }
            final OrientationHelper orientationHelperCreateHorizontalHelper = OrientationHelper.createHorizontalHelper(infiniThumbnailRecyclerView2.getLayoutManager());
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            InfiniThumbnailRecyclerView infiniThumbnailRecyclerView3 = this.f13547m;
            if (infiniThumbnailRecyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                infiniThumbnailRecyclerView3 = null;
            }
            RecyclerView.LayoutManager layoutManager = infiniThumbnailRecyclerView3.getLayoutManager();
            if (layoutManager != null) {
                FindViewByPosition = layoutManager.findViewByPosition(i);
            } else {
                FindViewByPosition = 0;
            }
            objectRef.element = FindViewByPosition;
            if (FindViewByPosition == 0) {
                InfiniThumbnailRecyclerView infiniThumbnailRecyclerView4 = this.f13547m;
                if (infiniThumbnailRecyclerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                    infiniThumbnailRecyclerView4 = null;
                }
                infiniThumbnailRecyclerView4.scrollToPosition(i);
                InfiniThumbnailRecyclerView infiniThumbnailRecyclerView5 = this.f13547m;
                if (infiniThumbnailRecyclerView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                } else {
                    infiniThumbnailRecyclerView = infiniThumbnailRecyclerView5;
                }
                TimonTransmit.android_view_View_post(infiniThumbnailRecyclerView, new Runnable() { // from class: X.0lvj
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    public final void run() {
                        Ref.ObjectRef<View> objectRef2 = objectRef;
                        InfiniThumbnailRecyclerView infiniThumbnailRecyclerView6 = this.f13547m;
                        T tFindViewByPosition = 0;
                        if (infiniThumbnailRecyclerView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                            infiniThumbnailRecyclerView6 = null;
                        }
                        RecyclerView.LayoutManager layoutManager2 = infiniThumbnailRecyclerView6.getLayoutManager();
                        if (layoutManager2 != null) {
                            tFindViewByPosition = layoutManager2.findViewByPosition(i);
                        }
                        objectRef2.element = tFindViewByPosition;
                        InfiniThumbnailContainer infiniThumbnailContainer = this;
                        View view = objectRef.element;
                        OrientationHelper orientationHelper = orientationHelperCreateHorizontalHelper;
                        Intrinsics.checkNotNull(orientationHelper);
                        infiniThumbnailContainer.LIZLLL(view, orientationHelper);
                    }
                });
                return;
            }
            Intrinsics.checkNotNull(orientationHelperCreateHorizontalHelper);
            LIZLLL(FindViewByPosition, orientationHelperCreateHorizontalHelper);
            return;
        }
        InfiniThumbnailRecyclerView infiniThumbnailRecyclerView6 = this.f13547m;
        if (infiniThumbnailRecyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            infiniThumbnailRecyclerView = infiniThumbnailRecyclerView6;
        }
        infiniThumbnailRecyclerView.scrollToPosition(i);
    }

    public final void setThumbnailData(List<? extends InterfaceC741680SwN> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C1380850lvc adapter = getAdapter();
        adapter.getClass();
        if (((Boolean) FixQuickSwitchMemoriesCrash.LIZ.getValue()).booleanValue()) {
            synchronized (adapter.a) {
                ((ArrayList) adapter.a).clear();
                ((ArrayList) adapter.a).addAll(data);
                adapter.notifyDataSetChanged();
            }
        } else {
            ((ArrayList) adapter.a).clear();
            ((ArrayList) adapter.a).addAll(data);
            adapter.notifyDataSetChanged();
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0lve
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iLIZ;
                int itemCount = this.a.getAdapter().getItemCount() * (this.a.w + C0SOF.LIZ(8));
                int measuredWidth = this.a.getMeasuredWidth();
                InfiniThumbnailContainer infiniThumbnailContainer = this.a;
                if (!infiniThumbnailContainer.i) {
                    if (QuickSwitchEditMultiMaterial.LIZ()) {
                        iLIZ = 0;
                    } else {
                        iLIZ = infiniThumbnailContainer.w;
                    }
                } else {
                    iLIZ = (infiniThumbnailContainer.w * 2) + C0SOF.LIZ(12);
                }
                InfiniThumbnailRecyclerView infiniThumbnailRecyclerView = this.a.f13547m;
                InfiniThumbnailRecyclerView infiniThumbnailRecyclerView2 = null;
                if (infiniThumbnailRecyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                    infiniThumbnailRecyclerView = null;
                }
                ViewGroup.LayoutParams layoutParams = infiniThumbnailRecyclerView.getLayoutParams();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refreshUI ---> width = ");
                sb.append(itemCount);
                sb.append(" screenWidth - buttonWidth = ");
                int i = measuredWidth - iLIZ;
                sb.append(i);
                sb.append(" childCount = ");
                InfiniThumbnailRecyclerView infiniThumbnailRecyclerView3 = this.a.f13547m;
                if (infiniThumbnailRecyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                    infiniThumbnailRecyclerView3 = null;
                }
                sb.append(infiniThumbnailRecyclerView3.getChildCount());
                StringBuilderCache.release(sb);
                if (itemCount >= i) {
                    layoutParams.width = i;
                } else {
                    layoutParams.width = -2;
                }
                InfiniThumbnailRecyclerView infiniThumbnailRecyclerView4 = this.a.f13547m;
                if (infiniThumbnailRecyclerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                } else {
                    infiniThumbnailRecyclerView2 = infiniThumbnailRecyclerView4;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(infiniThumbnailRecyclerView2, layoutParams);
            }
        });
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action != 0) {
            if (action == 2 && this.G) {
                float fAbs = Math.abs(ev.getX() - this.D);
                float y = ev.getY();
                float fAbs2 = Math.abs(y - this.E);
                if (fAbs2 > getMTouchSlop()) {
                    if (fAbs2 * 0.5f > fAbs) {
                        if (this.a) {
                            if (y < this.E && y < this.F) {
                                this.G = false;
                                InterfaceC764660TsL interfaceC764660TsL = this.x;
                                if (interfaceC764660TsL != null) {
                                    interfaceC764660TsL.LIZ(false);
                                }
                            }
                        } else if (y > this.E && y > this.F) {
                            this.G = false;
                            InterfaceC764660TsL interfaceC764660TsL2 = this.x;
                            if (interfaceC764660TsL2 != null) {
                                interfaceC764660TsL2.LIZ(true);
                            }
                        }
                    } else {
                        this.G = false;
                    }
                }
                this.C = ev.getX();
                this.E = ev.getY();
            }
        } else {
            this.G = true;
            this.C = ev.getX();
            this.E = ev.getY();
            this.D = ev.getX();
            this.F = ev.getY();
        }
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(ev));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.thu.w.ui.inf92", "com_ss_android_ugc_aweme_tools_infini_thumb_widget_ui_InfiniThumbnailContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(View view, OrientationHelper orientationHelper) {
        if (view != null) {
            int decoratedStart = orientationHelper.getDecoratedStart(view) + (orientationHelper.getDecoratedMeasurement(view) / 2);
            int startAfterPadding = orientationHelper.getStartAfterPadding() + (orientationHelper.getTotalSpace() / 2);
            InfiniThumbnailRecyclerView infiniThumbnailRecyclerView = this.f13547m;
            if (infiniThumbnailRecyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                infiniThumbnailRecyclerView = null;
            }
            infiniThumbnailRecyclerView.smoothScrollBy(decoratedStart - startAfterPadding, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniThumbnailContainer(Context context, AttributeSet attributeSet) {
        int iDip2Px;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.b = true;
        this.c = 8.0f;
        this.d = true;
        this.k = new MutableLiveData<>();
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1148));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 697));
        this.u = new Rect();
        this.v = 2;
        if (QuickSwitchEditMultiMaterial.LIZ()) {
            iDip2Px = C0SOF.LIZ(44);
        } else {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            iDip2Px = (int) UIUtils.dip2Px(context2, 50.0f);
        }
        this.w = iDip2Px;
        this.B = new LinearSnapHelper();
        this.I = new ItemTouchHelper(new ItemTouchHelper.Callback() { // from class: X.0lvf
            public InfiniThumbnailContainer.VideoCoverHolder LIZJ;
            public boolean LIZLLL;
            public int LJ;
            public final int LJFF = 1;
            public final int LJI = 2;

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final int getBoundingBoxMargin() {
                return (int) UIUtils.dip2Px(96.0f);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                return ItemTouchHelper.Callback.makeMovementFlags(51, 0);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                super.clearView(recyclerView, viewHolder);
                if ((viewHolder instanceof InfiniThumbnailContainer.VideoCoverHolder) && this.LJ == this.LJFF) {
                    viewHolder.itemView.setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LJII.getFakeItemContainer(), this.LJII.o);
                    C1380850lvc imagesAdapter = this.LJII.getImagesAdapter();
                    imagesAdapter.getClass();
                    Integer num = imagesAdapter.b;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        InterfaceC741680SwN interfaceC741680SwN = imagesAdapter.c;
                        if (interfaceC741680SwN != null) {
                            imagesAdapter.b = null;
                            imagesAdapter.c = null;
                            int adapterPosition = viewHolder.getAdapterPosition();
                            InterfaceC1380900lvh onImageItemSwapListener = imagesAdapter.d.getOnImageItemSwapListener();
                            if (onImageItemSwapListener != null) {
                                onImageItemSwapListener.LIZJ(interfaceC741680SwN, iIntValue, adapterPosition);
                            }
                        }
                    }
                }
                this.LJ = 0;
            }

            public final boolean LIZ(View view, View view2) {
                int i;
                float y;
                float width = view2.getWidth() * 0.1f;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, new int[2]);
                ViewGroup viewGroup = this.LJII.p;
                ViewGroup.MarginLayoutParams marginLayoutParams = null;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerViewContainer");
                    viewGroup = null;
                }
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                }
                if (marginLayoutParams != null) {
                    i = marginLayoutParams.leftMargin;
                } else {
                    i = 0;
                }
                float f = r3[0] - i;
                float fMin = Math.min(Math.max(f, width), (this.LJII.getFakeItemContainer().getWidth() - view2.getWidth()) - width);
                view.setTranslationX(fMin);
                if (QuickSwitchEditMultiMaterial.LIZ()) {
                    y = (view2.getY() + width) - C0SOF.LIZ(4);
                } else {
                    y = view2.getY();
                }
                float fMin2 = Math.min(Math.max(y, width), (this.LJII.getFakeItemContainer().getHeight() - view2.getHeight()) - width);
                view.setTranslationY(fMin2);
                if (fMin == f && fMin2 == view2.getY()) {
                    return false;
                }
                return true;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) throws Throwable {
                InfiniThumbnailContainer.VideoCoverHolder videoCoverHolder;
                int itemCount;
                int iLIZ;
                int iLIZ2;
                Uri uriLJII;
                InterfaceC1380900lvh onImageItemSwapListener;
                ImageView imageView;
                int iLIZ3;
                int iLIZ4;
                int iLIZ5;
                int iLIZ6;
                if (viewHolder instanceof C1380860lvd) {
                    return;
                }
                if ((viewHolder instanceof InfiniThumbnailContainer.VideoCoverHolder) && i == 2) {
                    InfiniThumbnailContainer.VideoCoverHolder videoCoverHolder2 = (InfiniThumbnailContainer.VideoCoverHolder) viewHolder;
                    this.LIZJ = videoCoverHolder2;
                    this.LIZLLL = false;
                    this.LJ = 0;
                    if (!this.LJII.getDisableDelete()) {
                        C1380910lvi c1380910lvi = this.LJII.f13545J;
                        c1380910lvi.LIZ().setVisibility(0);
                        c1380910lvi.LIZ().setBackgroundColor(ResourcesCompat.getColor(c1380910lvi.LIZ().getResources(), R.color.__res_0x7f060b7a, null));
                        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1380910lvi.LIZ(), R.id.s1__res_0x7f0a7d5f);
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1380910lvi.LIZ(), R.id.s2a);
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0833df);
                        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.display();
                        if (textView != null) {
                            textView.setText(c1380910lvi.LIZ().getResources().getText(R.string.__res_0x7f114dd2));
                        }
                    }
                    InfiniThumbnailContainer infiniThumbnailContainer = this.LJII;
                    SimpleDraweeView simpleDraweeView = videoCoverHolder2.a;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(infiniThumbnailContainer.getContext()), R.layout.__res_0x7f0d0288, infiniThumbnailContainer, false);
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
                    int i2 = infiniThumbnailContainer.w;
                    if (QuickSwitchEditMultiMaterial.LIZ()) {
                        iLIZ = C0SOF.LIZ(8);
                    } else {
                        iLIZ = C0SOF.LIZ(3);
                    }
                    layoutParams.width = i2 + iLIZ;
                    ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
                    int i3 = infiniThumbnailContainer.w;
                    if (QuickSwitchEditMultiMaterial.LIZ()) {
                        iLIZ2 = C0SOF.LIZ(8);
                    } else {
                        iLIZ2 = C0SOF.LIZ(3);
                    }
                    layoutParams2.height = i3 + iLIZ2;
                    SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lim);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView2, simpleDraweeView.getLayoutParams());
                    int i4 = infiniThumbnailContainer.w;
                    Object tag = simpleDraweeView.getTag();
                    Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.InfiniPack");
                    InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) tag;
                    if (((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwN.getData().getOriginDataList())).getDraftDirFilePath().length() > 0) {
                        uriLJII = FileAdapterUtils.LJII(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwN.getData().getOriginDataList())).getDraftDirFilePath());
                    } else {
                        uriLJII = FileAdapterUtils.LJII(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwN.getData().getOriginDataList())).getOriginResourcePath());
                    }
                    AVFrescoHelper.bindImage(simpleDraweeView2, uriLJII, i4, i4);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3_o_res_0x7f0ac423);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if (layoutParams3 != null) {
                        int i5 = infiniThumbnailContainer.w;
                        if (QuickSwitchEditMultiMaterial.LIZ()) {
                            iLIZ6 = C0SOF.LIZ(8);
                        } else {
                            iLIZ6 = C0SOF.LIZ(3);
                        }
                        layoutParams3.width = i5 + iLIZ6;
                    }
                    ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if (layoutParams4 != null) {
                        int i6 = infiniThumbnailContainer.w;
                        if (QuickSwitchEditMultiMaterial.LIZ()) {
                            iLIZ5 = C0SOF.LIZ(8);
                        } else {
                            iLIZ5 = C0SOF.LIZ(3);
                        }
                        layoutParams4.height = i6 + iLIZ5;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.r2f);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        ViewGroup.LayoutParams layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                        if (layoutParams5 != null) {
                            int i7 = infiniThumbnailContainer.w;
                            if (QuickSwitchEditMultiMaterial.LIZ()) {
                                iLIZ4 = C0SOF.LIZ(8);
                            } else {
                                iLIZ4 = C0SOF.LIZ(3);
                            }
                            layoutParams5.width = i7 + iLIZ4;
                        }
                        ViewGroup.LayoutParams layoutParams6 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                        if (layoutParams6 != null) {
                            int i8 = infiniThumbnailContainer.w;
                            if (QuickSwitchEditMultiMaterial.LIZ()) {
                                iLIZ3 = C0SOF.LIZ(8);
                            } else {
                                iLIZ3 = C0SOF.LIZ(3);
                            }
                            layoutParams6.height = i8 + iLIZ3;
                        }
                        if (QuickSwitchEditMultiMaterial.LIZ() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof ImageView) && (imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
                            if (infiniThumbnailContainer.N) {
                                imageView.setImageResource(R.drawable.__res_0x7f0806b2);
                            } else {
                                imageView.setImageResource(R.drawable.__res_0x7f0806b3);
                            }
                        }
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3_n_res_0x7f0ac44b);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                        ViewGroup.LayoutParams layoutParams7 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                        if (layoutParams7 != null) {
                            layoutParams7.width = infiniThumbnailContainer.w;
                        }
                        ViewGroup.LayoutParams layoutParams8 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                        if (layoutParams8 != null) {
                            layoutParams8.height = infiniThumbnailContainer.w;
                        }
                    }
                    if (QuickSwitchEditMultiMaterial.LIZ()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3_o_res_0x7f0ac423).setBackgroundResource(R.drawable.__res_0x7f080541);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3_n_res_0x7f0ac44b);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setBackgroundResource(R.drawable.__res_0x7f08053e);
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(infiniThumbnailContainer.getFakeItemContainer(), infiniThumbnailContainer.o);
                    infiniThumbnailContainer.getFakeItemContainer().addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    infiniThumbnailContainer.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    View view = this.LJII.o;
                    if (view != null) {
                        View itemView = videoCoverHolder2.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        LIZ(view, itemView);
                        videoCoverHolder2.itemView.setVisibility(4);
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 1.2f);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 1.2f);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.setDuration(200L);
                        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
                        animatorSet.start();
                    }
                    InfiniThumbnailContainer infiniThumbnailContainer2 = this.LJII;
                    InterfaceC741680SwN interfaceC741680SwN2 = videoCoverHolder2.i;
                    Intrinsics.checkNotNull(interfaceC741680SwN2);
                    infiniThumbnailContainer2.LJII(interfaceC741680SwN2, false);
                    C1380850lvc imagesAdapter = this.LJII.getImagesAdapter();
                    imagesAdapter.getClass();
                    imagesAdapter.b = Integer.valueOf(videoCoverHolder2.getAdapterPosition());
                    InterfaceC741680SwN interfaceC741680SwN3 = videoCoverHolder2.i;
                    imagesAdapter.c = interfaceC741680SwN3;
                    if (interfaceC741680SwN3 != null && (onImageItemSwapListener = imagesAdapter.d.getOnImageItemSwapListener()) != null) {
                        onImageItemSwapListener.LIZ(interfaceC741680SwN3);
                        return;
                    }
                    return;
                }
                if (i != 0 || (videoCoverHolder = this.LIZJ) == null) {
                    return;
                }
                InfiniThumbnailContainer infiniThumbnailContainer3 = this.LJII;
                this.LIZJ = null;
                infiniThumbnailContainer3.f13545J.LIZ().setVisibility(4);
                C08PN onActionCallback = infiniThumbnailContainer3.getOnActionCallback();
                if (onActionCallback != null) {
                    onActionCallback.LIZIZ();
                }
                if (QuickSwitchEditMultiMaterial.LIZ()) {
                    itemCount = infiniThumbnailContainer3.getAdapter().getBasicItemCount();
                } else {
                    itemCount = infiniThumbnailContainer3.getAdapter().getItemCount();
                }
                if (this.LIZLLL) {
                    if (itemCount > infiniThumbnailContainer3.v) {
                        this.LJ = this.LJI;
                        C08PN onActionCallback2 = this.LJII.getOnActionCallback();
                        if (onActionCallback2 != null) {
                            InfiniThumbnailContainer.DeleteWay deleteWay = InfiniThumbnailContainer.DeleteWay.DRAG;
                            InterfaceC741680SwN interfaceC741680SwN4 = videoCoverHolder.i;
                            Intrinsics.checkNotNull(interfaceC741680SwN4);
                            onActionCallback2.LIZJ(deleteWay, interfaceC741680SwN4);
                        }
                        final InfiniThumbnailContainer infiniThumbnailContainer4 = this.LJII;
                        View view2 = infiniThumbnailContainer4.o;
                        if (view2 == null) {
                            return;
                        }
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, "scaleX", 1.2f, 0.6f);
                        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, "scaleY", 1.2f, 0.6f);
                        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        animatorSet2.setDuration(200L);
                        animatorSet2.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0lvg
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(infiniThumbnailContainer4.getFakeItemContainer(), infiniThumbnailContainer4.o);
                            }
                        });
                        animatorSet2.start();
                        return;
                    }
                    CreativeMonitorExperiment.LJ("show_least_pic_cnt_popup");
                    Context context3 = infiniThumbnailContainer3.getContext();
                    String string = infiniThumbnailContainer3.getResources().getString(R.string.__res_0x7f114dd1);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(infiniThumbnailContainer3.v)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    CreativeStyleToastFactory.LIZJ(context3, str);
                }
                this.LJ = this.LJFF;
                View view3 = this.LJII.o;
                if (view3 == null) {
                    return;
                }
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view3, "scaleX", 1.2f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view3, "scaleY", 1.2f, 1.0f);
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.setDuration(200L);
                animatorSet3.play(objectAnimatorOfFloat6).with(objectAnimatorOfFloat7);
                animatorSet3.start();
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(target, "target");
                if ((viewHolder instanceof InfiniThumbnailContainer.VideoCoverHolder) && (target instanceof InfiniThumbnailContainer.VideoCoverHolder)) {
                    C1380850lvc imagesAdapter = this.LJII.getImagesAdapter();
                    imagesAdapter.getClass();
                    int adapterPosition = viewHolder.getAdapterPosition();
                    int adapterPosition2 = target.getAdapterPosition();
                    ((ArrayList) imagesAdapter.a).add(adapterPosition2, ((ArrayList) imagesAdapter.a).remove(adapterPosition));
                    imagesAdapter.notifyItemMoved(adapterPosition, adapterPosition2);
                    InterfaceC1380900lvh onImageItemSwapListener = imagesAdapter.d.getOnImageItemSwapListener();
                    if (onImageItemSwapListener != null) {
                        onImageItemSwapListener.LIZIZ();
                    }
                    imagesAdapter.d.LJIIIIZZ();
                    return true;
                }
                return true;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onChildDraw(Canvas c, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                if (viewHolder instanceof C1380860lvd) {
                    return;
                }
                super.onChildDraw(c, recyclerView, viewHolder, f, f2, i, z);
                InfiniThumbnailContainer infiniThumbnailContainer = this.LJII;
                View view = infiniThumbnailContainer.o;
                if (view != null) {
                    if (z || this.LJ == this.LJFF) {
                        View itemView = viewHolder.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        if (LIZ(view, itemView)) {
                            if (!infiniThumbnailContainer.z) {
                                infiniThumbnailContainer.LJIIIIZZ();
                                infiniThumbnailContainer.z = true;
                            }
                        } else {
                            infiniThumbnailContainer.z = false;
                        }
                        if (z && !infiniThumbnailContainer.getDisableDelete()) {
                            if (viewHolder.itemView.getY() + (viewHolder.itemView.getHeight() / 2) > infiniThumbnailContainer.getHeight() - infiniThumbnailContainer.f13545J.LIZ().getHeight()) {
                                if (!this.LIZLLL) {
                                    this.LIZLLL = true;
                                    C1380910lvi c1380910lvi = infiniThumbnailContainer.f13545J;
                                    if (c1380910lvi.LIZ() != null) {
                                        c1380910lvi.LIZ().setBackgroundColor(ResourcesCompat.getColor(c1380910lvi.LIZ().getResources(), R.color.__res_0x7f060b79, null));
                                    }
                                    SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1380910lvi.LIZ(), R.id.s1__res_0x7f0a7d5f);
                                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1380910lvi.LIZ(), R.id.s2a);
                                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0833e0);
                                    lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                                    lightenImageRequestBuilderLoad.into(smartImageView);
                                    lightenImageRequestBuilderLoad.display();
                                    Intrinsics.checkNotNull(textView);
                                    textView.setText(c1380910lvi.LIZ().getResources().getText(R.string.__res_0x7f114dd3));
                                    return;
                                }
                                return;
                            }
                            if (!this.LIZLLL) {
                                return;
                            }
                            this.LIZLLL = false;
                            C1380910lvi c1380910lvi2 = infiniThumbnailContainer.f13545J;
                            if (c1380910lvi2.LIZ() != null) {
                                c1380910lvi2.LIZ().setBackgroundColor(ResourcesCompat.getColor(c1380910lvi2.LIZ().getResources(), R.color.__res_0x7f060b7a, null));
                            }
                            SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1380910lvi2.LIZ(), R.id.s1__res_0x7f0a7d5f);
                            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1380910lvi2.LIZ(), R.id.s2a);
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f0833df);
                            lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                            lightenImageRequestBuilderLoad2.into(smartImageView2);
                            lightenImageRequestBuilderLoad2.display();
                            Intrinsics.checkNotNull(textView2);
                            textView2.setText(c1380910lvi2.LIZ().getResources().getText(R.string.__res_0x7f114dd2));
                        }
                    }
                }
            }
        });
        this.f13545J = new C1380910lvi();
        this.L = true;
    }

    public final void LJFF(boolean z, boolean z2) {
        this.a = z;
        if (z) {
            final C1380970lvo c1380970lvo = this.r;
            if (z2) {
                if (c1380970lvo == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("foldTransition");
                    c1380970lvo = null;
                }
                AnimatorSet animatorSet = c1380970lvo.LJFF;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                c1380970lvo.LJFF = null;
                View view = c1380970lvo.LIZ;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", view.getTranslationY(), c1380970lvo.LIZIZ);
                View view2 = c1380970lvo.LIZ;
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "alpha", view2.getAlpha(), 0.0f);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.setDuration(c1380970lvo.LIZJ);
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0lvn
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
                        c1380970lvo.LIZ.setTranslationY(r0.LIZIZ);
                        c1380970lvo.LIZ.setAlpha(0.0f);
                        c1380970lvo.LIZ.setVisibility(8);
                    }
                });
                animatorSet2.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
                c1380970lvo.LJFF = animatorSet2;
                animatorSet2.start();
                return;
            }
            if (c1380970lvo == null) {
                Intrinsics.throwUninitializedPropertyAccessException("foldTransition");
                c1380970lvo = null;
            }
            AnimatorSet animatorSet3 = c1380970lvo.LJFF;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            c1380970lvo.LJFF = null;
            c1380970lvo.LIZ.setTranslationY(c1380970lvo.LIZIZ);
            c1380970lvo.LIZ.setAlpha(0.0f);
            c1380970lvo.LIZ.setVisibility(8);
            return;
        }
        if (z2) {
            final C1380970lvo c1380970lvo2 = this.r;
            if (c1380970lvo2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("foldTransition");
                c1380970lvo2 = null;
            }
            AnimatorSet animatorSet4 = c1380970lvo2.LJFF;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
            c1380970lvo2.LJFF = null;
            View view3 = c1380970lvo2.LIZ;
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view3, "translationY", view3.getTranslationY(), 0.0f);
            View view4 = c1380970lvo2.LIZ;
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view4, "alpha", view4.getAlpha(), 1.0f);
            AnimatorSet animatorSet5 = new AnimatorSet();
            animatorSet5.setDuration(c1380970lvo2.LIZLLL);
            TimonTransmit.android_animation_Animator_addListener(animatorSet5, new Animator.AnimatorListener() { // from class: X.0lvp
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
                    c1380970lvo2.LJ.invoke();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    c1380970lvo2.LIZ.setVisibility(0);
                }
            });
            animatorSet5.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
            c1380970lvo2.LJFF = animatorSet5;
            animatorSet5.start();
            return;
        }
        C1380970lvo c1380970lvo3 = this.r;
        if (c1380970lvo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("foldTransition");
            c1380970lvo3 = null;
        }
        AnimatorSet animatorSet6 = c1380970lvo3.LJFF;
        if (animatorSet6 != null) {
            animatorSet6.cancel();
        }
        c1380970lvo3.LJFF = null;
        c1380970lvo3.LIZ.setTranslationY(0.0f);
        c1380970lvo3.LIZ.setAlpha(1.0f);
        c1380970lvo3.LIZ.setVisibility(0);
    }

    public final void LJI(InterfaceC741680SwN interfaceC741680SwN, boolean z) {
        InfiniVideoTransNoteData videoTransNoteData;
        Function0<? extends Activity> function0;
        Activity activityInvoke;
        if (this.i && (videoTransNoteData = interfaceC741680SwN.getData().getVideoTransNoteData()) != null && videoTransNoteData.getFrameTimeInVideo() != null && (function0 = this.j) != null && (activityInvoke = function0.invoke()) != null) {
            InterfaceC1386040m3z interfaceC1386040m3z = this.f13548t;
            if (interfaceC1386040m3z != null && interfaceC1386040m3z.isShowing() && !z) {
                return;
            }
            InterfaceC1386040m3z interfaceC1386040m3z2 = this.f13548t;
            if (interfaceC1386040m3z2 != null) {
                interfaceC1386040m3z2.LIZ();
            }
            C1386130m48 c1386130m48 = new C1386130m48();
            c1386130m48.LIZ.LJIIL = activityInvoke.getResources().getString(R.string.__res_0x7f117a81);
            c1386130m48.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activityInvoke.getResources(), R.color.ConstTextInverse));
            c1386130m48.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activityInvoke.getResources(), R.color.__res_0x7f060b7b));
            C1386110m46 c1386110m46 = c1386130m48.LIZ;
            c1386110m46.LIZIZ = PageSessionHandleDelay.DEFAULT;
            c1386110m46.LJ = true;
            c1386110m46.LJJ = new InterfaceC1386190m4E() { // from class: X.0lvt
                @Override // X.InterfaceC1386190m4E
                public final void bubbleDismiss() {
                    InterfaceC1381030lvu onBubbleCallback = this.LIZ.getOnBubbleCallback();
                    if (onBubbleCallback != null) {
                        onBubbleCallback.onDismiss();
                    }
                }
            };
            c1386110m46.LJJI = new InterfaceC1386200m4F() { // from class: X.0lvq
                @Override // X.InterfaceC1386200m4F
                public final void bubbleShow() {
                    InterfaceC1381030lvu onBubbleCallback;
                    InfiniThumbnailContainer infiniThumbnailContainer = this.LIZ;
                    InterfaceC741680SwN interfaceC741680SwN2 = infiniThumbnailContainer.M;
                    if (interfaceC741680SwN2 != null && (onBubbleCallback = infiniThumbnailContainer.getOnBubbleCallback()) != null) {
                        onBubbleCallback.LIZIZ(interfaceC741680SwN2);
                    }
                }
            };
            c1386110m46.LJIL = new InterfaceC1386140m49() { // from class: X.0lvr
                @Override // X.InterfaceC1386140m49
                public final void clickBubble() {
                    InterfaceC1381030lvu onBubbleCallback;
                    InfiniThumbnailContainer infiniThumbnailContainer = this.LIZ;
                    InterfaceC741680SwN interfaceC741680SwN2 = infiniThumbnailContainer.M;
                    if (interfaceC741680SwN2 != null && (onBubbleCallback = infiniThumbnailContainer.getOnBubbleCallback()) != null) {
                        onBubbleCallback.LIZ(interfaceC741680SwN2);
                    }
                }
            };
            InterfaceC1386040m3z interfaceC1386040m3zLIZ = CreativeStylePopoverFactory.LIZ(activityInvoke, 1607, c1386130m48);
            this.f13548t = interfaceC1386040m3zLIZ;
            View viewLIZJ = LIZJ(interfaceC741680SwN);
            if (viewLIZJ != null) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLIZJ, iArr);
                if (iArr[0] + viewLIZJ.getWidth() < interfaceC1386040m3zLIZ.LJ() + C0SOF.LIZ(12)) {
                    interfaceC1386040m3zLIZ.LJII(LIZJ(interfaceC741680SwN), 48, false, 0.0f, -C0SOF.LIZ(9), -C0SOF.LIZ(6));
                } else {
                    interfaceC1386040m3zLIZ.LJII(LIZJ(interfaceC741680SwN), 48, true, 0.0f, 0, -C0SOF.LIZ(6));
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:
    
        if (com.ss.android.ugc.aweme.tools.infini.thumb.ThumbnailChangeCountDownTimerManager.LIZIZ == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(X.InterfaceC741680SwN r6, boolean r7) {
        /*
            r5 = this;
            java.lang.String r0 = "pack"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0SwN r1 = r5.M
            r4 = 0
            if (r1 == 0) goto L97
            X.0lvc r0 = r5.getImagesAdapter()
            java.util.List<X.0SwN> r0 = r0.a
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.indexOf(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L1a:
            X.0lvc r0 = r5.getImagesAdapter()
            java.util.List<X.0SwN> r0 = r0.a
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r3 = r0.indexOf(r6)
            r5.M = r6
            boolean r0 = com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial.LIZ()
            if (r0 == 0) goto L82
            if (r1 == 0) goto L47
            int r0 = r1.intValue()
            X.0lvc r2 = r5.getAdapter()
            int r1 = java.lang.Math.min(r0, r3)
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            int r0 = r0 + 1
            r2.notifyItemRangeChanged(r1, r0)
        L47:
            if (r7 == 0) goto L9c
            boolean r0 = com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterialOptiUIScroll.LIZ()
            if (r0 == 0) goto L99
            com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailRecyclerView r0 = r5.f13547m
            java.lang.String r2 = "mRecyclerView"
            if (r0 != 0) goto L59
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r4
        L59:
            int r0 = r0.getScrollState()
            if (r0 != 0) goto L65
            com.ss.android.ugc.aweme.util.CountDownTimer r0 = com.ss.android.ugc.aweme.tools.infini.thumb.ThumbnailChangeCountDownTimerManager.LIZ
            boolean r0 = com.ss.android.ugc.aweme.tools.infini.thumb.ThumbnailChangeCountDownTimerManager.LIZIZ
            if (r0 != 0) goto L99
        L65:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateSelectedItem: mRecyclerView.scrollState:"
            r1.append(r0)
            com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailRecyclerView r0 = r5.f13547m
            if (r0 != 0) goto L80
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
        L75:
            int r0 = r4.getScrollState()
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            return
        L80:
            r4 = r0
            goto L75
        L82:
            if (r1 == 0) goto L8f
            int r1 = r1.intValue()
            X.0lvc r0 = r5.getAdapter()
            r0.notifyItemChanged(r1)
        L8f:
            X.0lvc r0 = r5.getAdapter()
            r0.notifyItemChanged(r3)
            goto L47
        L97:
            r1 = r4
            goto L1a
        L99:
            r5.LJ(r3)
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer.LJII(X.0SwN, boolean):void");
    }

    public final class VideoCoverHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int k = 0;
        public final SimpleDraweeView a;
        public final ImageView b;
        public final View c;
        public final View d;
        public final View e;
        public final View f;
        public final View g;
        public C08PN h;
        public InterfaceC741680SwN i;
        public final /* synthetic */ InfiniThumbnailContainer j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VideoCoverHolder(InfiniThumbnailContainer infiniThumbnailContainer, FrameLayout itemView) {
            int iLIZ;
            int iLIZ2;
            int iLIZ3;
            int iLIZ4;
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.j = infiniThumbnailContainer;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lim);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.a = simpleDraweeView;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r2f);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            this.b = imageView;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3_o_res_0x7f0ac423);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3_n_res_0x7f0ac44b);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0zy_res_0x7f0aaf8e);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lj__res_0x7f0a4e6f);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0h2_res_0x7f0aacaa);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
            this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
            new ALambdaS913S0100000_29(this, BuildConfig.VERSION_CODE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, new ACListenerS29S0300000_29(infiniThumbnailContainer, simpleDraweeView, this, 8));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS18S0200000_4(imageView, this, 345));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new ACListenerS29S0300000_29(infiniThumbnailContainer, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, this, 9));
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            if (layoutParams != null) {
                int i = infiniThumbnailContainer.w;
                if (QuickSwitchEditMultiMaterial.LIZ()) {
                    iLIZ4 = C0SOF.LIZ(8);
                } else {
                    iLIZ4 = C0SOF.LIZ(3);
                }
                layoutParams.width = i + iLIZ4;
            }
            ViewGroup.LayoutParams layoutParams2 = this.itemView.getLayoutParams();
            if (layoutParams2 != null) {
                int i2 = infiniThumbnailContainer.w;
                if (QuickSwitchEditMultiMaterial.LIZ()) {
                    iLIZ3 = C0SOF.LIZ(8);
                } else {
                    iLIZ3 = C0SOF.LIZ(3);
                }
                layoutParams2.height = i2 + iLIZ3;
            }
            ViewGroup.LayoutParams layoutParams3 = simpleDraweeView.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.width = infiniThumbnailContainer.w;
            }
            ViewGroup.LayoutParams layoutParams4 = simpleDraweeView.getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.height = infiniThumbnailContainer.w;
            }
            ViewGroup.LayoutParams layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
            if (layoutParams5 != null) {
                layoutParams5.width = infiniThumbnailContainer.w;
            }
            ViewGroup.LayoutParams layoutParams6 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
            if (layoutParams6 != null) {
                layoutParams6.height = infiniThumbnailContainer.w;
            }
            if (infiniThumbnailContainer.h) {
                ViewGroup.LayoutParams layoutParams7 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                if (layoutParams7 != null) {
                    layoutParams7.width = infiniThumbnailContainer.w;
                }
                ViewGroup.LayoutParams layoutParams8 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                if (layoutParams8 != null) {
                    layoutParams8.height = infiniThumbnailContainer.w;
                }
            } else {
                ViewGroup.LayoutParams layoutParams9 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                if (layoutParams9 != null) {
                    int i3 = infiniThumbnailContainer.w;
                    if (QuickSwitchEditMultiMaterial.LIZ()) {
                        iLIZ2 = C0SOF.LIZ(8);
                    } else {
                        iLIZ2 = C0SOF.LIZ(3);
                    }
                    layoutParams9.width = i3 + iLIZ2;
                }
                ViewGroup.LayoutParams layoutParams10 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                if (layoutParams10 != null) {
                    int i4 = infiniThumbnailContainer.w;
                    if (QuickSwitchEditMultiMaterial.LIZ()) {
                        iLIZ = C0SOF.LIZ(8);
                    } else {
                        iLIZ = C0SOF.LIZ(3);
                    }
                    layoutParams10.height = i4 + iLIZ;
                }
            }
            ViewGroup.LayoutParams layoutParams11 = imageView.getLayoutParams();
            if (layoutParams11 != null) {
                layoutParams11.width = infiniThumbnailContainer.w + C0SOF.LIZ(2);
            }
            ViewGroup.LayoutParams layoutParams12 = imageView.getLayoutParams();
            if (layoutParams12 != null) {
                layoutParams12.height = infiniThumbnailContainer.w + C0SOF.LIZ(2);
            }
            if (QuickSwitchEditMultiMaterial.LIZ()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundResource(R.drawable.__res_0x7f080541);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setBackgroundResource(R.drawable.__res_0x7f08053e);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(0);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void i2(boolean r6, boolean r7, boolean r8) {
            /*
                r5 = this;
                android.view.View r1 = r5.c
                r3 = 0
                r2 = 4
                if (r6 == 0) goto L95
                r0 = 0
            L7:
                r1.setVisibility(r0)
                boolean r0 = com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial.LIZ()
                if (r0 == 0) goto L92
                if (r6 == 0) goto L8e
                r1 = 2131232059(0x7f08053b, float:1.8080217E38)
            L15:
                android.view.View r0 = r5.itemView
                r0.setBackgroundResource(r1)
                if (r6 == 0) goto L21
                android.view.View r0 = r5.d
                r0.setVisibility(r2)
            L21:
                android.view.View r0 = r5.e
                if (r6 != 0) goto L26
                r3 = 4
            L26:
                r0.setVisibility(r3)
                if (r6 == 0) goto L98
                com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer r0 = r5.j
                androidx.lifecycle.LifecycleOwner r4 = r0.getLifeOwner()
                if (r4 == 0) goto L48
                com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer r3 = r5.j
                androidx.lifecycle.MutableLiveData r2 = r3.getPackProgress()
                kotlin.jvm.internal.ALambdaS502S0200000_29 r1 = new kotlin.jvm.internal.ALambdaS502S0200000_29
                r0 = 179(0xb3, float:2.51E-43)
                r1.<init>(r5, r3, r0)
                X.03Gb r0 = new X.03Gb
                r0.<init>(r1)
                r2.observe(r4, r0)
            L48:
                if (r7 == 0) goto Laf
                android.widget.ImageView r0 = r5.b
                X.C759160TjT.LJ(r0)
                com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer r0 = r5.j
                boolean r0 = r0.N
                if (r0 == 0) goto L76
                boolean r0 = com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial.LIZ()
                if (r0 == 0) goto L6d
                android.widget.ImageView r1 = r5.b
                r0 = 2131232434(0x7f0806b2, float:1.8080977E38)
                r1.setImageResource(r0)
            L63:
                if (r8 == 0) goto L6c
                com.facebook.drawee.view.SimpleDraweeView r1 = r5.a
                r0 = 1065353216(0x3f800000, float:1.0)
                r1.setAlpha(r0)
            L6c:
                return
            L6d:
                android.widget.ImageView r1 = r5.b
                r0 = 2131243449(0x7f0831b9, float:1.8103318E38)
                r1.setImageResource(r0)
                goto L63
            L76:
                boolean r0 = com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial.LIZ()
                if (r0 == 0) goto L85
                android.widget.ImageView r1 = r5.b
                r0 = 2131232435(0x7f0806b3, float:1.808098E38)
                r1.setImageResource(r0)
                goto L63
            L85:
                android.widget.ImageView r1 = r5.b
                r0 = 2131243447(0x7f0831b7, float:1.8103314E38)
                r1.setImageResource(r0)
                goto L63
            L8e:
                r1 = 2131232060(0x7f08053c, float:1.8080219E38)
                goto L15
            L92:
                if (r6 == 0) goto Laf
                goto L48
            L95:
                r0 = 4
                goto L7
            L98:
                android.view.View r0 = r5.d
                r2 = 0
                r0.setTranslationX(r2)
                com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer r1 = r5.j
                boolean r0 = r1.N
                if (r0 != 0) goto Laf
                androidx.lifecycle.MutableLiveData r1 = r1.getPackProgress()
                java.lang.Float r0 = java.lang.Float.valueOf(r2)
                r1.setValue(r0)
            Laf:
                if (r8 == 0) goto Lb8
                com.facebook.drawee.view.SimpleDraweeView r1 = r5.a
                r0 = 1056964608(0x3f000000, float:0.5)
                r1.setAlpha(r0)
            Lb8:
                android.widget.ImageView r0 = r5.b
                X.C759160TjT.LIZ(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer.VideoCoverHolder.i2(boolean, boolean, boolean):void");
        }

        public final void h2(InterfaceC741680SwN infPack, boolean z, boolean z2, boolean z3, boolean z4) {
            Uri uriLJII;
            int i;
            Uri uriLJII2;
            Intrinsics.checkNotNullParameter(infPack, "infPack");
            this.i = infPack;
            int i2 = 0;
            this.itemView.setVisibility(0);
            if (!Intrinsics.areEqual(infPack, this.a.getTag())) {
                this.a.setTag(infPack);
                int i3 = this.j.w;
                CreationData creationData = infPack.getCreationData();
                if (creationData != null && C425310GfG.LIZIZ(creationData) && StringExtKt.isNotNullOrEmpty(infPack.getData().getCoverUrl())) {
                    uriLJII2 = FileAdapterUtils.LJII(infPack.getData().getCoverUrl());
                } else if (((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infPack.getData().getOriginDataList())).getDraftDirFilePath().length() > 0) {
                    uriLJII2 = FileAdapterUtils.LJII(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infPack.getData().getOriginDataList())).getDraftDirFilePath());
                } else {
                    uriLJII2 = FileAdapterUtils.LJII(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infPack.getData().getOriginDataList())).getOriginResourcePath());
                }
                AVFrescoHelper.bindImage(this.a, uriLJII2, i3, i3);
            } else if (C760580Tll.LJII(infPack) || C760580Tll.LJ(infPack)) {
                this.a.setTag(infPack);
                int i4 = this.j.w;
                if (((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infPack.getData().getOriginDataList())).getDraftDirFilePath().length() > 0) {
                    uriLJII = FileAdapterUtils.LJII(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infPack.getData().getOriginDataList())).getDraftDirFilePath());
                } else {
                    uriLJII = FileAdapterUtils.LJII(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infPack.getData().getOriginDataList())).getOriginResourcePath());
                }
                AVFrescoHelper.bindImage(this.a, uriLJII, i4, i4);
            }
            if (z3) {
                this.a.setAlpha(0.5f);
            }
            if (QuickSwitchEditMultiMaterial.LIZ()) {
                View view = this.d;
                if (z4) {
                    i = 0;
                } else {
                    i = 4;
                }
                view.setVisibility(i);
            }
            i2(Intrinsics.areEqual(this.i, this.j.M), z, z3);
            View view2 = this.f;
            if (!z2) {
                i2 = 8;
            }
            view2.setVisibility(i2);
        }
    }
}
