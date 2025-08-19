package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C05UD;
import X.C0H1V;
import X.C0H1W;
import X.C0S1S;
import X.C0S36;
import X.C0S3T;
import X.C0S3X;
import X.C0S4V;
import X.C0S6A;
import X.C0S6C;
import X.C0SVS;
import X.C0T36;
import X.C0XNL;
import X.C1363400lTT;
import X.C1395270mIs;
import X.C1473905j4;
import X.C1DRD;
import X.C1FIL;
import X.C620802Nn;
import X.C696830REw;
import X.C715290Ruu;
import X.C716170RwK;
import X.C716190RwM;
import X.C716340Rwb;
import X.C719160S2t;
import X.C719170S2u;
import X.C719250S3c;
import X.C719500S4b;
import X.C738830Srm;
import X.C759160TjT;
import X.HandlerC285110Azi;
import X.InterfaceC1363420lTV;
import X.InterfaceC717640Ryh;
import X.RunnableC719200S2x;
import X.RunnableC719220S2z;
import Y.ACListenerS18S0300000_17;
import Y.ACListenerS30S0200000_17;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS544S0100000_17;
import Y.AComparatorS66S0000000_12;
import Y.AObjectS155S0100000_17;
import Y.ASListenerS0S0120000_17;
import Y.AUListenerS202S0100000_17;
import Y.AUListenerS209S0200000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.core.util.Consumer;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.interpolator.EaseOutInterpolator;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleEditTypeLayout;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleExtentionsKt;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleMobExtKt;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleStyleViewModel;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleTextView;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.sticker.text.DMTEditTextStickerMgr;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleSceneV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.style.StyleRecyclerView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS1004S0100000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class InfiniSubtitleSceneV2 extends UIScene<C719250S3c, C719170S2u> {
    public static final /* synthetic */ int b1 = 0;
    public SubtitleStyleViewModel A;
    public RecyclerView B;
    public RunnableC719220S2z C;
    public InfiniSubtitleSceneV2$startNetWatch$1 E;
    public ConstraintLayout F;
    public View G;
    public C05UD H;
    public View H0;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public long f13502J;
    public FrameLayout K;
    public View L;
    public View L0;
    public View M;
    public TextView N;

    /* renamed from: O, reason: collision with root package name */
    public LinearLayout f13503O;
    public DmtStatusView P;
    public Animator P0;
    public LinearLayout Q;
    public StyleRecyclerView R;
    public View S;
    public View T;
    public View U;
    public TextView V;
    public boolean V0;
    public TextView W;

    /* renamed from: X, reason: collision with root package name */
    public View f13504X;

    /* renamed from: Y, reason: collision with root package name */
    public CheckBox f13505Y;
    public View Z;
    public InterfaceC717640Ryh a;
    public C0S3T b;
    public C0S36 d;
    public RunnableC719200S2x e;
    public C719160S2t f;
    public SubtitleEditTypeLayout g;
    public C1363400lTT h;
    public SubtitleTextView i;
    public View j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public HighLightLayoutManager f13506m;
    public C0S6C n;
    public C0S6A o;
    public InfoStickerModel p;
    public InfoStickerModel q;
    public FragmentActivity r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13507t;
    public boolean u;
    public boolean v;
    public ViewGroup w;
    public HandlerC285110Azi x;
    public HandlerC285110Azi y;
    public InputMethodManager z;
    public float c = 0.004f;
    public final ArrayList<UtteranceWithWords> D = new ArrayList<>();

    public final View LLJLLL() {
        View view = this.L;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mCancelView");
        return null;
    }

    public final FrameLayout LLJZIJLIL() {
        FrameLayout frameLayout = this.K;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContentLayout");
        return null;
    }

    public final View LLL() {
        View view = this.f13504X;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mEdit");
        return null;
    }

    public final LinearLayout LLLFF() {
        LinearLayout linearLayout = this.f13503O;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mLoadingArea");
        return null;
    }

    public final DmtStatusView LLLII() {
        DmtStatusView dmtStatusView = this.P;
        if (dmtStatusView != null) {
            return dmtStatusView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mLoadingStatusView");
        return null;
    }

    public final StyleRecyclerView LLLIIIIL() {
        StyleRecyclerView styleRecyclerView = this.R;
        if (styleRecyclerView != null) {
            return styleRecyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        return null;
    }

    public final LinearLayout LLLIIL() {
        LinearLayout linearLayout = this.Q;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleLayout");
        return null;
    }

    public final CheckBox LLLIILIL() {
        CheckBox checkBox = this.f13505Y;
        if (checkBox != null) {
            return checkBox;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTranslateCheckBox");
        return null;
    }

    public final void LLLJL() {
        InterfaceC717640Ryh interfaceC717640Ryh = this.a;
        if (interfaceC717640Ryh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh = null;
        }
        interfaceC717640Ryh.play();
        View view = this.H0;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void LLLLIILL() {
        this.C = null;
        HandlerC285110Azi handlerC285110Azi = this.x;
        if (handlerC285110Azi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
            handlerC285110Azi = null;
        }
        QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0H1W, com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleSceneV2$startNetWatch$1] */
    public final void LLLLLLLLL() {
        if (this.E != null) {
            return;
        }
        FragmentActivity fragmentActivity = this.r;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        C0H1V.LIZJ(fragmentActivity);
        ?? r0 = new C0H1W() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleSceneV2$startNetWatch$1
            @Override // X.C0H1W
            public final void LIZIZ() {
            }

            @Override // X.C0H1W
            public final void LIZ() {
                C620802Nn.LIZ(new ALambdaS848S0100000_17(this.LIZ, 787));
            }
        };
        this.E = r0;
        C0H1V.LIZLLL(r0);
    }

    public final void pause() {
        InterfaceC717640Ryh interfaceC717640Ryh = this.a;
        if (interfaceC717640Ryh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh = null;
        }
        interfaceC717640Ryh.pause();
        View view = this.H0;
        if (view != null) {
            view.setVisibility(8);
        }
        LLLLIILL();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0S2z] */
    public final void LLJJIJIIJIL() {
        if (LLLIIIIL().getAdapter() != null) {
            this.C = new Runnable() { // from class: X.0S2z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InfiniSubtitleSceneV2 infiniSubtitleSceneV2;
                    int iLLJLLIL;
                    C716190RwM.LIZJ.LIZ("subtitle SeekSyncRunnable run");
                    HandlerC285110Azi handlerC285110Azi = null;
                    if (this.a.LLLIIIIL().getAdapter() != null && (iLLJLLIL = (infiniSubtitleSceneV2 = this.a).LLJLLIL()) >= 0) {
                        C0S6C c0s6c = infiniSubtitleSceneV2.n;
                        if (c0s6c == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                            c0s6c = null;
                        }
                        if (c0s6c.c != iLLJLLIL) {
                            if (iLLJLLIL == 0) {
                                infiniSubtitleSceneV2.c = 0.004f;
                            } else {
                                infiniSubtitleSceneV2.c = 400.0f;
                            }
                            C0S6C c0s6c2 = infiniSubtitleSceneV2.n;
                            if (c0s6c2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                                c0s6c2 = null;
                            }
                            if (!TextUtils.isEmpty(c0s6c2.a.get(iLLJLLIL).getText()) || iLLJLLIL == 0) {
                                InfiniSubtitleSceneV2.HighLightLayoutManager highLightLayoutManager = infiniSubtitleSceneV2.f13506m;
                                if (highLightLayoutManager == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
                                    highLightLayoutManager = null;
                                }
                                highLightLayoutManager.smoothScrollToPosition(infiniSubtitleSceneV2.LLLIIIIL(), new RecyclerView.State(), iLLJLLIL);
                                C0S6C c0s6c3 = infiniSubtitleSceneV2.n;
                                if (c0s6c3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                                    c0s6c3 = null;
                                }
                                c0s6c3.LLLLIL(iLLJLLIL);
                            }
                        }
                    }
                    HandlerC285110Azi handlerC285110Azi2 = this.a.x;
                    if (handlerC285110Azi2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
                    } else {
                        handlerC285110Azi = handlerC285110Azi2;
                    }
                    handlerC285110Azi.postDelayed(this, 500L);
                }
            };
            HandlerC285110Azi handlerC285110Azi = this.x;
            if (handlerC285110Azi == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
                handlerC285110Azi = null;
            }
            RunnableC719220S2z runnableC719220S2z = this.C;
            Intrinsics.checkNotNull(runnableC719220S2z);
            handlerC285110Azi.post(runnableC719220S2z);
        }
    }

    public final void LLLILZLLLI() {
        HandlerC285110Azi handlerC285110Azi = this.x;
        if (handlerC285110Azi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
            handlerC285110Azi = null;
        }
        QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
        Animator animator = this.P0;
        if (animator != null) {
            animator.cancel();
        }
        this.d = null;
        HandlerC285110Azi handlerC285110Azi2 = this.y;
        if (handlerC285110Azi2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
            handlerC285110Azi2 = null;
        }
        QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi2, null);
        LLLII().reset();
        LLLFF().setVisibility(8);
    }

    public final void LLLLIL() {
        LLLLIILL();
        Animator animator = this.P0;
        if (animator != null) {
            animator.cancel();
        }
        this.d = null;
        HandlerC285110Azi handlerC285110Azi = this.y;
        if (handlerC285110Azi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
            handlerC285110Azi = null;
        }
        QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
        getUiActions().LIZJ.invoke(Boolean.TRUE);
        LLLLJ(false);
        getUiActions().LJJIJ.invoke();
    }

    public final void cancel() {
        LLLLJ(false);
        LLLLIILL();
        Animator animator = this.P0;
        if (animator != null) {
            animator.cancel();
        }
        this.d = null;
        HandlerC285110Azi handlerC285110Azi = this.y;
        if (handlerC285110Azi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
            handlerC285110Azi = null;
        }
        QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
        getUiActions().LIZIZ.invoke();
        getUiActions().LJJJJJL.invoke();
    }

    public final void LLLLLIL() {
        FragmentActivity fragmentActivity = this.r;
        FragmentActivity fragmentActivity2 = null;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        C1DRD c1drd = new C1DRD();
        FragmentActivity fragmentActivity3 = this.r;
        if (fragmentActivity3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity3 = null;
        }
        c1drd.LIZ.LIZIZ = fragmentActivity3.getString(R.string.__res_0x7f11074c);
        FragmentActivity fragmentActivity4 = this.r;
        if (fragmentActivity4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity4 = null;
        }
        c1drd.LIZ.LIZ = fragmentActivity4.getString(R.string.__res_0x7f11074b);
        FragmentActivity fragmentActivity5 = this.r;
        if (fragmentActivity5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity5 = null;
        }
        c1drd.LIZ(fragmentActivity5.getString(R.string.__res_0x7f111e7f), new ACListenerS544S0100000_17(this, 27));
        FragmentActivity fragmentActivity6 = this.r;
        if (fragmentActivity6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
        } else {
            fragmentActivity2 = fragmentActivity6;
        }
        c1drd.LIZIZ(fragmentActivity2.getString(R.string.__res_0x7f111e7e), new ACListenerS544S0100000_17(this, 28));
        CreativeStyleDialogFactory.LIZ(fragmentActivity, 1223, c1drd).show();
        getUiActions().LJJJIL.invoke();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        LLLLIILL();
        Animator animator = this.P0;
        if (animator != null) {
            animator.cancel();
        }
        this.d = null;
        HandlerC285110Azi handlerC285110Azi = this.y;
        if (handlerC285110Azi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
            handlerC285110Azi = null;
        }
        QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
        if (this.E != null) {
            FragmentActivity fragmentActivity = this.r;
            if (fragmentActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity = null;
            }
            C0H1V.LJFF(fragmentActivity);
            C0H1V.LJ(this.E);
            this.E = null;
        }
        View view = this.H0;
        if (view != null) {
            view.setVisibility(8);
        }
        SubtitleExtentionsKt.LIZ();
        LLLIIIIL().stopScroll();
        LLLLJ(false);
    }

    public final int LLJLLIL() {
        InterfaceC717640Ryh interfaceC717640Ryh = this.a;
        if (interfaceC717640Ryh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh = null;
        }
        if (interfaceC717640Ryh.LIZLLL()) {
            return -1;
        }
        long j = this.f13502J;
        InterfaceC717640Ryh interfaceC717640Ryh2 = this.a;
        if (interfaceC717640Ryh2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh2 = null;
        }
        if (j == interfaceC717640Ryh2.LLLLZLLIL()) {
            return -1;
        }
        InterfaceC717640Ryh interfaceC717640Ryh3 = this.a;
        if (interfaceC717640Ryh3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh3 = null;
        }
        this.f13502J = interfaceC717640Ryh3.LLLLZLLIL();
        if (LLLIIIIL().getAdapter() == null) {
            return -1;
        }
        C0S6C c0s6c = this.n;
        if (c0s6c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
            c0s6c = null;
        }
        ArrayList<UtteranceWithWords> arrayList = c0s6c.a;
        Iterator<UtteranceWithWords> it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            UtteranceWithWords next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            UtteranceWithWords utteranceWithWords = next;
            if (utteranceWithWords.getStartTime() == 0) {
                int endTime = utteranceWithWords.getEndTime();
                InterfaceC717640Ryh interfaceC717640Ryh4 = this.a;
                if (interfaceC717640Ryh4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
                    interfaceC717640Ryh4 = null;
                }
                if (endTime == interfaceC717640Ryh4.duration()) {
                    continue;
                }
            }
            long startTime = utteranceWithWords.getStartTime();
            long j2 = this.f13502J;
            if (startTime <= j2 && j2 <= utteranceWithWords.getEndTime()) {
                return arrayList.indexOf(utteranceWithWords);
            }
        }
        return arrayList.size() - 1;
    }

    public final void LLLILZ() {
        int i;
        C0S6C c0s6c = this.n;
        C0S6C c0s6c2 = null;
        if (c0s6c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
            c0s6c = null;
        }
        int i2 = c0s6c.c;
        C716190RwM c716190RwM = C716190RwM.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subtitle goEdit position: ");
        sb.append(i2);
        c716190RwM.LIZ(StringBuilderCache.release(sb));
        if (getUiActions().LJJJLZIJ.invoke().booleanValue()) {
            C0S6C c0s6c3 = this.n;
            if (c0s6c3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                c0s6c3 = null;
            }
            Iterator<UtteranceWithWords> it = c0s6c3.a.iterator();
            i = 0;
            while (it.hasNext()) {
                UtteranceWithWords next = it.next();
                int startTime = next.getStartTime();
                InterfaceC717640Ryh interfaceC717640Ryh = this.a;
                if (interfaceC717640Ryh == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
                    interfaceC717640Ryh = null;
                }
                if (startTime <= interfaceC717640Ryh.LLLLZLLIL()) {
                    int endTime = next.getEndTime();
                    InterfaceC717640Ryh interfaceC717640Ryh2 = this.a;
                    if (interfaceC717640Ryh2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
                        interfaceC717640Ryh2 = null;
                    }
                    if (endTime >= interfaceC717640Ryh2.LLLLZLLIL()) {
                    }
                }
                i++;
            }
            return;
        }
        C0S6C c0s6c4 = this.n;
        if (c0s6c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
        } else {
            c0s6c2 = c0s6c4;
        }
        i = c0s6c2.c;
        if (i != -1) {
            LLJJL(i, true);
            LLLLJ(false);
        }
    }

    public final void LLLL() {
        InfoStickerModel infoStickerModel = this.p;
        InfoStickerModel infoStickerModel2 = null;
        if (infoStickerModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel = null;
        }
        InfoStickerModel infoStickerModel3 = this.q;
        if (infoStickerModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
            infoStickerModel3 = null;
        }
        infoStickerModel.mAlign = infoStickerModel3.mAlign;
        InfoStickerModel infoStickerModel4 = this.p;
        if (infoStickerModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel4 = null;
        }
        InfoStickerModel infoStickerModel5 = this.q;
        if (infoStickerModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
            infoStickerModel5 = null;
        }
        infoStickerModel4.mBgMode = infoStickerModel5.mBgMode;
        InfoStickerModel infoStickerModel6 = this.p;
        if (infoStickerModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel6 = null;
        }
        InfoStickerModel infoStickerModel7 = this.q;
        if (infoStickerModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
            infoStickerModel7 = null;
        }
        infoStickerModel6.mColor = infoStickerModel7.mColor;
        InfoStickerModel infoStickerModel8 = this.p;
        if (infoStickerModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel8 = null;
        }
        InfoStickerModel infoStickerModel9 = this.q;
        if (infoStickerModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
            infoStickerModel9 = null;
        }
        infoStickerModel8.mFontType = infoStickerModel9.mFontType;
        InfoStickerModel infoStickerModel10 = this.p;
        if (infoStickerModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel10 = null;
        }
        InfoStickerModel infoStickerModel11 = this.q;
        if (infoStickerModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
            infoStickerModel11 = null;
        }
        infoStickerModel10.mFontPath = infoStickerModel11.mFontPath;
        InfoStickerModel infoStickerModel12 = this.p;
        if (infoStickerModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel12 = null;
        }
        InfoStickerModel infoStickerModel13 = this.q;
        if (infoStickerModel13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
        } else {
            infoStickerModel2 = infoStickerModel13;
        }
        infoStickerModel12.mFontId = infoStickerModel2.mFontId;
        getUiActions().LJIJJ.invoke();
        getUiActions().LJJL.invoke();
    }

    public final void LLLLLL() {
        getUiActions().LJJJJL.invoke();
        SubtitleEditTypeLayout subtitleEditTypeLayout = this.g;
        FragmentActivity fragmentActivity = null;
        if (subtitleEditTypeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextStickerInputLayout");
            subtitleEditTypeLayout = null;
        }
        InfoStickerModel infoStickerModel = this.p;
        if (infoStickerModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel = null;
        }
        int i = infoStickerModel.mBgMode;
        InfoStickerModel infoStickerModel2 = this.p;
        if (infoStickerModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel2 = null;
        }
        int i2 = infoStickerModel2.mColor;
        InfoStickerModel infoStickerModel3 = this.p;
        if (infoStickerModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel3 = null;
        }
        int i3 = infoStickerModel3.mAlign;
        InfoStickerModel infoStickerModel4 = this.p;
        if (infoStickerModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel4 = null;
        }
        subtitleEditTypeLayout.LJIIZILJ(i, i2, i3, false, infoStickerModel4.mFontType);
        C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
        SubtitleTextView subtitleTextView = this.i;
        if (subtitleTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
            subtitleTextView = null;
        }
        Typeface typeface = subtitleTextView.getTypeface();
        c0t36LJIIIIZZ.getClass();
        final String strLJIIIZ = C0T36.LJIIIZ(typeface);
        SubtitleTextView subtitleTextView2 = this.i;
        if (subtitleTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
            subtitleTextView2 = null;
        }
        final int bgColorMode = subtitleTextView2.getBgColorMode();
        SubtitleTextView subtitleTextView3 = this.i;
        if (subtitleTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
            subtitleTextView3 = null;
        }
        final int bgColor = subtitleTextView3.getBgColor();
        SubtitleTextView subtitleTextView4 = this.i;
        if (subtitleTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
            subtitleTextView4 = null;
        }
        final int align = subtitleTextView4.getAlign();
        SubtitleStyleViewModel subtitleStyleViewModel = this.A;
        if (subtitleStyleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
            subtitleStyleViewModel = null;
        }
        Intrinsics.checkNotNull(strLJIIIZ);
        subtitleStyleViewModel.cl1(bgColorMode, bgColor, align, strLJIIIZ);
        SubtitleTextView subtitleTextView5 = this.i;
        if (subtitleTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
            subtitleTextView5 = null;
        }
        SubtitleStyleViewModel subtitleStyleViewModel2 = this.A;
        if (subtitleStyleViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
            subtitleStyleViewModel2 = null;
        }
        subtitleTextView5.setViewModel(subtitleStyleViewModel2);
        SubtitleStyleViewModel subtitleStyleViewModel3 = this.A;
        if (subtitleStyleViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
            subtitleStyleViewModel3 = null;
        }
        MutableLiveData<String> mutableLiveDataBl1 = subtitleStyleViewModel3.bl1();
        FragmentActivity fragmentActivity2 = this.r;
        if (fragmentActivity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity2 = null;
        }
        mutableLiveDataBl1.observe(fragmentActivity2, new AObjectS155S0100000_17(this, 54));
        SubtitleStyleViewModel subtitleStyleViewModel4 = this.A;
        if (subtitleStyleViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
            subtitleStyleViewModel4 = null;
        }
        MutableLiveData<Integer> mutableLiveDataAl1 = subtitleStyleViewModel4.al1();
        FragmentActivity fragmentActivity3 = this.r;
        if (fragmentActivity3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity3 = null;
        }
        mutableLiveDataAl1.observe(fragmentActivity3, new AObjectS155S0100000_17(this, 55));
        SubtitleStyleViewModel subtitleStyleViewModel5 = this.A;
        if (subtitleStyleViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
            subtitleStyleViewModel5 = null;
        }
        MutableLiveData<Integer> mutableLiveDataZk1 = subtitleStyleViewModel5.Zk1();
        FragmentActivity fragmentActivity4 = this.r;
        if (fragmentActivity4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity4 = null;
        }
        mutableLiveDataZk1.observe(fragmentActivity4, new AObjectS155S0100000_17(this, 56));
        SubtitleStyleViewModel subtitleStyleViewModel6 = this.A;
        if (subtitleStyleViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
            subtitleStyleViewModel6 = null;
        }
        MutableLiveData<Integer> mutableLiveDataYk1 = subtitleStyleViewModel6.Yk1();
        FragmentActivity fragmentActivity5 = this.r;
        if (fragmentActivity5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity5 = null;
        }
        mutableLiveDataYk1.observe(fragmentActivity5, new AObjectS155S0100000_17(this, 57));
        TextView textView = this.N;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitleView");
            textView = null;
        }
        FragmentActivity fragmentActivity6 = this.r;
        if (fragmentActivity6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity6 = null;
        }
        textView.setText(fragmentActivity6.getString(R.string.__res_0x7f11073b));
        FrameLayout frameLayoutLLJZIJLIL = LLJZIJLIL();
        LinearLayout linearLayoutLLLIIL = LLLIIL();
        View view = this.j;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTypeView");
            view = null;
        }
        final C1FIL c1fil = new C1FIL(linearLayoutLLLIIL, view, frameLayoutLLJZIJLIL);
        View view2 = this.j;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTypeView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.b5b);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getResources().getString(R.string.__res_0x7f110cca));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LLJLLL(), new View.OnClickListener() { // from class: X.0S2q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ViewEventTracker.onViewClick(view3);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view3);
                } else {
                    OperateMonitor.onClick(view3, ViewOnClickListenerC719130S2q.class.getName());
                    LIZ(this, view3);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:73:0x0123  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(X.ViewOnClickListenerC719130S2q r11, android.view.View r12) {
                /*
                    Method dump skipped, instructions count: 496
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC719130S2q.LIZ(X.0S2q, android.view.View):void");
            }
        });
        View view3 = this.M;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSaveView");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS30S0200000_17(c1fil, this, 17));
        View view4 = this.j;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTypeView");
            view4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.zjx);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setContentDescription(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getResources().getString(R.string.__res_0x7f11772f));
        C696830REw c696830REw = new C696830REw() { // from class: X.0S3h
            @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZIZ() {
                this.LIZ.LLLIIL().setVisibility(0);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
                duration.setInterpolator(new EaseOutInterpolator());
                duration.addUpdateListener(new AUListenerS202S0100000_17(this.LIZ, 10));
                final InfiniSubtitleSceneV2 infiniSubtitleSceneV2 = this.LIZ;
                TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0S3k
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        infiniSubtitleSceneV2.LLLIIL().setVisibility(4);
                    }
                });
                duration.start();
            }
        };
        FragmentActivity fragmentActivity7 = this.r;
        if (fragmentActivity7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
        } else {
            fragmentActivity = fragmentActivity7;
        }
        c1fil.LJFF(c696830REw, (int) UIUtils.dip2Px(fragmentActivity, 300.0f));
        getUiActions().LJJIIZI.invoke();
    }

    public final void LLLLJ(boolean z) {
        int i;
        View view = this.L0;
        if (view != null) {
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            view.setImportantForAccessibility(i);
        }
    }

    public final void LLJJJIL(boolean z) {
        if (SettingsManager.getInstance().getBooleanValue("enable_infini_subtitle_translate_into_mandarin", true)) {
            LLLIILIL().setEnabled(z);
            if (z) {
                LLLIILIL().setVisibility(0);
                LLLIILIL().setTextColor(-1);
                return;
            } else {
                LLLIILIL().setVisibility(8);
                LLLIILIL().setChecked(false);
                LLLIILIL().setTextColor(-7829368);
                return;
            }
        }
        LLLIILIL().setChecked(false);
        LLLIILIL().setTextColor(-7829368);
    }

    public final void LLLILZJ(ArrayList<String> arrayList) {
        this.I = false;
        C0S6A c0s6a = this.o;
        C0S6A c0s6a2 = null;
        if (c0s6a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
            c0s6a = null;
        }
        ArrayList<UtteranceWithWords> arrayList2 = c0s6a.a;
        if (arrayList2.size() == arrayList.size()) {
            C0S6A c0s6a3 = this.o;
            if (c0s6a3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
            } else {
                c0s6a2 = c0s6a3;
            }
            if (!(!c0s6a2.i.isEmpty())) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    if (!arrayList.get(i).equals(arrayList2.get(i).getText())) {
                        this.I = true;
                        return;
                    }
                }
                return;
            }
        }
        this.I = true;
    }

    public final void LLLLLILLIL(Function0<Unit> function0) {
        FrameLayout frameLayoutLLJZIJLIL = LLJZIJLIL();
        LinearLayout linearLayoutLLLFF = LLLFF();
        View view = this.k;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRetryView");
            view = null;
        }
        C1FIL c1fil = new C1FIL(linearLayoutLLLFF, view, frameLayoutLLJZIJLIL);
        View view3 = this.k;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRetryView");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.zfu), new ACListenerS30S0200000_17(c1fil, this, 16));
        View view4 = this.k;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRetryView");
        } else {
            view2 = view4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.bl9), new ACListenerS18S0300000_17(c1fil, this, function0, 5));
        c1fil.LJFF(new C696830REw(), -1);
    }

    public final void LLJJIJIL(List<UtteranceWithWords> list) {
        InterfaceC717640Ryh interfaceC717640Ryh = null;
        if (!this.s && !this.f13507t) {
            this.s = true;
            SubtitleEditTypeLayout subtitleEditTypeLayout = this.g;
            if (subtitleEditTypeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextStickerInputLayout");
                subtitleEditTypeLayout = null;
            }
            subtitleEditTypeLayout.LJIIZILJ(1, -1, 2, true, null);
            InfoStickerModel infoStickerModel = this.p;
            if (infoStickerModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                infoStickerModel = null;
            }
            SubtitleTextView subtitleTextView = this.i;
            if (subtitleTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
                subtitleTextView = null;
            }
            infoStickerModel.mAlign = subtitleTextView.getAlign();
            InfoStickerModel infoStickerModel2 = this.p;
            if (infoStickerModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                infoStickerModel2 = null;
            }
            SubtitleTextView subtitleTextView2 = this.i;
            if (subtitleTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
                subtitleTextView2 = null;
            }
            infoStickerModel2.mBgMode = subtitleTextView2.getBgColorMode();
            InfoStickerModel infoStickerModel3 = this.p;
            if (infoStickerModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                infoStickerModel3 = null;
            }
            SubtitleTextView subtitleTextView3 = this.i;
            if (subtitleTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
                subtitleTextView3 = null;
            }
            infoStickerModel3.mColor = subtitleTextView3.getBgColor();
            InfoStickerModel infoStickerModel4 = this.p;
            if (infoStickerModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                infoStickerModel4 = null;
            }
            C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
            SubtitleTextView subtitleTextView4 = this.i;
            if (subtitleTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
                subtitleTextView4 = null;
            }
            Typeface typeface = subtitleTextView4.getTypeface();
            c0t36LJIIIIZZ.getClass();
            String strLJIIIZ = C0T36.LJIIIZ(typeface);
            Intrinsics.checkNotNullExpressionValue(strLJIIIZ, "getTypeFontName(...)");
            C0S1S.LJ(strLJIIIZ, infoStickerModel4);
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new UtteranceWithWords(list.get(i)));
        }
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS66S0000000_12(18));
        }
        ((C719170S2u) getUiActions()).LJJIFFI.invoke(arrayList);
        pause();
        InterfaceC717640Ryh interfaceC717640Ryh2 = this.a;
        if (interfaceC717640Ryh2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
        } else {
            interfaceC717640Ryh = interfaceC717640Ryh2;
        }
        interfaceC717640Ryh.LIZJ();
        showLoading(false);
        LLLJIL(arrayList);
        LLLJL();
        LLJJIJIIJIL();
        if (this.v) {
            this.v = false;
            ((C719170S2u) getUiActions()).LJJJ.invoke(Boolean.TRUE);
        }
        ((C719170S2u) getUiActions()).LJIJI.invoke();
    }

    public final void LLJJJ(List<UtteranceWithWords> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        HandlerC285110Azi handlerC285110Azi = this.x;
        InterfaceC717640Ryh interfaceC717640Ryh = null;
        if (handlerC285110Azi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
            handlerC285110Azi = null;
        }
        QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new UtteranceWithWords(list.get(i)));
        }
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS66S0000000_12(19));
        }
        ((C719170S2u) getUiActions()).LJJ.invoke();
        LLJJIJIL(arrayList);
        pause();
        InterfaceC717640Ryh interfaceC717640Ryh2 = this.a;
        if (interfaceC717640Ryh2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
        } else {
            interfaceC717640Ryh = interfaceC717640Ryh2;
        }
        interfaceC717640Ryh.LIZJ();
        showLoading(false);
        LLLJIL(arrayList);
        LLLJL();
        LLJJIJIIJIL();
        if (this.v) {
            this.v = false;
            ((C719170S2u) getUiActions()).LJJJ.invoke(Boolean.TRUE);
        }
        ((C719170S2u) getUiActions()).LJIJI.invoke();
    }

    public final void LLLIZZ(C1FIL c1fil) {
        SubtitleStyleViewModel subtitleStyleViewModel = this.A;
        C719160S2t c719160S2t = null;
        if (subtitleStyleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
            subtitleStyleViewModel = null;
        }
        MutableLiveData<Integer> mutableLiveDataAl1 = subtitleStyleViewModel.al1();
        FragmentActivity fragmentActivity = this.r;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        mutableLiveDataAl1.removeObservers(fragmentActivity);
        SubtitleStyleViewModel subtitleStyleViewModel2 = this.A;
        if (subtitleStyleViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
            subtitleStyleViewModel2 = null;
        }
        MutableLiveData<Integer> mutableLiveDataYk1 = subtitleStyleViewModel2.Yk1();
        FragmentActivity fragmentActivity2 = this.r;
        if (fragmentActivity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity2 = null;
        }
        mutableLiveDataYk1.removeObservers(fragmentActivity2);
        SubtitleStyleViewModel subtitleStyleViewModel3 = this.A;
        if (subtitleStyleViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
            subtitleStyleViewModel3 = null;
        }
        MutableLiveData<Integer> mutableLiveDataZk1 = subtitleStyleViewModel3.Zk1();
        FragmentActivity fragmentActivity3 = this.r;
        if (fragmentActivity3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity3 = null;
        }
        mutableLiveDataZk1.removeObservers(fragmentActivity3);
        SubtitleStyleViewModel subtitleStyleViewModel4 = this.A;
        if (subtitleStyleViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
            subtitleStyleViewModel4 = null;
        }
        MutableLiveData<String> mutableLiveDataBl1 = subtitleStyleViewModel4.bl1();
        FragmentActivity fragmentActivity4 = this.r;
        if (fragmentActivity4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity4 = null;
        }
        mutableLiveDataBl1.removeObservers(fragmentActivity4);
        SubtitleTextView subtitleTextView = this.i;
        if (subtitleTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
            subtitleTextView = null;
        }
        subtitleTextView.setViewModel(null);
        TextView textView = this.N;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitleView");
            textView = null;
        }
        FragmentActivity fragmentActivity5 = this.r;
        if (fragmentActivity5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity5 = null;
        }
        textView.setText(fragmentActivity5.getString(R.string.__res_0x7f11073e));
        View viewLLJLLL = LLJLLL();
        C719160S2t c719160S2t2 = this.f;
        if (c719160S2t2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debounceOnClickListener");
            c719160S2t2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLLJLLL, c719160S2t2);
        View view = this.M;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSaveView");
            view = null;
        }
        C719160S2t c719160S2t3 = this.f;
        if (c719160S2t3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debounceOnClickListener");
        } else {
            c719160S2t = c719160S2t3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, c719160S2t);
        c1fil.endTransition(new C696830REw() { // from class: X.0S3j
            @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZ() {
            }

            @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZJ() {
                this.LIZ.LLLIIL().setVisibility(0);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
                duration.setInterpolator(new EaseOutInterpolator());
                duration.addUpdateListener(new AUListenerS202S0100000_17(this.LIZ, 9));
                duration.start();
            }
        });
    }

    public final void LLLLIILLL(boolean z) {
        this.D.clear();
        getUiActions().LJJ.invoke();
        if (C759160TjT.LIZLLL(Boolean.valueOf(z))) {
            return;
        }
        SubtitleEditTypeLayout subtitleEditTypeLayout = this.g;
        SubtitleTextView subtitleTextView = null;
        if (subtitleEditTypeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextStickerInputLayout");
            subtitleEditTypeLayout = null;
        }
        subtitleEditTypeLayout.LJIIZILJ(1, -1, 2, true, null);
        InfoStickerModel infoStickerModel = this.p;
        if (infoStickerModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel = null;
        }
        SubtitleTextView subtitleTextView2 = this.i;
        if (subtitleTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
            subtitleTextView2 = null;
        }
        infoStickerModel.mAlign = subtitleTextView2.getAlign();
        InfoStickerModel infoStickerModel2 = this.p;
        if (infoStickerModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel2 = null;
        }
        SubtitleTextView subtitleTextView3 = this.i;
        if (subtitleTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
            subtitleTextView3 = null;
        }
        infoStickerModel2.mBgMode = subtitleTextView3.getBgColorMode();
        InfoStickerModel infoStickerModel3 = this.p;
        if (infoStickerModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel3 = null;
        }
        SubtitleTextView subtitleTextView4 = this.i;
        if (subtitleTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
            subtitleTextView4 = null;
        }
        infoStickerModel3.mColor = subtitleTextView4.getBgColor();
        InfoStickerModel infoStickerModel4 = this.p;
        if (infoStickerModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel4 = null;
        }
        C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
        SubtitleTextView subtitleTextView5 = this.i;
        if (subtitleTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
        } else {
            subtitleTextView = subtitleTextView5;
        }
        Typeface typeface = subtitleTextView.getTypeface();
        c0t36LJIIIIZZ.getClass();
        String strLJIIIZ = C0T36.LJIIIZ(typeface);
        Intrinsics.checkNotNullExpressionValue(strLJIIIZ, "getTypeFontName(...)");
        C0S1S.LJ(strLJIIIZ, infoStickerModel4);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0S36] */
    public final void showLoading(boolean z) {
        View view = null;
        if (z) {
            this.d = new Runnable() { // from class: X.0S36
                public CallbackRunnable _d_p;
                public int a;
                public final int[] b = {R.string.__res_0x7f11075a, R.string.__res_0x7f110758, R.string.__res_0x7f110759};

                @Override // java.lang.Runnable
                public final void run() {
                    TextView textView = this.c.W;
                    HandlerC285110Azi handlerC285110Azi = null;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLoadingHint");
                        textView = null;
                    }
                    int[] iArr = this.b;
                    int i = this.a;
                    this.a = i + 1;
                    textView.setText(iArr[i]);
                    this.a %= 3;
                    HandlerC285110Azi handlerC285110Azi2 = this.c.y;
                    if (handlerC285110Azi2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
                    } else {
                        handlerC285110Azi = handlerC285110Azi2;
                    }
                    handlerC285110Azi.postDelayed(this, 5000L);
                }
            };
            HandlerC285110Azi handlerC285110Azi = this.y;
            if (handlerC285110Azi == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
                handlerC285110Azi = null;
            }
            C0S36 c0s36 = this.d;
            Intrinsics.checkNotNull(c0s36);
            handlerC285110Azi.post(c0s36);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(15400L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS209S0200000_2(valueAnimatorOfFloat, this, 14));
            this.P0 = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
            LLLFF().setVisibility(0);
            LLLIIL().setVisibility(8);
            this.u = true;
            LLLII().reset();
            LLLII().showLoading();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLLFF(), R.id.cancel_btn), new ACListenerS40S0100000_2(this, 4291));
        } else {
            if (this.u) {
                getUiActions().LJJJI.invoke();
                this.u = false;
            }
            Animator animator = this.P0;
            if (animator != null) {
                animator.cancel();
            }
            this.d = null;
            HandlerC285110Azi handlerC285110Azi2 = this.y;
            if (handlerC285110Azi2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
                handlerC285110Azi2 = null;
            }
            QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi2, null);
            LLLII().reset();
            LLLFF().setVisibility(8);
            LLLIIL().setVisibility(0);
            LLLIIL().setAlpha(1.0f);
        }
        View view2 = this.j;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTypeView");
        } else {
            view = view2;
        }
        view.setVisibility(8);
    }

    public final void LLLJIL(List<UtteranceWithWords> list) {
        this.D.clear();
        if (this.E != null) {
            FragmentActivity fragmentActivity = this.r;
            if (fragmentActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity = null;
            }
            C0H1V.LJFF(fragmentActivity);
            C0H1V.LJ(this.E);
            this.E = null;
        }
        int i = 0;
        LLLIIL().setVisibility(0);
        LLLIIL().setAlpha(1.0f);
        if (list.isEmpty()) {
            return;
        }
        if (list.get(0).getStartTime() != 0) {
            this.D.add(new UtteranceWithWords(0, list.get(0).getStartTime() - 1, "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString()));
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 == list.size() - 1) {
                this.D.add(new UtteranceWithWords(list.get(i2)));
            } else {
                this.D.add(new UtteranceWithWords(list.get(i2)));
                this.D.add(new UtteranceWithWords(list.get(i2).getEndTime() + 1, list.get(i2 + 1).getStartTime() - 1, "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString()));
            }
        }
        int endTime = list.get(list.size() - 1).getEndTime();
        InterfaceC717640Ryh interfaceC717640Ryh = this.a;
        if (interfaceC717640Ryh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh = null;
        }
        if (endTime != interfaceC717640Ryh.duration()) {
            ArrayList<UtteranceWithWords> arrayList = this.D;
            int endTime2 = list.get(list.size() - 1).getEndTime() + 1;
            InterfaceC717640Ryh interfaceC717640Ryh2 = this.a;
            if (interfaceC717640Ryh2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
                interfaceC717640Ryh2 = null;
            }
            arrayList.add(new UtteranceWithWords(endTime2, interfaceC717640Ryh2.duration(), "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString()));
        }
        ArrayList<UtteranceWithWords> arrayList2 = new ArrayList<>();
        int size2 = this.D.size();
        for (int i3 = 0; i3 < size2; i3++) {
            UtteranceWithWords utteranceWithWords = this.D.get(i3);
            Intrinsics.checkNotNullExpressionValue(utteranceWithWords, "get(...)");
            arrayList2.add(new UtteranceWithWords(utteranceWithWords));
        }
        C0S6C c0s6c = this.n;
        if (c0s6c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
            c0s6c = null;
        }
        c0s6c.LLLLJI(arrayList2);
        int iLLJLLIL = LLJLLIL();
        if (iLLJLLIL != -1) {
            i = iLLJLLIL;
        }
        HighLightLayoutManager highLightLayoutManager = this.f13506m;
        if (highLightLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
            highLightLayoutManager = null;
        }
        highLightLayoutManager.smoothScrollToPosition(LLLIIIIL(), new RecyclerView.State(), i);
        InterfaceC717640Ryh interfaceC717640Ryh3 = this.a;
        if (interfaceC717640Ryh3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh3 = null;
        }
        interfaceC717640Ryh3.LJIIL(true);
    }

    /* JADX WARN: Type inference failed for: r0v88, types: [X.0S2t] */
    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws Throwable {
        super.onActivityCreated(bundle);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        this.r = fragmentActivity;
        View view = null;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        this.A = (SubtitleStyleViewModel) C738830Srm.LIZJ(fragmentActivity, this).get(SubtitleStyleViewModel.class);
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(this);
        QmiHandler.setName2(handlerC285110Azi, "InfiniSubtitleSceneV2_initData_mSafeHandler");
        this.x = handlerC285110Azi;
        HandlerC285110Azi handlerC285110Azi2 = new HandlerC285110Azi(this);
        QmiHandler.setName2(handlerC285110Azi2, "InfiniSubtitleSceneV2_initData_mTipsHandler");
        this.y = handlerC285110Azi2;
        FragmentActivity fragmentActivity2 = this.r;
        if (fragmentActivity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity2 = null;
        }
        Object systemService = fragmentActivity2.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        this.z = (InputMethodManager) systemService;
        DMTEditTextStickerMgr.LIZ();
        C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
        FragmentActivity fragmentActivity3 = this.r;
        if (fragmentActivity3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity3 = null;
        }
        c0t36LJIIIIZZ.LJIIZILJ(fragmentActivity3, true);
        SubtitleExtentionsKt.LIZ = "";
        View viewRequireViewById = requireViewById(R.id.wv__res_0x7f0a959d);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewRequireViewById;
        this.w = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleView");
            viewGroup = null;
        }
        viewGroup.setVisibility(8);
        ViewGroup viewGroup2 = this.w;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleView");
            viewGroup2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.e6o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.K = frameLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LLJZIJLIL(), LLJZIJLIL().getLayoutParams());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.mou);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.L = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.nm__res_0x7f0a5b90);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.M = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.N = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.pw7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.f13503O = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.l7m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        Intrinsics.checkNotNullParameter(dmtStatusView, "<set-?>");
        this.P = dmtStatusView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.zf__res_0x7f0aa613);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        LinearLayout linearLayout2 = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        Intrinsics.checkNotNullParameter(linearLayout2, "<set-?>");
        this.Q = linearLayout2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        StyleRecyclerView styleRecyclerView = (StyleRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        Intrinsics.checkNotNullParameter(styleRecyclerView, "<set-?>");
        this.R = styleRecyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.knj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.S = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.k1u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.T = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        C1473905j4.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, new ALambdaS848S0100000_17(this, 777));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.k1s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.U = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        C1473905j4.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, new ALambdaS848S0100000_17(this, 778));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.loading_progress);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        Intrinsics.checkNotNullParameter(textView2, "<set-?>");
        this.V = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.px9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        Intrinsics.checkNotNullParameter(textView3, "<set-?>");
        this.W = textView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.k1t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.f13504X = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        C1473905j4.LJ(LLL(), new ALambdaS848S0100000_17(this, 779));
        this.L0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.e7k);
        this.H0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.iv_play);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.dby);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        CheckBox checkBox = (CheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        Intrinsics.checkNotNullParameter(checkBox, "<set-?>");
        this.f13505Y = checkBox;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.zfo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.Z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.jj1).getLayoutParams().height = (int) getUiActions().LIZ.invoke().floatValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.vx2).getLayoutParams().height = (int) getUiActions().LIZ.invoke().floatValue();
        ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.e6o).getLayoutParams();
        int iFloatValue = (int) getUiActions().LIZ.invoke().floatValue();
        FragmentActivity fragmentActivity4 = this.r;
        if (fragmentActivity4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity4 = null;
        }
        layoutParams.height = iFloatValue - ((int) UIUtils.dip2Px(fragmentActivity4, 48.0f));
        this.f = new AbstractViewOnClickListenerC693200R0x() { // from class: X.0S2t
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                InfiniSubtitleSceneV2 infiniSubtitleSceneV2 = this.d;
                FragmentActivity fragmentActivity5 = null;
                FragmentActivity fragmentActivity6 = null;
                InfoStickerModel infoStickerModel = null;
                if (Intrinsics.areEqual(v, infiniSubtitleSceneV2.LLJLLL())) {
                    InfoStickerModel infoStickerModel2 = infiniSubtitleSceneV2.p;
                    if (infoStickerModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                        infoStickerModel2 = null;
                    }
                    int i = infoStickerModel2.mAlign;
                    InfoStickerModel infoStickerModel3 = infiniSubtitleSceneV2.q;
                    if (infoStickerModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
                        infoStickerModel3 = null;
                    }
                    if (i == infoStickerModel3.mAlign) {
                        InfoStickerModel infoStickerModel4 = infiniSubtitleSceneV2.p;
                        if (infoStickerModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                            infoStickerModel4 = null;
                        }
                        int i2 = infoStickerModel4.mBgMode;
                        InfoStickerModel infoStickerModel5 = infiniSubtitleSceneV2.q;
                        if (infoStickerModel5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
                            infoStickerModel5 = null;
                        }
                        if (i2 == infoStickerModel5.mBgMode) {
                            InfoStickerModel infoStickerModel6 = infiniSubtitleSceneV2.p;
                            if (infoStickerModel6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                                infoStickerModel6 = null;
                            }
                            int i3 = infoStickerModel6.mColor;
                            InfoStickerModel infoStickerModel7 = infiniSubtitleSceneV2.q;
                            if (infoStickerModel7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
                                infoStickerModel7 = null;
                            }
                            if (i3 == infoStickerModel7.mColor) {
                                InfoStickerModel infoStickerModel8 = infiniSubtitleSceneV2.p;
                                if (infoStickerModel8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                                    infoStickerModel8 = null;
                                }
                                String str = infoStickerModel8.mFontType;
                                InfoStickerModel infoStickerModel9 = infiniSubtitleSceneV2.q;
                                if (infoStickerModel9 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
                                    infoStickerModel9 = null;
                                }
                                if (Intrinsics.areEqual(str, infoStickerModel9.mFontType)) {
                                    InfoStickerModel infoStickerModel10 = infiniSubtitleSceneV2.p;
                                    if (infoStickerModel10 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                                        infoStickerModel10 = null;
                                    }
                                    int size = infoStickerModel10.stickers.size();
                                    InfoStickerModel infoStickerModel11 = infiniSubtitleSceneV2.q;
                                    if (infoStickerModel11 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
                                        infoStickerModel11 = null;
                                    }
                                    if (size == infoStickerModel11.stickers.size() && !infiniSubtitleSceneV2.I && !infiniSubtitleSceneV2.getUiActions().LJIIIIZZ.invoke().booleanValue()) {
                                        infiniSubtitleSceneV2.cancel();
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    FragmentActivity fragmentActivity7 = infiniSubtitleSceneV2.r;
                    if (fragmentActivity7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity7 = null;
                    }
                    C1DRD c1drd = new C1DRD();
                    FragmentActivity fragmentActivity8 = infiniSubtitleSceneV2.r;
                    if (fragmentActivity8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity8 = null;
                    }
                    c1drd.LIZ.LIZ = fragmentActivity8.getString(R.string.__res_0x7f11075c);
                    FragmentActivity fragmentActivity9 = infiniSubtitleSceneV2.r;
                    if (fragmentActivity9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity9 = null;
                    }
                    c1drd.LIZ(fragmentActivity9.getString(R.string.__res_0x7f110cca), null);
                    FragmentActivity fragmentActivity10 = infiniSubtitleSceneV2.r;
                    if (fragmentActivity10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    } else {
                        fragmentActivity6 = fragmentActivity10;
                    }
                    c1drd.LIZIZ(fragmentActivity6.getString(R.string.__res_0x7f111e60), new ACListenerS544S0100000_17(infiniSubtitleSceneV2, 30));
                    CreativeStyleDialogFactory.LIZ(fragmentActivity7, 1209, c1drd).show();
                    return;
                }
                View view2 = infiniSubtitleSceneV2.M;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSaveView");
                    view2 = null;
                }
                if (Intrinsics.areEqual(v, view2)) {
                    C0T36 c0t36LJIIIIZZ2 = C0T36.LJIIIIZZ();
                    InfoStickerModel infoStickerModel12 = infiniSubtitleSceneV2.p;
                    if (infoStickerModel12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                    } else {
                        infoStickerModel = infoStickerModel12;
                    }
                    String strLIZLLL = infoStickerModel.mFontType;
                    if (strLIZLLL == null) {
                        strLIZLLL = C0T36.LJIIIIZZ().LIZLLL(1);
                    }
                    c0t36LJIIIIZZ2.LJIILL(strLIZLLL);
                    infiniSubtitleSceneV2.LLLLIL();
                    return;
                }
                View view3 = infiniSubtitleSceneV2.T;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFont");
                    view3 = null;
                }
                if (Intrinsics.areEqual(v, view3)) {
                    infiniSubtitleSceneV2.LLLLLL();
                    return;
                }
                View view4 = infiniSubtitleSceneV2.U;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDelete");
                    view4 = null;
                }
                if (Intrinsics.areEqual(v, view4)) {
                    FragmentActivity fragmentActivity11 = infiniSubtitleSceneV2.r;
                    if (fragmentActivity11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity11 = null;
                    }
                    C1DRD c1drd2 = new C1DRD();
                    FragmentActivity fragmentActivity12 = infiniSubtitleSceneV2.r;
                    if (fragmentActivity12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity12 = null;
                    }
                    c1drd2.LIZ.LIZ = fragmentActivity12.getString(R.string.__res_0x7f110738);
                    FragmentActivity fragmentActivity13 = infiniSubtitleSceneV2.r;
                    if (fragmentActivity13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity13 = null;
                    }
                    c1drd2.LIZ(fragmentActivity13.getString(R.string.__res_0x7f110cca), null);
                    FragmentActivity fragmentActivity14 = infiniSubtitleSceneV2.r;
                    if (fragmentActivity14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    } else {
                        fragmentActivity5 = fragmentActivity14;
                    }
                    c1drd2.LIZIZ(fragmentActivity5.getString(R.string.__res_0x7f111e60), new ACListenerS544S0100000_17(infiniSubtitleSceneV2, 29));
                    CreativeStyleDialogFactory.LIZ(fragmentActivity11, 1210, c1drd2).show();
                    return;
                }
                if (!Intrinsics.areEqual(v, infiniSubtitleSceneV2.LLL())) {
                    return;
                }
                infiniSubtitleSceneV2.LLLILZ();
            }
        };
        FragmentActivity fragmentActivity5 = this.r;
        if (fragmentActivity5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivity5), R.layout.__res_0x7f0d35b8, LLJZIJLIL(), false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0d2_res_0x7f0aac06);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        this.g = (SubtitleEditTypeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View view2 = this.j;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTypeView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.fpt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        SubtitleTextView subtitleTextView = (SubtitleTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        this.i = subtitleTextView;
        if (subtitleTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
            subtitleTextView = null;
        }
        subtitleTextView.setVisibility(4);
        View view3 = this.j;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTypeView");
            view3 = null;
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.b5b);
        imageView.setVisibility(4);
        imageView.setContentDescription(imageView.getResources().getString(R.string.__res_0x7f110cca));
        FragmentActivity fragmentActivity6 = this.r;
        if (fragmentActivity6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivity6), R.layout.__res_0x7f0d35b7, LLLFF(), false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        FragmentActivity fragmentActivity7 = this.r;
        if (fragmentActivity7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity7 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivity7), R.layout.__res_0x7f0d35b6, LLLFF(), false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3;
        View viewLLJLLL = LLJLLL();
        C719160S2t c719160S2t = this.f;
        if (c719160S2t == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debounceOnClickListener");
            c719160S2t = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLLJLLL, c719160S2t);
        View view4 = this.M;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSaveView");
            view4 = null;
        }
        C719160S2t c719160S2t2 = this.f;
        if (c719160S2t2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debounceOnClickListener");
            c719160S2t2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, c719160S2t2);
        View view5 = this.T;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFont");
            view5 = null;
        }
        C719160S2t c719160S2t3 = this.f;
        if (c719160S2t3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debounceOnClickListener");
            c719160S2t3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, c719160S2t3);
        View view6 = this.U;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelete");
            view6 = null;
        }
        C719160S2t c719160S2t4 = this.f;
        if (c719160S2t4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debounceOnClickListener");
            c719160S2t4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, c719160S2t4);
        View viewLLL = LLL();
        C719160S2t c719160S2t5 = this.f;
        if (c719160S2t5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debounceOnClickListener");
            c719160S2t5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLLL, c719160S2t5);
        DmtStatusView dmtStatusViewLLLII = LLLII();
        FragmentActivity fragmentActivity8 = this.r;
        if (fragmentActivity8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity8 = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(fragmentActivity8);
        builderCreateDefaultBuilder.setColorMode(1);
        dmtStatusViewLLLII.setBuilder(builderCreateDefaultBuilder);
        FragmentActivity fragmentActivity9 = this.r;
        if (fragmentActivity9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity9 = null;
        }
        this.f13506m = new HighLightLayoutManager(fragmentActivity9);
        this.n = new C0S6C(new ArrayList(), LLLIIIIL(), new InfiniSubtitleSceneV2$initView$3(this));
        StyleRecyclerView styleRecyclerViewLLLIIIIL = LLLIIIIL();
        HighLightLayoutManager highLightLayoutManager = this.f13506m;
        if (highLightLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
            highLightLayoutManager = null;
        }
        styleRecyclerViewLLLIIIIL.setLayoutManager(highLightLayoutManager);
        C0S6C c0s6c = this.n;
        if (c0s6c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
            c0s6c = null;
        }
        styleRecyclerViewLLLIIIIL.setAdapter(c0s6c);
        styleRecyclerViewLLLIIIIL.addItemDecoration(new C05UD((int) UIUtils.dip2Px(styleRecyclerViewLLLIIIIL.getContext(), 52.0f), (int) UIUtils.dip2Px(styleRecyclerViewLLLIIIIL.getContext(), 106.0f)));
        RecyclerView.ItemAnimator itemAnimator = styleRecyclerViewLLLIIIIL.getItemAnimator();
        Intrinsics.checkNotNull(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        LLLIIIIL().addOnScrollListener(new ASListenerS0S0120000_17(this, 1));
        FragmentActivity fragmentActivity10 = this.r;
        if (fragmentActivity10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity10 = null;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(fragmentActivity10);
        ViewGroup viewGroup3 = this.w;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleView");
            viewGroup3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d35b2, viewGroup3, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.F = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4;
        FragmentActivity fragmentActivity11 = this.r;
        if (fragmentActivity11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity11 = null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C719170S2u uiActions = getUiActions();
        InterfaceC717640Ryh interfaceC717640Ryh = this.a;
        if (interfaceC717640Ryh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh = null;
        }
        this.o = new C0S6A(fragmentActivity11, arrayList, arrayList2, uiActions, interfaceC717640Ryh, new ALambdaS1004S0100000_17(this, 10), new ALambdaS901S0100000_17(this, 671));
        ConstraintLayout constraintLayout = this.F;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditView");
            constraintLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new View.OnClickListener() { // from class: X.04iU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) {
                ViewEventTracker.onViewClick(view7);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view7);
                } else {
                    OperateMonitor.onClick(view7, ViewOnClickListenerC1215504iU.class.getName());
                    LIZ(this, view7);
                }
            }

            public static void LIZ(ViewOnClickListenerC1215504iU viewOnClickListenerC1215504iU, View view7) {
                String simpleName;
                viewOnClickListenerC1215504iU.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1215504iU.toString());
                        sb.append(',');
                        if (view7 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view7.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.advance.InfiniSubtitleSceneV2$initView$8", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_advance_InfiniSubtitleSceneV2$initView$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ConstraintLayout constraintLayout2 = this.F;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditView");
            constraintLayout2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout2, R.id.hhb);
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        FragmentActivity fragmentActivity12 = this.r;
        if (fragmentActivity12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity12 = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(fragmentActivity12, 1, false));
        C0S6A c0s6a = this.o;
        if (c0s6a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
            c0s6a = null;
        }
        recyclerView.setAdapter(c0s6a);
        recyclerView.addItemDecoration(new C05UD((int) UIUtils.dip2Px(recyclerView.getContext(), 0.0f), (int) UIUtils.dip2Px(recyclerView.getContext(), 40.0f)));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "apply(...)");
        this.B = recyclerView;
        C0S6A c0s6a2 = this.o;
        if (c0s6a2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
            c0s6a2 = null;
        }
        RecyclerView recyclerView2 = this.B;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
            recyclerView2 = null;
        }
        c0s6a2.k = recyclerView2;
        final View view7 = this.L0;
        if (view7 != null) {
            view7.setFocusable(true);
            view7.setImportantForAccessibility(1);
            ViewCompat.setAccessibilityDelegate(view7, new AccessibilityDelegateCompat() { // from class: X.0S9X
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) throws Resources.NotFoundException {
                    String string;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    View view8 = this.a.H0;
                    if (view8 != null && view8.getVisibility() == 0) {
                        string = view7.getResources().getString(R.string.__res_0x7f1185d7);
                    } else {
                        string = view7.getResources().getString(R.string.__res_0x7f11863a);
                    }
                    info.setText(string);
                }
            });
        }
        View view8 = this.Z;
        if (view8 != null) {
            view = view8;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleDoneTv");
        }
        view.setVisibility(8);
        LLLIILIL().setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(LLLIILIL(), new CompoundButton.OnCheckedChangeListener() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleSceneV2$initView$11
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws Resources.NotFoundException {
                int i;
                Resources resources = this.a.getResources();
                if (z) {
                    i = R.drawable.__res_0x7f084127;
                } else {
                    i = R.drawable.__res_0x7f083471;
                }
                Drawable drawable = resources.getDrawable(i);
                Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                Bitmap bitmap = DrawableKt.toBitmap(drawable, C719500S4b.LIZ(16), C719500S4b.LIZ(16), null);
                Resources resources2 = this.a.getResources();
                Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                compoundButton.setButtonDrawable(new BitmapDrawable(resources2, bitmap));
                SubtitleMobExtKt.LIZ = System.currentTimeMillis();
                this.a.getUiActions().LJIILL.invoke(Boolean.valueOf(z));
                InfiniSubtitleSceneV2 infiniSubtitleSceneV2 = this.a;
                infiniSubtitleSceneV2.v = true;
                infiniSubtitleSceneV2.getUiActions().LJJIZ.invoke(Boolean.valueOf(z));
                if (z) {
                    if (!this.a.getUiActions().LJIIZILJ.invoke().isEmpty()) {
                        C1395270mIs.LIZJ(300L, new ALambdaS848S0100000_17(this.a, 781));
                        return;
                    } else if (SubtitleExtentionsKt.LIZ.length() > 0) {
                        this.a.showLoading(true);
                        this.a.getUiActions().LJFF.invoke(SubtitleExtentionsKt.LIZ, Boolean.TRUE);
                        return;
                    } else {
                        this.a.showLoading(true);
                        this.a.getUiActions().LIZLLL.invoke(Boolean.TRUE);
                        return;
                    }
                }
                if (!this.a.getUiActions().LJIJ.invoke().isEmpty()) {
                    C1395270mIs.LIZJ(300L, new ALambdaS848S0100000_17(this.a, 782));
                    return;
                }
                if (SubtitleExtentionsKt.LIZ.length() > 0) {
                    InfiniSubtitleSceneV2 infiniSubtitleSceneV22 = this.a;
                    if (infiniSubtitleSceneV22.v) {
                        infiniSubtitleSceneV22.v = false;
                        infiniSubtitleSceneV22.getUiActions().LJJJ.invoke(Boolean.TRUE);
                    }
                    this.a.showLoading(true);
                    this.a.getUiActions().LJFF.invoke(SubtitleExtentionsKt.LIZ, Boolean.FALSE);
                    return;
                }
                this.a.showLoading(true);
                this.a.getUiActions().LIZLLL.invoke(Boolean.FALSE);
            }
        });
    }

    public final class HighLightLayoutManager extends LinearLayoutManager {
        public HighLightLayoutManager(FragmentActivity fragmentActivity) {
            super(fragmentActivity, 1, false);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
            final Context context;
            if (recyclerView != null) {
                context = recyclerView.getContext();
            } else {
                context = null;
            }
            LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0SaF
                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final int getVerticalSnapPreference() {
                    return -1;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
                public final PointF computeScrollVectorForPosition(int i2) {
                    return this.LIZ.computeScrollVectorForPosition(i2);
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    Integer numValueOf;
                    float f = InfiniSubtitleSceneV2.this.c;
                    if (displayMetrics != null) {
                        numValueOf = Integer.valueOf(displayMetrics.densityDpi);
                    } else {
                        numValueOf = null;
                    }
                    Intrinsics.checkNotNull(numValueOf);
                    return f / numValueOf.intValue();
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                    int i7 = i4 - i2;
                    FragmentActivity fragmentActivity = InfiniSubtitleSceneV2.this.r;
                    if (fragmentActivity == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity = null;
                    }
                    return i7 + ((int) UIUtils.dip2Px(fragmentActivity, 52.0f));
                }
            };
            linearSmoothScroller.setTargetPosition(i);
            startSmoothScroll(linearSmoothScroller);
        }
    }

    public final void LLJJL(int i, boolean z) {
        String str;
        if (C716170RwK.LIZ()) {
            getUiActions().LJJJJZ.invoke();
        }
        this.I = false;
        pause();
        View view = this.H0;
        if (view != null) {
            view.setVisibility(4);
        }
        InterfaceC717640Ryh interfaceC717640Ryh = this.a;
        C0S6A c0s6a = null;
        if (interfaceC717640Ryh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh = null;
        }
        final long jLLLLZLLIL = interfaceC717640Ryh.LLLLZLLIL();
        InterfaceC717640Ryh interfaceC717640Ryh2 = this.a;
        if (interfaceC717640Ryh2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh2 = null;
        }
        interfaceC717640Ryh2.LJIIL(false);
        C0S6C c0s6c = this.n;
        if (c0s6c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
            c0s6c = null;
        }
        ArrayList<UtteranceWithWords> arrayList = c0s6c.a;
        final ArrayList<UtteranceWithWords> arrayList2 = new ArrayList<>();
        final Ref.IntRef intRef = new Ref.IntRef();
        final ArrayList<UtteranceWithWords> arrayList3 = new ArrayList<>();
        final ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            UtteranceWithWords utteranceWithWords = arrayList.get(i2);
            Intrinsics.checkNotNullExpressionValue(utteranceWithWords, "get(...)");
            UtteranceWithWords utteranceWithWords2 = new UtteranceWithWords(utteranceWithWords);
            if (utteranceWithWords2.getText().length() > 0) {
                arrayList3.add(utteranceWithWords2);
                char[] charArray = utteranceWithWords2.getText().toCharArray();
                Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
                arrayList4.add(new String(charArray));
                if (i2 == i) {
                    intRef.element = arrayList3.size() - 1;
                }
            }
            arrayList2.add(utteranceWithWords2);
        }
        C0S6A c0s6a2 = this.o;
        if (c0s6a2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
            c0s6a2 = null;
        }
        int i3 = intRef.element;
        c0s6a2.getClass();
        c0s6a2.a = arrayList3;
        c0s6a2.b = arrayList2;
        c0s6a2.c = i3;
        c0s6a2.i.clear();
        c0s6a2.notifyDataSetChanged();
        RecyclerView recyclerView = this.B;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int i4 = intRef.element;
        FragmentActivity fragmentActivity = this.r;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        linearLayoutManager.scrollToPositionWithOffset(i4, (int) UIUtils.dip2Px(fragmentActivity, 100.0f));
        ViewGroup viewGroup = this.w;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleView");
            viewGroup = null;
        }
        ViewGroup viewGroup2 = this.w;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleView");
            viewGroup2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.zgo);
        ConstraintLayout constraintLayout = this.F;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditView");
            constraintLayout = null;
        }
        final C1FIL c1fil = new C1FIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, constraintLayout, viewGroup);
        ConstraintLayout constraintLayout2 = this.F;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditView");
            constraintLayout2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout2, R.id.b5b);
        this.G = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS18S0300000_17(this, arrayList4, c1fil, 4));
        ConstraintLayout constraintLayout3 = this.F;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditView");
            constraintLayout3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout3, R.id.zjx), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleSceneV2$enterEditView$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, InfiniSubtitleSceneV2$enterEditView$2.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(InfiniSubtitleSceneV2$enterEditView$2 infiniSubtitleSceneV2$enterEditView$2, View view2) {
                infiniSubtitleSceneV2$enterEditView$2.getClass();
                if (C716170RwK.LIZ()) {
                    infiniSubtitleSceneV2$enterEditView$2.a.getUiActions().LJJJLIIL.invoke();
                }
                infiniSubtitleSceneV2$enterEditView$2.a.LLLILZJ(arrayList4);
                infiniSubtitleSceneV2$enterEditView$2.a.LLLLJ(true);
                C0S6A c0s6a3 = infiniSubtitleSceneV2$enterEditView$2.a.o;
                String simpleName = null;
                if (c0s6a3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
                    c0s6a3 = null;
                }
                int iLLLLIL = c0s6a3.LLLLIL();
                C716190RwM c716190RwM = C716190RwM.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enterEditView hasEdit ");
                sb.append(infiniSubtitleSceneV2$enterEditView$2.a.I);
                c716190RwM.LIZ(StringBuilderCache.release(sb));
                InfiniSubtitleSceneV2 infiniSubtitleSceneV2 = infiniSubtitleSceneV2$enterEditView$2.a;
                if (infiniSubtitleSceneV2.I) {
                    C0S6A c0s6a4 = infiniSubtitleSceneV2.o;
                    if (c0s6a4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
                        c0s6a4 = null;
                    }
                    ArrayList<UtteranceWithWords> arrayList5 = c0s6a4.i;
                    ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList5, 10));
                    Iterator<UtteranceWithWords> it = arrayList5.iterator();
                    while (it.hasNext()) {
                        arrayList6.add(it.next().getStickerUUID());
                    }
                    int size2 = arrayList5.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        int iIndexOf = arrayList2.indexOf(arrayList5.get(i5));
                        if (iIndexOf >= 1) {
                            arrayList2.get(iIndexOf - 1).setEndTime(arrayList5.get(i5).getEndTime());
                        }
                        arrayList2.remove(arrayList5.get(i5));
                    }
                    int size3 = arrayList2.size() - 1;
                    while (size3 > 0) {
                        int i6 = size3 - 1;
                        UtteranceWithWords utteranceWithWords3 = arrayList2.get(i6);
                        Intrinsics.checkNotNullExpressionValue(utteranceWithWords3, "get(...)");
                        UtteranceWithWords utteranceWithWords4 = utteranceWithWords3;
                        UtteranceWithWords utteranceWithWords5 = arrayList2.get(size3);
                        Intrinsics.checkNotNullExpressionValue(utteranceWithWords5, "get(...)");
                        UtteranceWithWords utteranceWithWords6 = utteranceWithWords5;
                        if (utteranceWithWords4.getText().length() == 0 && utteranceWithWords6.getText().length() == 0) {
                            utteranceWithWords4.setEndTime(utteranceWithWords6.getEndTime());
                            arrayList2.remove(utteranceWithWords6);
                        }
                        size3 = i6;
                    }
                    int size4 = arrayList2.size() - 1;
                    Iterator<UtteranceWithWords> it2 = arrayList2.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        UtteranceWithWords next = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        UtteranceWithWords utteranceWithWords7 = next;
                        if (utteranceWithWords7.getStartTime() == 0) {
                            int endTime = utteranceWithWords7.getEndTime();
                            InterfaceC717640Ryh interfaceC717640Ryh3 = infiniSubtitleSceneV2$enterEditView$2.a.a;
                            if (interfaceC717640Ryh3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
                                interfaceC717640Ryh3 = null;
                            }
                            if (endTime == interfaceC717640Ryh3.duration()) {
                            }
                        }
                        if (utteranceWithWords7.getStartTime() <= iLLLLIL && iLLLLIL <= utteranceWithWords7.getEndTime()) {
                            size4 = arrayList2.indexOf(utteranceWithWords7);
                        }
                    }
                    C0S6C c0s6c2 = infiniSubtitleSceneV2$enterEditView$2.a.n;
                    if (c0s6c2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                        c0s6c2 = null;
                    }
                    c0s6c2.LLLLIL(size4);
                    C0S6C c0s6c3 = infiniSubtitleSceneV2$enterEditView$2.a.n;
                    if (c0s6c3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                        c0s6c3 = null;
                    }
                    c0s6c3.LLLLJI(arrayList2);
                    InfiniSubtitleSceneV2 infiniSubtitleSceneV22 = infiniSubtitleSceneV2$enterEditView$2.a;
                    ArrayList<UtteranceWithWords> arrayList7 = arrayList2;
                    HandlerC285110Azi handlerC285110Azi = infiniSubtitleSceneV22.x;
                    if (handlerC285110Azi == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
                        handlerC285110Azi = null;
                    }
                    QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
                    ArrayList arrayList8 = new ArrayList();
                    Iterator<UtteranceWithWords> it3 = arrayList7.iterator();
                    while (it3.hasNext()) {
                        UtteranceWithWords next2 = it3.next();
                        if (next2.getText().length() > 0) {
                            arrayList8.add(next2);
                        }
                    }
                    List<UtteranceWithWords> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList8, new AComparatorS66S0000000_12(20));
                    infiniSubtitleSceneV22.LLLJIL(listSortedWith);
                    infiniSubtitleSceneV22.getUiActions().LJJJJLI.invoke(listSortedWith, arrayList6);
                    infiniSubtitleSceneV22.pause();
                    infiniSubtitleSceneV22.showLoading(false);
                    infiniSubtitleSceneV22.LLLJL();
                    if (infiniSubtitleSceneV22.v) {
                        infiniSubtitleSceneV22.v = false;
                        infiniSubtitleSceneV22.getUiActions().LJJJ.invoke(Boolean.TRUE);
                    }
                    infiniSubtitleSceneV22.getUiActions().LJIJI.invoke();
                }
                infiniSubtitleSceneV2$enterEditView$2.a.getUiActions().LJJIJIIJIL.invoke(Boolean.valueOf(infiniSubtitleSceneV2$enterEditView$2.a.I));
                infiniSubtitleSceneV2$enterEditView$2.a.LLJLIL(c1fil, (int) jLLLLZLLIL);
                if (C716170RwK.LIZ()) {
                    C1395270mIs.LIZJ(200L, new ALambdaS848S0100000_17(infiniSubtitleSceneV2$enterEditView$2.a, 780));
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(infiniSubtitleSceneV2$enterEditView$2.toString());
                        sb2.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.advance.InfiniSubtitleSceneV2$enterEditView$2", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_advance_InfiniSubtitleSceneV2$enterEditView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        FragmentActivity fragmentActivity2 = this.r;
        if (fragmentActivity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity2 = null;
        }
        C1363400lTT c1363400lTTLIZ = C0S3X.LIZ(fragmentActivity2);
        this.h = c1363400lTTLIZ;
        c1363400lTTLIZ.LIZIZ(new InterfaceC1363420lTV() { // from class: X.0S32
            @Override // X.InterfaceC1363420lTV
            public final void keyBoardModify(int i5) {
            }

            @Override // X.InterfaceC1363420lTV
            public final void keyBoardHide(int i5) {
                InfiniSubtitleSceneV2 infiniSubtitleSceneV2 = this.a;
                if (infiniSubtitleSceneV2.H != null) {
                    RecyclerView recyclerView2 = infiniSubtitleSceneV2.B;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
                        recyclerView2 = null;
                    }
                    C05UD c05ud = this.a.H;
                    Intrinsics.checkNotNull(c05ud);
                    recyclerView2.removeItemDecoration(c05ud);
                    this.a.H = null;
                }
                this.a.V0 = false;
            }

            @Override // X.InterfaceC1363420lTV
            public final void keyBoardShow(int i5) {
                InfiniSubtitleSceneV2 infiniSubtitleSceneV2 = this.a;
                if (infiniSubtitleSceneV2.H == null) {
                    infiniSubtitleSceneV2.H = new C05UD(0, i5);
                    RecyclerView recyclerView2 = this.a.B;
                    FragmentActivity fragmentActivity3 = null;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
                        recyclerView2 = null;
                    }
                    C05UD c05ud = this.a.H;
                    Intrinsics.checkNotNull(c05ud);
                    recyclerView2.addItemDecoration(c05ud);
                    RecyclerView recyclerView3 = this.a.B;
                    if (recyclerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
                        recyclerView3 = null;
                    }
                    RecyclerView.LayoutManager layoutManager2 = recyclerView3.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) layoutManager2;
                    C0S6A c0s6a3 = this.a.o;
                    if (c0s6a3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
                        c0s6a3 = null;
                    }
                    int i6 = c0s6a3.c;
                    FragmentActivity fragmentActivity4 = this.a.r;
                    if (fragmentActivity4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    } else {
                        fragmentActivity3 = fragmentActivity4;
                    }
                    linearLayoutManager2.scrollToPositionWithOffset(i6, (int) UIUtils.dip2Px(fragmentActivity3, 100.0f));
                }
                this.a.V0 = true;
            }
        });
        c1fil.LJFF(new C696830REw() { // from class: X.0Rzk
            @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZLLL(float f, int i5, int i6) {
            }

            @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZIZ() {
                ViewGroup viewGroup3 = this.LIZ.w;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSubtitleView");
                    viewGroup3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.zgo).setVisibility(0);
            }

            @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
            public final void onShowEnd() {
                UtteranceWithWords utteranceWithWords3;
                InputMethodManager inputMethodManager = this.LIZ.z;
                InterfaceC717640Ryh interfaceC717640Ryh3 = null;
                if (inputMethodManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mIMManager");
                    inputMethodManager = null;
                }
                inputMethodManager.toggleSoftInput(0, 2);
                this.LIZ.getUiActions().LJIIJ.invoke(Float.valueOf(0.0f));
                if (C716170RwK.LIZ() && (utteranceWithWords3 = (UtteranceWithWords) CollectionsKt___CollectionsKt.getOrNull(arrayList3, intRef.element)) != null) {
                    InfiniSubtitleSceneV2 infiniSubtitleSceneV2 = this.LIZ;
                    InterfaceC717640Ryh interfaceC717640Ryh4 = infiniSubtitleSceneV2.a;
                    if (interfaceC717640Ryh4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
                        interfaceC717640Ryh4 = null;
                    }
                    if (interfaceC717640Ryh4.LLLLZLLIL() >= utteranceWithWords3.getStartTime()) {
                        InterfaceC717640Ryh interfaceC717640Ryh5 = infiniSubtitleSceneV2.a;
                        if (interfaceC717640Ryh5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
                            interfaceC717640Ryh5 = null;
                        }
                        if (interfaceC717640Ryh5.LLLLZLLIL() <= utteranceWithWords3.getEndTime()) {
                            return;
                        }
                    }
                    InterfaceC717640Ryh interfaceC717640Ryh6 = infiniSubtitleSceneV2.a;
                    if (interfaceC717640Ryh6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
                    } else {
                        interfaceC717640Ryh3 = interfaceC717640Ryh6;
                    }
                    C715290Ruu c715290RuuLIZLLL = C715290Ruu.LIZLLL(utteranceWithWords3.getStartTime() + 30);
                    Intrinsics.checkNotNullExpressionValue(c715290RuuLIZLLL, "unskippableSeekTo(...)");
                    interfaceC717640Ryh3.LIZIZ(c715290RuuLIZLLL);
                }
            }
        }, -1);
        if (z) {
            str = "click_preview";
        } else {
            str = "click_subtitle";
        }
        C0S6A c0s6a3 = this.o;
        if (c0s6a3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
        } else {
            c0s6a = c0s6a3;
        }
        c0s6a.getClass();
        c0s6a.l = str;
        getUiActions().LJJIJIL.invoke(str);
    }

    public final void LLJLIL(final C1FIL c1fil, int i) {
        InterfaceC717640Ryh interfaceC717640Ryh = this.a;
        ConstraintLayout constraintLayout = null;
        if (interfaceC717640Ryh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh = null;
        }
        InterfaceC717640Ryh interfaceC717640Ryh2 = this.a;
        if (interfaceC717640Ryh2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh2 = null;
        }
        interfaceC717640Ryh.LIZ(0L, interfaceC717640Ryh2.duration() * 1000);
        InterfaceC717640Ryh interfaceC717640Ryh3 = this.a;
        if (interfaceC717640Ryh3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh3 = null;
        }
        C715290Ruu c715290RuuLIZLLL = C715290Ruu.LIZLLL(i + 30);
        Intrinsics.checkNotNullExpressionValue(c715290RuuLIZLLL, "unskippableSeekTo(...)");
        interfaceC717640Ryh3.LIZIZ(c715290RuuLIZLLL);
        if (!getUiActions().LJJJLZIJ.invoke().booleanValue()) {
            LLJJIJIIJIL();
            if (LLLIIIIL().getAdapter() != null) {
                C0S6C c0s6c = this.n;
                if (c0s6c == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                    c0s6c = null;
                }
                ArrayList<UtteranceWithWords> arrayList = c0s6c.a;
                int size = arrayList.size() - 1;
                Iterator<UtteranceWithWords> it = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    UtteranceWithWords next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    UtteranceWithWords utteranceWithWords = next;
                    if (utteranceWithWords.getStartTime() == 0) {
                        int endTime = utteranceWithWords.getEndTime();
                        InterfaceC717640Ryh interfaceC717640Ryh4 = this.a;
                        if (interfaceC717640Ryh4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
                            interfaceC717640Ryh4 = null;
                        }
                        if (endTime == interfaceC717640Ryh4.duration()) {
                        }
                    }
                    if (utteranceWithWords.getStartTime() <= i && i <= utteranceWithWords.getEndTime()) {
                        size = arrayList.indexOf(utteranceWithWords);
                    }
                }
                if (size >= 0) {
                    C0S6C c0s6c2 = this.n;
                    if (c0s6c2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                        c0s6c2 = null;
                    }
                    if (!TextUtils.isEmpty(c0s6c2.a.get(size).getText()) || size == 0) {
                        HighLightLayoutManager highLightLayoutManager = this.f13506m;
                        if (highLightLayoutManager == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
                            highLightLayoutManager = null;
                        }
                        FragmentActivity fragmentActivity = this.r;
                        if (fragmentActivity == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                            fragmentActivity = null;
                        }
                        highLightLayoutManager.scrollToPositionWithOffset(size, (int) UIUtils.dip2Px(fragmentActivity, 52.0f));
                        C0S6C c0s6c3 = this.n;
                        if (c0s6c3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                            c0s6c3 = null;
                        }
                        c0s6c3.LLLLIL(size);
                    }
                }
            }
        }
        getUiActions().LJIIJJI.invoke();
        if (this.V0) {
            C1363400lTT c1363400lTT = this.h;
            if (c1363400lTT == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keyBoardListener");
                c1363400lTT = null;
            }
            c1363400lTT.LIZIZ(new InterfaceC1363420lTV() { // from class: X.0S3L
                @Override // X.InterfaceC1363420lTV
                public final void keyBoardModify(int i2) {
                }

                @Override // X.InterfaceC1363420lTV
                public final void keyBoardShow(int i2) {
                }

                @Override // X.InterfaceC1363420lTV
                public final void keyBoardHide(int i2) {
                    C1FIL c1fil2 = c1fil;
                    final InfiniSubtitleSceneV2 infiniSubtitleSceneV2 = this;
                    c1fil2.endTransition(new C696830REw() { // from class: X.0S38
                        @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
                        public final void LIZJ() {
                        }

                        @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
                        public final void LIZ() {
                            C1363400lTT c1363400lTT2 = infiniSubtitleSceneV2.h;
                            if (c1363400lTT2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("keyBoardListener");
                                c1363400lTT2 = null;
                            }
                            c1363400lTT2.LIZ();
                            InfiniSubtitleSceneV2 infiniSubtitleSceneV22 = infiniSubtitleSceneV2;
                            if (infiniSubtitleSceneV22.H != null) {
                                RecyclerView recyclerView = infiniSubtitleSceneV22.B;
                                if (recyclerView == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
                                    recyclerView = null;
                                }
                                C05UD c05ud = infiniSubtitleSceneV2.H;
                                Intrinsics.checkNotNull(c05ud);
                                recyclerView.removeItemDecoration(c05ud);
                                infiniSubtitleSceneV2.H = null;
                            }
                        }
                    });
                    this.V0 = false;
                }
            });
            FragmentActivity fragmentActivity2 = this.r;
            if (fragmentActivity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity2 = null;
            }
            fragmentActivity2.getCurrentFocus();
            if (this.F == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditView");
            }
            InputMethodManager inputMethodManager = this.z;
            if (inputMethodManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIMManager");
                inputMethodManager = null;
            }
            ConstraintLayout constraintLayout2 = this.F;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditView");
            } else {
                constraintLayout = constraintLayout2;
            }
            inputMethodManager.hideSoftInputFromWindow(constraintLayout.getWindowToken(), 2);
            return;
        }
        c1fil.endTransition(new C696830REw() { // from class: X.0S34
            @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZJ() {
            }

            @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZ() {
                C1363400lTT c1363400lTT2 = this.LIZ.h;
                if (c1363400lTT2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keyBoardListener");
                    c1363400lTT2 = null;
                }
                c1363400lTT2.LIZ();
                InfiniSubtitleSceneV2 infiniSubtitleSceneV2 = this.LIZ;
                if (infiniSubtitleSceneV2.H != null) {
                    RecyclerView recyclerView = infiniSubtitleSceneV2.B;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
                        recyclerView = null;
                    }
                    C05UD c05ud = this.LIZ.H;
                    Intrinsics.checkNotNull(c05ud);
                    recyclerView.removeItemDecoration(c05ud);
                    this.LIZ.H = null;
                }
            }
        });
    }

    public final void LLLLLJLJLL(final Function0 function0, final boolean z) throws Resources.NotFoundException {
        InfoStickerModel infoStickerModel = null;
        if (!z) {
            FrameLayout frameLayoutLLJZIJLIL = LLJZIJLIL();
            View view = this.j;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditTypeView");
                view = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayoutLLJZIJLIL, view);
            View view2 = this.H0;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        FrameLayout frameLayoutLLJZIJLIL2 = LLJZIJLIL();
        FragmentActivity fragmentActivity = this.r;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        int iDip2Px = (int) UIUtils.dip2Px(fragmentActivity, 308);
        ViewGroup viewGroup = this.w;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleView");
            viewGroup = null;
        }
        C0SVS.LIZIZ(frameLayoutLLJZIJLIL2, z, iDip2Px, viewGroup, new Consumer() { // from class: X.0KJq
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                Function0<Unit> function02;
                if (!z && (function02 = function0) != null) {
                    function02.invoke();
                }
            }
        });
        if (z) {
            SubtitleMobExtKt.LIZIZ = "origin";
            SubtitleMobExtKt.LIZ = System.currentTimeMillis();
            ((ArrayList) SubtitleMobExtKt.LJFF).clear();
            SubtitleMobExtKt.LJ = 0;
            FrameLayout frameLayoutLLJZIJLIL3 = LLJZIJLIL();
            View view3 = this.k;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRetryView");
                view3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayoutLLJZIJLIL3, view3);
            FrameLayout frameLayoutLLJZIJLIL4 = LLJZIJLIL();
            View view4 = this.l;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mExitView");
                view4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayoutLLJZIJLIL4, view4);
            this.c = 0.004f;
            this.I = false;
            pause();
            C0S3T c0s3t = this.b;
            if (c0s3t == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitleDataApi");
                c0s3t = null;
            }
            this.p = c0s3t.LJJIIZI();
            C0S3T c0s3t2 = this.b;
            if (c0s3t2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitleDataApi");
                c0s3t2 = null;
            }
            this.q = c0s3t2.LIZ();
            boolean zBooleanValue = ((C719170S2u) getUiActions()).LJII.invoke().booleanValue();
            int i = R.drawable.__res_0x7f084127;
            if (zBooleanValue && !((C719170S2u) getUiActions()).LJJJLZIJ.invoke().booleanValue() && !((C719170S2u) getUiActions()).LJJJLL.invoke().booleanValue()) {
                if (!((C719170S2u) getUiActions()).LJIIIZ.invoke().booleanValue()) {
                    ArrayList arrayList = new ArrayList();
                    InfoStickerModel infoStickerModel2 = this.p;
                    if (infoStickerModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                    } else {
                        infoStickerModel = infoStickerModel2;
                    }
                    ConcurrentHashMap<String, StickerItemModel> concurrentHashMap = C716340Rwb.LIZIZ;
                    C0S4V.LIZ(infoStickerModel, concurrentHashMap);
                    Set<Map.Entry<String, StickerItemModel>> setEntrySet = concurrentHashMap.entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                    Iterator<T> it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (((StickerItemModel) entry.getValue()).isSubtitle()) {
                            Object value = entry.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                            arrayList.add(new UtteranceWithWords((StickerItemModel) value));
                        }
                    }
                    if (arrayList.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS66S0000000_12(21));
                    }
                    LLLJIL(arrayList);
                    CheckBox checkBoxLLLIILIL = LLLIILIL();
                    Resources resources = getResources();
                    if (!((C719170S2u) getUiActions()).LJIILJJIL.invoke().booleanValue()) {
                        i = R.drawable.__res_0x7f083471;
                    }
                    Drawable drawable = resources.getDrawable(i);
                    Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                    Bitmap bitmap = DrawableKt.toBitmap(drawable, C719500S4b.LIZ(16), C719500S4b.LIZ(16), null);
                    Resources resources2 = getResources();
                    Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                    checkBoxLLLIILIL.setButtonDrawable(new BitmapDrawable(resources2, bitmap));
                    if (((C719170S2u) getUiActions()).LJIILJJIL.invoke().booleanValue()) {
                        LLLIILIL().setChecked(true);
                    }
                    LLJJJIL(((C719170S2u) getUiActions()).LJIILLIIL.invoke().booleanValue());
                    showLoading(false);
                    LLJJIJIIJIL();
                    ((C719170S2u) getUiActions()).LJJJI.invoke();
                    LLLLLIL();
                } else {
                    LLLLIILLL(false);
                    showLoading(true);
                    this.D.clear();
                    LLL().setVisibility(0);
                    LLLLLLLLL();
                    this.u = true;
                    ((C719170S2u) getUiActions()).LJIJJLI.invoke();
                    SubtitleExtentionsKt.LIZ = "";
                    if (LLLIILIL().isChecked()) {
                        LLLIILIL().setChecked(false);
                    } else {
                        ((C719170S2u) getUiActions()).LIZLLL.invoke(Boolean.FALSE);
                    }
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                InfoStickerModel infoStickerModel3 = this.p;
                if (infoStickerModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                } else {
                    infoStickerModel = infoStickerModel3;
                }
                ConcurrentHashMap<String, StickerItemModel> concurrentHashMap2 = C716340Rwb.LIZIZ;
                C0S4V.LIZ(infoStickerModel, concurrentHashMap2);
                Set<Map.Entry<String, StickerItemModel>> setEntrySet2 = concurrentHashMap2.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
                Iterator<T> it2 = setEntrySet2.iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    if (((StickerItemModel) entry2.getValue()).isSubtitle()) {
                        Object value2 = entry2.getValue();
                        Intrinsics.checkNotNullExpressionValue(value2, "<get-value>(...)");
                        arrayList2.add(new UtteranceWithWords((StickerItemModel) value2));
                    }
                }
                if (arrayList2.size() > 1) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new AComparatorS66S0000000_12(22));
                }
                LLLJIL(arrayList2);
                CheckBox checkBoxLLLIILIL2 = LLLIILIL();
                Resources resources3 = getResources();
                if (!((C719170S2u) getUiActions()).LJIILJJIL.invoke().booleanValue()) {
                    i = R.drawable.__res_0x7f083471;
                }
                Drawable drawable2 = resources3.getDrawable(i);
                Intrinsics.checkNotNullExpressionValue(drawable2, "getDrawable(...)");
                Bitmap bitmap2 = DrawableKt.toBitmap(drawable2, C719500S4b.LIZ(16), C719500S4b.LIZ(16), null);
                Resources resources4 = getResources();
                Intrinsics.checkNotNullExpressionValue(resources4, "getResources(...)");
                checkBoxLLLIILIL2.setButtonDrawable(new BitmapDrawable(resources4, bitmap2));
                if (((C719170S2u) getUiActions()).LJIILJJIL.invoke().booleanValue()) {
                    LLLIILIL().setChecked(true);
                }
                LLJJJIL(((C719170S2u) getUiActions()).LJIILLIIL.invoke().booleanValue());
                showLoading(false);
                if (!((C719170S2u) getUiActions()).LJJJLZIJ.invoke().booleanValue()) {
                    LLJJIJIIJIL();
                }
                ((C719170S2u) getUiActions()).LJJJI.invoke();
                if (((C719170S2u) getUiActions()).LJJJZ.invoke().booleanValue()) {
                    LLLLLIL();
                }
            }
            LLLLJ(true);
        } else {
            View view5 = this.H0;
            if (view5 != null) {
                view5.setVisibility(8);
            }
        }
        C716190RwM c716190RwM = C716190RwM.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showSubtitle :");
        sb.append(z);
        sb.append(" mModel:");
        c716190RwM.LIZIZ("subtitle", StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2de3, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
