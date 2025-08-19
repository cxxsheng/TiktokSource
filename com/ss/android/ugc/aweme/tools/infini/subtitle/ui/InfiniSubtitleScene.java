package com.ss.android.ugc.aweme.tools.infini.subtitle.ui;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C05UC;
import X.C0H1V;
import X.C0H1W;
import X.C0S1S;
import X.C0S35;
import X.C0S3T;
import X.C0S3X;
import X.C0S4V;
import X.C0S6A;
import X.C0S6C;
import X.C0SVS;
import X.C0T36;
import X.C1363400lTT;
import X.C1395270mIs;
import X.C1473905j4;
import X.C1776250wDM;
import X.C1DRD;
import X.C1FIL;
import X.C1G59;
import X.C620802Nn;
import X.C696830REw;
import X.C715290Ruu;
import X.C716340Rwb;
import X.C719150S2s;
import X.C719170S2u;
import X.C719250S3c;
import X.C719500S4b;
import X.C738830Srm;
import X.HandlerC285110Azi;
import X.InterfaceC1363420lTV;
import X.InterfaceC717640Ryh;
import X.RunnableC719180S2v;
import X.RunnableC719190S2w;
import Y.ACListenerS0S1203000_2;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS18S0300000_17;
import Y.ACListenerS2S0300100_17;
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
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleScene;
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
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS1004S0100000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class InfiniSubtitleScene extends UIScene<C719250S3c, C719170S2u> {
    public static final /* synthetic */ int V0 = 0;
    public RecyclerView A;
    public RunnableC719180S2v B;
    public InfiniSubtitleScene$startNetWatch$1 D;
    public LinearLayout E;
    public View F;
    public C05UC G;
    public boolean H;
    public View H0;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public ViewGroup f13494J;
    public FrameLayout K;
    public View L;
    public Animator L0;
    public View M;
    public LinearLayout N;

    /* renamed from: O, reason: collision with root package name */
    public DmtStatusView f13495O;
    public LinearLayout P;
    public boolean P0;
    public StyleRecyclerView Q;
    public View R;
    public View S;
    public View T;
    public TextView U;
    public TextView V;
    public View W;

    /* renamed from: X, reason: collision with root package name */
    public CheckBox f13496X;

    /* renamed from: Y, reason: collision with root package name */
    public View f13497Y;
    public View Z;
    public InterfaceC717640Ryh a;
    public C0S3T b;
    public C0S35 d;
    public RunnableC719190S2w e;
    public C719150S2s f;
    public SubtitleEditTypeLayout g;
    public C1363400lTT h;
    public SubtitleTextView i;
    public View j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public HighLightLayoutManager f13498m;
    public C0S6C n;
    public C0S6A o;
    public InfoStickerModel p;
    public InfoStickerModel q;
    public FragmentActivity r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13499t;
    public boolean u;
    public ViewGroup v;
    public HandlerC285110Azi w;
    public HandlerC285110Azi x;
    public InputMethodManager y;
    public SubtitleStyleViewModel z;
    public float c = 0.004f;
    public final ArrayList<UtteranceWithWords> C = new ArrayList<>();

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
        View view = this.W;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mEdit");
        return null;
    }

    public final LinearLayout LLLFF() {
        LinearLayout linearLayout = this.N;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mLoadingArea");
        return null;
    }

    public final DmtStatusView LLLII() {
        DmtStatusView dmtStatusView = this.f13495O;
        if (dmtStatusView != null) {
            return dmtStatusView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mLoadingStatusView");
        return null;
    }

    public final StyleRecyclerView LLLIIIIL() {
        StyleRecyclerView styleRecyclerView = this.Q;
        if (styleRecyclerView != null) {
            return styleRecyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        return null;
    }

    public final View LLLIIL() {
        View view = this.M;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mSaveView");
        return null;
    }

    public final LinearLayout LLLIILIL() {
        LinearLayout linearLayout = this.P;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleLayout");
        return null;
    }

    public final CheckBox LLLILZ() {
        CheckBox checkBox = this.f13496X;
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
        View view = this.Z;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void LLLLIILL() {
        this.B = null;
        HandlerC285110Azi handlerC285110Azi = this.w;
        if (handlerC285110Azi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
            handlerC285110Azi = null;
        }
        QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0H1W, com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleScene$startNetWatch$1] */
    public final void LLLLLILLIL() {
        if (this.D != null) {
            return;
        }
        FragmentActivity fragmentActivity = this.r;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        C0H1V.LIZJ(fragmentActivity);
        ?? r0 = new C0H1W() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleScene$startNetWatch$1
            @Override // X.C0H1W
            public final void LIZIZ() {
            }

            @Override // X.C0H1W
            public final void LIZ() {
                C620802Nn.LIZ(new ALambdaS848S0100000_17(this.LIZ, 749));
            }
        };
        this.D = r0;
        C0H1V.LIZLLL(r0);
    }

    public final void pause() {
        InterfaceC717640Ryh interfaceC717640Ryh = this.a;
        if (interfaceC717640Ryh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh = null;
        }
        interfaceC717640Ryh.pause();
        View view = this.Z;
        if (view != null) {
            view.setVisibility(0);
        }
        LLLLIILL();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0S2v] */
    public final void LLJJIJIIJIL() {
        if (LLLIIIIL().getAdapter() != null) {
            this.B = new Runnable() { // from class: X.0S2v
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InfiniSubtitleScene infiniSubtitleScene;
                    int iLLJLLIL;
                    HandlerC285110Azi handlerC285110Azi = null;
                    if (this.a.LLLIIIIL().getAdapter() != null && (iLLJLLIL = (infiniSubtitleScene = this.a).LLJLLIL()) >= 0) {
                        C0S6C c0s6c = infiniSubtitleScene.n;
                        if (c0s6c == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                            c0s6c = null;
                        }
                        if (c0s6c.c != iLLJLLIL) {
                            if (iLLJLLIL == 0) {
                                infiniSubtitleScene.c = 0.004f;
                            } else {
                                infiniSubtitleScene.c = 400.0f;
                            }
                            C0S6C c0s6c2 = infiniSubtitleScene.n;
                            if (c0s6c2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                                c0s6c2 = null;
                            }
                            if (!TextUtils.isEmpty(c0s6c2.a.get(iLLJLLIL).getText()) || iLLJLLIL == 0) {
                                InfiniSubtitleScene.HighLightLayoutManager highLightLayoutManager = infiniSubtitleScene.f13498m;
                                if (highLightLayoutManager == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
                                    highLightLayoutManager = null;
                                }
                                highLightLayoutManager.smoothScrollToPosition(infiniSubtitleScene.LLLIIIIL(), new RecyclerView.State(), iLLJLLIL);
                                C0S6C c0s6c3 = infiniSubtitleScene.n;
                                if (c0s6c3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                                    c0s6c3 = null;
                                }
                                c0s6c3.LLLLIL(iLLJLLIL);
                            }
                        }
                    }
                    C1G59.LIZLLL(C1776250wDM.LIZIZ, "subtitle", "SeekSyncRunnable.run");
                    HandlerC285110Azi handlerC285110Azi2 = this.a.w;
                    if (handlerC285110Azi2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
                    } else {
                        handlerC285110Azi = handlerC285110Azi2;
                    }
                    handlerC285110Azi.postDelayed(this, 500L);
                }
            };
            HandlerC285110Azi handlerC285110Azi = this.w;
            if (handlerC285110Azi == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
                handlerC285110Azi = null;
            }
            RunnableC719180S2v runnableC719180S2v = this.B;
            Intrinsics.checkNotNull(runnableC719180S2v);
            handlerC285110Azi.post(runnableC719180S2v);
        }
    }

    public final void LLLILZLLLI() {
        HandlerC285110Azi handlerC285110Azi = this.w;
        if (handlerC285110Azi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
            handlerC285110Azi = null;
        }
        QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
        Animator animator = this.L0;
        if (animator != null) {
            animator.cancel();
        }
        this.d = null;
        HandlerC285110Azi handlerC285110Azi2 = this.x;
        if (handlerC285110Azi2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
            handlerC285110Azi2 = null;
        }
        QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi2, null);
        LLLII().reset();
        LLLFF().setVisibility(8);
    }

    public final void cancel() {
        LLLLIL(false);
        LLLLIILL();
        Animator animator = this.L0;
        if (animator != null) {
            animator.cancel();
        }
        this.d = null;
        HandlerC285110Azi handlerC285110Azi = this.x;
        if (handlerC285110Azi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
            handlerC285110Azi = null;
        }
        QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
        getUiActions().LIZIZ.invoke();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        LLLLIILL();
        Animator animator = this.L0;
        if (animator != null) {
            animator.cancel();
        }
        this.d = null;
        HandlerC285110Azi handlerC285110Azi = this.x;
        if (handlerC285110Azi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
            handlerC285110Azi = null;
        }
        QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
        if (this.D != null) {
            FragmentActivity fragmentActivity = this.r;
            if (fragmentActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity = null;
            }
            C0H1V.LJFF(fragmentActivity);
            C0H1V.LJ(this.D);
            this.D = null;
        }
        View view = this.Z;
        if (view != null) {
            view.setVisibility(8);
        }
        SubtitleExtentionsKt.LIZ();
        LLLIIIIL().stopScroll();
        LLLLIL(false);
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
        long j = this.I;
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
        this.I = interfaceC717640Ryh3.LLLLZLLIL();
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
            long j2 = this.I;
            if (startTime <= j2 && j2 <= utteranceWithWords.getEndTime()) {
                return arrayList.indexOf(utteranceWithWords);
            }
        }
        return arrayList.size() - 1;
    }

    public final void LLLL() {
        ArrayList arrayList = new ArrayList();
        InfoStickerModel infoStickerModel = this.q;
        InfoStickerModel infoStickerModel2 = null;
        if (infoStickerModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
            infoStickerModel = null;
        }
        if (infoStickerModel.stickers != null) {
            InfoStickerModel infoStickerModel3 = this.q;
            if (infoStickerModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
                infoStickerModel3 = null;
            }
            for (StickerItemModel stickerItemModel : infoStickerModel3.stickers) {
                if (stickerItemModel.isSubtitle()) {
                    Intrinsics.checkNotNull(stickerItemModel);
                    arrayList.add(new UtteranceWithWords(stickerItemModel));
                }
            }
        }
        getUiActions().LJJ.invoke();
        if (!arrayList.isEmpty()) {
            getUiActions().LJJII.invoke(arrayList, Float.valueOf(1.0f), Float.valueOf(-1.0f));
        }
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
        infoStickerModel4.mAlign = infoStickerModel5.mAlign;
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
        infoStickerModel6.mBgMode = infoStickerModel7.mBgMode;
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
        infoStickerModel8.mColor = infoStickerModel9.mColor;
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
        infoStickerModel10.mFontType = infoStickerModel11.mFontType;
        InfoStickerModel infoStickerModel12 = this.p;
        if (infoStickerModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel12 = null;
        }
        InfoStickerModel infoStickerModel13 = this.q;
        if (infoStickerModel13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
            infoStickerModel13 = null;
        }
        infoStickerModel12.mFontPath = infoStickerModel13.mFontPath;
        InfoStickerModel infoStickerModel14 = this.p;
        if (infoStickerModel14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
            infoStickerModel14 = null;
        }
        InfoStickerModel infoStickerModel15 = this.q;
        if (infoStickerModel15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
        } else {
            infoStickerModel2 = infoStickerModel15;
        }
        infoStickerModel14.mFontId = infoStickerModel2.mFontId;
        getUiActions().LJIJJ.invoke();
    }

    public final void LLLLIILLL() {
        this.C.clear();
        getUiActions().LJJ.invoke();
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

    public final void LLLLIL(boolean z) {
        int i;
        View view = this.H0;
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
            LLLILZ().setEnabled(z);
            if (z) {
                LLLILZ().setVisibility(0);
                LLLILZ().setTextColor(-1);
                return;
            } else {
                LLLILZ().setVisibility(8);
                LLLILZ().setChecked(false);
                LLLILZ().setTextColor(-7829368);
                return;
            }
        }
        LLLILZ().setChecked(false);
        LLLILZ().setTextColor(-7829368);
    }

    public final void LLLILZJ(ArrayList<String> arrayList) {
        this.H = false;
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
                        this.H = true;
                        return;
                    }
                }
                return;
            }
        }
        this.H = true;
    }

    public final void LLLLJ(Function0<Unit> function0) {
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.zfu), new ACListenerS30S0200000_17(c1fil, this, 15));
        View view4 = this.k;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRetryView");
        } else {
            view2 = view4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.bl9), new ACListenerS18S0300000_17(c1fil, this, function0, 3));
        c1fil.LJFF(new C696830REw(), -1);
    }

    public final void LLJJJ(int i) {
        C1363400lTT c1363400lTT = this.h;
        C0S6C c0s6c = null;
        if (c1363400lTT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keyBoardListener");
            c1363400lTT = null;
        }
        c1363400lTT.LIZ();
        InterfaceC717640Ryh interfaceC717640Ryh = this.a;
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
        C715290Ruu c715290RuuLIZLLL = C715290Ruu.LIZLLL(i);
        Intrinsics.checkNotNullExpressionValue(c715290RuuLIZLLL, "unskippableSeekTo(...)");
        interfaceC717640Ryh3.LIZIZ(c715290RuuLIZLLL);
        LLLJL();
        LLJJIJIIJIL();
        if (LLLIIIIL().getAdapter() != null) {
            C0S6C c0s6c2 = this.n;
            if (c0s6c2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                c0s6c2 = null;
            }
            ArrayList<UtteranceWithWords> arrayList = c0s6c2.a;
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
                C0S6C c0s6c3 = this.n;
                if (c0s6c3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                    c0s6c3 = null;
                }
                if (!TextUtils.isEmpty(c0s6c3.a.get(size).getText()) || size == 0) {
                    HighLightLayoutManager highLightLayoutManager = this.f13498m;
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
                    C0S6C c0s6c4 = this.n;
                    if (c0s6c4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                    } else {
                        c0s6c = c0s6c4;
                    }
                    c0s6c.LLLLIL(size);
                }
            }
        }
    }

    public final void LLLIZZ(C1FIL c1fil) {
        SubtitleStyleViewModel subtitleStyleViewModel = this.z;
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
        SubtitleStyleViewModel subtitleStyleViewModel2 = this.z;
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
        SubtitleStyleViewModel subtitleStyleViewModel3 = this.z;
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
        SubtitleStyleViewModel subtitleStyleViewModel4 = this.z;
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
        c1fil.endTransition(new C696830REw() { // from class: X.0S3e
            @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZ() {
                this.LIZ.LLJLLL().setVisibility(0);
                this.LIZ.LLLIIL().setVisibility(0);
            }

            @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZJ() {
                this.LIZ.LLLIILIL().setVisibility(0);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
                duration.setInterpolator(new EaseOutInterpolator());
                duration.addUpdateListener(new AUListenerS202S0100000_17(this.LIZ, 8));
                duration.start();
            }
        });
        Function0<Unit> function0 = getUiActions().LJIILIIL;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0S35] */
    public final void showLoading(boolean z) {
        View view = null;
        if (z) {
            this.d = new Runnable() { // from class: X.0S35
                public CallbackRunnable _d_p;
                public int a;
                public final int[] b = {R.string.__res_0x7f11075a, R.string.__res_0x7f110758, R.string.__res_0x7f110759};

                @Override // java.lang.Runnable
                public final void run() {
                    TextView textView = this.c.V;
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
                    HandlerC285110Azi handlerC285110Azi2 = this.c.x;
                    if (handlerC285110Azi2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
                    } else {
                        handlerC285110Azi = handlerC285110Azi2;
                    }
                    handlerC285110Azi.postDelayed(this, 5000L);
                }
            };
            HandlerC285110Azi handlerC285110Azi = this.x;
            if (handlerC285110Azi == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
                handlerC285110Azi = null;
            }
            C0S35 c0s35 = this.d;
            Intrinsics.checkNotNull(c0s35);
            handlerC285110Azi.post(c0s35);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(15400L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS209S0200000_2(valueAnimatorOfFloat, this, 15));
            this.L0 = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
            LLLFF().setVisibility(0);
            LLLIILIL().setVisibility(8);
            LLLIIL().setVisibility(4);
            LLJLLL().setVisibility(4);
            this.f13499t = true;
            LLLII().reset();
            LLLII().showLoading();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLLFF(), R.id.cancel_btn), new ACListenerS40S0100000_2(this, 4290));
        } else {
            LLLIIL().setVisibility(0);
            LLJLLL().setVisibility(0);
            if (this.f13499t) {
                getUiActions().LJJJI.invoke();
                this.f13499t = false;
            }
            Animator animator = this.L0;
            if (animator != null) {
                animator.cancel();
            }
            this.d = null;
            HandlerC285110Azi handlerC285110Azi2 = this.x;
            if (handlerC285110Azi2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
                handlerC285110Azi2 = null;
            }
            QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi2, null);
            LLLII().reset();
            LLLFF().setVisibility(8);
            LLLIILIL().setVisibility(0);
            LLLIILIL().setAlpha(1.0f);
        }
        View view2 = this.j;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTypeView");
        } else {
            view = view2;
        }
        view.setVisibility(8);
    }

    public final void LLJJIJIL(List<UtteranceWithWords> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        HandlerC285110Azi handlerC285110Azi = this.w;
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
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS66S0000000_12(17));
        }
        ((C719170S2u) getUiActions()).LJJ.invoke();
        if (!this.s) {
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
        if (this.u) {
            this.u = false;
            ((C719170S2u) getUiActions()).LJJJ.invoke(Boolean.TRUE);
        }
        ((C719170S2u) getUiActions()).LJIJI.invoke();
    }

    public final void LLLJIL(List<UtteranceWithWords> list) {
        this.C.clear();
        if (this.D != null) {
            FragmentActivity fragmentActivity = this.r;
            if (fragmentActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity = null;
            }
            C0H1V.LJFF(fragmentActivity);
            C0H1V.LJ(this.D);
            this.D = null;
        }
        int i = 0;
        LLLIILIL().setVisibility(0);
        LLLIILIL().setAlpha(1.0f);
        LLLIIL().setVisibility(0);
        LLJLLL().setVisibility(0);
        if (list.isEmpty()) {
            return;
        }
        if (list.get(0).getStartTime() != 0) {
            this.C.add(new UtteranceWithWords(0, list.get(0).getStartTime() - 1, "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString()));
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 == list.size() - 1) {
                this.C.add(new UtteranceWithWords(list.get(i2)));
            } else {
                this.C.add(new UtteranceWithWords(list.get(i2)));
                this.C.add(new UtteranceWithWords(list.get(i2).getEndTime() + 1, list.get(i2 + 1).getStartTime() - 1, "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString()));
            }
        }
        int endTime = list.get(list.size() - 1).getEndTime();
        InterfaceC717640Ryh interfaceC717640Ryh = this.a;
        if (interfaceC717640Ryh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh = null;
        }
        if (endTime != interfaceC717640Ryh.duration()) {
            ArrayList<UtteranceWithWords> arrayList = this.C;
            int endTime2 = list.get(list.size() - 1).getEndTime() + 1;
            InterfaceC717640Ryh interfaceC717640Ryh2 = this.a;
            if (interfaceC717640Ryh2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
                interfaceC717640Ryh2 = null;
            }
            arrayList.add(new UtteranceWithWords(endTime2, interfaceC717640Ryh2.duration(), "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString()));
        }
        ArrayList<UtteranceWithWords> arrayList2 = new ArrayList<>();
        int size2 = this.C.size();
        for (int i3 = 0; i3 < size2; i3++) {
            UtteranceWithWords utteranceWithWords = this.C.get(i3);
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
        HighLightLayoutManager highLightLayoutManager = this.f13498m;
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

    /* JADX WARN: Type inference failed for: r0v65, types: [X.0S2s] */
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
        this.z = (SubtitleStyleViewModel) C738830Srm.LIZJ(fragmentActivity, this).get(SubtitleStyleViewModel.class);
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(this);
        QmiHandler.setName2(handlerC285110Azi, "InfiniSubtitleScene_initData_mSafeHandler");
        this.w = handlerC285110Azi;
        HandlerC285110Azi handlerC285110Azi2 = new HandlerC285110Azi(this);
        QmiHandler.setName2(handlerC285110Azi2, "InfiniSubtitleScene_initData_mTipsHandler");
        this.x = handlerC285110Azi2;
        FragmentActivity fragmentActivity2 = this.r;
        if (fragmentActivity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity2 = null;
        }
        Object systemService = fragmentActivity2.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        this.y = (InputMethodManager) systemService;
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
        this.v = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleView");
            viewGroup = null;
        }
        viewGroup.setVisibility(8);
        ViewGroup viewGroup2 = this.v;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleView");
            viewGroup2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.hkm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup3 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(viewGroup3, "<set-?>");
        this.f13494J = viewGroup3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.e6o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.K = frameLayout;
        ViewGroup.LayoutParams layoutParams = LLJZIJLIL().getLayoutParams();
        layoutParams.height = viewGroup2.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0701bf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LLJZIJLIL(), layoutParams);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.tv_cancel);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.L = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._4gq_res_0x7f0ac5b9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.M = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.pw7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.N = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.l7m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        Intrinsics.checkNotNullParameter(dmtStatusView, "<set-?>");
        this.f13495O = dmtStatusView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.zf__res_0x7f0aa613);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        LinearLayout linearLayout2 = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        Intrinsics.checkNotNullParameter(linearLayout2, "<set-?>");
        this.P = linearLayout2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        StyleRecyclerView styleRecyclerView = (StyleRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        Intrinsics.checkNotNullParameter(styleRecyclerView, "<set-?>");
        this.Q = styleRecyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.knj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.R = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.k1u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.S = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        C1473905j4.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, new ALambdaS848S0100000_17(this, 740));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.k1s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.T = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        C1473905j4.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, new ALambdaS848S0100000_17(this, 741));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.loading_progress);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.U = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.px9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        Intrinsics.checkNotNullParameter(textView2, "<set-?>");
        this.V = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.k1t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.W = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        C1473905j4.LJ(LLL(), new ALambdaS848S0100000_17(this, 742));
        this.H0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.e7k);
        this.Z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.iv_play);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.dby);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        CheckBox checkBox = (CheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        Intrinsics.checkNotNullParameter(checkBox, "<set-?>");
        this.f13496X = checkBox;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.zfo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.f13497Y = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        this.f = new AbstractViewOnClickListenerC693200R0x() { // from class: X.0S2s
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                final InfiniSubtitleScene infiniSubtitleScene = this.d;
                C0S6C c0s6c = null;
                FragmentActivity fragmentActivity4 = null;
                FragmentActivity fragmentActivity5 = null;
                FragmentActivity fragmentActivity6 = null;
                if (Intrinsics.areEqual(v, infiniSubtitleScene.LLJLLL())) {
                    InfoStickerModel infoStickerModel = infiniSubtitleScene.p;
                    if (infoStickerModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                        infoStickerModel = null;
                    }
                    int i = infoStickerModel.mAlign;
                    InfoStickerModel infoStickerModel2 = infiniSubtitleScene.q;
                    if (infoStickerModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
                        infoStickerModel2 = null;
                    }
                    if (i == infoStickerModel2.mAlign) {
                        InfoStickerModel infoStickerModel3 = infiniSubtitleScene.p;
                        if (infoStickerModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                            infoStickerModel3 = null;
                        }
                        int i2 = infoStickerModel3.mBgMode;
                        InfoStickerModel infoStickerModel4 = infiniSubtitleScene.q;
                        if (infoStickerModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
                            infoStickerModel4 = null;
                        }
                        if (i2 == infoStickerModel4.mBgMode) {
                            InfoStickerModel infoStickerModel5 = infiniSubtitleScene.p;
                            if (infoStickerModel5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                                infoStickerModel5 = null;
                            }
                            int i3 = infoStickerModel5.mColor;
                            InfoStickerModel infoStickerModel6 = infiniSubtitleScene.q;
                            if (infoStickerModel6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
                                infoStickerModel6 = null;
                            }
                            if (i3 == infoStickerModel6.mColor) {
                                InfoStickerModel infoStickerModel7 = infiniSubtitleScene.p;
                                if (infoStickerModel7 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                                    infoStickerModel7 = null;
                                }
                                String str = infoStickerModel7.mFontType;
                                InfoStickerModel infoStickerModel8 = infiniSubtitleScene.q;
                                if (infoStickerModel8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
                                    infoStickerModel8 = null;
                                }
                                if (Intrinsics.areEqual(str, infoStickerModel8.mFontType)) {
                                    InfoStickerModel infoStickerModel9 = infiniSubtitleScene.p;
                                    if (infoStickerModel9 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                                        infoStickerModel9 = null;
                                    }
                                    int size = infoStickerModel9.stickers.size();
                                    InfoStickerModel infoStickerModel10 = infiniSubtitleScene.q;
                                    if (infoStickerModel10 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
                                        infoStickerModel10 = null;
                                    }
                                    if (size == infoStickerModel10.stickers.size() && !infiniSubtitleScene.H && !infiniSubtitleScene.getUiActions().LJIIIIZZ.invoke().booleanValue()) {
                                        infiniSubtitleScene.cancel();
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    FragmentActivity fragmentActivity7 = infiniSubtitleScene.r;
                    if (fragmentActivity7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity7 = null;
                    }
                    C1DRD c1drd = new C1DRD();
                    FragmentActivity fragmentActivity8 = infiniSubtitleScene.r;
                    if (fragmentActivity8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity8 = null;
                    }
                    c1drd.LIZ.LIZ = fragmentActivity8.getString(R.string.__res_0x7f11075c);
                    FragmentActivity fragmentActivity9 = infiniSubtitleScene.r;
                    if (fragmentActivity9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity9 = null;
                    }
                    c1drd.LIZ(fragmentActivity9.getString(R.string.__res_0x7f110cca), null);
                    FragmentActivity fragmentActivity10 = infiniSubtitleScene.r;
                    if (fragmentActivity10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    } else {
                        fragmentActivity4 = fragmentActivity10;
                    }
                    c1drd.LIZIZ(fragmentActivity4.getString(R.string.__res_0x7f111e60), new ACListenerS544S0100000_17(infiniSubtitleScene, 33));
                    CreativeStyleDialogFactory.LIZ(fragmentActivity7, 1209, c1drd).show();
                    return;
                }
                if (Intrinsics.areEqual(v, infiniSubtitleScene.LLLIIL())) {
                    C0T36 c0t36LJIIIIZZ2 = C0T36.LJIIIIZZ();
                    InfoStickerModel infoStickerModel11 = infiniSubtitleScene.p;
                    if (infoStickerModel11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                        infoStickerModel11 = null;
                    }
                    String strLIZLLL = infoStickerModel11.mFontType;
                    if (strLIZLLL == null) {
                        strLIZLLL = C0T36.LJIIIIZZ().LIZLLL(1);
                    }
                    c0t36LJIIIIZZ2.LJIILL(strLIZLLL);
                    infiniSubtitleScene.LLLLIILL();
                    Animator animator = infiniSubtitleScene.L0;
                    if (animator != null) {
                        animator.cancel();
                    }
                    infiniSubtitleScene.d = null;
                    HandlerC285110Azi handlerC285110Azi3 = infiniSubtitleScene.x;
                    if (handlerC285110Azi3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
                        handlerC285110Azi3 = null;
                    }
                    QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi3, null);
                    infiniSubtitleScene.getUiActions().LIZJ.invoke(Boolean.TRUE);
                    infiniSubtitleScene.LLLLIL(false);
                    infiniSubtitleScene.getUiActions().LJJIJ.invoke();
                    return;
                }
                View view2 = infiniSubtitleScene.S;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFont");
                    view2 = null;
                }
                if (Intrinsics.areEqual(v, view2)) {
                    SubtitleEditTypeLayout subtitleEditTypeLayout = infiniSubtitleScene.g;
                    if (subtitleEditTypeLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTextStickerInputLayout");
                        subtitleEditTypeLayout = null;
                    }
                    InfoStickerModel infoStickerModel12 = infiniSubtitleScene.p;
                    if (infoStickerModel12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                        infoStickerModel12 = null;
                    }
                    int i4 = infoStickerModel12.mBgMode;
                    InfoStickerModel infoStickerModel13 = infiniSubtitleScene.p;
                    if (infoStickerModel13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                        infoStickerModel13 = null;
                    }
                    int i5 = infoStickerModel13.mColor;
                    InfoStickerModel infoStickerModel14 = infiniSubtitleScene.p;
                    if (infoStickerModel14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                        infoStickerModel14 = null;
                    }
                    int i6 = infoStickerModel14.mAlign;
                    InfoStickerModel infoStickerModel15 = infiniSubtitleScene.p;
                    if (infoStickerModel15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                        infoStickerModel15 = null;
                    }
                    subtitleEditTypeLayout.LJIIZILJ(i4, i5, i6, false, infoStickerModel15.mFontType);
                    C0T36 c0t36LJIIIIZZ3 = C0T36.LJIIIIZZ();
                    SubtitleTextView subtitleTextView = infiniSubtitleScene.i;
                    if (subtitleTextView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
                        subtitleTextView = null;
                    }
                    Typeface typeface = subtitleTextView.getTypeface();
                    c0t36LJIIIIZZ3.getClass();
                    String strLJIIIZ = C0T36.LJIIIZ(typeface);
                    SubtitleTextView subtitleTextView2 = infiniSubtitleScene.i;
                    if (subtitleTextView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
                        subtitleTextView2 = null;
                    }
                    int bgColorMode = subtitleTextView2.getBgColorMode();
                    SubtitleTextView subtitleTextView3 = infiniSubtitleScene.i;
                    if (subtitleTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
                        subtitleTextView3 = null;
                    }
                    int bgColor = subtitleTextView3.getBgColor();
                    SubtitleTextView subtitleTextView4 = infiniSubtitleScene.i;
                    if (subtitleTextView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
                        subtitleTextView4 = null;
                    }
                    int align = subtitleTextView4.getAlign();
                    SubtitleStyleViewModel subtitleStyleViewModel = infiniSubtitleScene.z;
                    if (subtitleStyleViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
                        subtitleStyleViewModel = null;
                    }
                    Intrinsics.checkNotNull(strLJIIIZ);
                    subtitleStyleViewModel.cl1(bgColorMode, bgColor, align, strLJIIIZ);
                    SubtitleTextView subtitleTextView5 = infiniSubtitleScene.i;
                    if (subtitleTextView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
                        subtitleTextView5 = null;
                    }
                    SubtitleStyleViewModel subtitleStyleViewModel2 = infiniSubtitleScene.z;
                    if (subtitleStyleViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
                        subtitleStyleViewModel2 = null;
                    }
                    subtitleTextView5.setViewModel(subtitleStyleViewModel2);
                    SubtitleStyleViewModel subtitleStyleViewModel3 = infiniSubtitleScene.z;
                    if (subtitleStyleViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
                        subtitleStyleViewModel3 = null;
                    }
                    MutableLiveData<String> mutableLiveDataBl1 = subtitleStyleViewModel3.bl1();
                    FragmentActivity fragmentActivity11 = infiniSubtitleScene.r;
                    if (fragmentActivity11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity11 = null;
                    }
                    mutableLiveDataBl1.observe(fragmentActivity11, new AObjectS155S0100000_17(infiniSubtitleScene, 58));
                    SubtitleStyleViewModel subtitleStyleViewModel4 = infiniSubtitleScene.z;
                    if (subtitleStyleViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
                        subtitleStyleViewModel4 = null;
                    }
                    MutableLiveData<Integer> mutableLiveDataAl1 = subtitleStyleViewModel4.al1();
                    FragmentActivity fragmentActivity12 = infiniSubtitleScene.r;
                    if (fragmentActivity12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity12 = null;
                    }
                    mutableLiveDataAl1.observe(fragmentActivity12, new AObjectS155S0100000_17(infiniSubtitleScene, 59));
                    SubtitleStyleViewModel subtitleStyleViewModel5 = infiniSubtitleScene.z;
                    if (subtitleStyleViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
                        subtitleStyleViewModel5 = null;
                    }
                    MutableLiveData<Integer> mutableLiveDataZk1 = subtitleStyleViewModel5.Zk1();
                    FragmentActivity fragmentActivity13 = infiniSubtitleScene.r;
                    if (fragmentActivity13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity13 = null;
                    }
                    mutableLiveDataZk1.observe(fragmentActivity13, new AObjectS155S0100000_17(infiniSubtitleScene, 60));
                    SubtitleStyleViewModel subtitleStyleViewModel6 = infiniSubtitleScene.z;
                    if (subtitleStyleViewModel6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
                        subtitleStyleViewModel6 = null;
                    }
                    MutableLiveData<Integer> mutableLiveDataYk1 = subtitleStyleViewModel6.Yk1();
                    FragmentActivity fragmentActivity14 = infiniSubtitleScene.r;
                    if (fragmentActivity14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity14 = null;
                    }
                    mutableLiveDataYk1.observe(fragmentActivity14, new AObjectS155S0100000_17(infiniSubtitleScene, 53));
                    FrameLayout frameLayoutLLJZIJLIL = infiniSubtitleScene.LLJZIJLIL();
                    LinearLayout linearLayoutLLLIILIL = infiniSubtitleScene.LLLIILIL();
                    View view3 = infiniSubtitleScene.j;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditTypeView");
                        view3 = null;
                    }
                    C1FIL c1fil = new C1FIL(linearLayoutLLLIILIL, view3, frameLayoutLLJZIJLIL);
                    View view4 = infiniSubtitleScene.j;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditTypeView");
                        view4 = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.b5b);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, new ACListenerS0S1203000_2(infiniSubtitleScene, bgColorMode, bgColor, align, strLJIIIZ, c1fil, 1));
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17.setContentDescription(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17.getResources().getString(R.string.__res_0x7f110cca));
                    View view5 = infiniSubtitleScene.j;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditTypeView");
                        view5 = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.zjx);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, new ACListenerS16S0200000_2(infiniSubtitleScene, c1fil, 1161));
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18.setContentDescription(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18.getResources().getString(R.string.__res_0x7f11772f));
                    C696830REw c696830REw = new C696830REw() { // from class: X.0S3f
                        @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
                        public final void LIZIZ() {
                            infiniSubtitleScene.LLJLLL().setVisibility(4);
                            infiniSubtitleScene.LLLIIL().setVisibility(4);
                            infiniSubtitleScene.LLLIILIL().setVisibility(0);
                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
                            duration.setInterpolator(new EaseOutInterpolator());
                            duration.addUpdateListener(new AUListenerS202S0100000_17(infiniSubtitleScene, 11));
                            final InfiniSubtitleScene infiniSubtitleScene2 = infiniSubtitleScene;
                            TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0S3l
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    infiniSubtitleScene2.LLLIILIL().setVisibility(4);
                                }
                            });
                            duration.start();
                        }
                    };
                    FragmentActivity fragmentActivity15 = infiniSubtitleScene.r;
                    if (fragmentActivity15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    } else {
                        fragmentActivity5 = fragmentActivity15;
                    }
                    c1fil.LJFF(c696830REw, (int) UIUtils.dip2Px(fragmentActivity5, 232.0f));
                    Function0<Unit> function0 = infiniSubtitleScene.getUiActions().LJIIL;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    infiniSubtitleScene.getUiActions().LJJIIZI.invoke();
                    return;
                }
                View view6 = infiniSubtitleScene.T;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDelete");
                    view6 = null;
                }
                if (Intrinsics.areEqual(v, view6)) {
                    FragmentActivity fragmentActivity16 = infiniSubtitleScene.r;
                    if (fragmentActivity16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity16 = null;
                    }
                    C1DRD c1drd2 = new C1DRD();
                    FragmentActivity fragmentActivity17 = infiniSubtitleScene.r;
                    if (fragmentActivity17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity17 = null;
                    }
                    c1drd2.LIZ.LIZ = fragmentActivity17.getString(R.string.__res_0x7f110738);
                    FragmentActivity fragmentActivity18 = infiniSubtitleScene.r;
                    if (fragmentActivity18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity18 = null;
                    }
                    c1drd2.LIZ(fragmentActivity18.getString(R.string.__res_0x7f110cca), null);
                    FragmentActivity fragmentActivity19 = infiniSubtitleScene.r;
                    if (fragmentActivity19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    } else {
                        fragmentActivity6 = fragmentActivity19;
                    }
                    c1drd2.LIZIZ(fragmentActivity6.getString(R.string.__res_0x7f111e60), new ACListenerS544S0100000_17(infiniSubtitleScene, 32));
                    CreativeStyleDialogFactory.LIZ(fragmentActivity16, 1210, c1drd2).show();
                    return;
                }
                if (!Intrinsics.areEqual(v, infiniSubtitleScene.LLL())) {
                    return;
                }
                C0S6C c0s6c2 = infiniSubtitleScene.n;
                if (c0s6c2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                } else {
                    c0s6c = c0s6c2;
                }
                int i7 = c0s6c.c;
                if (i7 == -1) {
                    return;
                }
                infiniSubtitleScene.LLJJL(i7, true);
                infiniSubtitleScene.LLLLIL(false);
            }
        };
        FragmentActivity fragmentActivity4 = this.r;
        if (fragmentActivity4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivity4), R.layout.__res_0x7f0d35b8, LLJZIJLIL(), false);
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
        imageView.setVisibility(0);
        imageView.setContentDescription(imageView.getResources().getString(R.string.__res_0x7f110cca));
        FragmentActivity fragmentActivity5 = this.r;
        if (fragmentActivity5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivity5), R.layout.__res_0x7f0d35b7, LLLFF(), false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        FragmentActivity fragmentActivity6 = this.r;
        if (fragmentActivity6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivity6), R.layout.__res_0x7f0d35b6, LLLFF(), false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3;
        View viewLLJLLL = LLJLLL();
        C719150S2s c719150S2s = this.f;
        if (c719150S2s == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debounceOnClickListener");
            c719150S2s = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLLJLLL, c719150S2s);
        View viewLLLIIL = LLLIIL();
        C719150S2s c719150S2s2 = this.f;
        if (c719150S2s2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debounceOnClickListener");
            c719150S2s2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLLLIIL, c719150S2s2);
        View view4 = this.S;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFont");
            view4 = null;
        }
        C719150S2s c719150S2s3 = this.f;
        if (c719150S2s3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debounceOnClickListener");
            c719150S2s3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, c719150S2s3);
        View view5 = this.T;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelete");
            view5 = null;
        }
        C719150S2s c719150S2s4 = this.f;
        if (c719150S2s4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debounceOnClickListener");
            c719150S2s4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, c719150S2s4);
        View viewLLL = LLL();
        C719150S2s c719150S2s5 = this.f;
        if (c719150S2s5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debounceOnClickListener");
            c719150S2s5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLLL, c719150S2s5);
        DmtStatusView dmtStatusViewLLLII = LLLII();
        FragmentActivity fragmentActivity7 = this.r;
        if (fragmentActivity7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity7 = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(fragmentActivity7);
        builderCreateDefaultBuilder.setColorMode(1);
        dmtStatusViewLLLII.setBuilder(builderCreateDefaultBuilder);
        FragmentActivity fragmentActivity8 = this.r;
        if (fragmentActivity8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity8 = null;
        }
        this.f13498m = new HighLightLayoutManager(fragmentActivity8);
        this.n = new C0S6C(new ArrayList(), LLLIIIIL(), new InfiniSubtitleScene$initView$3(this));
        StyleRecyclerView styleRecyclerViewLLLIIIIL = LLLIIIIL();
        HighLightLayoutManager highLightLayoutManager = this.f13498m;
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
        styleRecyclerViewLLLIIIIL.addItemDecoration(new C05UC((int) UIUtils.dip2Px(styleRecyclerViewLLLIIIIL.getContext(), 52.0f), (int) UIUtils.dip2Px(styleRecyclerViewLLLIIIIL.getContext(), 106.0f)));
        RecyclerView.ItemAnimator itemAnimator = styleRecyclerViewLLLIIIIL.getItemAnimator();
        Intrinsics.checkNotNull(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        LLLIIIIL().addOnScrollListener(new ASListenerS0S0120000_17(this, 2));
        FragmentActivity fragmentActivity9 = this.r;
        if (fragmentActivity9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity9 = null;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(fragmentActivity9);
        ViewGroup viewGroup4 = this.v;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleView");
            viewGroup4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d35b1, viewGroup4, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.E = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4;
        FragmentActivity fragmentActivity10 = this.r;
        if (fragmentActivity10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity10 = null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C719170S2u uiActions = getUiActions();
        InterfaceC717640Ryh interfaceC717640Ryh = this.a;
        if (interfaceC717640Ryh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh = null;
        }
        this.o = new C0S6A(fragmentActivity10, arrayList, arrayList2, uiActions, interfaceC717640Ryh, new ALambdaS1004S0100000_17(this, 8), new ALambdaS901S0100000_17(this, 658));
        LinearLayout linearLayout3 = this.E;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditView");
            linearLayout3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout3, R.id.hhb);
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        FragmentActivity fragmentActivity11 = this.r;
        if (fragmentActivity11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity11 = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(fragmentActivity11, 1, false));
        C0S6A c0s6a = this.o;
        if (c0s6a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
            c0s6a = null;
        }
        recyclerView.setAdapter(c0s6a);
        recyclerView.addItemDecoration(new C05UC((int) UIUtils.dip2Px(recyclerView.getContext(), 0.0f), (int) UIUtils.dip2Px(recyclerView.getContext(), 40.0f)));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "apply(...)");
        this.A = recyclerView;
        C0S6A c0s6a2 = this.o;
        if (c0s6a2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
            c0s6a2 = null;
        }
        RecyclerView recyclerView2 = this.A;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
            recyclerView2 = null;
        }
        c0s6a2.k = recyclerView2;
        final View view6 = this.H0;
        if (view6 != null) {
            view6.setFocusable(true);
            view6.setImportantForAccessibility(1);
            ViewCompat.setAccessibilityDelegate(view6, new AccessibilityDelegateCompat() { // from class: X.0S9Y
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) throws Resources.NotFoundException {
                    String string;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    View view7 = this.a.Z;
                    if (view7 != null && view7.getVisibility() == 0) {
                        string = view6.getResources().getString(R.string.__res_0x7f1185d7);
                    } else {
                        string = view6.getResources().getString(R.string.__res_0x7f11863a);
                    }
                    info.setText(string);
                }
            });
        }
        View view7 = this.f13497Y;
        if (view7 != null) {
            view = view7;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleDoneTv");
        }
        view.setVisibility(8);
        LLLILZ().setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(LLLILZ(), new CompoundButton.OnCheckedChangeListener() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleScene$initView$10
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
                InfiniSubtitleScene infiniSubtitleScene = this.a;
                infiniSubtitleScene.u = true;
                infiniSubtitleScene.getUiActions().LJJIZ.invoke(Boolean.valueOf(z));
                if (z) {
                    if (!this.a.getUiActions().LJIIZILJ.invoke().isEmpty()) {
                        C1395270mIs.LIZJ(300L, new ALambdaS848S0100000_17(this.a, 743));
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
                    C1395270mIs.LIZJ(300L, new ALambdaS848S0100000_17(this.a, 744));
                    return;
                }
                if (SubtitleExtentionsKt.LIZ.length() > 0) {
                    InfiniSubtitleScene infiniSubtitleScene2 = this.a;
                    if (infiniSubtitleScene2.u) {
                        infiniSubtitleScene2.u = false;
                        infiniSubtitleScene2.getUiActions().LJJJ.invoke(Boolean.TRUE);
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
            LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0SaE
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
                    float f = InfiniSubtitleScene.this.c;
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
                    FragmentActivity fragmentActivity = InfiniSubtitleScene.this.r;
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

    public final void LLJLIL(final C1FIL c1fil, final int i) {
        getUiActions().LJIIJJI.invoke();
        if (this.P0) {
            C1363400lTT c1363400lTT = this.h;
            InputMethodManager inputMethodManager = null;
            if (c1363400lTT == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keyBoardListener");
                c1363400lTT = null;
            }
            c1363400lTT.LIZIZ(new InterfaceC1363420lTV() { // from class: X.0S3K
                @Override // X.InterfaceC1363420lTV
                public final void keyBoardModify(int i2) {
                }

                @Override // X.InterfaceC1363420lTV
                public final void keyBoardShow(int i2) {
                }

                @Override // X.InterfaceC1363420lTV
                public final void keyBoardHide(int i2) {
                    C1FIL c1fil2 = c1fil;
                    final InfiniSubtitleScene infiniSubtitleScene = this;
                    final int i3 = i;
                    c1fil2.endTransition(new C696830REw() { // from class: X.0S3H
                        @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
                        public final void LIZJ() {
                        }

                        @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
                        public final void LIZ() {
                            infiniSubtitleScene.LLJJJ(i3);
                            InfiniSubtitleScene infiniSubtitleScene2 = infiniSubtitleScene;
                            if (infiniSubtitleScene2.G != null) {
                                RecyclerView recyclerView = infiniSubtitleScene2.A;
                                if (recyclerView == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
                                    recyclerView = null;
                                }
                                C05UC c05uc = infiniSubtitleScene.G;
                                Intrinsics.checkNotNull(c05uc);
                                recyclerView.removeItemDecoration(c05uc);
                                infiniSubtitleScene.G = null;
                            }
                        }
                    });
                    this.P0 = false;
                }
            });
            FragmentActivity fragmentActivity = this.r;
            if (fragmentActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity = null;
            }
            View currentFocus = fragmentActivity.getCurrentFocus();
            if (currentFocus != null) {
                InputMethodManager inputMethodManager2 = this.y;
                if (inputMethodManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mIMManager");
                } else {
                    inputMethodManager = inputMethodManager2;
                }
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
                return;
            }
            return;
        }
        c1fil.endTransition(new C696830REw() { // from class: X.0S3A
            @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZJ() {
            }

            @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZ() {
                this.LIZ.LLJJJ(i);
                InfiniSubtitleScene infiniSubtitleScene = this.LIZ;
                if (infiniSubtitleScene.G != null) {
                    RecyclerView recyclerView = infiniSubtitleScene.A;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
                        recyclerView = null;
                    }
                    C05UC c05uc = this.LIZ.G;
                    Intrinsics.checkNotNull(c05uc);
                    recyclerView.removeItemDecoration(c05uc);
                    this.LIZ.G = null;
                }
            }
        });
    }

    public final void LLJJL(int i, boolean z) {
        String str;
        this.H = false;
        pause();
        InterfaceC717640Ryh interfaceC717640Ryh = this.a;
        if (interfaceC717640Ryh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh = null;
        }
        long jLLLLZLLIL = interfaceC717640Ryh.LLLLZLLIL();
        InterfaceC717640Ryh interfaceC717640Ryh2 = this.a;
        if (interfaceC717640Ryh2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh2 = null;
        }
        interfaceC717640Ryh2.LJIIL(false);
        getUiActions().LJIIJ.invoke(Float.valueOf(0.0f));
        C0S6C c0s6c = this.n;
        if (c0s6c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
            c0s6c = null;
        }
        final ArrayList<UtteranceWithWords> arrayList = c0s6c.a;
        final ArrayList<UtteranceWithWords> arrayList2 = new ArrayList<>();
        ArrayList<UtteranceWithWords> arrayList3 = new ArrayList<>();
        final ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        int size2 = 0;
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
                    size2 = arrayList3.size() - 1;
                }
            }
            arrayList2.add(utteranceWithWords2);
        }
        C0S6A c0s6a = this.o;
        if (c0s6a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
            c0s6a = null;
        }
        c0s6a.getClass();
        c0s6a.a = arrayList3;
        c0s6a.b = arrayList2;
        c0s6a.c = size2;
        c0s6a.i.clear();
        c0s6a.notifyDataSetChanged();
        RecyclerView recyclerView = this.A;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        FragmentActivity fragmentActivity = this.r;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        linearLayoutManager.scrollToPositionWithOffset(size2, (int) UIUtils.dip2Px(fragmentActivity, 100.0f));
        ViewGroup viewGroup = this.v;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleView");
            viewGroup = null;
        }
        ViewGroup viewGroup2 = this.v;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleView");
            viewGroup2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.zgo);
        LinearLayout linearLayout = this.E;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditView");
            linearLayout = null;
        }
        final C1FIL c1fil = new C1FIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, viewGroup);
        LinearLayout linearLayout2 = this.E;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditView");
            linearLayout2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.b5b);
        this.F = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS2S0300100_17(this, arrayList4, c1fil, jLLLLZLLIL, 1));
        LinearLayout linearLayout3 = this.E;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditView");
            linearLayout3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout3, R.id.zjx), new View.OnClickListener() { // from class: X.0RwL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC716180RwL.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC716180RwL viewOnClickListenerC716180RwL, View view) {
                InterfaceC717640Ryh interfaceC717640Ryh3 = viewOnClickListenerC716180RwL.a.a;
                String simpleName = null;
                if (interfaceC717640Ryh3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
                    interfaceC717640Ryh3 = null;
                }
                interfaceC717640Ryh3.LJIIL(true);
                viewOnClickListenerC716180RwL.a.LLLILZJ(arrayList4);
                viewOnClickListenerC716180RwL.a.LLLLIL(true);
                C0S6A c0s6a2 = viewOnClickListenerC716180RwL.a.o;
                if (c0s6a2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
                    c0s6a2 = null;
                }
                int iLLLLIL = c0s6a2.LLLLIL();
                InfiniSubtitleScene infiniSubtitleScene = viewOnClickListenerC716180RwL.a;
                if (infiniSubtitleScene.H) {
                    C0S6A c0s6a3 = infiniSubtitleScene.o;
                    if (c0s6a3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
                        c0s6a3 = null;
                    }
                    ArrayList<UtteranceWithWords> arrayList5 = c0s6a3.i;
                    int size3 = arrayList5.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        int iIndexOf = arrayList2.indexOf(arrayList5.get(i3));
                        if (iIndexOf >= 1) {
                            arrayList2.get(iIndexOf - 1).setEndTime(arrayList5.get(i3).getEndTime());
                        }
                        arrayList2.remove(arrayList5.get(i3));
                    }
                    int size4 = arrayList2.size() - 1;
                    while (size4 > 0) {
                        int i4 = size4 - 1;
                        UtteranceWithWords utteranceWithWords3 = arrayList2.get(i4);
                        Intrinsics.checkNotNullExpressionValue(utteranceWithWords3, "get(...)");
                        UtteranceWithWords utteranceWithWords4 = utteranceWithWords3;
                        UtteranceWithWords utteranceWithWords5 = arrayList2.get(size4);
                        Intrinsics.checkNotNullExpressionValue(utteranceWithWords5, "get(...)");
                        UtteranceWithWords utteranceWithWords6 = utteranceWithWords5;
                        if (utteranceWithWords4.getText().length() == 0 && utteranceWithWords6.getText().length() == 0) {
                            utteranceWithWords4.setEndTime(utteranceWithWords6.getEndTime());
                            arrayList2.remove(utteranceWithWords6);
                        }
                        size4 = i4;
                    }
                    int size5 = arrayList2.size() - 1;
                    Iterator<UtteranceWithWords> it = arrayList2.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        UtteranceWithWords next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        UtteranceWithWords utteranceWithWords7 = next;
                        if (utteranceWithWords7.getStartTime() == 0) {
                            int endTime = utteranceWithWords7.getEndTime();
                            InterfaceC717640Ryh interfaceC717640Ryh4 = viewOnClickListenerC716180RwL.a.a;
                            if (interfaceC717640Ryh4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
                                interfaceC717640Ryh4 = null;
                            }
                            if (endTime == interfaceC717640Ryh4.duration()) {
                            }
                        }
                        if (utteranceWithWords7.getStartTime() <= iLLLLIL && iLLLLIL <= utteranceWithWords7.getEndTime()) {
                            size5 = arrayList2.indexOf(utteranceWithWords7);
                        }
                    }
                    C0S6C c0s6c2 = viewOnClickListenerC716180RwL.a.n;
                    if (c0s6c2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                        c0s6c2 = null;
                    }
                    c0s6c2.LLLLIL(size5);
                    C0S6C c0s6c3 = viewOnClickListenerC716180RwL.a.n;
                    if (c0s6c3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                        c0s6c3 = null;
                    }
                    c0s6c3.LLLLJI(arrayList2);
                    ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList5, 10));
                    Iterator<UtteranceWithWords> it2 = arrayList5.iterator();
                    while (it2.hasNext()) {
                        arrayList6.add(it2.next().getStickerUUID());
                    }
                    InfiniSubtitleScene infiniSubtitleScene2 = viewOnClickListenerC716180RwL.a;
                    ArrayList<UtteranceWithWords> arrayList7 = arrayList2;
                    HandlerC285110Azi handlerC285110Azi = infiniSubtitleScene2.w;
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
                    List<UtteranceWithWords> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList8, new AComparatorS66S0000000_12(24));
                    infiniSubtitleScene2.LLLJIL(listSortedWith);
                    infiniSubtitleScene2.getUiActions().LJJJJLI.invoke(listSortedWith, arrayList6);
                    infiniSubtitleScene2.pause();
                    InterfaceC717640Ryh interfaceC717640Ryh5 = infiniSubtitleScene2.a;
                    if (interfaceC717640Ryh5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
                        interfaceC717640Ryh5 = null;
                    }
                    interfaceC717640Ryh5.LIZJ();
                    infiniSubtitleScene2.showLoading(false);
                    infiniSubtitleScene2.LLLJL();
                    infiniSubtitleScene2.LLJJIJIIJIL();
                    if (infiniSubtitleScene2.u) {
                        infiniSubtitleScene2.u = false;
                        infiniSubtitleScene2.getUiActions().LJJJ.invoke(Boolean.TRUE);
                    }
                    infiniSubtitleScene2.getUiActions().LJIJI.invoke();
                }
                viewOnClickListenerC716180RwL.a.LLJLIL(c1fil, iLLLLIL);
                ArrayList<UtteranceWithWords> arrayList9 = arrayList;
                ArrayList<UtteranceWithWords> arrayList10 = arrayList2;
                Iterator<UtteranceWithWords> it4 = arrayList9.iterator();
                boolean z2 = false;
                int i5 = 0;
                while (it4.hasNext()) {
                    UtteranceWithWords next3 = it4.next();
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    UtteranceWithWords utteranceWithWords8 = next3;
                    UtteranceWithWords utteranceWithWords9 = (UtteranceWithWords) CollectionsKt___CollectionsKt.getOrNull(arrayList10, i5);
                    if (utteranceWithWords9 == null || utteranceWithWords8.getStartTime() != utteranceWithWords9.getStartTime() || utteranceWithWords8.getEndTime() != utteranceWithWords9.getEndTime() || !Intrinsics.areEqual(utteranceWithWords8.getText(), utteranceWithWords9.getText())) {
                        z2 = true;
                    }
                    i5 = i6;
                }
                viewOnClickListenerC716180RwL.a.getUiActions().LJJIJIIJIL.invoke(Boolean.valueOf(z2));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC716180RwL.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.InfiniSubtitleScene$enterEditView$2", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_InfiniSubtitleScene$enterEditView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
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
        c1363400lTTLIZ.LIZIZ(new InterfaceC1363420lTV() { // from class: X.0S31
            @Override // X.InterfaceC1363420lTV
            public final void keyBoardModify(int i3) {
            }

            @Override // X.InterfaceC1363420lTV
            public final void keyBoardHide(int i3) {
                InfiniSubtitleScene infiniSubtitleScene = this.a;
                if (infiniSubtitleScene.G != null) {
                    RecyclerView recyclerView2 = infiniSubtitleScene.A;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
                        recyclerView2 = null;
                    }
                    C05UC c05uc = this.a.G;
                    Intrinsics.checkNotNull(c05uc);
                    recyclerView2.removeItemDecoration(c05uc);
                    this.a.G = null;
                }
                this.a.P0 = false;
            }

            @Override // X.InterfaceC1363420lTV
            public final void keyBoardShow(int i3) {
                InfiniSubtitleScene infiniSubtitleScene = this.a;
                if (infiniSubtitleScene.G == null) {
                    infiniSubtitleScene.G = new C05UC(0, i3);
                    RecyclerView recyclerView2 = this.a.A;
                    FragmentActivity fragmentActivity3 = null;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
                        recyclerView2 = null;
                    }
                    C05UC c05uc = this.a.G;
                    Intrinsics.checkNotNull(c05uc);
                    recyclerView2.addItemDecoration(c05uc);
                    RecyclerView recyclerView3 = this.a.A;
                    if (recyclerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
                        recyclerView3 = null;
                    }
                    RecyclerView.LayoutManager layoutManager2 = recyclerView3.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) layoutManager2;
                    C0S6A c0s6a2 = this.a.o;
                    if (c0s6a2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
                        c0s6a2 = null;
                    }
                    int i4 = c0s6a2.c;
                    FragmentActivity fragmentActivity4 = this.a.r;
                    if (fragmentActivity4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    } else {
                        fragmentActivity3 = fragmentActivity4;
                    }
                    linearLayoutManager2.scrollToPositionWithOffset(i4, (int) UIUtils.dip2Px(fragmentActivity3, 100.0f));
                }
                this.a.P0 = true;
            }
        });
        c1fil.LJFF(new C696830REw() { // from class: X.0S3N
            @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
            public final void onShowEnd() {
                InputMethodManager inputMethodManager = this.LIZ.y;
                if (inputMethodManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mIMManager");
                    inputMethodManager = null;
                }
                inputMethodManager.toggleSoftInput(0, 2);
            }
        }, -1);
        if (z) {
            str = "click_preview";
        } else {
            str = "click_subtitle";
        }
        C0S6A c0s6a2 = this.o;
        if (c0s6a2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
            c0s6a2 = null;
        }
        c0s6a2.getClass();
        c0s6a2.l = str;
        getUiActions().LJJIJIL.invoke(str);
    }

    public final void LLLLLIL(final Function0 function0, final boolean z) throws Resources.NotFoundException {
        InfoStickerModel infoStickerModel = null;
        FragmentActivity fragmentActivity = null;
        if (!z) {
            LLLIIL().setVisibility(4);
            LLJLLL().setVisibility(4);
            FrameLayout frameLayoutLLJZIJLIL = LLJZIJLIL();
            View view = this.j;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditTypeView");
                view = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayoutLLJZIJLIL, view);
            View view2 = this.Z;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        FrameLayout frameLayoutLLJZIJLIL2 = LLJZIJLIL();
        FragmentActivity fragmentActivity2 = this.r;
        if (fragmentActivity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity2 = null;
        }
        int iDip2Px = (int) UIUtils.dip2Px(fragmentActivity2, 308);
        ViewGroup viewGroup = this.v;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleView");
            viewGroup = null;
        }
        C0SVS.LIZIZ(frameLayoutLLJZIJLIL2, z, iDip2Px, viewGroup, new Consumer() { // from class: X.0KJr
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
            this.H = false;
            pause();
            InterfaceC717640Ryh interfaceC717640Ryh = this.a;
            if (interfaceC717640Ryh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
                interfaceC717640Ryh = null;
            }
            interfaceC717640Ryh.LIZJ();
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
            if (zBooleanValue) {
                if (!((C719170S2u) getUiActions()).LJIIIZ.invoke().booleanValue()) {
                    ArrayList arrayList = new ArrayList();
                    InfoStickerModel infoStickerModel2 = this.p;
                    if (infoStickerModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                        infoStickerModel2 = null;
                    }
                    ConcurrentHashMap<String, StickerItemModel> concurrentHashMap = C716340Rwb.LIZIZ;
                    C0S4V.LIZ(infoStickerModel2, concurrentHashMap);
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
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS66S0000000_12(25));
                    }
                    LLLJIL(arrayList);
                    CheckBox checkBoxLLLILZ = LLLILZ();
                    Resources resources = getResources();
                    if (!((C719170S2u) getUiActions()).LJIILJJIL.invoke().booleanValue()) {
                        i = R.drawable.__res_0x7f083471;
                    }
                    Drawable drawable = resources.getDrawable(i);
                    Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                    Bitmap bitmap = DrawableKt.toBitmap(drawable, C719500S4b.LIZ(16), C719500S4b.LIZ(16), null);
                    Resources resources2 = getResources();
                    Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                    checkBoxLLLILZ.setButtonDrawable(new BitmapDrawable(resources2, bitmap));
                    if (((C719170S2u) getUiActions()).LJIILJJIL.invoke().booleanValue()) {
                        LLLILZ().setChecked(true);
                    }
                    LLJJJIL(((C719170S2u) getUiActions()).LJIILLIIL.invoke().booleanValue());
                    showLoading(false);
                    LLLJL();
                    LLJJIJIIJIL();
                    ((C719170S2u) getUiActions()).LJJJI.invoke();
                    ((C719170S2u) getUiActions()).LJJJIL.invoke();
                    FragmentActivity fragmentActivity3 = this.r;
                    if (fragmentActivity3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity3 = null;
                    }
                    C1DRD c1drd = new C1DRD();
                    FragmentActivity fragmentActivity4 = this.r;
                    if (fragmentActivity4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity4 = null;
                    }
                    c1drd.LIZ.LIZIZ = fragmentActivity4.getString(R.string.__res_0x7f11074c);
                    FragmentActivity fragmentActivity5 = this.r;
                    if (fragmentActivity5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity5 = null;
                    }
                    c1drd.LIZ.LIZ = fragmentActivity5.getString(R.string.__res_0x7f11074b);
                    FragmentActivity fragmentActivity6 = this.r;
                    if (fragmentActivity6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity6 = null;
                    }
                    c1drd.LIZ(fragmentActivity6.getString(R.string.__res_0x7f111e7f), new ACListenerS544S0100000_17(this, 34));
                    FragmentActivity fragmentActivity7 = this.r;
                    if (fragmentActivity7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    } else {
                        fragmentActivity = fragmentActivity7;
                    }
                    c1drd.LIZIZ(fragmentActivity.getString(R.string.__res_0x7f111e7e), new ACListenerS544S0100000_17(this, 35));
                    CreativeStyleDialogFactory.LIZ(fragmentActivity3, 1223, c1drd).show();
                } else {
                    LLLLIILLL();
                    showLoading(true);
                    this.C.clear();
                    LLL().setVisibility(0);
                    LLLLLILLIL();
                    this.f13499t = true;
                    ((C719170S2u) getUiActions()).LJIJJLI.invoke();
                    SubtitleExtentionsKt.LIZ = "";
                    if (LLLILZ().isChecked()) {
                        LLLILZ().setChecked(false);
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
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new AComparatorS66S0000000_12(26));
                }
                LLLJIL(arrayList2);
                CheckBox checkBoxLLLILZ2 = LLLILZ();
                Resources resources3 = getResources();
                if (!((C719170S2u) getUiActions()).LJIILJJIL.invoke().booleanValue()) {
                    i = R.drawable.__res_0x7f083471;
                }
                Drawable drawable2 = resources3.getDrawable(i);
                Intrinsics.checkNotNullExpressionValue(drawable2, "getDrawable(...)");
                Bitmap bitmap2 = DrawableKt.toBitmap(drawable2, C719500S4b.LIZ(16), C719500S4b.LIZ(16), null);
                Resources resources4 = getResources();
                Intrinsics.checkNotNullExpressionValue(resources4, "getResources(...)");
                checkBoxLLLILZ2.setButtonDrawable(new BitmapDrawable(resources4, bitmap2));
                if (((C719170S2u) getUiActions()).LJIILJJIL.invoke().booleanValue()) {
                    LLLILZ().setChecked(true);
                }
                LLJJJIL(((C719170S2u) getUiActions()).LJIILLIIL.invoke().booleanValue());
                showLoading(false);
                LLLJL();
                LLJJIJIIJIL();
                ((C719170S2u) getUiActions()).LJJJI.invoke();
            }
            LLLLIL(true);
        } else {
            View view5 = this.Z;
            if (view5 != null) {
                view5.setVisibility(8);
            }
            LLLJL();
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showSubtitle :");
        sb.append(z);
        sb.append(" mModel:");
        C1G59.LIZLLL(c1776250wDM, "subtitle", StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2de2, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
