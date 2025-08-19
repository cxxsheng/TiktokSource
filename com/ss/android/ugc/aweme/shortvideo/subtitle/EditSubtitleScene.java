package com.ss.android.ugc.aweme.shortvideo.subtitle;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C05UE;
import X.C0GR3;
import X.C0GX3;
import X.C0H1V;
import X.C0R1K;
import X.C0REH;
import X.C0S1H;
import X.C0S1S;
import X.C0S30;
import X.C0S37;
import X.C0S39;
import X.C0S3R;
import X.C0S3S;
import X.C0S3X;
import X.C0S6B;
import X.C0S6C;
import X.C0T35;
import X.C0T36;
import X.C0XNL;
import X.C1363400lTT;
import X.C1473905j4;
import X.C1776250wDM;
import X.C1894850zIe;
import X.C1DRD;
import X.C1FIL;
import X.C1G59;
import X.C2200071Aws;
import X.C2312821FYf;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C693630R2o;
import X.C696830REw;
import X.C706770RhA;
import X.C715290Ruu;
import X.C715310Ruw;
import X.C716340Rwb;
import X.C719140S2r;
import X.C719500S4b;
import X.C738830Srm;
import X.HandlerC285110Azi;
import X.InterfaceC1363420lTV;
import X.InterfaceC680210QfQ;
import X.InterfaceC716520Rwt;
import X.InterfaceC716750RxG;
import X.InterfaceC730710Seg;
import X.InterfaceC732920SiF;
import X.InterfaceC733950Sju;
import X.InterfaceC737140Sp3;
import X.RunnableC719210S2y;
import Y.ACListenerS0S1203000_2;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS2S0300100_17;
import Y.ACListenerS30S0200000_17;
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
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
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
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.interpolator.EaseOutInterpolator;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleEditTypeLayout;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleStyleViewModel;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleTextView;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.editor.sticker.core.EditStickerViewModel;
import com.ss.android.ugc.gamora.editor.subtitle.EditSubtitleState;
import com.ss.android.ugc.gamora.editor.subtitle.EditSubtitleViewModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.style.StyleRecyclerView;
import com.ss.ugc.aweme.creative.CaptionModel;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS121S0101000_17;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS87S0110000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class EditSubtitleScene extends Scene implements InterfaceC680210QfQ, BaseJediView {
    public static final /* synthetic */ KProperty<Object>[] v2;
    public int A;
    public ViewGroup B;
    public C0S3R C;
    public CheckBox C1;
    public MutableLiveData<C715290Ruu> D;
    public HandlerC285110Azi E;
    public HandlerC285110Azi F;
    public InputMethodManager G;
    public SubtitleStyleViewModel H;
    public View H0;
    public View H1;
    public RecyclerView I;

    /* renamed from: J, reason: collision with root package name */
    public C0S30 f12549J;
    public final ArrayList<UtteranceWithWords> K;
    public EditSubtitleScene$startNetWatch$1 L;
    public LinearLayout L0;
    public View L1;
    public LinearLayout M;
    public View N;

    /* renamed from: O, reason: collision with root package name */
    public C05UE f12550O;
    public boolean P;
    public DmtStatusView P0;
    public View P1;
    public long Q;
    public C0GX3 R;
    public final C0S39 S;
    public C0REH T;
    public final CompositeDisposable T1;
    public boolean U;
    public boolean V;
    public LinearLayout V0;
    public final Lazy V1;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public ViewGroup f12551X;

    /* renamed from: Y, reason: collision with root package name */
    public FrameLayout f12552Y;
    public View Z;
    public final ObjectContainer a;
    public final Lazy b;
    public StyleRecyclerView b1;
    public C2312821FYf b2;
    public final Lazy c;
    public float d;
    public C0S37 e;
    public RunnableC719210S2y f;
    public InfoStickerModel g;
    public View g1;
    public final Lazy g2;
    public C719140S2r h;
    public SubtitleEditTypeLayout i;
    public C1363400lTT j;
    public boolean k;
    public SubtitleTextView l;

    /* renamed from: m, reason: collision with root package name */
    public View f12553m;
    public View n;
    public View o;
    public final Lazy p;
    public View p1;
    public Animator p2;
    public final Lazy q;
    public HighLightLayoutManager r;
    public C0S6C s;

    /* renamed from: t, reason: collision with root package name */
    public C0S6B f12554t;
    public final C680150QfK u;
    public View u1;
    public boolean u2;
    public FragmentActivity v;
    public TextView v1;
    public final C680160QfL w;
    public final Lazy x;
    public TextView x1;
    public final Lazy y;
    public View y1;
    public C0S1H z;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final InterfaceC730710Seg LLJLLIL() {
        return (InterfaceC730710Seg) this.c.getValue();
    }

    public final View LLLFF() {
        View view = this.Z;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mCancelView");
        return null;
    }

    public final FrameLayout LLLII() {
        FrameLayout frameLayout = this.f12552Y;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContentLayout");
        return null;
    }

    public final View LLLIIIIL() {
        View view = this.y1;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mEdit");
        return null;
    }

    public final InterfaceC716520Rwt LLLIIL() {
        return (InterfaceC716520Rwt) this.p.getValue();
    }

    public final LinearLayout LLLIILIL() {
        LinearLayout linearLayout = this.L0;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mLoadingArea");
        return null;
    }

    public final DmtStatusView LLLILZ() {
        DmtStatusView dmtStatusView = this.P0;
        if (dmtStatusView != null) {
            return dmtStatusView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mLoadingStatusView");
        return null;
    }

    public final VideoPublishEditModel LLLILZJ() {
        return (VideoPublishEditModel) this.u.getValue(this, v2[0]);
    }

    public final StyleRecyclerView LLLILZLLLI() {
        StyleRecyclerView styleRecyclerView = this.b1;
        if (styleRecyclerView != null) {
            return styleRecyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        return null;
    }

    public final View LLLIZZ() {
        View view = this.H0;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mSaveView");
        return null;
    }

    public final LinearLayout LLLJIL() {
        LinearLayout linearLayout = this.V0;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleLayout");
        return null;
    }

    public final EditSubtitleViewModel LLLJL() {
        return (EditSubtitleViewModel) this.x.getValue();
    }

    public final CheckBox LLLL() {
        CheckBox checkBox = this.C1;
        if (checkBox != null) {
            return checkBox;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTranslateCheckBox");
        return null;
    }

    public final boolean LLLLLILLIL() {
        return LLLILZJ().mSubtitleMusicChangeChecker.hasChanged(LLLILZJ());
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final int LLJLLL() {
        FragmentActivity fragmentActivity = this.v;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        return (int) UIUtils.dip2Px(fragmentActivity, 308);
    }

    public final int LLJZIJLIL() {
        FragmentActivity fragmentActivity = this.v;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        return (int) UIUtils.dip2Px(fragmentActivity, 56);
    }

    public final InterfaceC733950Sju LLLLIILL() {
        LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
        Function0<InterfaceC733950Sju> value;
        InterfaceC730710Seg interfaceC730710SegLLJLLIL = LLJLLIL();
        if (interfaceC730710SegLLJLLIL != null && (liveDataCe = interfaceC730710SegLLJLLIL.ce()) != null && (value = liveDataCe.getValue()) != null) {
            return value.invoke();
        }
        return null;
    }

    public final void LLLLLJLJLL() {
        MutableLiveData<C715290Ruu> mutableLiveData = this.D;
        if (mutableLiveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPreviewControlOpLiveData");
            mutableLiveData = null;
        }
        mutableLiveData.setValue(C715290Ruu.LIZ());
        View view = this.L1;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void LLLLLLLLLL() {
        this.f12549J = null;
        HandlerC285110Azi handlerC285110Azi = this.E;
        if (handlerC285110Azi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
            handlerC285110Azi = null;
        }
        QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
    }

    public final void pause() {
        MutableLiveData<C715290Ruu> mutableLiveData = this.D;
        if (mutableLiveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPreviewControlOpLiveData");
            mutableLiveData = null;
        }
        mutableLiveData.setValue(C715290Ruu.LIZJ());
        View view = this.L1;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditSubtitleScene.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditSubtitleScene.class, "differApiComponent", "getDifferApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/differ/EditAwemeDifferApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        v2 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final int LLL() {
        FragmentActivity fragmentActivity = this.v;
        FragmentActivity fragmentActivity2 = null;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        int iLIZJ = (C706770RhA.LIZJ(fragmentActivity) - LLJZIJLIL()) - LLJLLL();
        FragmentActivity fragmentActivity3 = this.v;
        if (fragmentActivity3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity3 = null;
        }
        int iLJIILIIL = iLIZJ - C706770RhA.LJIILIIL(fragmentActivity3);
        FragmentActivity fragmentActivity4 = this.v;
        if (fragmentActivity4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
        } else {
            fragmentActivity2 = fragmentActivity4;
        }
        return iLJIILIIL - C706770RhA.LJFF(fragmentActivity2);
    }

    public final void LLLLIL() {
        HandlerC285110Azi handlerC285110Azi = this.E;
        if (handlerC285110Azi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSafeHandler");
            handlerC285110Azi = null;
        }
        QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
        Animator animator = this.p2;
        if (animator != null) {
            animator.cancel();
        }
        this.e = null;
        HandlerC285110Azi handlerC285110Azi2 = this.F;
        if (handlerC285110Azi2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
            handlerC285110Azi2 = null;
        }
        QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi2, null);
        LLLILZ().reset();
        LLLIILIL().setVisibility(8);
    }

    public final void cancel() {
        LLLLLZ(false);
        LLLLLLLLLL();
        Animator animator = this.p2;
        if (animator != null) {
            animator.cancel();
        }
        this.e = null;
        HandlerC285110Azi handlerC285110Azi = this.F;
        if (handlerC285110Azi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
            handlerC285110Azi = null;
        }
        QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
        LLLJL().d.setValue(Boolean.FALSE);
        LLLJL().a.cancel();
    }

    public final void LLLLLLZZ() {
        C0S1H c0s1h;
        ArrayList arrayList = new ArrayList();
        if (LLLILZJ().infoStickerModel != null && LLLILZJ().infoStickerModel.hasSubtitle()) {
            Iterator<StickerItemModel> it = LLLILZJ().infoStickerModel.stickers.iterator();
            while (it.hasNext()) {
                StickerItemModel next = it.next();
                if (next.isSubtitle()) {
                    C715310Ruw.LJ("removeSubtitleForNewFramework", new ALambdaS291S0300000_17(this, (EditSubtitleScene) next, (StickerItemModel) arrayList, (ArrayList<String>) 3));
                    it.remove();
                }
            }
        }
        if ((!arrayList.isEmpty()) && (c0s1h = this.z) != null) {
            C715310Ruw.LIZLLL("removeSubtitleForNewFramework2", c0s1h, new ALambdaS901S0100000_17(arrayList, (ArrayList<String>) 176));
        }
        C716340Rwb.LIZ.clear();
        C716340Rwb.LIZIZ.clear();
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        LLLLLLLLLL();
        Animator animator = this.p2;
        if (animator != null) {
            animator.cancel();
        }
        this.e = null;
        HandlerC285110Azi handlerC285110Azi = this.F;
        if (handlerC285110Azi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
            handlerC285110Azi = null;
        }
        QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi, null);
        if (this.L != null) {
            FragmentActivity fragmentActivity = this.v;
            if (fragmentActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity = null;
            }
            C0H1V.LJFF(fragmentActivity);
            C0H1V.LJ(this.L);
            this.L = null;
        }
        View view = this.L1;
        if (view != null) {
            view.setVisibility(8);
        }
        SubtitleExtentionsKt.LIZ();
        LLLILZLLLI().stopScroll();
        LLLLLZ(false);
        this.T1.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LLJLIL() {
        /*
            r9 = this;
            X.0S1H r0 = r9.z
            r8 = 1
            if (r0 == 0) goto L24
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.vesdk.VEEditor$VEState r1 = r0.getState()
            com.ss.android.vesdk.VEEditor$VEState r0 = com.ss.android.vesdk.VEEditor.VEState.INITIALIZED
            if (r1 == r0) goto L29
            com.ss.android.vesdk.VEEditor$VEState r0 = com.ss.android.vesdk.VEEditor.VEState.PREPARED
            if (r1 == r0) goto L29
            com.ss.android.vesdk.VEEditor$VEState r0 = com.ss.android.vesdk.VEEditor.VEState.STARTED
            if (r1 == r0) goto L29
            com.ss.android.vesdk.VEEditor$VEState r0 = com.ss.android.vesdk.VEEditor.VEState.PAUSED
            if (r1 == r0) goto L29
            com.ss.android.vesdk.VEEditor$VEState r0 = com.ss.android.vesdk.VEEditor.VEState.SEEKING
            if (r1 == r0) goto L29
            com.ss.android.vesdk.VEEditor$VEState r0 = com.ss.android.vesdk.VEEditor.VEState.COMPLETED
            if (r1 == r0) goto L29
        L24:
            r0 = 1
        L25:
            r7 = -1
            if (r0 == 0) goto L2b
            return r7
        L29:
            r0 = 0
            goto L25
        L2b:
            long r5 = r9.Q
            X.0S3R r0 = r9.C
            java.lang.String r4 = "mCurrentPositionSource"
            r3 = 0
            if (r0 != 0) goto L38
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r3
        L38:
            long r1 = r0.LIZ()
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 != 0) goto L41
            return r7
        L41:
            X.0S3R r0 = r9.C
            if (r0 != 0) goto L49
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r3
        L49:
            long r0 = r0.LIZ()
            r9.Q = r0
            com.ss.android.ugc.tools.view.style.StyleRecyclerView r0 = r9.LLLILZLLLI()
            androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
            if (r0 != 0) goto L5a
            return r7
        L5a:
            X.0S6C r0 = r9.s
            if (r0 != 0) goto La7
            java.lang.String r0 = "mSubtitleAdapter"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L63:
            java.util.ArrayList<com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords> r7 = r3.a
            java.util.Iterator r6 = r7.iterator()
            java.lang.String r0 = "iterator(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
        L6e:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto La9
            java.lang.Object r5 = r6.next()
            java.lang.String r0 = "next(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords r5 = (com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords) r5
            int r0 = r5.getStartTime()
            if (r0 != 0) goto L8e
            int r1 = r5.getEndTime()
            int r0 = r9.A
            if (r1 != r0) goto L8e
            goto L6e
        L8e:
            int r0 = r5.getStartTime()
            long r1 = (long) r0
            long r3 = r9.Q
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 > 0) goto L6e
            int r0 = r5.getEndTime()
            long r1 = (long) r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L6e
            int r0 = r7.indexOf(r5)
            return r0
        La7:
            r3 = r0
            goto L63
        La9:
            int r0 = r7.size()
            int r0 = r0 - r8
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene.LLJLIL():int");
    }

    public final void LLLLLL() {
        ArrayList arrayList = new ArrayList();
        InfoStickerModel infoStickerModel = this.g;
        InfoStickerModel infoStickerModel2 = null;
        if (infoStickerModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
            infoStickerModel = null;
        }
        if (infoStickerModel.stickers != null) {
            InfoStickerModel infoStickerModel3 = this.g;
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
        LLLLLLZZ();
        if (!arrayList.isEmpty()) {
            LLJJIJIIJIL(this, arrayList);
        }
        InfoStickerModel infoStickerModel4 = LLLILZJ().infoStickerModel;
        InfoStickerModel infoStickerModel5 = this.g;
        if (infoStickerModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
            infoStickerModel5 = null;
        }
        infoStickerModel4.mAlign = infoStickerModel5.mAlign;
        InfoStickerModel infoStickerModel6 = LLLILZJ().infoStickerModel;
        InfoStickerModel infoStickerModel7 = this.g;
        if (infoStickerModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
            infoStickerModel7 = null;
        }
        infoStickerModel6.mBgMode = infoStickerModel7.mBgMode;
        InfoStickerModel infoStickerModel8 = LLLILZJ().infoStickerModel;
        InfoStickerModel infoStickerModel9 = this.g;
        if (infoStickerModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
            infoStickerModel9 = null;
        }
        infoStickerModel8.mColor = infoStickerModel9.mColor;
        InfoStickerModel infoStickerModel10 = LLLILZJ().infoStickerModel;
        InfoStickerModel infoStickerModel11 = this.g;
        if (infoStickerModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
            infoStickerModel11 = null;
        }
        infoStickerModel10.mFontType = infoStickerModel11.mFontType;
        InfoStickerModel infoStickerModel12 = LLLILZJ().infoStickerModel;
        InfoStickerModel infoStickerModel13 = this.g;
        if (infoStickerModel13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
            infoStickerModel13 = null;
        }
        infoStickerModel12.mFontPath = infoStickerModel13.mFontPath;
        InfoStickerModel infoStickerModel14 = LLLILZJ().infoStickerModel;
        InfoStickerModel infoStickerModel15 = this.g;
        if (infoStickerModel15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
        } else {
            infoStickerModel2 = infoStickerModel15;
        }
        infoStickerModel14.mFontId = infoStickerModel2.mFontId;
    }

    public final void LLLLLLLLL() {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC732920SiF infoStickerEditApi;
        if (LLLILZJ().infoStickerModel == null) {
            return;
        }
        C0S3R c0s3r = this.C;
        if (c0s3r == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurrentPositionSource");
            c0s3r = null;
        }
        long jLIZ = c0s3r.LIZ();
        for (StickerItemModel stickerItemModel : LLLILZJ().infoStickerModel.stickers) {
            if (stickerItemModel.isSubtitle() && stickerItemModel.startTime <= jLIZ && jLIZ <= stickerItemModel.endTime) {
                stickerItemModel.getId();
                StickerItemModel stickerItemModelDumpClonedData = stickerItemModel.dumpClonedData();
                if (stickerItemModelDumpClonedData != null) {
                    if (stickerItemModel != null) {
                        C0S1H c0s1h = this.z;
                        if (c0s1h != null) {
                            C715310Ruw.LIZLLL("modifySingleItem", c0s1h, new ALambdaS901S0100000_17(stickerItemModel, 174));
                        }
                        LLLILZJ().infoStickerModel.stickers.remove(stickerItemModel);
                        InterfaceC730710Seg interfaceC730710SegLLJLLIL = LLJLLIL();
                        if (interfaceC730710SegLLJLLIL != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegLLJLLIL.hf0()) != null && (infoStickerEditApi = interfaceC737140Sp3Hf0.getInfoStickerEditApi()) != null) {
                            infoStickerEditApi.Ee(stickerItemModelDumpClonedData, "");
                        }
                        C715310Ruw.LJ("modifySingleItem", new ALambdaS848S0100000_17(stickerItemModelDumpClonedData, 205));
                        LLLILZJ().infoStickerModel.stickers.add(stickerItemModelDumpClonedData);
                    }
                    C0S1H c0s1h2 = this.z;
                    if (c0s1h2 != null) {
                        c0s1h2.LLIL();
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    public final void LLLLLLZ() {
        this.K.clear();
        LLLLLLZZ();
        SubtitleEditTypeLayout subtitleEditTypeLayout = this.i;
        SubtitleTextView subtitleTextView = null;
        if (subtitleEditTypeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextStickerInputLayout");
            subtitleEditTypeLayout = null;
        }
        subtitleEditTypeLayout.LJIIZILJ(1, -1, 2, true, null);
        if (LLLILZJ().infoStickerModel == null) {
            return;
        }
        InfoStickerModel infoStickerModel = LLLILZJ().infoStickerModel;
        SubtitleTextView subtitleTextView2 = this.l;
        if (subtitleTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
            subtitleTextView2 = null;
        }
        infoStickerModel.mAlign = subtitleTextView2.getAlign();
        InfoStickerModel infoStickerModel2 = LLLILZJ().infoStickerModel;
        SubtitleTextView subtitleTextView3 = this.l;
        if (subtitleTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
            subtitleTextView3 = null;
        }
        infoStickerModel2.mBgMode = subtitleTextView3.getBgColorMode();
        InfoStickerModel infoStickerModel3 = LLLILZJ().infoStickerModel;
        SubtitleTextView subtitleTextView4 = this.l;
        if (subtitleTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
            subtitleTextView4 = null;
        }
        infoStickerModel3.mColor = subtitleTextView4.getBgColor();
        InfoStickerModel infoStickerModel4 = LLLILZJ().infoStickerModel;
        Intrinsics.checkNotNullExpressionValue(infoStickerModel4, "infoStickerModel");
        C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
        SubtitleTextView subtitleTextView5 = this.l;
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

    public final void LLLLLZ(boolean z) {
        int i;
        View view = this.P1;
        if (view != null) {
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            view.setImportantForAccessibility(i);
        }
    }

    public final void LLLLIILLL(ArrayList<String> arrayList) {
        this.P = false;
        C0S6B c0s6b = this.f12554t;
        C0S6B c0s6b2 = null;
        if (c0s6b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
            c0s6b = null;
        }
        ArrayList<UtteranceWithWords> arrayList2 = c0s6b.a;
        if (arrayList2.size() == arrayList.size()) {
            C0S6B c0s6b3 = this.f12554t;
            if (c0s6b3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
            } else {
                c0s6b2 = c0s6b3;
            }
            if (!(!c0s6b2.g.isEmpty())) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    if (!arrayList.get(i).equals(arrayList2.get(i).getText())) {
                        this.P = true;
                        return;
                    }
                }
                return;
            }
        }
        this.P = true;
    }

    public final void LLLLJ(C1FIL c1fil) {
        SubtitleStyleViewModel subtitleStyleViewModel = this.H;
        if (subtitleStyleViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
            subtitleStyleViewModel = null;
        }
        MutableLiveData<Integer> mutableLiveDataAl1 = subtitleStyleViewModel.al1();
        FragmentActivity fragmentActivity = this.v;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        mutableLiveDataAl1.removeObservers(fragmentActivity);
        SubtitleStyleViewModel subtitleStyleViewModel2 = this.H;
        if (subtitleStyleViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
            subtitleStyleViewModel2 = null;
        }
        MutableLiveData<Integer> mutableLiveDataYk1 = subtitleStyleViewModel2.Yk1();
        FragmentActivity fragmentActivity2 = this.v;
        if (fragmentActivity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity2 = null;
        }
        mutableLiveDataYk1.removeObservers(fragmentActivity2);
        SubtitleStyleViewModel subtitleStyleViewModel3 = this.H;
        if (subtitleStyleViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
            subtitleStyleViewModel3 = null;
        }
        MutableLiveData<Integer> mutableLiveDataZk1 = subtitleStyleViewModel3.Zk1();
        FragmentActivity fragmentActivity3 = this.v;
        if (fragmentActivity3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity3 = null;
        }
        mutableLiveDataZk1.removeObservers(fragmentActivity3);
        SubtitleStyleViewModel subtitleStyleViewModel4 = this.H;
        if (subtitleStyleViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
            subtitleStyleViewModel4 = null;
        }
        MutableLiveData<String> mutableLiveDataBl1 = subtitleStyleViewModel4.bl1();
        FragmentActivity fragmentActivity4 = this.v;
        if (fragmentActivity4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity4 = null;
        }
        mutableLiveDataBl1.removeObservers(fragmentActivity4);
        SubtitleTextView subtitleTextView = this.l;
        if (subtitleTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
            subtitleTextView = null;
        }
        subtitleTextView.setViewModel(null);
        c1fil.endTransition(new C696830REw() { // from class: X.0S3i
            @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZ() {
                this.LIZ.LLLFF().setVisibility(0);
                this.LIZ.LLLIZZ().setVisibility(0);
            }

            @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZJ() {
                this.LIZ.LLLJIL().setVisibility(0);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
                duration.setInterpolator(new EaseOutInterpolator());
                duration.addUpdateListener(new AUListenerS202S0100000_17(this.LIZ, 4));
                duration.start();
            }
        });
    }

    public final void LLLLLZIL(final Function0<Unit> function0) {
        FrameLayout frameLayoutLLLII = LLLII();
        LinearLayout linearLayoutLLLIILIL = LLLIILIL();
        View view = this.n;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRetryView");
            view = null;
        }
        final C1FIL c1fil = new C1FIL(linearLayoutLLLIILIL, view, frameLayoutLLLII);
        View view3 = this.n;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRetryView");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.zfu), new ACListenerS30S0200000_17(c1fil, this, 7));
        View view4 = this.n;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRetryView");
        } else {
            view2 = view4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.bl9), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene$showRetryUI$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                ViewEventTracker.onViewClick(view5);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view5);
                } else {
                    OperateMonitor.onClick(view5, EditSubtitleScene$showRetryUI$2.class.getName());
                    LIZ(this, view5);
                }
            }

            public static void LIZ(EditSubtitleScene$showRetryUI$2 editSubtitleScene$showRetryUI$2, View view5) {
                String simpleName;
                c1fil.endTransition(new C696830REw());
                this.LLLJL().a.cancel();
                this.showLoading(true);
                SubtitleMobExtKt.LIZIZ = "retry";
                SubtitleMobExtKt.LIZ = System.currentTimeMillis();
                ((ArrayList) SubtitleMobExtKt.LJFF).clear();
                SubtitleMobExtKt.LJ = 0;
                function0.invoke();
                CreativeMonitorExperiment.LJII("retry_auto_subtitle", new ALambdaS901S0100000_17(this, 182));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(editSubtitleScene$showRetryUI$2.toString());
                        sb.append(',');
                        if (view5 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view5.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sub9.EditSubtitleScene$showRetryUI$2", "com_ss_android_ugc_aweme_shortvideo_subtitle_EditSubtitleScene$showRetryUI$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        c1fil.LJFF(new C696830REw(), -1);
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [X.0S39] */
    public EditSubtitleScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 204));
        this.c = GamoraAlsExtKt.LIZIZ(this, InterfaceC730710Seg.class);
        this.d = 0.004f;
        new C1894850zIe();
        this.p = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.q = GamoraAlsExtKt.LIZ(this, InterfaceC716750RxG.class);
        this.u = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.w = C680170QfM.LIZIZ(diContainer, C0S3S.class);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(EditSubtitleViewModel.class);
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 16));
        this.y = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS848S0100000_17(this, 206));
        this.K = new ArrayList<>();
        this.S = new C0GR3() { // from class: X.0S39
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i != 4) {
                    return false;
                }
                LinearLayout linearLayout = this.a.M;
                ViewGroup viewGroup = null;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditView");
                    linearLayout = null;
                }
                if (linearLayout.isShown()) {
                    View view = this.a.N;
                    if (view != null) {
                        view.performClick();
                    }
                } else {
                    ViewGroup viewGroup2 = this.a.B;
                    if (viewGroup2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleView");
                    } else {
                        viewGroup = viewGroup2;
                    }
                    if (viewGroup.isShown()) {
                        EditSubtitleScene editSubtitleScene = this.a;
                        editSubtitleScene.LLLFF().performClick();
                        editSubtitleScene.LLLLLZ(false);
                    }
                }
                return true;
            }
        };
        this.T1 = new CompositeDisposable();
        this.V1 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 202));
        this.g2 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 201));
    }

    public final void LLJJJ(int i) {
        C1363400lTT c1363400lTT = this.j;
        C0S6C c0s6c = null;
        if (c1363400lTT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keyBoardListener");
            c1363400lTT = null;
        }
        c1363400lTT.LIZ();
        C0S1H c0s1h = this.z;
        if (c0s1h != null) {
            C715310Ruw.LIZLLL("", c0s1h, new ALambdaS121S0101000_17(this, i, 9));
            LLLLLJLJLL();
        }
        if (LLLILZLLLI().getAdapter() != null) {
            C0S6C c0s6c2 = this.s;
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
                if (utteranceWithWords.getStartTime() != 0 || utteranceWithWords.getEndTime() != this.A) {
                    if (utteranceWithWords.getStartTime() <= i && i <= utteranceWithWords.getEndTime()) {
                        size = arrayList.indexOf(utteranceWithWords);
                    }
                }
            }
            if (size >= 0) {
                C0S6C c0s6c3 = this.s;
                if (c0s6c3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                    c0s6c3 = null;
                }
                if (!TextUtils.isEmpty(c0s6c3.a.get(size).getText()) || size == 0) {
                    HighLightLayoutManager highLightLayoutManager = this.r;
                    if (highLightLayoutManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
                        highLightLayoutManager = null;
                    }
                    FragmentActivity fragmentActivity = this.v;
                    if (fragmentActivity == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity = null;
                    }
                    highLightLayoutManager.scrollToPositionWithOffset(size, (int) UIUtils.dip2Px(fragmentActivity, 52.0f));
                    C0S6C c0s6c4 = this.s;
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

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0S37] */
    public final void showLoading(boolean z) {
        View view = null;
        if (z) {
            this.e = new Runnable() { // from class: X.0S37
                public CallbackRunnable _d_p;
                public int a;
                public final int[] b = {R.string.__res_0x7f11075a, R.string.__res_0x7f110758, R.string.__res_0x7f110759};

                @Override // java.lang.Runnable
                public final void run() {
                    TextView textView = this.c.x1;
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
                    HandlerC285110Azi handlerC285110Azi2 = this.c.F;
                    if (handlerC285110Azi2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
                    } else {
                        handlerC285110Azi = handlerC285110Azi2;
                    }
                    handlerC285110Azi.postDelayed(this, 5000L);
                }
            };
            HandlerC285110Azi handlerC285110Azi = this.F;
            if (handlerC285110Azi == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
                handlerC285110Azi = null;
            }
            C0S37 c0s37 = this.e;
            Intrinsics.checkNotNull(c0s37);
            handlerC285110Azi.post(c0s37);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(15400L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS209S0200000_2(valueAnimatorOfFloat, this, 13));
            this.p2 = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
            LLLIILIL().setVisibility(0);
            LLLJIL().setVisibility(8);
            LLLIZZ().setVisibility(4);
            LLLFF().setVisibility(4);
            this.V = true;
            LLLILZ().reset();
            LLLILZ().showLoading();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLLIILIL(), R.id.cancel_btn), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene.showLoading.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, AnonymousClass1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(AnonymousClass1 anonymousClass1, View view2) {
                    FragmentActivity fragmentActivity = EditSubtitleScene.this.v;
                    String simpleName = null;
                    if (fragmentActivity == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity = null;
                    }
                    C1DRD c1drd = new C1DRD();
                    final EditSubtitleScene editSubtitleScene = EditSubtitleScene.this;
                    FragmentActivity fragmentActivity2 = editSubtitleScene.v;
                    if (fragmentActivity2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity2 = null;
                    }
                    c1drd.LIZ.LIZ = fragmentActivity2.getString(R.string.__res_0x7f110751);
                    FragmentActivity fragmentActivity3 = editSubtitleScene.v;
                    if (fragmentActivity3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity3 = null;
                    }
                    c1drd.LIZ(fragmentActivity3.getString(R.string.__res_0x7f1107ab), new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene$showLoading$1$1$1
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            if (editSubtitleScene.LLLLLILLIL()) {
                                editSubtitleScene.LLLLLLZ();
                            } else {
                                editSubtitleScene.LLLLLL();
                            }
                            editSubtitleScene.cancel();
                            EditSubtitleScene editSubtitleScene2 = editSubtitleScene;
                            EditSubtitleViewModel editSubtitleViewModelLLLJL = editSubtitleScene2.LLLJL();
                            ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(editSubtitleScene, 179);
                            editSubtitleScene2.getClass();
                            BaseJediView.DefaultImpls.LJIJ(editSubtitleScene2, editSubtitleViewModelLLLJL, aLambdaS901S0100000_17);
                            EditSubtitleScene editSubtitleScene3 = editSubtitleScene;
                            EditSubtitleViewModel editSubtitleViewModelLLLJL2 = editSubtitleScene3.LLLJL();
                            ALambdaS901S0100000_17 aLambdaS901S0100000_172 = new ALambdaS901S0100000_17(editSubtitleScene, 180);
                            editSubtitleScene3.getClass();
                            BaseJediView.DefaultImpls.LJIJ(editSubtitleScene3, editSubtitleViewModelLLLJL2, aLambdaS901S0100000_172);
                        }
                    });
                    FragmentActivity fragmentActivity4 = editSubtitleScene.v;
                    if (fragmentActivity4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity4 = null;
                    }
                    c1drd.LIZIZ(fragmentActivity4.getString(R.string.__res_0x7f110753), null);
                    CreativeStyleDialogFactory.LIZ(fragmentActivity, 1209, c1drd).show();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
                            sb.append(',');
                            if (view2 != null) {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sub9.EditSubtitleScene$showLoading$1", "com_ss_android_ugc_aweme_shortvideo_subtitle_EditSubtitleScene$showLoading$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else {
            LLLIZZ().setVisibility(0);
            LLLFF().setVisibility(0);
            if (this.V) {
                BaseJediView.DefaultImpls.LJIJ(this, LLLJL(), new ALambdaS901S0100000_17(this, 181));
                this.V = false;
            }
            Animator animator = this.p2;
            if (animator != null) {
                animator.cancel();
            }
            this.e = null;
            HandlerC285110Azi handlerC285110Azi2 = this.F;
            if (handlerC285110Azi2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
                handlerC285110Azi2 = null;
            }
            QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi2, null);
            LLLILZ().reset();
            LLLIILIL().setVisibility(8);
            LLLJIL().setVisibility(0);
            LLLJIL().setAlpha(1.0f);
        }
        View view2 = this.f12553m;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTypeView");
        } else {
            view = view2;
        }
        view.setVisibility(8);
    }

    public final void LLJJIJIL(List<UtteranceWithWords> list) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC732920SiF infoStickerEditApi;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new UtteranceWithWords(list.get(i)));
        }
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS66S0000000_12(14));
        }
        InterfaceC730710Seg interfaceC730710SegLLJLLIL = LLJLLIL();
        if (interfaceC730710SegLLJLLIL != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegLLJLLIL.hf0()) != null && (infoStickerEditApi = interfaceC737140Sp3Hf0.getInfoStickerEditApi()) != null) {
            infoStickerEditApi.rH("");
        }
        C715310Ruw.LJ("", AFLambdaS315S0000000_17.get$arr$(146));
        LLJJIJIIJIL(this, arrayList);
        C0S1H c0s1h = this.z;
        if (c0s1h != null) {
            c0s1h.LLIL();
        }
        ((LiveData) ((EditStickerViewModel) this.y.getValue()).c.getValue()).setValue(Boolean.TRUE);
        C0S3R c0s3r = null;
        if (!this.U) {
            this.U = true;
            SubtitleEditTypeLayout subtitleEditTypeLayout = this.i;
            if (subtitleEditTypeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextStickerInputLayout");
                subtitleEditTypeLayout = null;
            }
            subtitleEditTypeLayout.LJIIZILJ(1, -1, 2, true, null);
            InfoStickerModel infoStickerModel = LLLILZJ().infoStickerModel;
            SubtitleTextView subtitleTextView = this.l;
            if (subtitleTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
                subtitleTextView = null;
            }
            infoStickerModel.mAlign = subtitleTextView.getAlign();
            InfoStickerModel infoStickerModel2 = LLLILZJ().infoStickerModel;
            SubtitleTextView subtitleTextView2 = this.l;
            if (subtitleTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
                subtitleTextView2 = null;
            }
            infoStickerModel2.mBgMode = subtitleTextView2.getBgColorMode();
            InfoStickerModel infoStickerModel3 = LLLILZJ().infoStickerModel;
            SubtitleTextView subtitleTextView3 = this.l;
            if (subtitleTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
                subtitleTextView3 = null;
            }
            infoStickerModel3.mColor = subtitleTextView3.getBgColor();
            InfoStickerModel infoStickerModel4 = LLLILZJ().infoStickerModel;
            Intrinsics.checkNotNullExpressionValue(infoStickerModel4, "infoStickerModel");
            C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
            SubtitleTextView subtitleTextView4 = this.l;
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
        C0S1H c0s1h2 = this.z;
        if (c0s1h2 != null) {
            C715310Ruw.LIZLLL("", c0s1h2, new ALambdaS901S0100000_17(this, 166));
        }
        pause();
        MutableLiveData<C715290Ruu> mutableLiveData = this.D;
        if (mutableLiveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPreviewControlOpLiveData");
            mutableLiveData = null;
        }
        C0S3R c0s3r2 = this.C;
        if (c0s3r2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurrentPositionSource");
        } else {
            c0s3r = c0s3r2;
        }
        c0s3r.getClass();
        mutableLiveData.setValue(C715290Ruu.LIZLLL(0L));
        showLoading(false);
        LLLLLIL(arrayList);
        LLLLLJLJLL();
        BaseJediView.DefaultImpls.LJIJ(this, LLLJL(), new ALambdaS901S0100000_17(this, 167));
    }

    public final void LLLLLIL(List<UtteranceWithWords> list) {
        this.K.clear();
        if (this.L != null) {
            FragmentActivity fragmentActivity = this.v;
            if (fragmentActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity = null;
            }
            C0H1V.LJFF(fragmentActivity);
            C0H1V.LJ(this.L);
            this.L = null;
        }
        int i = 0;
        LLLJIL().setVisibility(0);
        LLLJIL().setAlpha(1.0f);
        LLLIZZ().setVisibility(0);
        LLLFF().setVisibility(0);
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            return;
        }
        if (((UtteranceWithWords) arrayList.get(0)).getStartTime() != 0) {
            this.K.add(new UtteranceWithWords(0, ((UtteranceWithWords) arrayList.get(0)).getStartTime() - 1, "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString()));
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 == arrayList.size() - 1) {
                this.K.add(new UtteranceWithWords((UtteranceWithWords) arrayList.get(i2)));
            } else {
                this.K.add(new UtteranceWithWords((UtteranceWithWords) arrayList.get(i2)));
                this.K.add(new UtteranceWithWords(((UtteranceWithWords) arrayList.get(i2)).getEndTime() + 1, ((UtteranceWithWords) arrayList.get(i2 + 1)).getStartTime() - 1, "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString()));
            }
        }
        if (((UtteranceWithWords) arrayList.get(arrayList.size() - 1)).getEndTime() != this.A) {
            this.K.add(new UtteranceWithWords(((UtteranceWithWords) arrayList.get(arrayList.size() - 1)).getEndTime() + 1, this.A, "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString()));
        }
        ArrayList<UtteranceWithWords> arrayList2 = new ArrayList<>();
        int size2 = this.K.size();
        for (int i3 = 0; i3 < size2; i3++) {
            UtteranceWithWords utteranceWithWords = this.K.get(i3);
            Intrinsics.checkNotNullExpressionValue(utteranceWithWords, "get(...)");
            arrayList2.add(new UtteranceWithWords(utteranceWithWords));
        }
        C0S6C c0s6c = this.s;
        if (c0s6c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
            c0s6c = null;
        }
        c0s6c.LLLLJI(arrayList2);
        int iLLJLIL = LLJLIL();
        if (iLLJLIL != -1) {
            i = iLLJLIL;
        }
        HighLightLayoutManager highLightLayoutManager = this.r;
        if (highLightLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
            highLightLayoutManager = null;
        }
        highLightLayoutManager.smoothScrollToPosition(LLLILZLLLI(), new RecyclerView.State(), i);
        C0S1H c0s1h = this.z;
        if (c0s1h != null) {
            c0s1h.LJIIL(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02dc  */
    /* JADX WARN: Type inference failed for: r0v77, types: [X.0H1W, com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene$startNetWatch$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLZL(final boolean r15) {
        /*
            Method dump skipped, instructions count: 893
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene.LLLLLZL(boolean):void");
    }

    /* JADX WARN: Type inference failed for: r0v73, types: [X.0S2r] */
    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws Throwable {
        int duration;
        super.onActivityCreated(bundle);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        this.v = fragmentActivity;
        MutableLiveData<C715290Ruu> mutableLiveData = null;
        Object obj = fragmentActivity;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            obj = null;
        }
        this.R = (C0GX3) obj;
        FragmentActivity fragmentActivity2 = this.v;
        if (fragmentActivity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity2 = null;
        }
        this.H = (SubtitleStyleViewModel) C738830Srm.LIZJ(fragmentActivity2, this).get(SubtitleStyleViewModel.class);
        C0S1H c0s1h = (C0S1H) LLLIIL().Ll().getValue();
        this.z = c0s1h;
        if (c0s1h != null) {
            duration = c0s1h.getDuration();
        } else {
            duration = 0;
        }
        this.A = duration;
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(this);
        QmiHandler.setName2(handlerC285110Azi, "EditSubtitleScene_initData_mSafeHandler");
        this.E = handlerC285110Azi;
        HandlerC285110Azi handlerC285110Azi2 = new HandlerC285110Azi(this);
        QmiHandler.setName2(handlerC285110Azi2, "EditSubtitleScene_initData_mTipsHandler");
        this.F = handlerC285110Azi2;
        FragmentActivity fragmentActivity3 = this.v;
        if (fragmentActivity3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity3 = null;
        }
        Object systemService = fragmentActivity3.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        this.G = (InputMethodManager) systemService;
        C0T35 c0t35LIZIZ = C0T35.LIZIZ();
        FragmentActivity fragmentActivity4 = this.v;
        if (fragmentActivity4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity4 = null;
        }
        c0t35LIZIZ.LIZLLL(fragmentActivity4);
        View viewRequireViewById = requireViewById(R.id.wv__res_0x7f0a959d);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewRequireViewById;
        this.B = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleView");
            viewGroup = null;
        }
        viewGroup.setVisibility(8);
        ViewGroup viewGroup2 = this.B;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleView");
            viewGroup2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.hkm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup3 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(viewGroup3, "<set-?>");
        this.f12551X = viewGroup3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.e6o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.f12552Y = frameLayout;
        ViewGroup.LayoutParams layoutParams = LLLII().getLayoutParams();
        layoutParams.height = viewGroup2.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0701bf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LLLII(), layoutParams);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.tv_cancel);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.Z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._4gq_res_0x7f0ac5b9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.H0 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.pw7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.L0 = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.l7m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        Intrinsics.checkNotNullParameter(dmtStatusView, "<set-?>");
        this.P0 = dmtStatusView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.zf__res_0x7f0aa613);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        LinearLayout linearLayout2 = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        Intrinsics.checkNotNullParameter(linearLayout2, "<set-?>");
        this.V0 = linearLayout2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        StyleRecyclerView styleRecyclerView = (StyleRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        Intrinsics.checkNotNullParameter(styleRecyclerView, "<set-?>");
        this.b1 = styleRecyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.knj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.g1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.k1u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.p1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        C1473905j4.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, new ALambdaS848S0100000_17(this, 198));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.k1s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.u1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        C1473905j4.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, new ALambdaS848S0100000_17(this, 199));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.loading_progress);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.v1 = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.px9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        Intrinsics.checkNotNullParameter(textView2, "<set-?>");
        this.x1 = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.k1t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.y1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        C1473905j4.LJ(LLLIIIIL(), new ALambdaS848S0100000_17(this, CameraPositionSearchWaitTime.DEFAULT));
        this.P1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.e7k);
        this.L1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.iv_play);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.dby);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        CheckBox checkBox = (CheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        Intrinsics.checkNotNullParameter(checkBox, "<set-?>");
        this.C1 = checkBox;
        BaseJediView.DefaultImpls.LJIJ(this, LLLJL(), new ALambdaS901S0100000_17(this, 168));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.zfo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.H1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        this.h = new AbstractViewOnClickListenerC693200R0x() { // from class: X.0S2r
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View v) {
                String strLIZLLL;
                Intrinsics.checkNotNullParameter(v, "v");
                final EditSubtitleScene editSubtitleScene = this.d;
                C0S6C c0s6c = null;
                ViewGroup viewGroup4 = null;
                FragmentActivity fragmentActivity5 = null;
                FragmentActivity fragmentActivity6 = null;
                FragmentActivity fragmentActivity7 = null;
                if (Intrinsics.areEqual(v, editSubtitleScene.LLLFF())) {
                    if (editSubtitleScene.LLLILZJ().infoStickerModel == null) {
                        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("EditSubtitleScene InfoStickerModel null, mSubtitleView isShow:");
                        ViewGroup viewGroup5 = editSubtitleScene.B;
                        if (viewGroup5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleView");
                        } else {
                            viewGroup4 = viewGroup5;
                        }
                        sb.append(viewGroup4.isShown());
                        sb.append(" scene is showing:");
                        sb.append(editSubtitleScene.LLLJL().e);
                        C1G59.LJII(c1776250wDM, "subtitle", StringBuilderCache.release(sb));
                        editSubtitleScene.cancel();
                        return;
                    }
                    int i = editSubtitleScene.LLLILZJ().infoStickerModel.mAlign;
                    InfoStickerModel infoStickerModel = editSubtitleScene.g;
                    if (infoStickerModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
                        infoStickerModel = null;
                    }
                    if (i == infoStickerModel.mAlign) {
                        int i2 = editSubtitleScene.LLLILZJ().infoStickerModel.mBgMode;
                        InfoStickerModel infoStickerModel2 = editSubtitleScene.g;
                        if (infoStickerModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
                            infoStickerModel2 = null;
                        }
                        if (i2 == infoStickerModel2.mBgMode) {
                            int i3 = editSubtitleScene.LLLILZJ().infoStickerModel.mColor;
                            InfoStickerModel infoStickerModel3 = editSubtitleScene.g;
                            if (infoStickerModel3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
                                infoStickerModel3 = null;
                            }
                            if (i3 == infoStickerModel3.mColor) {
                                String str = editSubtitleScene.LLLILZJ().infoStickerModel.mFontType;
                                InfoStickerModel infoStickerModel4 = editSubtitleScene.g;
                                if (infoStickerModel4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
                                    infoStickerModel4 = null;
                                }
                                if (Intrinsics.areEqual(str, infoStickerModel4.mFontType)) {
                                    int size = editSubtitleScene.LLLILZJ().infoStickerModel.stickers.size();
                                    InfoStickerModel infoStickerModel5 = editSubtitleScene.g;
                                    if (infoStickerModel5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mInfoStickerModelTmp");
                                        infoStickerModel5 = null;
                                    }
                                    if (size == infoStickerModel5.stickers.size() && ((C0SWH) editSubtitleScene.b.getValue()).P.size() <= 1 && !editSubtitleScene.P && !editSubtitleScene.LLLLLILLIL()) {
                                        editSubtitleScene.cancel();
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    FragmentActivity fragmentActivity8 = editSubtitleScene.v;
                    if (fragmentActivity8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity8 = null;
                    }
                    C1DRD c1drd = new C1DRD();
                    FragmentActivity fragmentActivity9 = editSubtitleScene.v;
                    if (fragmentActivity9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity9 = null;
                    }
                    c1drd.LIZ.LIZ = fragmentActivity9.getString(R.string.__res_0x7f11075c);
                    FragmentActivity fragmentActivity10 = editSubtitleScene.v;
                    if (fragmentActivity10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity10 = null;
                    }
                    c1drd.LIZ(fragmentActivity10.getString(R.string.__res_0x7f110cca), null);
                    FragmentActivity fragmentActivity11 = editSubtitleScene.v;
                    if (fragmentActivity11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    } else {
                        fragmentActivity5 = fragmentActivity11;
                    }
                    c1drd.LIZIZ(fragmentActivity5.getString(R.string.__res_0x7f111e60), new ACListenerS544S0100000_17(editSubtitleScene, 13));
                    CreativeStyleDialogFactory.LIZ(fragmentActivity8, 1209, c1drd).show();
                    return;
                }
                if (Intrinsics.areEqual(v, editSubtitleScene.LLLIZZ())) {
                    C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
                    InfoStickerModel infoStickerModel6 = editSubtitleScene.LLLILZJ().infoStickerModel;
                    if (infoStickerModel6 == null || (strLIZLLL = infoStickerModel6.mFontType) == null) {
                        strLIZLLL = C0T36.LJIIIIZZ().LIZLLL(1);
                    }
                    c0t36LJIIIIZZ.LJIILL(strLIZLLL);
                    editSubtitleScene.LLLLLLLLLL();
                    Animator animator = editSubtitleScene.p2;
                    if (animator != null) {
                        animator.cancel();
                    }
                    editSubtitleScene.e = null;
                    HandlerC285110Azi handlerC285110Azi3 = editSubtitleScene.F;
                    if (handlerC285110Azi3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTipsHandler");
                        handlerC285110Azi3 = null;
                    }
                    QmiHandler.removeCallbacksAndMessages2(handlerC285110Azi3, null);
                    editSubtitleScene.LLLJL().d.setValue(Boolean.TRUE);
                    editSubtitleScene.LLLILZJ().mSubtitleMusicChangeChecker.getData(editSubtitleScene.LLLILZJ());
                    editSubtitleScene.LLLLLZ(false);
                    CreativeMonitorExperiment.LJII("save_subtitle", new ALambdaS901S0100000_17(editSubtitleScene, 178));
                    return;
                }
                View view = editSubtitleScene.p1;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFont");
                    view = null;
                }
                if (Intrinsics.areEqual(v, view)) {
                    if (editSubtitleScene.LLLILZJ().infoStickerModel == null) {
                        editSubtitleScene.LLLILZJ().infoStickerModel = new InfoStickerModel(editSubtitleScene.LLLILZJ().workDir());
                    }
                    SubtitleEditTypeLayout subtitleEditTypeLayout = editSubtitleScene.i;
                    if (subtitleEditTypeLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTextStickerInputLayout");
                        subtitleEditTypeLayout = null;
                    }
                    subtitleEditTypeLayout.LJIIZILJ(editSubtitleScene.LLLILZJ().infoStickerModel.mBgMode, editSubtitleScene.LLLILZJ().infoStickerModel.mColor, editSubtitleScene.LLLILZJ().infoStickerModel.mAlign, false, editSubtitleScene.LLLILZJ().infoStickerModel.mFontType);
                    C0T36 c0t36LJIIIIZZ2 = C0T36.LJIIIIZZ();
                    SubtitleTextView subtitleTextView = editSubtitleScene.l;
                    if (subtitleTextView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
                        subtitleTextView = null;
                    }
                    Typeface typeface = subtitleTextView.getTypeface();
                    c0t36LJIIIIZZ2.getClass();
                    String strLJIIIZ = C0T36.LJIIIZ(typeface);
                    SubtitleTextView subtitleTextView2 = editSubtitleScene.l;
                    if (subtitleTextView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
                        subtitleTextView2 = null;
                    }
                    int bgColorMode = subtitleTextView2.getBgColorMode();
                    SubtitleTextView subtitleTextView3 = editSubtitleScene.l;
                    if (subtitleTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
                        subtitleTextView3 = null;
                    }
                    int bgColor = subtitleTextView3.getBgColor();
                    SubtitleTextView subtitleTextView4 = editSubtitleScene.l;
                    if (subtitleTextView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
                        subtitleTextView4 = null;
                    }
                    int align = subtitleTextView4.getAlign();
                    SubtitleStyleViewModel subtitleStyleViewModel = editSubtitleScene.H;
                    if (subtitleStyleViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
                        subtitleStyleViewModel = null;
                    }
                    Intrinsics.checkNotNull(strLJIIIZ);
                    subtitleStyleViewModel.cl1(bgColorMode, bgColor, align, strLJIIIZ);
                    SubtitleTextView subtitleTextView5 = editSubtitleScene.l;
                    if (subtitleTextView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
                        subtitleTextView5 = null;
                    }
                    SubtitleStyleViewModel subtitleStyleViewModel2 = editSubtitleScene.H;
                    if (subtitleStyleViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
                        subtitleStyleViewModel2 = null;
                    }
                    subtitleTextView5.setViewModel(subtitleStyleViewModel2);
                    SubtitleStyleViewModel subtitleStyleViewModel3 = editSubtitleScene.H;
                    if (subtitleStyleViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
                        subtitleStyleViewModel3 = null;
                    }
                    MutableLiveData<String> mutableLiveDataBl1 = subtitleStyleViewModel3.bl1();
                    FragmentActivity fragmentActivity12 = editSubtitleScene.v;
                    if (fragmentActivity12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity12 = null;
                    }
                    mutableLiveDataBl1.observe(fragmentActivity12, new AObjectS155S0100000_17(editSubtitleScene, 15));
                    SubtitleStyleViewModel subtitleStyleViewModel4 = editSubtitleScene.H;
                    if (subtitleStyleViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
                        subtitleStyleViewModel4 = null;
                    }
                    MutableLiveData<Integer> mutableLiveDataAl1 = subtitleStyleViewModel4.al1();
                    FragmentActivity fragmentActivity13 = editSubtitleScene.v;
                    if (fragmentActivity13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity13 = null;
                    }
                    mutableLiveDataAl1.observe(fragmentActivity13, new AObjectS155S0100000_17(editSubtitleScene, 16));
                    SubtitleStyleViewModel subtitleStyleViewModel5 = editSubtitleScene.H;
                    if (subtitleStyleViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
                        subtitleStyleViewModel5 = null;
                    }
                    MutableLiveData<Integer> mutableLiveDataZk1 = subtitleStyleViewModel5.Zk1();
                    FragmentActivity fragmentActivity14 = editSubtitleScene.v;
                    if (fragmentActivity14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity14 = null;
                    }
                    mutableLiveDataZk1.observe(fragmentActivity14, new AObjectS155S0100000_17(editSubtitleScene, 17));
                    SubtitleStyleViewModel subtitleStyleViewModel6 = editSubtitleScene.H;
                    if (subtitleStyleViewModel6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mStyleViewModel");
                        subtitleStyleViewModel6 = null;
                    }
                    MutableLiveData<Integer> mutableLiveDataYk1 = subtitleStyleViewModel6.Yk1();
                    FragmentActivity fragmentActivity15 = editSubtitleScene.v;
                    if (fragmentActivity15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity15 = null;
                    }
                    mutableLiveDataYk1.observe(fragmentActivity15, new AObjectS155S0100000_17(editSubtitleScene, 18));
                    FrameLayout frameLayoutLLLII = editSubtitleScene.LLLII();
                    LinearLayout linearLayoutLLLJIL = editSubtitleScene.LLLJIL();
                    View view2 = editSubtitleScene.f12553m;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditTypeView");
                        view2 = null;
                    }
                    C1FIL c1fil = new C1FIL(linearLayoutLLLJIL, view2, frameLayoutLLLII);
                    View view3 = editSubtitleScene.f12553m;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditTypeView");
                        view3 = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.b5b);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, new ACListenerS0S1203000_2(editSubtitleScene, bgColorMode, bgColor, align, strLJIIIZ, c1fil, 0));
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17.setContentDescription(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17.getResources().getString(R.string.__res_0x7f110cca));
                    View view4 = editSubtitleScene.f12553m;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditTypeView");
                        view4 = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.zjx);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, new ACListenerS16S0200000_2(editSubtitleScene, c1fil, 1069));
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18.setContentDescription(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18.getResources().getString(R.string.__res_0x7f11772f));
                    C696830REw c696830REw = new C696830REw() { // from class: X.0S3g
                        @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
                        public final void LIZIZ() {
                            editSubtitleScene.LLLFF().setVisibility(4);
                            editSubtitleScene.LLLIZZ().setVisibility(4);
                            editSubtitleScene.LLLJIL().setVisibility(0);
                            ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
                            duration2.setInterpolator(new EaseOutInterpolator());
                            duration2.addUpdateListener(new AUListenerS202S0100000_17(editSubtitleScene, 5));
                            final EditSubtitleScene editSubtitleScene2 = editSubtitleScene;
                            TimonTransmit.android_animation_Animator_addListener(duration2, new AnimatorListenerAdapter() { // from class: X.0S3m
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    editSubtitleScene2.LLLJIL().setVisibility(4);
                                }
                            });
                            duration2.start();
                        }
                    };
                    FragmentActivity fragmentActivity16 = editSubtitleScene.v;
                    if (fragmentActivity16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    } else {
                        fragmentActivity6 = fragmentActivity16;
                    }
                    c1fil.LJFF(c696830REw, (int) UIUtils.dip2Px(fragmentActivity6, 232.0f));
                    CreativeMonitorExperiment.LJII("edit_text", new ALambdaS901S0100000_17(editSubtitleScene, 184));
                    return;
                }
                View view5 = editSubtitleScene.u1;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDelete");
                    view5 = null;
                }
                if (Intrinsics.areEqual(v, view5)) {
                    FragmentActivity fragmentActivity17 = editSubtitleScene.v;
                    if (fragmentActivity17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity17 = null;
                    }
                    C1DRD c1drd2 = new C1DRD();
                    FragmentActivity fragmentActivity18 = editSubtitleScene.v;
                    if (fragmentActivity18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity18 = null;
                    }
                    c1drd2.LIZ.LIZ = fragmentActivity18.getString(R.string.__res_0x7f110738);
                    FragmentActivity fragmentActivity19 = editSubtitleScene.v;
                    if (fragmentActivity19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                        fragmentActivity19 = null;
                    }
                    c1drd2.LIZ(fragmentActivity19.getString(R.string.__res_0x7f110cca), null);
                    FragmentActivity fragmentActivity20 = editSubtitleScene.v;
                    if (fragmentActivity20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    } else {
                        fragmentActivity7 = fragmentActivity20;
                    }
                    c1drd2.LIZIZ(fragmentActivity7.getString(R.string.__res_0x7f111e60), new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene$removeSubtitleAndExit$1$1
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i4) {
                            editSubtitleScene.cancel();
                            editSubtitleScene.LLLLLLZ();
                            CaptionModel captionModel = editSubtitleScene.LLLILZJ().getCaptionModel();
                            captionModel.setEnableMandarinTranslation(null);
                            captionModel.setTranslationLanguage(null);
                            captionModel.setMandarinTranslation(null);
                            EditSubtitleScene editSubtitleScene2 = editSubtitleScene;
                            EditSubtitleViewModel editSubtitleViewModelLLLJL = editSubtitleScene2.LLLJL();
                            ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(editSubtitleScene, 175);
                            editSubtitleScene2.getClass();
                            BaseJediView.DefaultImpls.LJIJ(editSubtitleScene2, editSubtitleViewModelLLLJL, aLambdaS901S0100000_17);
                        }
                    });
                    CreativeStyleDialogFactory.LIZ(fragmentActivity17, 1210, c1drd2).show();
                    return;
                }
                if (!Intrinsics.areEqual(v, editSubtitleScene.LLLIIIIL())) {
                    return;
                }
                C0S6C c0s6c2 = editSubtitleScene.s;
                if (c0s6c2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                } else {
                    c0s6c = c0s6c2;
                }
                int i4 = c0s6c.c;
                if (i4 == -1) {
                    return;
                }
                editSubtitleScene.LLJJJIL(i4, true);
                editSubtitleScene.LLLLLZ(false);
            }
        };
        FragmentActivity fragmentActivity5 = this.v;
        if (fragmentActivity5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivity5), R.layout.__res_0x7f0d35b8, LLLII(), false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.f12553m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0d2_res_0x7f0aac06);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        this.i = (SubtitleEditTypeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View view = this.f12553m;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTypeView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fpt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        SubtitleTextView subtitleTextView = (SubtitleTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        this.l = subtitleTextView;
        if (subtitleTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInvisibleEditText");
            subtitleTextView = null;
        }
        subtitleTextView.setVisibility(4);
        View view2 = this.f12553m;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditTypeView");
            view2 = null;
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.b5b);
        imageView.setVisibility(0);
        imageView.setContentDescription(imageView.getResources().getString(R.string.__res_0x7f110cca));
        FragmentActivity fragmentActivity6 = this.v;
        if (fragmentActivity6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivity6), R.layout.__res_0x7f0d35b7, LLLIILIL(), false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        FragmentActivity fragmentActivity7 = this.v;
        if (fragmentActivity7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity7 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivity7), R.layout.__res_0x7f0d35b6, LLLIILIL(), false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3;
        View viewLLLFF = LLLFF();
        C719140S2r c719140S2r = this.h;
        if (c719140S2r == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debounceOnClickListener");
            c719140S2r = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLLLFF, c719140S2r);
        View viewLLLIZZ = LLLIZZ();
        C719140S2r c719140S2r2 = this.h;
        if (c719140S2r2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debounceOnClickListener");
            c719140S2r2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLLLIZZ, c719140S2r2);
        View view3 = this.p1;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFont");
            view3 = null;
        }
        C719140S2r c719140S2r3 = this.h;
        if (c719140S2r3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debounceOnClickListener");
            c719140S2r3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, c719140S2r3);
        View view4 = this.u1;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelete");
            view4 = null;
        }
        C719140S2r c719140S2r4 = this.h;
        if (c719140S2r4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debounceOnClickListener");
            c719140S2r4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, c719140S2r4);
        View viewLLLIIIIL = LLLIIIIL();
        C719140S2r c719140S2r5 = this.h;
        if (c719140S2r5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debounceOnClickListener");
            c719140S2r5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLLLIIIIL, c719140S2r5);
        DmtStatusView dmtStatusViewLLLILZ = LLLILZ();
        FragmentActivity fragmentActivity8 = this.v;
        if (fragmentActivity8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity8 = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(fragmentActivity8);
        builderCreateDefaultBuilder.setColorMode(1);
        dmtStatusViewLLLILZ.setBuilder(builderCreateDefaultBuilder);
        FragmentActivity fragmentActivity9 = this.v;
        if (fragmentActivity9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity9 = null;
        }
        this.r = new HighLightLayoutManager(fragmentActivity9);
        this.s = new C0S6C(new ArrayList(), LLLILZLLLI(), new EditSubtitleScene$initView$3(this));
        StyleRecyclerView styleRecyclerViewLLLILZLLLI = LLLILZLLLI();
        HighLightLayoutManager highLightLayoutManager = this.r;
        if (highLightLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHighLightLayoutManager");
            highLightLayoutManager = null;
        }
        styleRecyclerViewLLLILZLLLI.setLayoutManager(highLightLayoutManager);
        C0S6C c0s6c = this.s;
        if (c0s6c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
            c0s6c = null;
        }
        styleRecyclerViewLLLILZLLLI.setAdapter(c0s6c);
        styleRecyclerViewLLLILZLLLI.addItemDecoration(new C05UE((int) UIUtils.dip2Px(styleRecyclerViewLLLILZLLLI.getContext(), 52.0f), (int) UIUtils.dip2Px(styleRecyclerViewLLLILZLLLI.getContext(), 106.0f)));
        RecyclerView.ItemAnimator itemAnimator = styleRecyclerViewLLLILZLLLI.getItemAnimator();
        Intrinsics.checkNotNull(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        LLLILZLLLI().addOnScrollListener(new ASListenerS0S0120000_17(this, 0));
        FragmentActivity fragmentActivity10 = this.v;
        if (fragmentActivity10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity10 = null;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(fragmentActivity10);
        ViewGroup viewGroup4 = this.B;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleView");
            viewGroup4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d35b1, viewGroup4, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.M = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4;
        FragmentActivity fragmentActivity11 = this.v;
        if (fragmentActivity11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity11 = null;
        }
        this.f12554t = new C0S6B(fragmentActivity11, new ArrayList(), new ArrayList(), LLLILZJ(), (InterfaceC716520Rwt) this.a.LJII(null, InterfaceC716520Rwt.class), new ALambdaS901S0100000_17(this, 172));
        LinearLayout linearLayout3 = this.M;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditView");
            linearLayout3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout3, R.id.hhb);
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        FragmentActivity fragmentActivity12 = this.v;
        if (fragmentActivity12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity12 = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(fragmentActivity12, 1, false));
        C0S6B c0s6b = this.f12554t;
        if (c0s6b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
            c0s6b = null;
        }
        recyclerView.setAdapter(c0s6b);
        recyclerView.addItemDecoration(new C05UE((int) UIUtils.dip2Px(recyclerView.getContext(), 0.0f), (int) UIUtils.dip2Px(recyclerView.getContext(), 40.0f)));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "apply(...)");
        this.I = recyclerView;
        C0S6B c0s6b2 = this.f12554t;
        if (c0s6b2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
            c0s6b2 = null;
        }
        RecyclerView recyclerView2 = this.I;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
            recyclerView2 = null;
        }
        c0s6b2.i = recyclerView2;
        final View view5 = this.P1;
        if (view5 != null) {
            view5.setFocusable(true);
            view5.setImportantForAccessibility(1);
            ViewCompat.setAccessibilityDelegate(view5, new AccessibilityDelegateCompat() { // from class: X.0S9Z
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) throws Resources.NotFoundException {
                    String string;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    View view6 = this.a.L1;
                    if (view6 != null && view6.getVisibility() == 0) {
                        string = view5.getResources().getString(R.string.__res_0x7f1185d7);
                    } else {
                        string = view5.getResources().getString(R.string.__res_0x7f11863a);
                    }
                    info.setText(string);
                }
            });
        }
        View view6 = this.H1;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleDoneTv");
            view6 = null;
        }
        view6.setVisibility(8);
        LLLL().setVisibility(8);
        BaseJediView.DefaultImpls.LJIJ(this, LLLJL(), new ALambdaS901S0100000_17(this, 173));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(LLLL(), new CompoundButton.OnCheckedChangeListener() { // from class: com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene$initView$10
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
                this.a.LLLJL().Yk1(z);
                EditSubtitleScene editSubtitleScene = this.a;
                editSubtitleScene.W = true;
                EditSubtitleViewModel editSubtitleViewModelLLLJL = editSubtitleScene.LLLJL();
                ALambdaS87S0110000_17 aLambdaS87S0110000_17 = new ALambdaS87S0110000_17(z, this.a, 6);
                editSubtitleScene.getClass();
                BaseJediView.DefaultImpls.LJIJ(editSubtitleScene, editSubtitleViewModelLLLJL, aLambdaS87S0110000_17);
            }
        });
        this.C = new C0S3R(this);
        MutableLiveData<C715290Ruu> mutableLiveDataZ31 = LLLIIL().Z31();
        this.D = mutableLiveDataZ31;
        if (mutableLiveDataZ31 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPreviewControlOpLiveData");
        } else {
            mutableLiveData = mutableLiveDataZ31;
        }
        mutableLiveData.observe(this, new AObjectS155S0100000_17(this, 14));
        EditSubtitleViewModel editSubtitleViewModelLLLJL = LLLJL();
        EditSubtitleScene$initShowSubtitleObserver$1 editSubtitleScene$initShowSubtitleObserver$1 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene$initShowSubtitleObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((EditSubtitleState) obj2).getShowExitUi();
            }
        };
        SubscriptionConfig subscriptionConfig = new SubscriptionConfig();
        subscriptionConfig.setSkipInitial(true);
        this.T1.add(BaseJediView.DefaultImpls.LJ(this, editSubtitleViewModelLLLJL, editSubtitleScene$initShowSubtitleObserver$1, subscriptionConfig, new ALambdaS954S0100000_17(this, 42)));
        selectNonNullSubscribe(LLLJL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene$initShowSubtitleObserver$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((EditSubtitleState) obj2).getRemoveSubtitleEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 43));
        EditSubtitleViewModel editSubtitleViewModelLLLJL2 = LLLJL();
        EditSubtitleScene$initShowSubtitleObserver$6 editSubtitleScene$initShowSubtitleObserver$6 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene$initShowSubtitleObserver$6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((EditSubtitleState) obj2).getShowRetryUi();
            }
        };
        SubscriptionConfig subscriptionConfig2 = new SubscriptionConfig();
        subscriptionConfig2.setSkipInitial(true);
        this.T1.add(BaseJediView.DefaultImpls.LJ(this, editSubtitleViewModelLLLJL2, editSubtitleScene$initShowSubtitleObserver$6, subscriptionConfig2, new ALambdaS954S0100000_17(this, 44)));
        EditSubtitleViewModel editSubtitleViewModelLLLJL3 = LLLJL();
        EditSubtitleScene$initShowSubtitleObserver$9 editSubtitleScene$initShowSubtitleObserver$9 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene$initShowSubtitleObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((EditSubtitleState) obj2).getRecognizeSuccess();
            }
        };
        SubscriptionConfig subscriptionConfig3 = new SubscriptionConfig();
        subscriptionConfig3.setSkipInitial(true);
        this.T1.add(BaseJediView.DefaultImpls.LJ(this, editSubtitleViewModelLLLJL3, editSubtitleScene$initShowSubtitleObserver$9, subscriptionConfig3, new ALambdaS954S0100000_17(this, 36)));
        EditSubtitleViewModel editSubtitleViewModelLLLJL4 = LLLJL();
        EditSubtitleScene$initShowSubtitleObserver$12 editSubtitleScene$initShowSubtitleObserver$12 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene$initShowSubtitleObserver$12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return Boolean.valueOf(((EditSubtitleState) obj2).getRequestUploadAuthKeyState());
            }
        };
        SubscriptionConfig subscriptionConfig4 = new SubscriptionConfig();
        subscriptionConfig4.setSkipInitial(true);
        this.T1.add(BaseJediView.DefaultImpls.LJ(this, editSubtitleViewModelLLLJL4, editSubtitleScene$initShowSubtitleObserver$12, subscriptionConfig4, new ALambdaS954S0100000_17(this, 37)));
        EditSubtitleViewModel editSubtitleViewModelLLLJL5 = LLLJL();
        EditSubtitleScene$initShowSubtitleObserver$15 editSubtitleScene$initShowSubtitleObserver$15 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene$initShowSubtitleObserver$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return Boolean.valueOf(((EditSubtitleState) obj2).getSubmitState());
            }
        };
        SubscriptionConfig subscriptionConfig5 = new SubscriptionConfig();
        subscriptionConfig5.setSkipInitial(true);
        this.T1.add(BaseJediView.DefaultImpls.LJ(this, editSubtitleViewModelLLLJL5, editSubtitleScene$initShowSubtitleObserver$15, subscriptionConfig5, new ALambdaS954S0100000_17(this, 38)));
        EditSubtitleViewModel editSubtitleViewModelLLLJL6 = LLLJL();
        EditSubtitleScene$initShowSubtitleObserver$18 editSubtitleScene$initShowSubtitleObserver$18 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene$initShowSubtitleObserver$18
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return Boolean.valueOf(((EditSubtitleState) obj2).getUploadState());
            }
        };
        SubscriptionConfig subscriptionConfig6 = new SubscriptionConfig();
        subscriptionConfig6.setSkipInitial(true);
        BaseJediView.DefaultImpls.LJ(this, editSubtitleViewModelLLLJL6, editSubtitleScene$initShowSubtitleObserver$18, subscriptionConfig6, new ALambdaS954S0100000_17(this, 39));
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LLLJL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene$initShowSubtitleObserver$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return Boolean.valueOf(((EditSubtitleState) obj2).getCanTranslateIntoMandarin());
            }
        }, null, new ALambdaS954S0100000_17(this, 40), 2, null);
        this.T1.add(ISubscriber.DefaultImpls.selectSubscribe$default(this, LLLJL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene$initShowSubtitleObserver$23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((EditSubtitleState) obj2).getTranslateSuccess();
            }
        }, null, new ALambdaS954S0100000_17(this, 41), 2, null));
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
            LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0SaG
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
                    float f = EditSubtitleScene.this.d;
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
                    FragmentActivity fragmentActivity = EditSubtitleScene.this.v;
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

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public static void LLJJIJIIJIL(EditSubtitleScene editSubtitleScene, List list) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC732920SiF infoStickerEditApi;
        InterfaceC730710Seg interfaceC730710SegLLJLLIL = editSubtitleScene.LLJLLIL();
        List<StickerItemModel> listJt = null;
        if (interfaceC730710SegLLJLLIL != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegLLJLLIL.hf0()) != null && (infoStickerEditApi = interfaceC737140Sp3Hf0.getInfoStickerEditApi()) != null) {
            listJt = infoStickerEditApi.Jt(-1.0f, null, list);
        }
        if (editSubtitleScene.LLLILZJ().infoStickerModel == null) {
            editSubtitleScene.LLLILZJ().infoStickerModel = new InfoStickerModel(editSubtitleScene.LLLILZJ().workDir());
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("new framework init infoStickerModel: ");
            sb.append(editSubtitleScene.LLLILZJ().infoStickerModel);
            C1G59.LIZLLL(c1776250wDM, "subtitle", StringBuilderCache.release(sb));
        }
        if (listJt != null) {
            for (StickerItemModel stickerItemModel : listJt) {
                editSubtitleScene.LLLILZJ().infoStickerModel.addSticker(stickerItemModel);
                C716340Rwb.LIZIZ.put(stickerItemModel.uuid, stickerItemModel);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLJJL(final C1FIL c1fil, final int i) {
        C2200071Aws c2200071Aws = (C2200071Aws) LLLIIL().gt().getValue();
        if (c2200071Aws != null) {
            c2200071Aws.e = false;
        }
        if (this.u2) {
            C1363400lTT c1363400lTT = this.j;
            InputMethodManager inputMethodManager = null;
            if (c1363400lTT == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keyBoardListener");
                c1363400lTT = null;
            }
            c1363400lTT.LIZIZ(new InterfaceC1363420lTV() { // from class: X.0S3M
                @Override // X.InterfaceC1363420lTV
                public final void keyBoardModify(int i2) {
                }

                @Override // X.InterfaceC1363420lTV
                public final void keyBoardShow(int i2) {
                }

                @Override // X.InterfaceC1363420lTV
                public final void keyBoardHide(int i2) {
                    C1FIL c1fil2 = c1fil;
                    final EditSubtitleScene editSubtitleScene = this;
                    final int i3 = i;
                    c1fil2.endTransition(new C696830REw() { // from class: X.0S3J
                        @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
                        public final void LIZJ() {
                        }

                        @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
                        public final void LIZ() {
                            editSubtitleScene.LLJJJ(i3);
                            EditSubtitleScene editSubtitleScene2 = editSubtitleScene;
                            if (editSubtitleScene2.f12550O != null) {
                                RecyclerView recyclerView = editSubtitleScene2.I;
                                if (recyclerView == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
                                    recyclerView = null;
                                }
                                C05UE c05ue = editSubtitleScene.f12550O;
                                Intrinsics.checkNotNull(c05ue);
                                recyclerView.removeItemDecoration(c05ue);
                                editSubtitleScene.f12550O = null;
                            }
                        }
                    });
                    this.u2 = false;
                }
            });
            FragmentActivity fragmentActivity = this.v;
            if (fragmentActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity = null;
            }
            View currentFocus = fragmentActivity.getCurrentFocus();
            if (currentFocus != null) {
                InputMethodManager inputMethodManager2 = this.G;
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
        c1fil.endTransition(new C696830REw() { // from class: X.0S3B
            @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZJ() {
            }

            @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZ() {
                this.LIZ.LLJJJ(i);
                EditSubtitleScene editSubtitleScene = this.LIZ;
                if (editSubtitleScene.f12550O != null) {
                    RecyclerView recyclerView = editSubtitleScene.I;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
                        recyclerView = null;
                    }
                    C05UE c05ue = this.LIZ.f12550O;
                    Intrinsics.checkNotNull(c05ue);
                    recyclerView.removeItemDecoration(c05ue);
                    this.LIZ.f12550O = null;
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLJJJIL(int i, boolean z) {
        String str;
        this.P = false;
        pause();
        C0S3R c0s3r = this.C;
        if (c0s3r == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurrentPositionSource");
            c0s3r = null;
        }
        long jLIZ = c0s3r.LIZ();
        C0S1H c0s1h = this.z;
        if (c0s1h != null) {
            c0s1h.LJIIL(false);
        }
        C2200071Aws c2200071Aws = (C2200071Aws) LLLIIL().gt().getValue();
        if (c2200071Aws != null) {
            c2200071Aws.e = true;
        }
        C0S6C c0s6c = this.s;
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
        C0S6B c0s6b = this.f12554t;
        if (c0s6b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
            c0s6b = null;
        }
        c0s6b.getClass();
        c0s6b.a = arrayList3;
        c0s6b.b = arrayList2;
        c0s6b.c = size2;
        c0s6b.g.clear();
        c0s6b.notifyDataSetChanged();
        RecyclerView recyclerView = this.I;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        FragmentActivity fragmentActivity = this.v;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity = null;
        }
        linearLayoutManager.scrollToPositionWithOffset(size2, (int) UIUtils.dip2Px(fragmentActivity, 100.0f));
        ViewGroup viewGroup = this.B;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleView");
            viewGroup = null;
        }
        ViewGroup viewGroup2 = this.B;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleView");
            viewGroup2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.zgo);
        LinearLayout linearLayout = this.M;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditView");
            linearLayout = null;
        }
        final C1FIL c1fil = new C1FIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, linearLayout, viewGroup);
        LinearLayout linearLayout2 = this.M;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditView");
            linearLayout2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.b5b);
        this.N = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS2S0300100_17(this, arrayList4, c1fil, jLIZ, 0));
        LinearLayout linearLayout3 = this.M;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditView");
            linearLayout3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout3, R.id.zjx), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene$enterEditView$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, EditSubtitleScene$enterEditView$2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(EditSubtitleScene$enterEditView$2 editSubtitleScene$enterEditView$2, View view) {
                int startTime;
                List<StickerItemModel> list;
                editSubtitleScene$enterEditView$2.a.LLLLIILLL(arrayList4);
                editSubtitleScene$enterEditView$2.a.LLLLLZ(true);
                C0S6B c0s6b2 = editSubtitleScene$enterEditView$2.a.f12554t;
                String simpleName = null;
                if (c0s6b2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
                    c0s6b2 = null;
                }
                int i3 = c0s6b2.c;
                if (i3 == -1) {
                    startTime = c0s6b2.a.get(0).getStartTime();
                } else {
                    startTime = c0s6b2.a.get(i3).getStartTime();
                }
                EditSubtitleScene editSubtitleScene = editSubtitleScene$enterEditView$2.a;
                if (editSubtitleScene.P) {
                    C0S6B c0s6b3 = editSubtitleScene.f12554t;
                    if (c0s6b3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
                        c0s6b3 = null;
                    }
                    ArrayList<UtteranceWithWords> arrayList5 = c0s6b3.g;
                    int size3 = arrayList5.size();
                    for (int i4 = 0; i4 < size3; i4++) {
                        int iIndexOf = arrayList2.indexOf(arrayList5.get(i4));
                        if (iIndexOf >= 1) {
                            arrayList2.get(iIndexOf - 1).setEndTime(arrayList5.get(i4).getEndTime());
                        }
                        arrayList2.remove(arrayList5.get(i4));
                    }
                    int size4 = arrayList2.size() - 1;
                    while (size4 > 0) {
                        int i5 = size4 - 1;
                        UtteranceWithWords utteranceWithWords3 = arrayList2.get(i5);
                        Intrinsics.checkNotNullExpressionValue(utteranceWithWords3, "get(...)");
                        UtteranceWithWords utteranceWithWords4 = utteranceWithWords3;
                        UtteranceWithWords utteranceWithWords5 = arrayList2.get(size4);
                        Intrinsics.checkNotNullExpressionValue(utteranceWithWords5, "get(...)");
                        UtteranceWithWords utteranceWithWords6 = utteranceWithWords5;
                        if (utteranceWithWords4.getText().length() == 0 && utteranceWithWords6.getText().length() == 0) {
                            utteranceWithWords4.setEndTime(utteranceWithWords6.getEndTime());
                            arrayList2.remove(utteranceWithWords6);
                        }
                        size4 = i5;
                    }
                    int size5 = arrayList2.size() - 1;
                    Iterator<UtteranceWithWords> it = arrayList2.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        UtteranceWithWords next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        UtteranceWithWords utteranceWithWords7 = next;
                        if (utteranceWithWords7.getStartTime() != 0 || utteranceWithWords7.getEndTime() != editSubtitleScene$enterEditView$2.a.A) {
                            if (utteranceWithWords7.getStartTime() <= startTime && startTime <= utteranceWithWords7.getEndTime()) {
                                size5 = arrayList2.indexOf(utteranceWithWords7);
                            }
                        }
                    }
                    C0S6C c0s6c2 = editSubtitleScene$enterEditView$2.a.s;
                    if (c0s6c2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                        c0s6c2 = null;
                    }
                    c0s6c2.LLLLIL(size5);
                    C0S6C c0s6c3 = editSubtitleScene$enterEditView$2.a.s;
                    if (c0s6c3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                        c0s6c3 = null;
                    }
                    c0s6c3.LLLLJI(arrayList2);
                    EditSubtitleScene editSubtitleScene2 = editSubtitleScene$enterEditView$2.a;
                    if (editSubtitleScene2.LLLILZJ().infoStickerModel != null && editSubtitleScene2.LLLILZJ().infoStickerModel.hasSubtitle() && (list = editSubtitleScene2.LLLILZJ().infoStickerModel.stickers) != null) {
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext() && !((StickerItemModel) it2.next()).isSubtitle()) {
                        }
                    }
                    editSubtitleScene2.LLLLLLZZ();
                    ArrayList arrayList6 = new ArrayList();
                    C0S6C c0s6c4 = editSubtitleScene2.s;
                    if (c0s6c4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleAdapter");
                        c0s6c4 = null;
                    }
                    ArrayList<UtteranceWithWords> arrayList7 = c0s6c4.a;
                    int size6 = arrayList7.size();
                    for (int i6 = 0; i6 < size6; i6++) {
                        if (arrayList7.get(i6).getText().length() > 0) {
                            UtteranceWithWords utteranceWithWords8 = arrayList7.get(i6);
                            Intrinsics.checkNotNullExpressionValue(utteranceWithWords8, "get(...)");
                            arrayList6.add(new UtteranceWithWords(utteranceWithWords8));
                        }
                    }
                    if (arrayList6.isEmpty()) {
                        editSubtitleScene2.LLLIIIIL().setVisibility(8);
                    }
                    BaseJediView.DefaultImpls.LJIJ(editSubtitleScene2, editSubtitleScene2.LLLJL(), new ALambdaS490S0200000_17(editSubtitleScene2, (EditSubtitleScene) arrayList6, (ArrayList<UtteranceWithWords>) 79));
                    C0S1H c0s1h2 = editSubtitleScene2.z;
                    if (c0s1h2 != null) {
                        c0s1h2.LLIL();
                    }
                }
                editSubtitleScene$enterEditView$2.a.LLJJL(c1fil, startTime);
                CreativeMonitorExperiment.LJII("save_edit_subtitle", new ALambdaS240S0300000_17(editSubtitleScene$enterEditView$2.a, (EditSubtitleScene) arrayList, arrayList2, (ArrayList<UtteranceWithWords>) 25));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(editSubtitleScene$enterEditView$2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sub9.EditSubtitleScene$enterEditView$2", "com_ss_android_ugc_aweme_shortvideo_subtitle_EditSubtitleScene$enterEditView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        FragmentActivity fragmentActivity2 = this.v;
        if (fragmentActivity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            fragmentActivity2 = null;
        }
        C1363400lTT c1363400lTTLIZ = C0S3X.LIZ(fragmentActivity2);
        this.j = c1363400lTTLIZ;
        c1363400lTTLIZ.LIZIZ(new InterfaceC1363420lTV() { // from class: X.0S33
            @Override // X.InterfaceC1363420lTV
            public final void keyBoardModify(int i3) {
            }

            @Override // X.InterfaceC1363420lTV
            public final void keyBoardHide(int i3) {
                EditSubtitleScene editSubtitleScene = this.a;
                if (editSubtitleScene.f12550O != null) {
                    RecyclerView recyclerView2 = editSubtitleScene.I;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
                        recyclerView2 = null;
                    }
                    C05UE c05ue = this.a.f12550O;
                    Intrinsics.checkNotNull(c05ue);
                    recyclerView2.removeItemDecoration(c05ue);
                    this.a.f12550O = null;
                }
                this.a.u2 = false;
            }

            @Override // X.InterfaceC1363420lTV
            public final void keyBoardShow(int i3) {
                EditSubtitleScene editSubtitleScene = this.a;
                if (editSubtitleScene.f12550O == null) {
                    editSubtitleScene.f12550O = new C05UE(0, i3);
                    RecyclerView recyclerView2 = this.a.I;
                    FragmentActivity fragmentActivity3 = null;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
                        recyclerView2 = null;
                    }
                    C05UE c05ue = this.a.f12550O;
                    Intrinsics.checkNotNull(c05ue);
                    recyclerView2.addItemDecoration(c05ue);
                    RecyclerView recyclerView3 = this.a.I;
                    if (recyclerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditRecyclerView");
                        recyclerView3 = null;
                    }
                    RecyclerView.LayoutManager layoutManager2 = recyclerView3.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) layoutManager2;
                    C0S6B c0s6b2 = this.a.f12554t;
                    if (c0s6b2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
                        c0s6b2 = null;
                    }
                    int i4 = c0s6b2.c;
                    FragmentActivity fragmentActivity4 = this.a.v;
                    if (fragmentActivity4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    } else {
                        fragmentActivity3 = fragmentActivity4;
                    }
                    linearLayoutManager2.scrollToPositionWithOffset(i4, (int) UIUtils.dip2Px(fragmentActivity3, 100.0f));
                }
                this.a.u2 = true;
            }
        });
        c1fil.LJFF(new C696830REw() { // from class: X.0S3O
            @Override // X.C696830REw, com.ss.android.ugc.aweme.transition.ITransition
            public final void onShowEnd() {
                InputMethodManager inputMethodManager = this.LIZ.G;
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
        C0S6B c0s6b2 = this.f12554t;
        if (c0s6b2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitleEditAdapter");
            c0s6b2 = null;
        }
        c0s6b2.getClass();
        c0s6b2.j = str;
        CreativeMonitorExperiment.LJII("enter_edit_subtitle", new ALambdaS142S1100000_17(this, str, 21));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2de2, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
