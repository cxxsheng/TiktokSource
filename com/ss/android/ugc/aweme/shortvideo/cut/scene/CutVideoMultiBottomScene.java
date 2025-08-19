package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import X.AbstractC693120R0p;
import X.C0R1K;
import X.C0R1L;
import X.C0S1H;
import X.C1900810zSG;
import X.C1AL3;
import X.C1AL9;
import X.C1ALM;
import X.C1AM0;
import X.C1AM3;
import X.C1AM7;
import X.C1AMJ;
import X.C1AMK;
import X.C1AML;
import X.C1AMN;
import X.C1AMP;
import X.C1AO0;
import X.C2182241ALz;
import X.C693630R2o;
import X.C701690RXo;
import X.C706770RhA;
import X.InterfaceC675990QWs;
import X.InterfaceC720030S6c;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.util.Pair;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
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
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoMultiBottomScene;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoMultiBottomViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoPreviewViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoStickerPointMusicViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobEventHelper;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMonitorHelper;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.view.StickPointVideoSegView;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.viewmodel.VEVideoCutterViewModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEEditor;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS49S0010000_46;
import kotlin.jvm.internal.ALambdaS57S0001000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class CutVideoMultiBottomScene extends AbstractC693120R0p implements BaseJediView {
    public C1AM3 a;
    public VECutVideoPresenter b;
    public C1AL9 c;
    public CutVideoViewModel d;
    public VideoEditViewModel e;
    public VEVideoCutterViewModel f;
    public CutVideoMultiModeViewModel g;
    public CutVideoListViewModel h;
    public CutVideoPreviewViewModel i;
    public CutVideoStickerPointMusicViewModel j;
    public CutVideoMultiBottomViewModel k;
    public ObjectAnimator l;

    /* renamed from: m, reason: collision with root package name */
    public View f12383m;
    public View n;
    public View o;
    public View p;
    public boolean q;
    public boolean r;
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 969));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12384t = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 971));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 972));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 970));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 968));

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

    public final C0R1L LLJJIJIL() {
        return (C0R1L) this.s.getValue();
    }

    public final VECutVideoPresenter LLJJJ() {
        VECutVideoPresenter vECutVideoPresenter = this.b;
        if (vECutVideoPresenter != null) {
            return vECutVideoPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    public final C1AM0 LLJJJIL() {
        return (C1AM0) this.f12384t.getValue();
    }

    public final C2182241ALz LLJJL() {
        return (C2182241ALz) this.u.getValue();
    }

    public final boolean LLJLIL() {
        C1AM3 c1am3 = this.a;
        if (c1am3 == null) {
            return false;
        }
        Intrinsics.checkNotNull(c1am3);
        return c1am3.LJIIJ();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        C1AM3 c1am3 = this.a;
        if (c1am3 != null) {
            if (c1am3.LIZJ.LIZJ()) {
                c1am3.LJJI = true;
            }
            C0S1H c0s1h = c1am3.LIZJ.LIZ;
            if (c0s1h != null) {
                c0s1h.pause();
            }
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        C1AM3 c1am3 = this.a;
        if (c1am3 != null) {
            if (c1am3.LJJI && !c1am3.LJJIFFI) {
                c1am3.LIZJ.LIZLLL();
            }
            c1am3.LJJI = false;
            c1am3.LJJIFFI = false;
        }
    }

    public final void LLJLLIL(final boolean z) throws Resources.NotFoundException {
        int i;
        final float dimension;
        C1AM3 c1am3 = this.a;
        Intrinsics.checkNotNull(c1am3);
        boolean zLJIIJ = c1am3.LJIIJ();
        JediViewModel jediViewModel = null;
        if (zLJIIJ) {
            View view = this.p;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editPanelView");
                view = null;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            final LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            View view2 = this.p;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editPanelView");
                view2 = null;
            }
            final int height = view2.getHeight();
            if (z) {
                View view3 = this.o;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topVideoEditView");
                    view3 = null;
                }
                view3.setAlpha(0.0f);
                View view4 = this.o;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topVideoEditView");
                    view4 = null;
                }
                view4.setVisibility(0);
                dimension = getResources().getDimension(R.dimen.__res_0x7f0708b2);
            } else {
                dimension = getResources().getDimension(R.dimen.__res_0x7f070a69);
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(height, dimension);
            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1ALc
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator1) {
                    Intrinsics.checkNotNullParameter(valueAnimator1, "valueAnimator1");
                    Object animatedValue = valueAnimator1.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) animatedValue).floatValue();
                    int i2 = height;
                    float f = (fFloatValue - i2) / (dimension - i2);
                    layoutParams2.height = (int) fFloatValue;
                    View view5 = this.p;
                    View view6 = null;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editPanelView");
                        view5 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams2);
                    if (z) {
                        View view7 = this.o;
                        if (view7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("topVideoEditView");
                        } else {
                            view6 = view7;
                        }
                        view6.setAlpha(f);
                        return;
                    }
                    View view8 = this.o;
                    if (view8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("topVideoEditView");
                    } else {
                        view6 = view8;
                    }
                    view6.setAlpha(1.0f - f);
                }
            });
            if (!z) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1ALd
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        View view5 = this.a.o;
                        View view6 = null;
                        if (view5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("topVideoEditView");
                            view5 = null;
                        }
                        view5.setVisibility(8);
                        layoutParams2.height = -2;
                        View view7 = this.a.p;
                        if (view7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("editPanelView");
                        } else {
                            view6 = view7;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams2);
                    }
                });
            }
            valueAnimatorOfFloat.start();
        } else {
            View view5 = this.n;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("normalModeView");
                view5 = null;
            }
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            view5.setVisibility(i);
        }
        if (zLJIIJ) {
            if (z) {
                CutVideoListViewModel cutVideoListViewModel = this.h;
                if (cutVideoListViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoListViewModel");
                    cutVideoListViewModel = null;
                }
                cutVideoListViewModel.getClass();
                cutVideoListViewModel.setState(new ALambdaS49S0010000_46(true, 17));
                CutVideoListViewModel cutVideoListViewModel2 = this.h;
                if (cutVideoListViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoListViewModel");
                } else {
                    jediViewModel = cutVideoListViewModel2;
                }
                jediViewModel.getClass();
                jediViewModel.setState(new ALambdaS49S0010000_46(zLJIIJ, 23));
                return;
            }
            CutVideoListViewModel cutVideoListViewModel3 = this.h;
            if (cutVideoListViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoListViewModel");
                cutVideoListViewModel3 = null;
            }
            cutVideoListViewModel3.getClass();
            cutVideoListViewModel3.setState(new ALambdaS49S0010000_46(true, 22));
            CutVideoListViewModel cutVideoListViewModel4 = this.h;
            if (cutVideoListViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoListViewModel");
            } else {
                jediViewModel = cutVideoListViewModel4;
            }
            jediViewModel.getClass();
            jediViewModel.setState(new ALambdaS49S0010000_46(zLJIIJ, 18));
            return;
        }
        if (z) {
            CutVideoListViewModel cutVideoListViewModel5 = this.h;
            if (cutVideoListViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoListViewModel");
                cutVideoListViewModel5 = null;
            }
            cutVideoListViewModel5.getClass();
            cutVideoListViewModel5.setState(new ALambdaS49S0010000_46(true, 21));
            CutVideoMultiModeViewModel cutVideoMultiModeViewModel = this.g;
            if (cutVideoMultiModeViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMultiModeViewModel");
            } else {
                jediViewModel = cutVideoMultiModeViewModel;
            }
            jediViewModel.getClass();
            jediViewModel.setState(new ALambdaS26S0010000_16(true, 20));
            return;
        }
        CutVideoListViewModel cutVideoListViewModel6 = this.h;
        if (cutVideoListViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoListViewModel");
            cutVideoListViewModel6 = null;
        }
        cutVideoListViewModel6.getClass();
        cutVideoListViewModel6.setState(new ALambdaS49S0010000_46(false, 21));
        CutVideoMultiModeViewModel cutVideoMultiModeViewModel2 = this.g;
        if (cutVideoMultiModeViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMultiModeViewModel");
        } else {
            jediViewModel = cutVideoMultiModeViewModel2;
        }
        jediViewModel.getClass();
        jediViewModel.setState(new ALambdaS26S0010000_16(true, 21));
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        Serializable serializableExtra;
        List<AVMusic> mutableList;
        Intent intent;
        super.onActivityCreated(bundle);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.e = (VideoEditViewModel) ViewModelProviders.of((FragmentActivity) activity).get(VideoEditViewModel.class);
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.f = (VEVideoCutterViewModel) ViewModelProviders.of((FragmentActivity) activity2).get(VEVideoCutterViewModel.class);
        Activity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ = C1AO0.LIZ((FragmentActivity) activity3).LIZ(CutVideoPreviewViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        this.i = (CutVideoPreviewViewModel) jediViewModelLIZ;
        Activity activity4 = getActivity();
        Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ2 = C1AO0.LIZ((FragmentActivity) activity4).LIZ(CutVideoStickerPointMusicViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ2, "get(...)");
        this.j = (CutVideoStickerPointMusicViewModel) jediViewModelLIZ2;
        CutVideoViewModel cutVideoViewModel = this.d;
        VideoEditViewModel videoEditViewModel = null;
        CutVideoPreviewViewModel cutVideoPreviewViewModel = null;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (cutVideoViewModel.cl1()) {
            show(LLJJIJIL());
            LLJJIJIL().a = new InterfaceC675990QWs() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoMultiBottomScene.onActivityCreated.1
                @Override // X.InterfaceC675990QWs
                public final void LIZ(int i) {
                    VideoEditViewModel videoEditViewModel2 = null;
                    if (i == 1) {
                        CutVideoMultiBottomScene cutVideoMultiBottomScene = CutVideoMultiBottomScene.this;
                        if (!cutVideoMultiBottomScene.q) {
                            VideoEditViewModel videoEditViewModel3 = cutVideoMultiBottomScene.e;
                            if (videoEditViewModel3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                                videoEditViewModel3 = null;
                            }
                            StickPointMobEventHelper.LJII(videoEditViewModel3.bl1());
                            CutVideoMultiBottomScene.this.q = true;
                        }
                        CutVideoMultiBottomScene.this.LLJJIJIIJIL(null, false);
                        return;
                    }
                    CutVideoMultiBottomScene cutVideoMultiBottomScene2 = CutVideoMultiBottomScene.this;
                    if (!cutVideoMultiBottomScene2.r) {
                        VideoEditViewModel videoEditViewModel4 = cutVideoMultiBottomScene2.e;
                        if (videoEditViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                        } else {
                            videoEditViewModel2 = videoEditViewModel4;
                        }
                        StickPointMobEventHelper.LJI(videoEditViewModel2.bl1());
                        CutVideoMultiBottomScene.this.r = true;
                    }
                    CutVideoMultiBottomScene cutVideoMultiBottomScene3 = CutVideoMultiBottomScene.this;
                    cutVideoMultiBottomScene3.LLJJIJIIJIL(new ALambdaS930S0100000_46(cutVideoMultiBottomScene3, 750), true);
                }
            };
            show((Scene) this.v.getValue());
            LLJJIJIL().LLJJIJIIJIL().getCurrentMode();
        } else {
            show((Scene) this.w.getValue());
            show(LLJJJIL());
            show(LLJJL());
        }
        CutVideoViewModel cutVideoViewModel2 = this.d;
        if (cutVideoViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel2 = null;
        }
        if (cutVideoViewModel2.cl1()) {
            this.q = true;
            View viewRequireViewById = requireViewById(R.id.a_s_res_0x7f0a0c5c);
            Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
            this.f12383m = viewRequireViewById;
            View viewRequireViewById2 = requireViewById(R.id.r_3_res_0x7f0a78f1);
            Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
            this.n = viewRequireViewById2;
            View viewRequireViewById3 = requireViewById(R.id._010_res_0x7f0aafe0);
            Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
            this.o = viewRequireViewById3;
            View viewRequireViewById4 = requireViewById(R.id.hg7);
            Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
            this.p = viewRequireViewById4;
            final C1AM3 c1am3 = this.a;
            if (c1am3 != null) {
                Activity activityRequireActivity = requireActivity();
                Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                final FragmentActivity activity5 = (FragmentActivity) activityRequireActivity;
                Intrinsics.checkNotNullParameter(activity5, "activity");
                JediViewModel jediViewModelLIZ3 = C1AO0.LIZ(activity5).LIZ(CutVideoStickerPointMusicViewModel.class);
                Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ3, "get(...)");
                c1am3.LJIJI = (CutVideoStickerPointMusicViewModel) jediViewModelLIZ3;
                JediViewModel jediViewModelLIZ4 = C1AO0.LIZ(activity5).LIZ(CutVideoMultiModeViewModel.class);
                Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ4, "get(...)");
                c1am3.LJIJJ = (CutVideoMultiModeViewModel) jediViewModelLIZ4;
                JediViewModel jediViewModelLIZ5 = C1AO0.LIZ(activity5).LIZ(CutVideoBottomBarViewModel.class);
                Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ5, "get(...)");
                c1am3.LJIJJLI = (CutVideoBottomBarViewModel) jediViewModelLIZ5;
                JediViewModel jediViewModelLIZ6 = C1AO0.LIZ(activity5).LIZ(CutVideoEditViewModel.class);
                Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ6, "get(...)");
                c1am3.LJIL = (CutVideoEditViewModel) jediViewModelLIZ6;
                JediViewModel jediViewModelLIZ7 = C1AO0.LIZ(activity5).LIZ(CutVideoViewModel.class);
                Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ7, "get(...)");
                c1am3.LJJ = (CutVideoViewModel) jediViewModelLIZ7;
                c1am3.LJFF.LIZIZ(activity5);
                C1AM7 c1am7 = c1am3.LJFF;
                C1AMN c1amn = new C1AMN() { // from class: X.0S6s
                    @Override // X.C1AMN
                    public final void LIZ() {
                    }

                    @Override // X.C1AMN
                    public final void onStart() {
                        if (c1am3.LIZJ.LIZJ()) {
                            c1am3.LJJI = true;
                        }
                        C0S1H c0s1h = c1am3.LIZJ.LIZ;
                        if (c0s1h != null) {
                            c0s1h.pause();
                        }
                        c1am3.LJIIJ = System.currentTimeMillis();
                    }

                    @Override // X.C1AMN
                    public final void LIZIZ(boolean z, boolean z2, boolean z3) throws IOException {
                        if (z) {
                            c1am3.LIZJ.LJIIJ();
                            FragmentActivity fragmentActivity = activity5;
                            CreativeStyleToastFactory.LIZJ(fragmentActivity, fragmentActivity.getResources().getString(R.string.__res_0x7f118634));
                            c1am3.LJIIIZ = true;
                        } else {
                            C1AM3 c1am32 = c1am3;
                            if (c1am32.LJJI) {
                                c1am32.LIZJ.LIZLLL();
                                c1am3.LJJI = false;
                            }
                        }
                        if (z3) {
                            String str = C1900810zSG.LIZ;
                            C1900810zSG.LJIIIZ(c1am3.LIZJ.LIZ, new InterfaceC1900860zSL() { // from class: X.0S6r
                                @Override // X.InterfaceC1900860zSL
                                public final void LIZ(Throwable th) {
                                    String str2 = C1900810zSG.LIZ;
                                    FileUtils.LJIJI(new File(C1900810zSG.LIZIZ).getPath());
                                }

                                @Override // X.InterfaceC1900860zSL
                                public final void onSuccess(String tokenKey) {
                                    Intrinsics.checkNotNullParameter(tokenKey, "tokenKey");
                                    String str2 = C1900810zSG.LIZ;
                                    C1900810zSG.LIZ = tokenKey;
                                    FileUtils.LJIJI(new File(C1900810zSG.LIZIZ).getPath());
                                }
                            });
                        }
                        StickPointMonitorHelper.LJFF(System.currentTimeMillis() - c1am3.LJIIJ, z, z2);
                    }
                };
                c1am7.getClass();
                c1am7.LJFF = c1amn;
                c1am3.LIZJ.LIZLLL = new InterfaceC720030S6c() { // from class: X.1AM9
                    @Override // X.InterfaceC720030S6c
                    public final boolean LIZ() {
                        return c1am3.LJIIJ();
                    }

                    @Override // X.InterfaceC720030S6c
                    public final List<VideoSegment> LIZJ() {
                        List<VideoSegment> listLJIJJLI;
                        C1AMJ c1amj = c1am3.LJ;
                        if (c1amj == null || (listLJIJJLI = c1amj.LJIJJLI()) == null) {
                            return new ArrayList();
                        }
                        return listLJIJJLI;
                    }

                    @Override // X.InterfaceC720030S6c
                    public final void LIZIZ(long j) {
                        c1am3.LIZJ.LJIIIIZZ(j);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
                    /* JADX WARN: Removed duplicated region for block: B:16:0x0027  */
                    @Override // X.InterfaceC720030S6c
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object LIZLLL(int r5, java.util.List<? extends com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                        /*
                            r4 = this;
                            r0 = 5
                            r3 = 6
                            r2 = 7
                            if (r5 == r0) goto L21
                            X.1AM3 r1 = r1
                            X.1AMJ r0 = r1.LJ
                            if (r0 == 0) goto L1d
                            com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter r0 = r1.LIZJ
                            r0.getClass()
                            if (r5 == r3) goto L2a
                            if (r5 == r2) goto L2a
                            X.1AM3 r0 = r1
                            X.1AMJ r0 = r0.LJ
                            if (r0 == 0) goto L1d
                            r0.LJJI()
                        L1d:
                            if (r5 == r2) goto L2a
                            if (r5 == r3) goto L2a
                        L21:
                            X.1AM3 r0 = r1
                            X.1AKy r0 = r0.LJIILJJIL
                            if (r0 == 0) goto L2a
                            r0.LJJJI()
                        L2a:
                            X.1AM3 r0 = r1
                            X.1ALJ r0 = r0.LIZIZ
                            if (r0 == 0) goto L33
                            r0.LIZJ()
                        L33:
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1AM9.LIZLLL(int, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                };
                c1am3.LJIIJJI = new C1ALM();
                c1am3.LJIILIIL = new C1AMP(c1am3);
                c1am3.LJII = C701690RXo.LJ().LIZ;
                CutVideoBottomBarViewModel cutVideoBottomBarViewModel = c1am3.LJIJJLI;
                if (cutVideoBottomBarViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
                    cutVideoBottomBarViewModel = null;
                }
                cutVideoBottomBarViewModel.Zk1(activity5, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoStickPointController$initObserver$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((CutVideoBottomBarState) obj).getSelectTime();
                    }
                }, new SubscriptionConfig(), new ALambdaS930S0100000_46(c1am3, 752));
                CutVideoEditViewModel cutVideoEditViewModel = c1am3.LJIL;
                if (cutVideoEditViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cutVideoEditViewModel");
                    cutVideoEditViewModel = null;
                }
                cutVideoEditViewModel.Zk1(activity5, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoStickPointController$initObserver$3
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((CutVideoEditState) obj).isEditVideoLength();
                    }
                }, new SubscriptionConfig(), new ALambdaS930S0100000_46(c1am3, 753));
            }
            C1AM3 c1am32 = this.a;
            if (c1am32 != null) {
                c1am32.LJIILJJIL = LLJJJIL().LLJJIJIL();
            }
            Activity activity6 = getActivity();
            if (activity6 != null && (intent = activity6.getIntent()) != null) {
                serializableExtra = intent.getSerializableExtra("extra_stickpoint_music_list");
            } else {
                serializableExtra = null;
            }
            C1AM3 c1am33 = this.a;
            if (c1am33 != null) {
                if (serializableExtra == null) {
                    mutableList = null;
                } else {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) serializableExtra);
                }
                c1am33.LJIIL = mutableList;
                String str = C1900810zSG.LIZ;
                C1AML c1aml = c1am33.LIZ;
                if (c1aml == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("musicViewController");
                    c1aml = null;
                }
                c1aml.LIZ(mutableList);
            }
            C1AM3 c1am34 = this.a;
            if (c1am34 != null) {
                c1am34.LJ = new C1AMJ() { // from class: X.1ALC
                    @Override // X.C1AMJ
                    public final List<VideoSegment> LJIJJLI() {
                        VideoEditViewModel videoEditViewModel2 = this.LIZ.e;
                        if (videoEditViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                            videoEditViewModel2 = null;
                        }
                        List<VideoSegment> listBl1 = videoEditViewModel2.bl1();
                        Intrinsics.checkNotNullExpressionValue(listBl1, "getOriginVideoList(...)");
                        return listBl1;
                    }

                    @Override // X.C1AMJ
                    public final void playVideo() {
                        VEVideoCutterViewModel vEVideoCutterViewModel = this.LIZ.f;
                        if (vEVideoCutterViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("veVideoCutterViewModel");
                            vEVideoCutterViewModel = null;
                        }
                        vEVideoCutterViewModel.Yk1(new C2181751AKc(1, true));
                    }

                    @Override // X.C1AMJ
                    public final void LJJI() {
                        VECutVideoPresenter vECutVideoPresenterLLJJJ = this.LIZ.LLJJJ();
                        VideoEditViewModel videoEditViewModel2 = this.LIZ.e;
                        if (videoEditViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                            videoEditViewModel2 = null;
                        }
                        List<VideoSegment> listBl1 = videoEditViewModel2.bl1();
                        C2181961AKx c2181961AKx = vECutVideoPresenterLLJJJ.s;
                        if (c2181961AKx.LIZJ) {
                            C1ALD c1ald = c2181961AKx.LIZIZ;
                            if (c1ald != null) {
                                c1ald.LIZLLL(listBl1, false);
                            }
                        } else {
                            C1ALD c1ald2 = c2181961AKx.LIZ;
                            if (c1ald2 != null) {
                                c1ald2.LIZLLL(listBl1, false);
                            }
                        }
                        vECutVideoPresenterLLJJJ.f12380t.LIZIZ(listBl1);
                    }

                    @Override // X.C1AMJ
                    public final void LJIL(List<? extends VideoSegment> list) {
                        VECutVideoPresenter vECutVideoPresenterLLJJJ = this.LIZ.LLJJJ();
                        VideoEditViewModel videoEditViewModel2 = this.LIZ.e;
                        if (videoEditViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                            videoEditViewModel2 = null;
                        }
                        vECutVideoPresenterLLJJJ.LIZ(videoEditViewModel2.bl1().size(), list);
                    }

                    @Override // X.C1AMJ
                    public final void LJJ(boolean z, boolean z2) {
                        int iDip2Px;
                        VECutVideoPresenter vECutVideoPresenterLLJJJ = this.LIZ.LLJJJ();
                        vECutVideoPresenterLLJJJ.h = z;
                        vECutVideoPresenterLLJJJ.s.LIZJ = z;
                        C1ALG c1alg = vECutVideoPresenterLLJJJ.f12379m;
                        if (c1alg != null) {
                            c1alg.LJII(z);
                        }
                        vECutVideoPresenterLLJJJ.f12380t.LIZIZ = z;
                        StickPointVideoSegView stickPointVideoSegView = null;
                        if (z2) {
                            VECutVideoPresenter vECutVideoPresenterLLJJJ2 = this.LIZ.LLJJJ();
                            VideoEditViewModel videoEditViewModel2 = this.LIZ.e;
                            if (videoEditViewModel2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                                videoEditViewModel2 = null;
                            }
                            List<VideoSegment> listBl1 = videoEditViewModel2.bl1();
                            boolean z3 = !z;
                            C2181961AKx c2181961AKx = vECutVideoPresenterLLJJJ2.s;
                            if (c2181961AKx.LIZJ) {
                                C1ALD c1ald = c2181961AKx.LIZIZ;
                                if (c1ald != null) {
                                    c1ald.LIZLLL(listBl1, z3);
                                }
                            } else {
                                C1ALD c1ald2 = c2181961AKx.LIZ;
                                if (c1ald2 != null) {
                                    c1ald2.LIZLLL(listBl1, z3);
                                }
                            }
                            vECutVideoPresenterLLJJJ2.f12380t.LIZIZ(listBl1);
                        }
                        C2182241ALz c2182241ALzLLJJL = this.LIZ.LLJJL();
                        FrameLayout frameLayout = c2182241ALzLLJJL.f4566m;
                        if (frameLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerViewLayout");
                            frameLayout = null;
                        }
                        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        if (z) {
                            iDip2Px = (int) UIUtils.dip2Px(c2182241ALzLLJJL.getActivity(), 37.0f);
                        } else {
                            iDip2Px = 0;
                        }
                        layoutParams2.bottomMargin = iDip2Px;
                        boolean z4 = true;
                        if (z) {
                            this.LIZ.LLJJL().f4565O = false;
                            C2181861AKn c2181861AKn = this.LIZ.LLJJL().a;
                            Intrinsics.checkNotNull(c2181861AKn);
                            c2181861AKn.b = 0;
                            StickPointVideoSegView stickPointVideoSegView2 = this.LIZ.LLJJL().h;
                            if (stickPointVideoSegView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("stickPointVideoTitleView");
                            } else {
                                stickPointVideoSegView = stickPointVideoSegView2;
                            }
                            stickPointVideoSegView.setVisibility(0);
                            CutVideoMultiBottomScene cutVideoMultiBottomScene = this.LIZ;
                            cutVideoMultiBottomScene.show((Scene) cutVideoMultiBottomScene.v.getValue());
                            CutVideoMultiBottomScene cutVideoMultiBottomScene2 = this.LIZ;
                            cutVideoMultiBottomScene2.hide((Scene) cutVideoMultiBottomScene2.w.getValue());
                            CutVideoMultiBottomScene cutVideoMultiBottomScene3 = this.LIZ;
                            cutVideoMultiBottomScene3.hide(cutVideoMultiBottomScene3.LLJJJIL());
                            CutVideoMultiBottomScene cutVideoMultiBottomScene4 = this.LIZ;
                            cutVideoMultiBottomScene4.hide(cutVideoMultiBottomScene4.LLJJL());
                            this.LIZ.LLJJJIL().LLJJIJIL().setEditViewHeight(true);
                            return;
                        }
                        if (z2) {
                            VECutVideoPresenter vECutVideoPresenterLLJJJ3 = this.LIZ.LLJJJ();
                            Pair<Long, Long> playBoundary = this.LIZ.LLJJJIL().LLJJIJIL().getPlayBoundary();
                            Intrinsics.checkNotNullExpressionValue(playBoundary, "getPlayBoundary(...)");
                            vECutVideoPresenterLLJJJ3.LJIIL(playBoundary);
                            VEVideoCutterViewModel vEVideoCutterViewModel = this.LIZ.f;
                            if (vEVideoCutterViewModel == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("veVideoCutterViewModel");
                                vEVideoCutterViewModel = null;
                            }
                            Long l = this.LIZ.LLJJJIL().LLJJIJIL().getPlayBoundary().first;
                            Intrinsics.checkNotNull(l);
                            vEVideoCutterViewModel.Yk1(new C2181751AKc(l.longValue(), VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek, null));
                        } else {
                            VEVideoCutterViewModel vEVideoCutterViewModel2 = this.LIZ.f;
                            if (vEVideoCutterViewModel2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("veVideoCutterViewModel");
                                vEVideoCutterViewModel2 = null;
                            }
                            vEVideoCutterViewModel2.Yk1(new C2181751AKc(1, false));
                        }
                        C2182241ALz c2182241ALzLLJJL2 = this.LIZ.LLJJL();
                        CutVideoViewModel cutVideoViewModel3 = this.LIZ.d;
                        if (cutVideoViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                            cutVideoViewModel3 = null;
                        }
                        if (cutVideoViewModel3.dl1().LIZJ || cutVideoViewModel3.dl1().LJIIJ || cutVideoViewModel3.dl1().LJIIJJI != null) {
                            z4 = false;
                        }
                        c2182241ALzLLJJL2.f4565O = z4;
                        StickPointVideoSegView stickPointVideoSegView3 = this.LIZ.LLJJL().h;
                        if (stickPointVideoSegView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("stickPointVideoTitleView");
                        } else {
                            stickPointVideoSegView = stickPointVideoSegView3;
                        }
                        stickPointVideoSegView.setVisibility(8);
                        CutVideoMultiBottomScene cutVideoMultiBottomScene5 = this.LIZ;
                        cutVideoMultiBottomScene5.show((Scene) cutVideoMultiBottomScene5.w.getValue());
                        this.LIZ.LLJJJIL().LLJJIJIL().setEditViewHeight(false);
                        CutVideoMultiBottomScene cutVideoMultiBottomScene6 = this.LIZ;
                        cutVideoMultiBottomScene6.show(cutVideoMultiBottomScene6.LLJJJIL());
                        CutVideoMultiBottomScene cutVideoMultiBottomScene7 = this.LIZ;
                        cutVideoMultiBottomScene7.show(cutVideoMultiBottomScene7.LLJJL());
                        CutVideoMultiBottomScene cutVideoMultiBottomScene8 = this.LIZ;
                        cutVideoMultiBottomScene8.hide((Scene) cutVideoMultiBottomScene8.v.getValue());
                    }
                };
            }
            C1AL9 c1al9 = this.c;
            if (c1al9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewEditCallback");
                c1al9 = null;
            }
            C1AM3 c1am35 = this.a;
            Intrinsics.checkNotNull(c1am35);
            c1al9.LJLLLLLL(c1am35);
            String str2 = C1900810zSG.LIZ;
            CutVideoMultiModeViewModel cutVideoMultiModeViewModel = this.g;
            if (cutVideoMultiModeViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMultiModeViewModel");
                cutVideoMultiModeViewModel = null;
            }
            Activity activity7 = getActivity();
            Intrinsics.checkNotNull(activity7, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            cutVideoMultiModeViewModel.cl1((FragmentActivity) activity7, true);
            View view = this.n;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("normalModeView");
                view = null;
            }
            view.setVisibility(8);
            View view2 = this.o;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topVideoEditView");
                view2 = null;
            }
            view2.setVisibility(8);
            CutVideoStickerPointMusicViewModel cutVideoStickerPointMusicViewModel = this.j;
            if (cutVideoStickerPointMusicViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
                cutVideoStickerPointMusicViewModel = null;
            }
            cutVideoStickerPointMusicViewModel.getClass();
            cutVideoStickerPointMusicViewModel.setState(new ALambdaS49S0010000_46(true, 28));
            CutVideoStickerPointMusicViewModel cutVideoStickerPointMusicViewModel2 = this.j;
            if (cutVideoStickerPointMusicViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
                cutVideoStickerPointMusicViewModel2 = null;
            }
            cutVideoStickerPointMusicViewModel2.getClass();
            cutVideoStickerPointMusicViewModel2.setState(new ALambdaS49S0010000_46(true, 27));
            C1AM3 c1am36 = this.a;
            if (c1am36 != null) {
                c1am36.LIZJ.LJIIL(new C1AMK(c1am36), false);
            }
            LLJJIJIL().LLJJIJIIJIL().measure(C706770RhA.LJIIIZ(getActivity()), C706770RhA.LJI(getActivity()));
            CutVideoPreviewViewModel cutVideoPreviewViewModel2 = this.i;
            if (cutVideoPreviewViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewViewModel");
            } else {
                cutVideoPreviewViewModel = cutVideoPreviewViewModel2;
            }
            int measuredHeight = LLJJIJIL().LLJJIJIIJIL().getMeasuredHeight();
            cutVideoPreviewViewModel.getClass();
            cutVideoPreviewViewModel.setState(new ALambdaS57S0001000_46(measuredHeight, 2));
            LLJJL().P = new C1AL3() { // from class: X.1AMO
                @Override // X.C1AL3
                public final void LIZ() throws Resources.NotFoundException {
                    this.LIZ.LLJLLIL(true);
                }

                @Override // X.C1AL3
                public final void LIZIZ() throws Resources.NotFoundException {
                    this.LIZ.LLJLLIL(false);
                }
            };
            return;
        }
        this.r = true;
        VideoEditViewModel videoEditViewModel2 = this.e;
        if (videoEditViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
        } else {
            videoEditViewModel = videoEditViewModel2;
        }
        StickPointMobEventHelper.LJI(videoEditViewModel.bl1());
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public final void LLJJIJIIJIL(final Function1 function1, final boolean z) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = this.l;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.l) != null) {
            objectAnimator.cancel();
        }
        final float dimension = getResources().getDimension(R.dimen.__res_0x7f0708b2) - getResources().getDimension(R.dimen.__res_0x7f070a69);
        CutVideoPreviewViewModel cutVideoPreviewViewModel = null;
        if (z) {
            View view = this.f12383m;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutBottom");
                view = null;
            }
            this.l = ObjectAnimator.ofFloat(view, "translationY", dimension, 0.0f);
        } else {
            View view2 = this.f12383m;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutBottom");
                view2 = null;
            }
            this.l = ObjectAnimator.ofFloat(view2, "translationY", 0.0f, dimension);
        }
        ObjectAnimator objectAnimator3 = this.l;
        if (objectAnimator3 != null) {
            objectAnimator3.setDuration(200L);
        }
        CutVideoPreviewViewModel cutVideoPreviewViewModel2 = this.i;
        if (cutVideoPreviewViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewModel");
        } else {
            cutVideoPreviewViewModel = cutVideoPreviewViewModel2;
        }
        ((LiveData) cutVideoPreviewViewModel.a.getValue()).setValue(Boolean.valueOf(z));
        ObjectAnimator objectAnimator4 = this.l;
        if (objectAnimator4 != null) {
            TimonTransmit.android_animation_Animator_addListener(objectAnimator4, new Animator.AnimatorListener() { // from class: X.1AM6
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    onAnimationEnd(animator);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    View view3 = this.a.n;
                    CutVideoStickerPointMusicViewModel cutVideoStickerPointMusicViewModel = null;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("normalModeView");
                        view3 = null;
                    }
                    view3.setVisibility(0);
                    View view4 = this.a.o;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("topVideoEditView");
                        view4 = null;
                    }
                    view4.setVisibility(0);
                    CutVideoStickerPointMusicViewModel cutVideoStickerPointMusicViewModel2 = this.a.j;
                    if (cutVideoStickerPointMusicViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
                    } else {
                        cutVideoStickerPointMusicViewModel = cutVideoStickerPointMusicViewModel2;
                    }
                    cutVideoStickerPointMusicViewModel.getClass();
                    cutVideoStickerPointMusicViewModel.setState(new ALambdaS49S0010000_46(true, 28));
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    CutVideoStickerPointMusicViewModel cutVideoStickerPointMusicViewModel = null;
                    if (z) {
                        CutVideoStickerPointMusicViewModel cutVideoStickerPointMusicViewModel2 = this.a.j;
                        if (cutVideoStickerPointMusicViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
                            cutVideoStickerPointMusicViewModel2 = null;
                        }
                        cutVideoStickerPointMusicViewModel2.getClass();
                        cutVideoStickerPointMusicViewModel2.setState(new ALambdaS49S0010000_46(false, 28));
                    } else {
                        View view3 = this.a.n;
                        if (view3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("normalModeView");
                            view3 = null;
                        }
                        view3.setVisibility(8);
                        View view4 = this.a.o;
                        if (view4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("topVideoEditView");
                            view4 = null;
                        }
                        view4.setVisibility(8);
                        View view5 = this.a.f12383m;
                        if (view5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("layoutBottom");
                            view5 = null;
                        }
                        view5.setTranslationY(0.0f);
                    }
                    CutVideoPreviewViewModel cutVideoPreviewViewModel3 = this.a.i;
                    if (cutVideoPreviewViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("previewViewModel");
                        cutVideoPreviewViewModel3 = null;
                    }
                    ((LiveData) cutVideoPreviewViewModel3.b.getValue()).setValue(Boolean.valueOf(z));
                    if (!z) {
                        CutVideoStickerPointMusicViewModel cutVideoStickerPointMusicViewModel3 = this.a.j;
                        if (cutVideoStickerPointMusicViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
                        } else {
                            cutVideoStickerPointMusicViewModel = cutVideoStickerPointMusicViewModel3;
                        }
                        cutVideoStickerPointMusicViewModel.getClass();
                        cutVideoStickerPointMusicViewModel.setState(new ALambdaS49S0010000_46(true, 27));
                        C1AM3 c1am3 = this.a.a;
                        if (c1am3 != null) {
                            c1am3.LIZJ.LJIIL(new C1AMK(c1am3), false);
                        }
                    }
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.valueOf(z));
                    }
                }
            });
        }
        ObjectAnimator objectAnimator5 = this.l;
        if (objectAnimator5 != null) {
            objectAnimator5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1ALb
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) animatedValue).floatValue();
                    CutVideoMultiBottomViewModel cutVideoMultiBottomViewModel = null;
                    if (z) {
                        float f = 1.0f - (fFloatValue / dimension);
                        View view3 = this.n;
                        if (view3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("normalModeView");
                            view3 = null;
                        }
                        view3.setAlpha(f);
                        View view4 = this.o;
                        if (view4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("topVideoEditView");
                            view4 = null;
                        }
                        view4.setAlpha(f);
                    } else {
                        float f2 = fFloatValue / dimension;
                        View view5 = this.n;
                        if (view5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("normalModeView");
                            view5 = null;
                        }
                        float f3 = 1 - f2;
                        view5.setAlpha(f3);
                        View view6 = this.o;
                        if (view6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("topVideoEditView");
                            view6 = null;
                        }
                        view6.setAlpha(f3);
                    }
                    CutVideoMultiBottomViewModel cutVideoMultiBottomViewModel2 = this.k;
                    if (cutVideoMultiBottomViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("multiBottomViewModel");
                    } else {
                        cutVideoMultiBottomViewModel = cutVideoMultiBottomViewModel2;
                    }
                    ((LiveData) cutVideoMultiBottomViewModel.a.getValue()).setValue(new kotlin.Pair(Boolean.valueOf(z), Float.valueOf(fFloatValue)));
                }
            });
        }
        ObjectAnimator objectAnimator6 = this.l;
        if (objectAnimator6 != null) {
            objectAnimator6.start();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        CutVideoViewModel cutVideoViewModel = this.d;
        CutVideoViewModel cutVideoViewModel2 = null;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (cutVideoViewModel.cl1()) {
            this.a = new C1AM3();
            CutVideoMultiModeViewModel cutVideoMultiModeViewModel = this.g;
            if (cutVideoMultiModeViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMultiModeViewModel");
                cutVideoMultiModeViewModel = null;
            }
            C1AM3 c1am3 = this.a;
            Intrinsics.checkNotNull(c1am3);
            cutVideoMultiModeViewModel.getClass();
            Intrinsics.checkNotNullParameter(c1am3, "<set-?>");
            cutVideoMultiModeViewModel.b = c1am3;
            CutVideoListViewModel cutVideoListViewModel = this.h;
            if (cutVideoListViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoListViewModel");
                cutVideoListViewModel = null;
            }
            C1AM3 c1am32 = this.a;
            Intrinsics.checkNotNull(c1am32);
            cutVideoListViewModel.getClass();
            Intrinsics.checkNotNullParameter(c1am32, "<set-?>");
            cutVideoListViewModel.d = c1am32;
        }
        CutVideoViewModel cutVideoViewModel3 = this.d;
        if (cutVideoViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
        } else {
            cutVideoViewModel2 = cutVideoViewModel3;
        }
        if (cutVideoViewModel2.cl1()) {
            hide(LLJJIJIL());
            hide((Scene) this.v.getValue());
            hide((Scene) this.w.getValue());
            hide(LLJJJIL());
            hide(LLJJL());
            return;
        }
        show((Scene) this.w.getValue());
        show(LLJJJIL());
        show(LLJJL());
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

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ = C1AO0.LIZ((FragmentActivity) activity).LIZ(CutVideoViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        this.d = (CutVideoViewModel) jediViewModelLIZ;
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ2 = C1AO0.LIZ((FragmentActivity) activity2).LIZ(CutVideoMultiModeViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ2, "get(...)");
        this.g = (CutVideoMultiModeViewModel) jediViewModelLIZ2;
        Activity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ3 = C1AO0.LIZ((FragmentActivity) activity3).LIZ(CutVideoListViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ3, "get(...)");
        this.h = (CutVideoListViewModel) jediViewModelLIZ3;
        Activity activity4 = getActivity();
        Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ4 = C1AO0.LIZ((FragmentActivity) activity4).LIZ(CutVideoMultiBottomViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ4, "get(...)");
        this.k = (CutVideoMultiBottomViewModel) jediViewModelLIZ4;
        Activity activity5 = getActivity();
        Intrinsics.checkNotNull(activity5, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Intrinsics.checkNotNullExpressionValue(C1AO0.LIZ((FragmentActivity) activity5).LIZ(CutVideoEditViewModel.class), "get(...)");
        CutVideoViewModel cutVideoViewModel = this.d;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (cutVideoViewModel.cl1()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d9e, container, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d9d, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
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
