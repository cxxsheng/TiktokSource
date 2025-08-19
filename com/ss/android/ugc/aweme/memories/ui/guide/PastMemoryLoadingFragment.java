package com.ss.android.ugc.aweme.memories.ui.guide;

import O.O;
import X.C0LCR;
import X.C0XNL;
import X.C1068940doX;
import X.C1387430m6E;
import X.C1387440m6F;
import X.C1387660m6b;
import X.C1387700m6f;
import X.C2268221DjV;
import X.C542540L9l;
import X.C676990QaE;
import X.C677010QaG;
import X.C679090Qdc;
import X.C706770RhA;
import X.C736230Sna;
import X.C853520XTn;
import X.ViewOnTouchListenerC1302204wT;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.BlurOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.coremedia.iso.boxes.UserBox;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.memories.ui.widget.FullScreenDialog;
import com.ss.android.ugc.aweme.memories.ui.widget.LineProgressBar;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.UIConfig;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.CukaieManifest;
import defpackage.v2;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class PastMemoryLoadingFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1387430m6E Companion = new Object() { // from class: X.0m6E
    };
    public TextView aggregatingProgressTv;
    public TextView aggregatingTv;
    public C676990QaE aggregationInfo;
    public TextView authorityHintTv;
    public SmartImageView backBtn;
    public SmartImageView coverIv;
    public String coverPath;
    public TextView errorBtn;
    public ViewGroup errorContainer;
    public TextView errorTv;
    public LaunchConfig launchConfig;
    public LottieAnimationView loadingAnimView;
    public ViewGroup loadingContainer;
    public Function1<? super PastMemoryLoadingFragment, Unit> onAggregateFinished;
    public Function0<Unit> onCancel;
    public LineProgressBar progressBar;
    public final List<Job> jobList = new ArrayList();
    public volatile int progress = Random.Default.nextInt(10);
    public String id = String.valueOf(System.currentTimeMillis());
    public int state = 1;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/memories/ui/guide/PastMemoryLoadingFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PastMemoryLoadingFragment";
    }

    public final Function1<PastMemoryLoadingFragment, Unit> getOnAggregateFinished() {
        return this.onAggregateFinished;
    }

    public final Function0<Unit> getOnCancel() {
        return this.onCancel;
    }

    private final void playLoadingAnim() {
        LottieAnimationView lottieAnimationView = this.loadingAnimView;
        if (lottieAnimationView != null) {
            lottieAnimationView.playAnimation();
            C679090Qdc.LIZLLL(lottieAnimationView);
        }
    }

    public final void cancelLoadingAnim() {
        LottieAnimationView lottieAnimationView = this.loadingAnimView;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
            C679090Qdc.LIZIZ(lottieAnimationView);
        }
    }

    public final void invokeAggregate() {
        Function1<? super PastMemoryLoadingFragment, Unit> function1;
        if (this.state != -1 && (function1 = this.onAggregateFinished) != null) {
            function1.invoke(this);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ui.gu.pas2", "dis", "java/lang/Exception", ProfileManager.VERSION);
            C1387700m6f.LJFF(e);
        }
    }

    private final String getAggregatingText() throws Resources.NotFoundException {
        UIConfig ui;
        String aggregatingProgressText;
        LaunchConfig launchConfig = this.launchConfig;
        if (launchConfig == null || (ui = launchConfig.getUi()) == null || (aggregatingProgressText = ui.getAggregatingProgressText()) == null) {
            String string = C2268221DjV.LIZIZ().getResources().getString(R.string.__res_0x7f1157a7);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return aggregatingProgressText;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PastMemoryLoadingPage:onDestroyView] launch:");
        sb.append(GsonProtectorUtils.toJson(CukaieManifest.LJ(), this.launchConfig));
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PastMemoryLoadingPage:onResume] launch:");
        sb.append(GsonProtectorUtils.toJson(CukaieManifest.LJ(), this.launchConfig));
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
    }

    public final void startCoverAnimation() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 93));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0m6D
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
                ViewGroup viewGroup = this.a.loadingContainer;
                if (viewGroup != null) {
                    C679090Qdc.LIZLLL(viewGroup);
                }
                TextView textView = this.a.authorityHintTv;
                if (textView != null) {
                    C679090Qdc.LIZLLL(textView);
                }
            }
        });
        valueAnimatorOfFloat.start();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PastMemoryLoadingPage:onStart] launch:");
        sb.append(GsonProtectorUtils.toJson(CukaieManifest.LJ(), this.launchConfig));
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with((DialogFragment) this);
            immersionBarWith.statusBarColor(R.color.transparent);
            immersionBarWith.fullScreen(true);
            immersionBarWith.statusBarDarkFont(false);
            immersionBarWith.init();
            C853520XTn.LJFF(dialog.getWindow());
            C853520XTn.LJIIL(window, true);
        }
    }

    private final void initObserver() {
        Long lLJ;
        C676990QaE c676990QaE = this.aggregationInfo;
        if (!(!this.jobList.isEmpty()) && c676990QaE != null) {
            if (C1387660m6b.LIZ().LJII(c676990QaE.LJI) || ((lLJ = C1387660m6b.LIZ().LJ(c676990QaE.LJI)) != null && lLJ.longValue() > 0)) {
                invokeAggregate();
                TextView textView = this.aggregatingProgressTv;
                if (textView != null) {
                    new StringBuilder();
                    String strC = O.C(getAggregatingText(), " 99%");
                    Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
                    textView.setText(strC);
                    return;
                }
                return;
            }
            addTo(BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain().getImmediate(), null, new AnonymousClass2(c676990QaE, this, null), 2, null), this.jobList);
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            addTo(BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnonymousClass3(c676990QaE, null), 2, null), this.jobList);
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain().getImmediate(), null, new AnonymousClass4(c676990QaE, this, null), 2, null);
        }
    }

    public final void setOnAggregateFinished(Function1<? super PastMemoryLoadingFragment, Unit> function1) {
        this.onAggregateFinished = function1;
    }

    public final void setOnCancel(Function0<Unit> function0) {
        this.onCancel = function0;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        Function0<Unit> function0 = this.onCancel;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setProgress(int i) {
        this.progress = i;
        LineProgressBar lineProgressBar = this.progressBar;
        if (lineProgressBar != null) {
            lineProgressBar.setDrawPercentProgress(i / 100.0f);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        if (context == null) {
            context = ActivityStack.getTopActivity();
        }
        Intrinsics.checkNotNull(context);
        return new FullScreenDialog(context, getTheme());
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryLoadingFragment$initObserver$3", f = "PastMemoryLoadingFragment.kt", i = {0}, l = {409, 416}, m = "invokeSuspend", n = {"start"}, s = {"J$0"})
    /* renamed from: com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryLoadingFragment$initObserver$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C676990QaE $aggregationInfo;
        public long J$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(C676990QaE c676990QaE, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$aggregationInfo = c676990QaE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PastMemoryLoadingFragment.this.new AnonymousClass3(this.$aggregationInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryLoadingFragment$initObserver$3$1", f = "PastMemoryLoadingFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryLoadingFragment$initObserver$3$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ String $path;
            public int label;
            public final /* synthetic */ PastMemoryLoadingFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PastMemoryLoadingFragment pastMemoryLoadingFragment, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = pastMemoryLoadingFragment;
                this.$path = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$path, continuation);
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
                    PastMemoryLoadingFragment pastMemoryLoadingFragment = this.this$0;
                    if (pastMemoryLoadingFragment.state == -1) {
                        return Unit.INSTANCE;
                    }
                    pastMemoryLoadingFragment.cancelLoadingAnim();
                    PastMemoryLoadingFragment pastMemoryLoadingFragment2 = this.this$0;
                    pastMemoryLoadingFragment2.loadImage(this.$path, pastMemoryLoadingFragment2.coverIv);
                    this.this$0.startCoverAnimation();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long jCurrentTimeMillis;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jCurrentTimeMillis = this.J$0;
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                jCurrentTimeMillis = System.currentTimeMillis();
                PastMemoryLoadingFragment pastMemoryLoadingFragment = PastMemoryLoadingFragment.this;
                C676990QaE c676990QaE = this.$aggregationInfo;
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
                obj = pastMemoryLoadingFragment.queryCover(c676990QaE, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            LocalData localData = (LocalData) obj;
            if (localData == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[PastMemoryLoadingPage:queryCover] failed! cost:");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                C1387700m6f.LJ(StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
            String path = Uri.parse(localData.getUri()).getPath();
            if (path == null) {
                return Unit.INSTANCE;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[PastMemoryLoadingPage:queryCover] cost:");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            C1387700m6f.LJI(StringBuilderCache.release(sb2));
            MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(PastMemoryLoadingFragment.this, path, null);
            this.label = 2;
            if (BuildersKt.withContext(immediate, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryLoadingFragment$initObserver$2", f = "PastMemoryLoadingFragment.kt", i = {}, l = {381}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryLoadingFragment$initObserver$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C676990QaE $aggregationInfo;
        public int label;
        public final /* synthetic */ PastMemoryLoadingFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(C676990QaE c676990QaE, PastMemoryLoadingFragment pastMemoryLoadingFragment, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$aggregationInfo = c676990QaE;
            this.this$0 = pastMemoryLoadingFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$aggregationInfo, this.this$0, continuation);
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
                C0LCR.LIZ.getClass();
                C0LCR c0lcrLIZ = C1387660m6b.LIZ();
                C676990QaE c676990QaE = this.$aggregationInfo;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, c676990QaE, null);
                this.label = 1;
                if (c0lcrLIZ.LIZLLL(c676990QaE, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryLoadingFragment$initObserver$2$1", f = "PastMemoryLoadingFragment.kt", i = {}, l = {390}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryLoadingFragment$initObserver$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<Float, Continuation<? super Unit>, Object> {
            public final /* synthetic */ C676990QaE $aggregationInfo;
            public /* synthetic */ float F$0;
            public int label;
            public final /* synthetic */ PastMemoryLoadingFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PastMemoryLoadingFragment pastMemoryLoadingFragment, C676990QaE c676990QaE, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = pastMemoryLoadingFragment;
                this.$aggregationInfo = c676990QaE;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$aggregationInfo, continuation);
                anonymousClass1.F$0 = ((Number) obj).floatValue();
                return anonymousClass1;
            }

            public final Object invoke(float f, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(Float.valueOf(f), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Float f, Continuation<? super Unit> continuation) {
                return invoke(f.floatValue(), continuation);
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
                    float f = this.F$0;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[PastMemoryLoadingPage:onProgress] progress:");
                    sb.append(f);
                    C1387700m6f.LJI(StringBuilderCache.release(sb));
                    int i2 = ((int) (100 * f)) - 1;
                    if (i2 > this.this$0.progress) {
                        TextView textView = this.this$0.aggregatingProgressTv;
                        if (textView != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(i2);
                            sb2.append('%');
                            textView.setText(StringBuilderCache.release(sb2));
                        }
                        this.this$0.setProgress(i2);
                    }
                    if (f >= 1.0f) {
                        this.label = 1;
                        if (DelayKt.delay(32L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (f < 0.0f) {
                            this.this$0.switchToNoDataState("error!");
                        }
                        return Unit.INSTANCE;
                    }
                }
                C0LCR.LIZ.getClass();
                boolean zLJII = C1387660m6b.LIZ().LJII(this.$aggregationInfo.LJI);
                Long lLJ = C1387660m6b.LIZ().LJ(this.$aggregationInfo.LJI);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[PastMemoryLoadingPage:onProgress] isAlbumValid:");
                sb3.append(zLJII);
                sb3.append(" count from cache:");
                sb3.append(lLJ);
                C1387700m6f.LJI(StringBuilderCache.release(sb3));
                if (!zLJII && (lLJ == null || lLJ.longValue() <= 0)) {
                    this.this$0.switchToNoDataState("finish but no data!");
                } else {
                    this.this$0.invokeAggregate();
                }
                return Unit.INSTANCE;
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120616);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PastMemoryLoadingPage:onCreate] launch:");
        sb.append(GsonProtectorUtils.toJson(CukaieManifest.LJ(), this.launchConfig));
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PastMemoryLoadingPage:onSaveInstanceState] launch:");
        sb.append(GsonProtectorUtils.toJson(CukaieManifest.LJ(), this.launchConfig));
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
        outState.putString(UserBox.TYPE, this.id);
        outState.putSerializable("launch_config", this.launchConfig);
        outState.putInt("init_state", this.state);
        outState.putString("cover", this.coverPath);
    }

    public final void switchToNoDataState(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.state = -1;
        cancelLoadingAnim();
        ViewGroup viewGroup = this.loadingContainer;
        if (viewGroup != null) {
            C679090Qdc.LIZIZ(viewGroup);
        }
        TextView textView = this.authorityHintTv;
        if (textView != null) {
            C679090Qdc.LIZIZ(textView);
        }
        SmartImageView smartImageView = this.coverIv;
        if (smartImageView != null) {
            C679090Qdc.LIZIZ(smartImageView);
        }
        ViewGroup viewGroup2 = this.errorContainer;
        if (viewGroup2 != null) {
            C679090Qdc.LIZLLL(viewGroup2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PastMemoryLoadingPage show no data state ");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("switch to no data state! from:");
        sb2.append(from);
        sb.append(Log.getStackTraceString(new RuntimeException(StringBuilderCache.release(sb2))));
        C1387700m6f.LJI(StringBuilderCache.release(sb));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryLoadingFragment$initObserver$4", f = "PastMemoryLoadingFragment.kt", i = {0}, l = {429}, m = "invokeSuspend", n = {"overTimeLimit"}, s = {"I$0"})
    /* renamed from: com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryLoadingFragment$initObserver$4, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C676990QaE $aggregationInfo;
        public int I$0;
        public int label;
        public final /* synthetic */ PastMemoryLoadingFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(C676990QaE c676990QaE, PastMemoryLoadingFragment pastMemoryLoadingFragment, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$aggregationInfo = c676990QaE;
            this.this$0 = pastMemoryLoadingFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$aggregationInfo, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x009e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r10.label
                r3 = 1
                if (r0 == 0) goto L56
                if (r0 != r3) goto La4
                int r4 = r10.I$0
                kotlin.ResultKt.throwOnFailure(r11)
            L10:
                X.0m6b r0 = X.C0LCR.LIZ
                r0.getClass()
                X.0LCR r1 = X.C1387660m6b.LIZ()
                X.0QaE r0 = r10.$aggregationInfo
                java.lang.String r0 = r0.LJI
                java.lang.Long r0 = r1.LJ(r0)
                if (r0 == 0) goto L53
                long r5 = r0.longValue()
            L27:
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "[PastMemoryLoadingPage:overTime] available asset count: "
                r1.append(r0)
                r1.append(r5)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                X.C1387700m6f.LJI(r0)
                com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryLoadingFragment r0 = r10.this$0
                java.util.List<kotlinx.coroutines.Job> r0 = r0.jobList
                java.util.Iterator r2 = r0.iterator()
            L42:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L6a
                java.lang.Object r1 = r2.next()
                kotlinx.coroutines.Job r1 = (kotlinx.coroutines.Job) r1
                r0 = 0
                kotlinx.coroutines.Job.DefaultImpls.cancel$default(r1, r0, r3, r0)
                goto L42
            L53:
                r5 = -1
                goto L27
            L56:
                kotlin.ResultKt.throwOnFailure(r11)
                r2 = 10300(0x283c, float:1.4433E-41)
                long r0 = (long) r2
                r10.I$0 = r2
                r10.label = r3
                java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r10)
                if (r0 != r4) goto L67
                return r4
            L67:
                r4 = 10300(0x283c, float:1.4433E-41)
                goto L10
            L6a:
                java.lang.String r7 = "aggregate_time_out"
                long r3 = (long) r4
                X.0QaE r1 = r10.$aggregationInfo
                java.lang.String r8 = r1.LJI
                kotlin.jvm.internal.ALambdaS896S0100000_12 r9 = new kotlin.jvm.internal.ALambdaS896S0100000_12
                r0 = 548(0x224, float:7.68E-43)
                r9.<init>(r1, r0)
                com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob.LIZIZ(r3, r5, r7, r8, r9)
                r1 = 0
                int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                if (r0 > 0) goto L9e
                X.0m6b r0 = X.C0LCR.LIZ
                r0.getClass()
                X.0LCR r1 = X.C1387660m6b.LIZ()
                X.0QaE r0 = r10.$aggregationInfo
                java.lang.String r0 = r0.LJI
                boolean r0 = r1.LJII(r0)
                if (r0 != 0) goto L9e
                com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryLoadingFragment r1 = r10.this$0
                java.lang.String r0 = "over time and no data!"
                r1.switchToNoDataState(r0)
            L9b:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L9e:
                com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryLoadingFragment r0 = r10.this$0
                r0.invokeAggregate()
                goto L9b
            La4:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryLoadingFragment.AnonymousClass4.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private final void initView(View view) throws Resources.NotFoundException {
        UIConfig ui;
        String aggregatingText;
        String aggregatingTextTips;
        UIConfig ui2;
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m9k);
        TextView textView = null;
        if (smartImageView != null) {
            smartImageView.setForeground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7F000000")));
            if (smartImageView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = AVScreenAdaptPresenter.LIZ.getBottomMargin();
                smartImageView.requestLayout();
            }
        } else {
            smartImageView = null;
        }
        this.coverIv = smartImageView;
        this.loadingAnimView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qp9);
        String str = this.coverPath;
        if (str != null && str.length() != 0) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null) && this.coverIv != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.into(this.coverIv);
                lightenImageRequestBuilderLoad.blur(new BlurOptions());
                lightenImageRequestBuilderLoad.display();
            } else {
                loadImage(str, this.coverIv);
            }
        }
        SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn);
        if (smartImageView2 != null) {
            C1068940doX.LIZ(smartImageView2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView2, new ACListenerS40S0100000_2(this, 3132));
            if (smartImageView2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.LayoutParams layoutParams2 = smartImageView2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = C706770RhA.LJIILIIL(smartImageView2.getContext()) + ((int) C736230Sna.LIZ(6.0f));
                smartImageView2.requestLayout();
            }
        } else {
            smartImageView2 = null;
        }
        this.backBtn = smartImageView2;
        this.loadingContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.geg);
        LineProgressBar lineProgressBar = (LineProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.progress_bar);
        if (lineProgressBar != null) {
            lineProgressBar.setDrawPercentProgress(this.progress / 100);
        } else {
            lineProgressBar = null;
        }
        this.progressBar = lineProgressBar;
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1ot_res_0x7f0ab416);
        if (textView2 != null) {
            LaunchConfig launchConfig = this.launchConfig;
            if (launchConfig == null || (ui2 = launchConfig.getUi()) == null || (aggregatingTextTips = ui2.getAggregatingTextTips()) == null || aggregatingTextTips.length() == 0) {
                aggregatingTextTips = "内容仅在你的手机本地处理";
            }
            textView2.setText(aggregatingTextTips);
            textView2.setTypeface(Typeface.DEFAULT_BOLD);
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4DFFFFFF"));
            if (textView2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.LayoutParams layoutParams3 = textView2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = (int) (C736230Sna.LIZ(16.0f) + AVScreenAdaptPresenter.LIZ.getBottomMargin());
                textView2.requestLayout();
            }
        } else {
            textView2 = null;
        }
        this.authorityHintTv = textView2;
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1or_res_0x7f0ab414);
        if (textView3 != null) {
            new StringBuilder();
            String aggregatingText2 = getAggregatingText();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(' ');
            sb.append(this.progress);
            sb.append('%');
            String strC = O.C(aggregatingText2, StringBuilderCache.release(sb));
            Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
            textView3.setText(strC);
            textView3.setTypeface(Typeface.DEFAULT_BOLD);
        } else {
            textView3 = null;
        }
        this.aggregatingProgressTv = textView3;
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1os_res_0x7f0ab415);
        if (textView4 != null) {
            LaunchConfig launchConfig2 = this.launchConfig;
            if (launchConfig2 != null && (ui = launchConfig2.getUi()) != null && (aggregatingText = ui.getAggregatingText()) != null && aggregatingText.length() != 0) {
                textView4.setText(aggregatingText);
            }
            textView4.setTypeface(Typeface.DEFAULT_BOLD);
        } else {
            textView4 = null;
        }
        this.aggregatingTv = textView4;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.doy);
        if (viewGroup != null) {
            C679090Qdc.LIZIZ(viewGroup);
        } else {
            viewGroup = null;
        }
        this.errorContainer = viewGroup;
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qpo);
        if (textView5 != null) {
            textView5.setText(textView5.getResources().getString(R.string.__res_0x7f115799));
            textView5.setTypeface(Typeface.DEFAULT_BOLD);
        } else {
            textView5 = null;
        }
        this.errorTv = textView5;
        TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qpm);
        if (textView6 != null) {
            textView6.setTypeface(Typeface.DEFAULT_BOLD);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView6, new ViewOnTouchListenerC1302204wT(100L));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryLoadingFragment$initView$9$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, PastMemoryLoadingFragment$initView$9$1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(PastMemoryLoadingFragment$initView$9$1 pastMemoryLoadingFragment$initView$9$1, View view2) {
                    pastMemoryLoadingFragment$initView$9$1.getClass();
                    String simpleName = null;
                    IExternalService.Companion.asyncSpi(null).execute(new ALambdaS893S0100000_9(pastMemoryLoadingFragment$initView$9$1.a, 231));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(pastMemoryLoadingFragment$initView$9$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ui.gu.PastMemoryLoadingFragment$initView$9$1", "com_ss_android_ugc_aweme_memories_ui_guide_PastMemoryLoadingFragment$initView$9$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            textView = textView6;
        }
        this.errorBtn = textView;
        if (this.state == -1) {
            switchToNoDataState("default no data!");
            return;
        }
        playLoadingAnim();
        ViewGroup viewGroup2 = this.loadingContainer;
        if (viewGroup2 != null) {
            C679090Qdc.LIZIZ(viewGroup2);
        }
        initObserver();
    }

    private final void addTo(Job job, List<Job> list) {
        list.add(job);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        showAllowingStateLoss(manager, str);
    }

    private final void showAllowingStateLoss(FragmentManager fragmentManager, String str) {
        if (fragmentManager.isStateSaved()) {
            C1387440m6F c1387440m6F = C1387440m6F.LIZ;
            Intrinsics.checkNotNullParameter(this, "fragment");
            c1387440m6F.LIZ("mDismissed", Boolean.FALSE);
            c1387440m6F.LIZ("mShownByMe", Boolean.TRUE);
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.add(this, str);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            return;
        }
        super.show(fragmentManager, str);
    }

    public final Object queryCover(C676990QaE c676990QaE, Continuation<? super LocalData> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new PastMemoryLoadingFragment$queryCover$2$1(c676990QaE, cancellableContinuationImpl, null), 2, null);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void loadImage(String str, SmartImageView smartImageView) {
        Object objCreateFailure;
        C1387700m6f.LIZIZ("PastMemoryLoadingPage", O.C("[loadImage] path:", str));
        if (smartImageView != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
                int i = options.outWidth;
                int i2 = options.outHeight;
                boolean zLIZ = C542540L9l.LIZ(i, i2);
                ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                if (layoutParams != null) {
                    if (zLIZ) {
                        int screenHeight = ScreenUtils.getScreenHeight(smartImageView.getContext()) - AVScreenAdaptPresenter.LIZ.getBottomMargin();
                        layoutParams.height = screenHeight;
                        layoutParams.width = (screenHeight / i2) * i;
                    } else {
                        int screenWidth = ScreenUtils.getScreenWidth(smartImageView.getContext());
                        layoutParams.width = screenWidth;
                        layoutParams.height = Math.min((screenWidth * i2) / i, ScreenUtils.getScreenHeight(smartImageView.getContext()) - AVScreenAdaptPresenter.LIZ.getBottomMargin());
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                }
                C679090Qdc.LIZLLL(smartImageView);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new File(str));
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.blur(new BlurOptions());
                lightenImageRequestBuilderLoad.display();
                objCreateFailure = Unit.INSTANCE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem1.ui.gu.pas2", "loim", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        } else {
            objCreateFailure = null;
        }
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1387700m6f.LJFF(thM1869exceptionOrNullimpl);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        FullScreenDialog fullScreenDialog;
        String strValueOf;
        Serializable serializable;
        LaunchConfig launchConfig;
        C676990QaE c676990QaELIZLLL;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PastMemoryLoadingPage:onViewCreated] launch:");
        sb.append(GsonProtectorUtils.toJson(CukaieManifest.LJ(), this.launchConfig));
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
        Dialog dialog = getDialog();
        String string = null;
        if ((dialog instanceof FullScreenDialog) && (fullScreenDialog = (FullScreenDialog) dialog) != null) {
            BottomSheetBehavior<FrameLayout> behavior = fullScreenDialog.getBehavior();
            int i = 1;
            if (behavior != null) {
                behavior.setState(3);
                behavior.setSkipCollapsed(true);
            }
            View viewFindViewById = fullScreenDialog.findViewById(R.id.ehu);
            if (viewFindViewById != null) {
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                    ((CoordinatorLayout.LayoutParams) layoutParams).setBehavior(null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
                }
            }
            Bundle arguments = getArguments();
            if (arguments == null || (strValueOf = arguments.getString(UserBox.TYPE, String.valueOf(System.currentTimeMillis()))) == null) {
                strValueOf = String.valueOf(System.currentTimeMillis());
            }
            this.id = strValueOf;
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                serializable = arguments2.getSerializable("launch_config");
            } else {
                serializable = null;
            }
            if (serializable instanceof LaunchConfig) {
                launchConfig = (LaunchConfig) serializable;
            } else {
                launchConfig = null;
            }
            this.launchConfig = launchConfig;
            if (launchConfig != null) {
                c676990QaELIZLLL = C677010QaG.LIZLLL(launchConfig);
            } else {
                c676990QaELIZLLL = null;
            }
            this.aggregationInfo = c676990QaELIZLLL;
            Bundle arguments3 = getArguments();
            if (arguments3 != null) {
                i = arguments3.getInt("init_state");
            }
            this.state = i;
            Bundle arguments4 = getArguments();
            if (arguments4 != null) {
                string = arguments4.getString("cover");
            }
            this.coverPath = string;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[PastMemoryLoadingPage:onViewCreated] launch:");
            sb2.append(GsonProtectorUtils.toJson(CukaieManifest.LJ(), this.launchConfig));
            C1387700m6f.LIZ(StringBuilderCache.release(sb2));
            initView(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2008, viewGroup, false);
    }
}
