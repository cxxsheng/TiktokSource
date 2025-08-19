package com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui;

import X.AbstractC1321470kNq;
import X.C0LXH;
import X.C1008803qF;
import X.C1025120cfr;
import X.C1077790e2o;
import X.C10FK;
import X.C1225180hsX;
import X.C1296840jk7;
import X.C1701720uH9;
import X.C1EDE;
import X.C1EDK;
import X.C20224713y6;
import X.C20224913y8;
import X.C20299814Oj;
import X.C2034507rI;
import X.C21638019fT;
import X.C21641219fz;
import X.C2237841Cbb;
import X.C2244941Cn3;
import X.CallableC1080280e6p;
import X.InterfaceC1296540jjd;
import X.InterfaceC21638319fW;
import X.InterfaceC2244921Cn1;
import X.InterfaceC2322921FpX;
import X.InterpolatorC836940Wld;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS15S1100000_24;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.titlebar.DuxButtonTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.IInterceptVideoPlay;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorDetailHunterPreloadEnable;
import com.ss.android.ugc.aweme.feed.anchor.framework.impl.MLFeedJXAnchorOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.AnchorDetailPageInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS51S0010000_49;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes46.dex */
public final class FeedAnchorDetailPageFragment extends Fragment implements SceneInterface {
    public C21638019fT c;
    public View d;
    public View e;
    public View f;
    public DuxButtonTitleBar g;
    public ViewGroup h;
    public View j;
    public HunterContainerView k;

    /* renamed from: m, reason: collision with root package name */
    public C2244941Cn3 f9796m;
    public boolean l = true;
    public final ViewModelLazy n = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C0LXH.class), new ALambdaS857S0100000_26(new ALambdaS880S0100000_49((Fragment) this, 140), 251), new ALambdaS875S0100000_44(this, 286));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 136));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 138));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 137));
    public final C1EDK r = new C10FK() { // from class: X.1EDK
        @Override // X.C10FK
        public final boolean LIZ(MotionEvent ev) {
            Intrinsics.checkNotNullParameter(ev, "ev");
            if (this.LIZ.AV() && ev.getActionMasked() != 3) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x00b3  */
        @Override // X.C10FK
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean LIZIZ(android.view.MotionEvent r6, int r7, int r8, X.C775870UOw r9) {
            /*
                r5 = this;
                java.lang.String r0 = "ev"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                int r1 = r6.getActionMasked()
                r0 = 2
                r4 = 1
                if (r1 != r0) goto Lb3
                r0 = 4
                if (r7 != r0) goto Lb3
                float r1 = r6.getY()
                com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment r0 = r5.LIZ
                com.bytedance.dux.panel.BottomSheetBehavior r0 = r0.getBottomSheetBehavior()
                int r0 = r0.k
                float r0 = (float) r0
                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r0 <= 0) goto Lb3
                com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment r3 = r5.LIZ
                r3.getClass()
                float r1 = r6.getY()
                int r0 = r9.LIZJ
                float r0 = (float) r0
                float r1 = r1 - r0
                float r2 = java.lang.Math.abs(r1)
                float r1 = r6.getX()
                int r0 = r9.LIZ
                float r0 = (float) r0
                float r1 = r1 - r0
                float r1 = java.lang.Math.abs(r1)
                int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                if (r0 <= 0) goto Lb3
                android.content.Context r0 = r3.getContext()
                if (r0 == 0) goto Lb0
                android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
                int r0 = r0.getScaledTouchSlop()
            L55:
                float r0 = (float) r0
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 > 0) goto L5f
                r0 = 0
                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r0 <= 0) goto Lb3
            L5f:
                r3 = 1
            L60:
                float r1 = r6.getRawY()
                float r0 = r9.LIZIZ
                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r0 <= 0) goto Lae
                r1 = 1
            L6b:
                com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment r0 = r5.LIZ
                boolean r0 = r0.AV()
                if (r0 != 0) goto Lac
                r0 = 3
                if (r7 != r0) goto Lac
                if (r1 == 0) goto Lac
                com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment r0 = r5.LIZ
                X.0LXH r0 = r0.zV()
                kotlinx.coroutines.flow.StateFlow<X.1Cbb> r0 = r0.b
                java.lang.Object r0 = r0.getValue()
                X.1Cbb r0 = (X.C2237841Cbb) r0
                boolean r0 = r0.LIZ
                if (r0 == 0) goto Lac
                r2 = 1
            L8b:
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "interceptor bottom sheet touch event: interceptor1 = "
                r1.append(r0)
                r1.append(r3)
                java.lang.String r0 = ", interceptor2 = "
                r1.append(r0)
                r1.append(r2)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                X.C20224713y6.LIZIZ(r0)
                if (r3 != 0) goto Lab
                if (r2 != 0) goto Lab
                r4 = 0
            Lab:
                return r4
            Lac:
                r2 = 0
                goto L8b
            Lae:
                r1 = 0
                goto L6b
            Lb0:
                r0 = 8
                goto L55
            Lb3:
                r3 = 0
                goto L60
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1EDK.LIZIZ(android.view.MotionEvent, int, int, X.0UOw):boolean");
        }
    };

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/anchor/framework/detailpage/ui/FeedAnchorDetailPageFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FeedAnchorDetailPageFragment";
    }

    public final boolean AV() {
        return zV().b.getValue().LJIIIIZZ;
    }

    public final BottomSheetBehavior<View> getBottomSheetBehavior() {
        return (BottomSheetBehavior) this.q.getValue();
    }

    public final View xV() {
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final C0LXH zV() {
        return (C0LXH) this.n.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        C2244941Cn3 c2244941Cn3 = this.f9796m;
        if (c2244941Cn3 != null) {
            c2244941Cn3.LIZ(null, false);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            DialogShowingManager.Companion.getInstance(activity).setAnchorDetailPageShowing(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        InterfaceC21638319fW interfaceC21638319fW;
        C1225180hsX.LIZ(getActivity());
        uV("onDestroy", false);
        C21638019fT c21638019fT = this.c;
        if (c21638019fT != null && (interfaceC21638319fW = c21638019fT.LJIIIIZZ) != null) {
            interfaceC21638319fW.onDismiss();
        }
        super.onDestroy();
        C1701720uH9.LIZIZ.LJ("DetailPageDestroy");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        C2244941Cn3 c2244941Cn3 = this.f9796m;
        if (c2244941Cn3 != null) {
            c2244941Cn3.LIZJ = null;
            HunterContainerView hunterContainerView = c2244941Cn3.LIZ;
            if (hunterContainerView != null) {
                hunterContainerView.unregisterListener("anchor_detail_page_is_scroll_offset_zero", c2244941Cn3.LIZLLL);
            }
            HunterContainerView hunterContainerView2 = c2244941Cn3.LIZ;
            if (hunterContainerView2 != null) {
                hunterContainerView2.destroy();
            }
            c2244941Cn3.LIZ = null;
        }
        this.f9796m = null;
        this.k = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        C2244941Cn3 c2244941Cn3 = this.f9796m;
        if (c2244941Cn3 != null) {
            c2244941Cn3.LIZ(Boolean.valueOf(this.l), true);
        }
        this.l = false;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            DialogShowingManager.Companion.getInstance(activity).setAnchorDetailPageShowing(true);
        }
    }

    public final void vV() {
        FragmentManager supportFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        C21638019fT c21638019fT = this.c;
        if (c21638019fT != null && c21638019fT.LJII) {
            IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            iPadMultiScreenDelegate.LIZJ(fragmentActivityRequireActivity, false, "", null);
        } else {
            FragmentActivity activity = getActivity();
            if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.remove(this);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
        C21638019fT c21638019fT2 = this.c;
        if (c21638019fT2 != null) {
            Aweme aweme = c21638019fT2.LIZIZ;
            String str = c21638019fT2.LIZJ;
            if (aweme != null) {
                Task.call(new CallableC1080280e6p(aweme, str, "close"), MobClickHelper.getExecutorService());
            }
        }
    }

    public final void wV() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        C21638019fT c21638019fT = this.c;
        if (c21638019fT != null && !c21638019fT.LJII) {
            if (AV()) {
                View view = getView();
                if (view != null) {
                    int width = view.getWidth();
                    View view2 = getView();
                    if (view2 != null && (viewPropertyAnimatorAnimate = view2.animate()) != null && (viewPropertyAnimatorTranslationX = viewPropertyAnimatorAnimate.translationX(width)) != null) {
                        viewPropertyAnimatorTranslationX.setListener(new AnimatorListenerAdapter() { // from class: X.1Dwp
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                this.a.vV();
                            }
                        });
                        viewPropertyAnimatorTranslationX.setDuration(260L);
                        viewPropertyAnimatorTranslationX.start();
                        return;
                    }
                    return;
                }
                return;
            }
            getBottomSheetBehavior().setState(5);
            return;
        }
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        iPadMultiScreenDelegate.LIZJ(fragmentActivityRequireActivity, true, "", null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment$onViewCreated$2", f = "FeedAnchorDetailPageFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment$onViewCreated$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void BV(boolean z) {
        if (getActivity() == null || z == zV().b.getValue().LJI) {
            return;
        }
        zV().setState(new ALambdaS51S0010000_49(z, 2));
        if (z) {
            ViewUtils.LJIIIZ(getActivity());
        } else {
            C1225180hsX.LIZ(getActivity());
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment$onViewCreated$1", f = "FeedAnchorDetailPageFragment.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment$onViewCreated$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ View $view;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$view = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeedAnchorDetailPageFragment.this.new AnonymousClass1(this.$view, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                FeedAnchorDetailPageFragment feedAnchorDetailPageFragment = FeedAnchorDetailPageFragment.this;
                C02451 c02451 = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment.onViewCreated.1.1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj2) {
                        return Boolean.valueOf(((C2237841Cbb) obj2).LJIIIZ);
                    }
                };
                ALambdaS897S0100000_13 aLambdaS897S0100000_13 = new ALambdaS897S0100000_13(this.$view, 153);
                this.label = 1;
                Lifecycle lifecycle = feedAnchorDetailPageFragment.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                Object objLIZ = RepeatOnLifecycleKt.LIZ(lifecycle, Lifecycle.State.STARTED, new FeedAnchorDetailPageFragment$collectSafety$2(feedAnchorDetailPageFragment, c02451, aLambdaS897S0100000_13, null), this);
                if (objLIZ != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objLIZ = Unit.INSTANCE;
                }
                if (objLIZ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void uV(String str, boolean z) {
        C21638019fT c21638019fT = this.c;
        if (c21638019fT != null && c21638019fT.LJII) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeVideoPlayState pause = ");
        sb.append(z);
        sb.append(",from = ");
        sb.append(str);
        C21641219fz.LIZ(StringBuilderCache.release(sb));
        C21638019fT c21638019fT2 = this.c;
        if (c21638019fT2 != null) {
            String str2 = "";
            if (z) {
                IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
                String str3 = c21638019fT2.LIZJ;
                if (str3 != null) {
                    str2 = str3;
                }
                iInterceptVideoPlayLIZJ.LIZIZ(true, str2, "FeedAnchorDetailPageFragment", c21638019fT2.LIZ, ((C20299814Oj) MLFeedJXAnchorOpt.LIZIZ.getValue()).LIZIZ, false, null);
                c21638019fT2.LIZLLL.feedPlayerContext().LJJIII();
                return;
            }
            IInterceptVideoPlay iInterceptVideoPlayLIZJ2 = InterceptVideoPlayImpl.LIZJ();
            String str4 = c21638019fT2.LIZJ;
            if (str4 == null) {
                str4 = "";
            }
            iInterceptVideoPlayLIZJ2.LIZIZ(false, str4, "FeedAnchorDetailPageFragment", c21638019fT2.LIZ, ((C20299814Oj) MLFeedJXAnchorOpt.LIZIZ.getValue()).LIZIZ, false, null);
            if (c21638019fT2.LJIIJJI) {
                ThreadExtensionKt.postOnUiThread(new ALambdaS875S0100000_44(c21638019fT2, 285));
            } else {
                C21641219fz.LIZ("try resume but origin is not playing");
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        String str;
        HunterCachePool hunterCachePool;
        String str2;
        C20224913y8 c20224913y8;
        C1025120cfr c1025120cfr;
        QViewModel qViewModel;
        C21638019fT c21638019fT;
        Resources resources;
        String str3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._003_res_0x7f0aafbb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._01k_res_0x7f0aafd0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (DuxButtonTitleBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xof);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.al0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.h = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j70);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.k = (HunterContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.igo);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d2u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        IMExtKt.setHeight(xV(), zV().b.getValue().LJII);
        Object value = this.p.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        IMExtKt.setHeight((View) value, zV().b.getValue().LJIIJ);
        getBottomSheetBehavior().LJFF(new C1EDE() { // from class: com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment$initDialog$1
            @Override // X.C1EDE
            public final void LIZJ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                FeedAnchorDetailPageFragment feedAnchorDetailPageFragment = this.a;
                if (feedAnchorDetailPageFragment.getBottomSheetBehavior().p != 5) {
                    int y = (int) (feedAnchorDetailPageFragment.zV().b.getValue().LJ - bottomSheet.getY());
                    Object value2 = feedAnchorDetailPageFragment.p.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    IMExtKt.setHeight((View) value2, y);
                }
                if (f >= 0.0f) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSlide, slideOffset: ");
                    sb.append(f);
                    String msg = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    View view2 = feedAnchorDetailPageFragment.e;
                    ViewGroup viewGroup = null;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("topBarContainer");
                        view2 = null;
                    }
                    view2.setAlpha(f);
                    ViewGroup viewGroup2 = feedAnchorDetailPageFragment.h;
                    if (viewGroup2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomSheetHeader");
                        viewGroup2 = null;
                    }
                    float f2 = 1 - f;
                    viewGroup2.setAlpha(f2);
                    ViewGroup viewGroup3 = feedAnchorDetailPageFragment.h;
                    if (viewGroup3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomSheetHeader");
                        viewGroup3 = null;
                    }
                    IMExtKt.setHeight(viewGroup3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16 * f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    View view3 = feedAnchorDetailPageFragment.j;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomSheetGrabber");
                        view3 = null;
                    }
                    IMExtKt.setHeight(view3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4 * f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    float fApplyDimension = f2 * TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    Drawable background = feedAnchorDetailPageFragment.xV().getBackground();
                    Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                    ((GradientDrawable) background).setCornerRadius(fApplyDimension);
                    if (f == 1.0f) {
                        ViewGroup viewGroup4 = feedAnchorDetailPageFragment.h;
                        if (viewGroup4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetHeader");
                        } else {
                            viewGroup = viewGroup4;
                        }
                        viewGroup.setVisibility(8);
                        feedAnchorDetailPageFragment.BV(true);
                        return;
                    }
                    ViewGroup viewGroup5 = feedAnchorDetailPageFragment.h;
                    if (viewGroup5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomSheetHeader");
                    } else {
                        viewGroup = viewGroup5;
                    }
                    viewGroup.setVisibility(0);
                    feedAnchorDetailPageFragment.BV(false);
                }
            }

            @Override // X.C1EDE
            public final void LIZLLL(View bottomSheet, int i2) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStateChanged: ");
                sb.append(i2);
                C20224713y6.LIZIZ(StringBuilderCache.release(sb));
                View view2 = null;
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            this.a.zV().setState(AFLambdaS408S0000000_49.get$arr$(35));
                            this.a.vV();
                            return;
                        }
                        return;
                    }
                    this.a.zV().setState(AFLambdaS408S0000000_49.get$arr$(36));
                    C21638019fT c21638019fT2 = this.a.c;
                    if (c21638019fT2 == null || !c21638019fT2.LIZ()) {
                        this.a.uV("onStateChanged", false);
                    }
                    View view3 = this.a.e;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("topBarContainer");
                    } else {
                        view2 = view3;
                    }
                    view2.setClickable(false);
                    return;
                }
                this.a.zV().setState(AFLambdaS408S0000000_49.get$arr$(37));
                this.a.uV("onStateChanged", true);
                View view4 = this.a.e;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topBarContainer");
                    view4 = null;
                }
                view4.setClickable(true);
                C21638019fT c21638019fT3 = this.a.c;
                if (c21638019fT3 == null) {
                    return;
                }
                Aweme aweme = c21638019fT3.LIZIZ;
                String str4 = c21638019fT3.LIZJ;
                if (aweme == null) {
                    return;
                }
                Task.call(new CallableC1080280e6p(aweme, str4, "pull"), MobClickHelper.getExecutorService());
            }
        });
        getBottomSheetBehavior().l = true;
        View viewXV = xV();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        if (!AV()) {
            gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        gradientDrawable.setColor(-1);
        viewXV.setBackground(gradientDrawable);
        getBottomSheetBehavior().setFitToContents(true);
        getBottomSheetBehavior().K = !AV();
        getBottomSheetBehavior().T = 1;
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        if (AV()) {
            i = 0;
        } else {
            i = zV().b.getValue().LJIIJ;
        }
        bottomSheetBehavior.setPeekHeight(i);
        getBottomSheetBehavior().f7508J = this.r;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9__res_0x7f0a9185);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new ACListenerS40S0100000_2(this, 2035));
        }
        View view2 = this.f;
        Aweme aweme = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topStatusBar");
            view2 = null;
        }
        getActivity();
        IMExtKt.setHeight(view2, UIUtils.getStatusBarHeight(getActivity()));
        if (AV()) {
            getBottomSheetBehavior().setState(3);
            ViewGroup viewGroup = this.h;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetHeader");
                viewGroup = null;
            }
            viewGroup.setVisibility(8);
        } else {
            getBottomSheetBehavior().setState(4);
            ViewGroup viewGroup2 = this.h;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetHeader");
                viewGroup2 = null;
            }
            viewGroup2.setVisibility(0);
        }
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageRootLayout");
        ((FeedAnchorDetailPageRootLayout) view).setOnPanelClose(new ALambdaS880S0100000_49(this, 139));
        xV().setClickable(true);
        C21638019fT c21638019fT2 = this.c;
        if (c21638019fT2 != null) {
            if (AV()) {
                View view3 = this.e;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topBarContainer");
                    view3 = null;
                }
                view3.setAlpha(1.0f);
                BV(true);
            } else {
                View view4 = this.e;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topBarContainer");
                    view4 = null;
                }
                view4.setAlpha(0.0f);
                BV(false);
            }
            if (!c21638019fT2.LJIIJ) {
                try {
                    FragmentActivity activity = getActivity();
                    if (activity != null && (resources = activity.getResources()) != null) {
                        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f0608ba);
                        DuxButtonTitleBar duxButtonTitleBar = this.g;
                        if (duxButtonTitleBar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("topTitleBar");
                            duxButtonTitleBar = null;
                        }
                        duxButtonTitleBar.getTitleView().setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                    }
                    DuxButtonTitleBar duxButtonTitleBar2 = this.g;
                    if (duxButtonTitleBar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("topTitleBar");
                        duxButtonTitleBar2 = null;
                    }
                    ImageView startBtn = duxButtonTitleBar2.getStartBtn();
                    Intrinsics.checkNotNullExpressionValue(startBtn, "getStartBtn(...)");
                    C1008803qF.LIZ(startBtn, R.drawable.__res_0x7f081297, null);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.an.fra1.det41.ui.FeedAnchorDetailPageFragment", "initNavTitle", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            AnchorDetailPageInfo anchorDetailPageInfo = c21638019fT2.LJI;
            if (anchorDetailPageInfo != null && (str3 = anchorDetailPageInfo.navTitle) != null) {
                DuxButtonTitleBar duxButtonTitleBar3 = this.g;
                if (duxButtonTitleBar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topTitleBar");
                    duxButtonTitleBar3 = null;
                }
                duxButtonTitleBar3.setTitle(str3);
            }
            DuxButtonTitleBar duxButtonTitleBar4 = this.g;
            if (duxButtonTitleBar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topTitleBar");
                duxButtonTitleBar4 = null;
            }
            duxButtonTitleBar4.setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: X.1EDM
                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onEndBtnClick(View view5) {
                }

                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onBackClick(View view5) {
                    this.a.wV();
                }
            });
        }
        if (AV() || ((c21638019fT = this.c) != null && c21638019fT.LIZ())) {
            uV("init", true);
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(zV()), null, null, new AnonymousClass1(view, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(zV()), null, null, new AnonymousClass2(null), 3, null);
        C1296840jk7 c1296840jk7LIZ = C2034507rI.LIZ(getActivity());
        if (c1296840jk7LIZ != null) {
            InterfaceC1296540jjd interfaceC1296540jjd = new InterfaceC1296540jjd() { // from class: X.1EDL
                @Override // X.InterfaceC1296540jjd
                public final String LIZ() {
                    return "FeedAnchorDetailPageFragment";
                }

                @Override // X.InterfaceC1296540jjd
                public final boolean onBackPress() {
                    this.LIZ.wV();
                    return true;
                }
            };
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            c1296840jk7LIZ.Yk1(interfaceC1296540jjd, viewLifecycleOwner);
        }
        C21638019fT c21638019fT3 = this.c;
        if (c21638019fT3 != null && (c1025120cfr = c21638019fT3.LJ) != null) {
            try {
                Intrinsics.checkNotNull(c1025120cfr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner");
                qViewModel = (QViewModel) new ViewModelProvider(c1025120cfr, c1025120cfr.getFactory()).get(FeedItemFragmentVM.class);
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.det41.ui.FeedAnchorDetailPageFragment", "asvmoffr", "java/lang/IllegalStateException", ProfileManager.VERSION);
                qViewModel = null;
            }
            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qViewModel;
            if (feedItemFragmentVM != null) {
                feedItemFragmentVM.b.observe(this, new AbstractC1321470kNq<Boolean>() { // from class: X.1Dpd
                    @Override // X.AbstractC1321470kNq
                    public final void LIZ(Boolean bool) {
                        if (!bool.booleanValue()) {
                            C20224713y6.LIZIZ("pageSelectedLiveData dismiss");
                            this.a.vV();
                        }
                    }
                });
            }
        }
        HunterContainerView hunterContainerView = this.k;
        C21638019fT c21638019fT4 = this.c;
        if (c21638019fT4 != null && hunterContainerView != null) {
            if (this.f9796m == null) {
                this.f9796m = new C2244941Cn3();
            }
            C2244941Cn3 c2244941Cn3 = this.f9796m;
            if (c2244941Cn3 != null) {
                InterfaceC2244921Cn1 interfaceC2244921Cn1 = new InterfaceC2244921Cn1() { // from class: com.ss.android.ugc.aweme.feed.anchor.framework.detailpage.ui.FeedAnchorDetailPageFragment$initHunter$1
                    @Override // X.InterfaceC2244921Cn1
                    public final void LIZ(boolean z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("前端监听来了～onOffsetChange:isZeroOffset = ");
                        sb.append(z);
                        C21641219fz.LJ(StringBuilderCache.release(sb));
                        this.LIZ.zV().setState(new ALambdaS51S0010000_49(z, 1));
                    }
                };
                c2244941Cn3.LIZ = hunterContainerView;
                c2244941Cn3.LIZIZ = c21638019fT4;
                HunterContainerView hunterContainerView2 = c2244941Cn3.LIZ;
                if (hunterContainerView2 != null) {
                    Uri uri = Uri.parse(c21638019fT4.LJFF);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("serverData=");
                    AnchorDetailPageInfo anchorDetailPageInfo2 = c21638019fT4.LJI;
                    if (anchorDetailPageInfo2 != null) {
                        str = anchorDetailPageInfo2.lynxInfo;
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    String msg = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C21638019fT c21638019fT5 = c2244941Cn3.LIZIZ;
                    if (c21638019fT5 != null && (c20224913y8 = c21638019fT5.LJIIIZ) != null && ((FeedAnchorDetailHunterPreloadEnable.FeedAnchorDetailHunterPreloadConfig) FeedAnchorDetailHunterPreloadEnable.LIZJ.getValue()).getEnable()) {
                        hunterCachePool = c20224913y8.LIZ;
                    } else {
                        hunterCachePool = null;
                    }
                    HunterConfig hunterConfig = new HunterConfig(1, null, null, hunterCachePool, false, null, null, 118);
                    if (((FeedAnchorDetailHunterPreloadEnable.FeedAnchorDetailHunterPreloadConfig) FeedAnchorDetailHunterPreloadEnable.LIZJ.getValue()).getCloseTemplateReload()) {
                        hunterConfig.LJIIIIZZ = new InterfaceC2322921FpX() { // from class: X.0teI
                            @Override // X.InterfaceC2322921FpX
                            public final Boolean LIZ(HunterContext newHunterContext) {
                                Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                                return null;
                            }

                            @Override // X.InterfaceC2322921FpX
                            public final Boolean LIZIZ(HunterContext oldHunterContext, HunterContext newHunterContext) {
                                Intrinsics.checkNotNullParameter(oldHunterContext, "oldHunterContext");
                                Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                                return Boolean.FALSE;
                            }

                            @Override // X.InterfaceC2322921FpX
                            public final Boolean LIZJ(HunterContext oldHunterContext, HunterContext newHunterContext) {
                                Intrinsics.checkNotNullParameter(oldHunterContext, "oldHunterContext");
                                Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                                return Boolean.FALSE;
                            }

                            @Override // X.InterfaceC2322921FpX
                            public final Boolean LIZLLL(HunterContext oldHunterContext, HunterContext newHunterContext) {
                                Intrinsics.checkNotNullParameter(oldHunterContext, "oldHunterContext");
                                Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                                return null;
                            }
                        };
                    }
                    C21638019fT c21638019fT6 = c2244941Cn3.LIZIZ;
                    if (c21638019fT6 != null) {
                        aweme = c21638019fT6.LIZIZ;
                        str2 = c21638019fT6.LIZJ;
                    } else {
                        str2 = null;
                    }
                    HunterContainerView.bind$default(hunterContainerView2, uri, C1077790e2o.LIZ(aweme, str2), hunterConfig, null, 8, null);
                }
                HunterContainerView hunterContainerView3 = c2244941Cn3.LIZ;
                if (hunterContainerView3 != null) {
                    hunterContainerView3.registerListener("anchor_detail_page_is_scroll_offset_zero", c2244941Cn3.LIZLLL);
                }
                c2244941Cn3.LIZJ = interfaceC2244921Cn1;
            }
        }
        C21638019fT c21638019fT7 = this.c;
        if (c21638019fT7 != null) {
            Aweme aweme2 = c21638019fT7.LIZIZ;
            String str4 = c21638019fT7.LIZJ;
            if (aweme2 != null) {
                Task.call(new ACallableS15S1100000_24(aweme2, str4, 5), MobClickHelper.getExecutorService());
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(requireContext()), R.layout.__res_0x7f0d10f2, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final Animation onCreateAnimation(int i, boolean z, int i2) {
        if (z) {
            if (AV()) {
                return AnimationUtils.makeInAnimation(requireContext(), false);
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, zV().b.getValue().LJFF, 1, 0.0f);
            translateAnimation.setDuration(260L);
            translateAnimation.setInterpolator(new InterpolatorC836940Wld(0.3f, 0.0f, 0.9f, 0.6f));
            return translateAnimation;
        }
        return null;
    }
}
