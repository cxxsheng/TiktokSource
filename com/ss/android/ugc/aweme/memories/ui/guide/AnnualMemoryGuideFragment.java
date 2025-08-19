package com.ss.android.ugc.aweme.memories.ui.guide;

import X.C0LCQ;
import X.C0LCR;
import X.C1068940doX;
import X.C1362860lSb;
import X.C1387660m6b;
import X.C676990QaE;
import X.C679090Qdc;
import X.C761090Tma;
import X.C853520XTn;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.LruCache;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.coremedia.iso.boxes.UserBox;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.memories.settings.AnnualMemoryAggregateConfig;
import com.ss.android.ugc.aweme.memories.ui.guide.AnnualMemoryGuideFragment;
import com.ss.android.ugc.aweme.memories.utils.AnnualMemoryDataUtil;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.YuandanBizData;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.vivo.push.BuildConfig;
import java.lang.reflect.Field;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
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
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes24.dex */
public final class AnnualMemoryGuideFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final Companion Companion = new Companion();
    public static final LruCache<String, C0LCQ> cache = new LruCache<>(2);
    public TextView aggregatingProgressTv;
    public TextView aggregatingTv;
    public TextView authorityHintTv;
    public SmartImageView backBtn;
    public BizDataSchemaCompat bizData;
    public Button confirmBtn;
    public FrameLayout confirmContainer;
    public ViewGroup errorContainer;
    public TextView errorSubtitleTv;
    public TextView errorTitleTv;
    public volatile int initState;
    public Function1<? super DialogFragment, Unit> onAggregateFinished;
    public Function0<Unit> onCancel;
    public View overlayView;
    public Job progressObserver;
    public volatile int progress = Random.Default.nextInt(10);
    public boolean showRedPacket = true;
    public String id = String.valueOf(System.currentTimeMillis());
    public long startAggregateTime = System.currentTimeMillis();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/memories/ui/guide/AnnualMemoryGuideFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AnnualMemoryGuideFragment";
    }

    public final Function1<DialogFragment, Unit> getOnAggregateFinished() {
        return this.onAggregateFinished;
    }

    public final Function0<Unit> getOnCancel() {
        return this.onCancel;
    }

    public final ILocalMemoryHelper getLocalMemoryHelper() {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().localMemoryHelper();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            C853520XTn.LJFF(dialog.getWindow());
            C853520XTn.LJIIL(window, true);
        }
    }

    private final void showErrorState() {
        FrameLayout frameLayout = this.confirmContainer;
        if (frameLayout != null) {
            C679090Qdc.LIZIZ(frameLayout);
        }
        FrameLayout frameLayout2 = this.confirmContainer;
        if (frameLayout2 != null) {
            frameLayout2.clearAnimation();
        }
        TextView textView = this.authorityHintTv;
        if (textView != null) {
            C679090Qdc.LIZIZ(textView);
        }
        TextView textView2 = this.aggregatingProgressTv;
        if (textView2 != null) {
            C679090Qdc.LIZIZ(textView2);
        }
        TextView textView3 = this.aggregatingTv;
        if (textView3 != null) {
            C679090Qdc.LIZIZ(textView3);
        }
        ViewGroup viewGroup = this.errorContainer;
        if (viewGroup != null) {
            C679090Qdc.LIZLLL(viewGroup);
        }
        SmartImageView smartImageView = this.backBtn;
        if (smartImageView != null) {
            C679090Qdc.LIZLLL(smartImageView);
        }
        TextView textView4 = this.errorTitleTv;
        if (textView4 != null) {
            textView4.setText(getString(R.string.__res_0x7f11540b));
        }
        TextView textView5 = this.errorSubtitleTv;
        if (textView5 != null) {
            textView5.setText(getString(R.string.__res_0x7f111503));
        }
        C761090Tma.LIZJ.LJIIJJI("AnnualMemoryGuideFragment", "show error state");
        CreativeMonitorExperiment.LJII("yearbook_loading_fail", new ALambdaS912S0100000_28(this, 231));
    }

    public final void showAggregatingPage() {
        FrameLayout frameLayout = this.confirmContainer;
        if (frameLayout != null) {
            C679090Qdc.LIZIZ(frameLayout);
        }
        FrameLayout frameLayout2 = this.confirmContainer;
        if (frameLayout2 != null) {
            frameLayout2.clearAnimation();
        }
        TextView textView = this.authorityHintTv;
        if (textView != null) {
            C679090Qdc.LIZIZ(textView);
        }
        ViewGroup viewGroup = this.errorContainer;
        if (viewGroup != null) {
            C679090Qdc.LIZIZ(viewGroup);
        }
        TextView textView2 = this.aggregatingProgressTv;
        if (textView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.progress);
            sb.append('%');
            textView2.setText(StringBuilderCache.release(sb));
            C679090Qdc.LIZLLL(textView2);
        }
        TextView textView3 = this.aggregatingTv;
        if (textView3 != null) {
            C679090Qdc.LIZLLL(textView3);
        }
        SmartImageView smartImageView = this.backBtn;
        if (smartImageView != null) {
            C679090Qdc.LIZIZ(smartImageView);
        }
        initObserver();
        C761090Tma.LIZJ.LJIIJJI("AnnualMemoryGuideFragment", "show aggregating state");
    }

    public final void showNoDataState() {
        this.initState = -1;
        FrameLayout frameLayout = this.confirmContainer;
        if (frameLayout != null) {
            C679090Qdc.LIZIZ(frameLayout);
        }
        FrameLayout frameLayout2 = this.confirmContainer;
        if (frameLayout2 != null) {
            frameLayout2.clearAnimation();
        }
        TextView textView = this.authorityHintTv;
        if (textView != null) {
            C679090Qdc.LIZIZ(textView);
        }
        TextView textView2 = this.aggregatingProgressTv;
        if (textView2 != null) {
            C679090Qdc.LIZIZ(textView2);
        }
        TextView textView3 = this.aggregatingTv;
        if (textView3 != null) {
            C679090Qdc.LIZIZ(textView3);
        }
        View view = this.overlayView;
        if (view != null) {
            C679090Qdc.LIZLLL(view);
        }
        ViewGroup viewGroup = this.errorContainer;
        if (viewGroup != null) {
            C679090Qdc.LIZLLL(viewGroup);
        }
        SmartImageView smartImageView = this.backBtn;
        if (smartImageView != null) {
            C679090Qdc.LIZLLL(smartImageView);
        }
        TextView textView4 = this.errorTitleTv;
        if (textView4 != null) {
            textView4.setText(getString(R.string.__res_0x7f1162f9));
        }
        TextView textView5 = this.errorSubtitleTv;
        if (textView5 != null) {
            textView5.setText(getString(R.string.__res_0x7f118b09));
        }
        C761090Tma.LIZJ.LJIIJJI("AnnualMemoryGuideFragment", "show no data state");
        CreativeMonitorExperiment.LJII("yearbook_loading_fail", new ALambdaS912S0100000_28(this, 232));
    }

    private final void initObserver() {
        if (this.progressObserver != null) {
            return;
        }
        C0LCR.LIZ.getClass();
        C0LCR c0lcrLIZ = C1387660m6b.LIZ();
        AnnualMemoryDataUtil annualMemoryDataUtil = AnnualMemoryDataUtil.LIZ;
        if (c0lcrLIZ.LJIIIZ(AnnualMemoryDataUtil.LIZ().LJI) > 0) {
            C761090Tma.LIZJ.LJIIJ("annual activity data from cache");
            if (this.initState != -1) {
                AnnualMemoryDataUtil.LJII = true;
                AnnualMemoryDataUtil.LJIIIZ = false;
                AnnualMemoryDataUtil.LJIIIIZZ = System.currentTimeMillis() - this.startAggregateTime;
                Function1<? super DialogFragment, Unit> function1 = this.onAggregateFinished;
                if (function1 != null) {
                    function1.invoke(this);
                }
                TextView textView = this.aggregatingProgressTv;
                if (textView != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(Random.Default.nextInt(85, 96));
                    sb.append('%');
                    textView.setText(StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            return;
        }
        this.progressObserver = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(null), 2, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain().getImmediate(), null, new AnonymousClass2(null), 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    public final void setOnAggregateFinished(Function1<? super DialogFragment, Unit> function1) {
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

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120616);
    }

    public final void aggregatingProgress(int i) {
        TextView textView = this.aggregatingProgressTv;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putInt("init_state", this.initState);
        outState.putBoolean("show_red_packet", this.showRedPacket);
        outState.putString(UserBox.TYPE, this.id);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.ui.guide.AnnualMemoryGuideFragment$initObserver$1", f = "AnnualMemoryGuideFragment.kt", i = {}, l = {529}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.ui.guide.AnnualMemoryGuideFragment$initObserver$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnnualMemoryGuideFragment.this.new AnonymousClass1(continuation);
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
                AnnualMemoryDataUtil annualMemoryDataUtil = AnnualMemoryDataUtil.LIZ;
                C676990QaE c676990QaELIZ = AnnualMemoryDataUtil.LIZ();
                C03101 c03101 = new C03101(AnnualMemoryGuideFragment.this, null);
                this.label = 1;
                if (c0lcrLIZ.LIZLLL(c676990QaELIZ, c03101, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.ui.guide.AnnualMemoryGuideFragment$initObserver$1$1", f = "AnnualMemoryGuideFragment.kt", i = {}, l = {539}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.memories.ui.guide.AnnualMemoryGuideFragment$initObserver$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03101 extends SuspendLambda implements Function2<Float, Continuation<? super Unit>, Object> {
            public /* synthetic */ float F$0;
            public int label;
            public final /* synthetic */ AnnualMemoryGuideFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03101(AnnualMemoryGuideFragment annualMemoryGuideFragment, Continuation<? super C03101> continuation) {
                super(2, continuation);
                this.this$0 = annualMemoryGuideFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C03101 c03101 = new C03101(this.this$0, continuation);
                c03101.F$0 = ((Number) obj).floatValue();
                return c03101;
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
                    C761090Tma c761090Tma = C761090Tma.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[onProgress] :");
                    sb.append(f);
                    c761090Tma.LJIIJJI("AnnualMemoryGuideFragment", StringBuilderCache.release(sb));
                    int iNextInt = ((int) (Random.Default.nextInt(85, 96) * f)) - 1;
                    if (iNextInt > this.this$0.progress) {
                        TextView textView = this.this$0.aggregatingProgressTv;
                        if (textView != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(iNextInt);
                            sb2.append('%');
                            textView.setText(StringBuilderCache.release(sb2));
                        }
                        this.this$0.progress = iNextInt;
                    }
                    if (f >= 1.0f) {
                        this.label = 1;
                        if (DelayKt.delay(32L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (f < 0.0f) {
                            this.this$0.showNoDataState();
                        }
                        return Unit.INSTANCE;
                    }
                }
                C0LCR.LIZ.getClass();
                C0LCR c0lcrLIZ = C1387660m6b.LIZ();
                AnnualMemoryDataUtil annualMemoryDataUtil = AnnualMemoryDataUtil.LIZ;
                boolean zLJII = c0lcrLIZ.LJII(AnnualMemoryDataUtil.LIZ().LJI);
                Long lLJ = C1387660m6b.LIZ().LJ(AnnualMemoryDataUtil.LIZ().LJI);
                C761090Tma c761090Tma2 = C761090Tma.LIZJ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[onProgress] count from keva:");
                sb3.append(lLJ);
                sb3.append(" count from cache:");
                sb3.append(lLJ);
                c761090Tma2.LJIIJ(StringBuilderCache.release(sb3));
                if (!zLJII && (lLJ == null || lLJ.longValue() <= 0)) {
                    this.this$0.showNoDataState();
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    AnnualMemoryGuideFragment annualMemoryGuideFragment = this.this$0;
                    AnnualMemoryDataUtil.LJIIIIZZ = jCurrentTimeMillis - annualMemoryGuideFragment.startAggregateTime;
                    AnnualMemoryDataUtil.LJII = false;
                    AnnualMemoryDataUtil.LJIIIZ = false;
                    Function1<DialogFragment, Unit> onAggregateFinished = annualMemoryGuideFragment.getOnAggregateFinished();
                    if (onAggregateFinished != null) {
                        onAggregateFinished.invoke(this.this$0);
                    }
                }
                return Unit.INSTANCE;
            }
        }
    }

    private final void startInfiniteAnimation(FrameLayout frameLayout) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.1f, 1.0f, 1.1f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(500L);
        scaleAnimation.setRepeatCount(-1);
        scaleAnimation.setRepeatMode(2);
        scaleAnimation.setFillAfter(true);
        frameLayout.startAnimation(scaleAnimation);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.ui.guide.AnnualMemoryGuideFragment$initObserver$2", f = "AnnualMemoryGuideFragment.kt", i = {}, l = {563}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.ui.guide.AnnualMemoryGuideFragment$initObserver$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnnualMemoryGuideFragment.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long jLongValue;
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
                long jLJIIJ = (AnnualMemoryAggregateConfig.LIZ().LJIIJ() * 1000) + 300;
                this.label = 1;
                if (DelayKt.delay(jLJIIJ, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C0LCR.LIZ.getClass();
            C0LCR c0lcrLIZ = C1387660m6b.LIZ();
            AnnualMemoryDataUtil annualMemoryDataUtil = AnnualMemoryDataUtil.LIZ;
            boolean zLJII = c0lcrLIZ.LJII(AnnualMemoryDataUtil.LIZ().LJI);
            Long lLJ = C1387660m6b.LIZ().LJ(AnnualMemoryDataUtil.LIZ().LJI);
            C761090Tma c761090Tma = C761090Tma.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[overTime] isAlbumValid:");
            sb.append(zLJII);
            sb.append(" available asset count: ");
            sb.append(lLJ);
            c761090Tma.LJIIJ(StringBuilderCache.release(sb));
            Job job = AnnualMemoryGuideFragment.this.progressObserver;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            AnnualMemoryDataUtil.LJIIIZ = true;
            AnnualMemoryDataUtil.LJIIIIZZ = System.currentTimeMillis() - AnnualMemoryGuideFragment.this.startAggregateTime;
            long jCurrentTimeMillis = System.currentTimeMillis() - AnnualMemoryGuideFragment.this.startAggregateTime;
            if (lLJ != null) {
                jLongValue = lLJ.longValue();
            } else {
                jLongValue = -1;
            }
            MemoriesPlayerMob.LIZIZ(jCurrentTimeMillis, jLongValue, "aggregate_time_out", AnnualMemoryDataUtil.LIZ().LJI, AFLambdaS365S0000000_12.get$arr$(BuildConfig.VERSION_CODE));
            if (!zLJII && (lLJ == null || lLJ.longValue() <= 0)) {
                AnnualMemoryGuideFragment.this.showNoDataState();
            } else {
                Function1<DialogFragment, Unit> onAggregateFinished = AnnualMemoryGuideFragment.this.getOnAggregateFinished();
                if (onAggregateFinished != null) {
                    onAggregateFinished.invoke(AnnualMemoryGuideFragment.this);
                }
            }
            return Unit.INSTANCE;
        }
    }

    private final void initView(View view) {
        FrameLayout frameLayout;
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn);
        ViewGroup viewGroup = null;
        if (smartImageView != null) {
            C1068940doX.LIZ(smartImageView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS40S0100000_2(this, 3127));
        } else {
            smartImageView = null;
        }
        this.backBtn = smartImageView;
        FrameLayout frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ixi);
        if (frameLayout2 != null) {
            ViewCompat.setAccessibilityDelegate(frameLayout2, new AccessibilityDelegateCompat() { // from class: X.0m6G
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    CharSequence text;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    Button button = this.a.confirmBtn;
                    if (button != null) {
                        text = button.getText();
                    } else {
                        text = null;
                    }
                    info.setText(text);
                    info.setClassName(Button.class.getName());
                }
            });
            C1362860lSb.LJ(0.75f, frameLayout2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new AnnualMemoryGuideFragment$initView$2$2(this));
            int screenWidth = (int) (UIUtils.getScreenWidth(frameLayout2.getContext()) * 0.08d);
            frameLayout2.setPadding(screenWidth, frameLayout2.getPaddingTop(), screenWidth, frameLayout2.getPaddingBottom());
        } else {
            frameLayout2 = null;
        }
        this.confirmContainer = frameLayout2;
        Button button = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ckt);
        if (button != null) {
            String strLJ = AnnualMemoryAggregateConfig.LIZ().LJ();
            if (strLJ != null && strLJ.length() != 0) {
                button.setText(strLJ);
            }
            button.setClickable(false);
            button.setEnabled(false);
        } else {
            button = null;
        }
        this.confirmBtn = button;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1ot_res_0x7f0ab416);
        if (textView != null) {
            String strLIZJ = AnnualMemoryAggregateConfig.LIZ().LIZJ();
            if (strLIZJ == null || strLIZJ.length() == 0) {
                strLIZJ = getString(R.string.__res_0x7f110614);
            }
            textView.setText(strLIZJ);
            makeLinks(textView, strLIZJ, TuplesKt.to(Integer.valueOf(strLIZJ.length() - 4), Integer.valueOf(strLIZJ.length())), "#FFCB11");
        } else {
            textView = null;
        }
        this.authorityHintTv = textView;
        final TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1or_res_0x7f0ab414);
        if (textView2 != null) {
            DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
            Context context = textView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            duxFontHelper.getFont(context, "DouyinSansBold.otf", new DuxFontHelper.Callback() { // from class: com.ss.android.ugc.aweme.memories.ui.guide.AnnualMemoryGuideFragment$initView$5$1
                @Override // com.bytedance.dux.font.DuxFontHelper.Callback
                public final void onFailed(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // com.bytedance.dux.font.DuxFontHelper.Callback
                public final void onSuccess(Typeface result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS554S0200000_29(textView2, result, 44));
                }
            }, "dux_typeface", 6000L);
        } else {
            textView2 = null;
        }
        this.aggregatingProgressTv = textView2;
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1os_res_0x7f0ab415);
        if (textView3 != null) {
            String strLIZ = AnnualMemoryAggregateConfig.LIZ().LIZ();
            if (strLIZ != null && strLIZ.length() != 0) {
                textView3.setText(strLIZ);
            }
        } else {
            textView3 = null;
        }
        this.aggregatingTv = textView3;
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.doy);
        if (viewGroup2 != null) {
            C679090Qdc.LIZIZ(viewGroup2);
            viewGroup = viewGroup2;
        }
        this.errorContainer = viewGroup;
        this.errorTitleTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wgs);
        this.errorSubtitleTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wll);
        this.overlayView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.std);
        int i = this.initState;
        if (i != -2) {
            if (i != -1) {
                if (i != 1) {
                    Button button2 = this.confirmBtn;
                    if (button2 != null) {
                        C679090Qdc.LIZLLL(button2);
                    }
                    if (Intrinsics.areEqual(AnnualMemoryAggregateConfig.LIZ().LJII(), Boolean.TRUE) && (frameLayout = this.confirmContainer) != null) {
                        startInfiniteAnimation(frameLayout);
                    }
                    TextView textView4 = this.authorityHintTv;
                    if (textView4 != null) {
                        String strLIZJ2 = AnnualMemoryAggregateConfig.LIZ().LIZJ();
                        if (strLIZJ2 == null || strLIZJ2.length() == 0) {
                            strLIZJ2 = getString(R.string.__res_0x7f110614);
                        }
                        textView4.setText(strLIZJ2);
                        Intrinsics.checkNotNull(strLIZJ2);
                        makeLinks(textView4, strLIZJ2, TuplesKt.to(Integer.valueOf(strLIZJ2.length() - 4), Integer.valueOf(strLIZJ2.length())), "#FFCB11");
                        C679090Qdc.LIZLLL(textView4);
                    }
                    TextView textView5 = this.aggregatingTv;
                    if (textView5 != null) {
                        C679090Qdc.LIZIZ(textView5);
                    }
                    TextView textView6 = this.aggregatingProgressTv;
                    if (textView6 != null) {
                        C679090Qdc.LIZIZ(textView6);
                    }
                    ViewGroup viewGroup3 = this.errorContainer;
                    if (viewGroup3 != null) {
                        C679090Qdc.LIZIZ(viewGroup3);
                    }
                    SmartImageView smartImageView2 = this.backBtn;
                    if (smartImageView2 != null) {
                        C679090Qdc.LIZLLL(smartImageView2);
                        return;
                    }
                    return;
                }
                showAggregatingPage();
                return;
            }
            showNoDataState();
            return;
        }
        showErrorState();
    }

    private final void showAllowingStateLoss(FragmentManager fragmentManager, String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (fragmentManager.isStateSaved()) {
            showAllowingStateLossUseReflect(fragmentManager, str);
        } else {
            super.show(fragmentManager, str);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        showAllowingStateLoss(manager, str);
    }

    private final void setFieldUseReflect(String str, Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = DialogFragment.class.getDeclaredField(str);
            Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
            declaredField.setAccessible(true);
            declaredField.set(this, obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ui.gu.ann58", "sefieuseref1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void showAllowingStateLossUseReflect(FragmentManager fragmentManager, String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        setFieldUseReflect("mDismissed", Boolean.FALSE);
        setFieldUseReflect("mShownByMe", Boolean.TRUE);
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        AppCompatDialog appCompatDialog;
        String strValueOf;
        BizDataSchemaCompat bizDataSchemaCompat;
        Function1<DialogFragment, Unit> function1;
        FragmentActivity activity;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        Function0<Unit> function0 = null;
        if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null) {
            View viewFindViewById = appCompatDialog.findViewById(R.id.ehu);
            boolean z = true;
            if (viewFindViewById != null) {
                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                bottomSheetBehaviorFrom.setState(3);
                bottomSheetBehaviorFrom.setSkipCollapsed(true);
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                    CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
                    layoutParams2.setBehavior(null);
                    ((ViewGroup.MarginLayoutParams) layoutParams2).height = -1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
                }
            }
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.initState = arguments.getInt("init_state", 0);
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                z = arguments2.getBoolean("show_red_packet", true);
            }
            this.showRedPacket = z;
            Bundle arguments3 = getArguments();
            if (arguments3 == null || (strValueOf = arguments3.getString(UserBox.TYPE, String.valueOf(System.currentTimeMillis()))) == null) {
                strValueOf = String.valueOf(System.currentTimeMillis());
            }
            this.id = strValueOf;
            Bundle arguments4 = getArguments();
            if (arguments4 != null) {
                bizDataSchemaCompat = (BizDataSchemaCompat) arguments4.getParcelable("biz_data");
            } else {
                bizDataSchemaCompat = null;
            }
            this.bizData = bizDataSchemaCompat;
            LruCache<String, C0LCQ> lruCache = cache;
            C0LCQ c0lcq = lruCache.get(this.id);
            Function1<? super DialogFragment, Unit> function12 = this.onAggregateFinished;
            if (function12 != null) {
                if (this.onCancel != null) {
                    String str = this.id;
                    Intrinsics.checkNotNull(function12);
                    Function0<Unit> function02 = this.onCancel;
                    Intrinsics.checkNotNull(function02);
                    lruCache.put(str, new C0LCQ(function12, function02));
                }
                activity = getActivity();
                if (activity != null && (lifecycle = activity.getLifecycle()) != null) {
                    lifecycle.addObserver(new LifecycleEventObserver() { // from class: X.0m6H
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                            Intrinsics.checkNotNullParameter(source, "source");
                            Intrinsics.checkNotNullParameter(event, "event");
                            if (event == Lifecycle.Event.ON_DESTROY) {
                                AnnualMemoryGuideFragment.cache.remove(this.a.id);
                            }
                        }
                    });
                }
                initView(view);
                C761090Tma c761090Tma = C761090Tma.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onViewCreated cur state:");
                sb.append(this.initState);
                c761090Tma.LJIIJJI("AnnualMemoryGuideFragment", StringBuilderCache.release(sb));
            }
            if (c0lcq != null) {
                function1 = c0lcq.LIZ;
            } else {
                function1 = null;
            }
            this.onAggregateFinished = function1;
            if (this.onCancel == null) {
                if (c0lcq != null) {
                    function0 = c0lcq.LIZIZ;
                }
                this.onCancel = function0;
            }
            activity = getActivity();
            if (activity != null) {
                lifecycle.addObserver(new LifecycleEventObserver() { // from class: X.0m6H
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            AnnualMemoryGuideFragment.cache.remove(this.a.id);
                        }
                    }
                });
            }
            initView(view);
            C761090Tma c761090Tma2 = C761090Tma.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onViewCreated cur state:");
            sb2.append(this.initState);
            c761090Tma2.LJIIJJI("AnnualMemoryGuideFragment", StringBuilderCache.release(sb2));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1eee, viewGroup, false);
    }

    /* loaded from: classes5.dex */
    public static final class Companion {
        public static Object LIZ(FragmentActivity fragmentActivity, BizDataSchemaCompat bizDataSchemaCompat, Continuation continuation) {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
            cancellableContinuationImpl.initCancellability();
            Boolean targetSceneUserLocalMemoryAuthority = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().localMemoryHelper().getTargetSceneUserLocalMemoryAuthority("AnnualMemoryGuideFragment");
            C761090Tma c761090Tma = C761090Tma.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[ensureDataCanShow] preAuthority:");
            sb.append(targetSceneUserLocalMemoryAuthority);
            c761090Tma.LJIIJJI("AnnualMemoryGuideFragment", StringBuilderCache.release(sb));
            C0LCR.LIZ.getClass();
            C1387660m6b.LIZ().LIZIZ(fragmentActivity);
            c761090Tma.LJIIJJI("AnnualMemoryGuideFragment", "[ensureDataCanShow] show with default state");
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), null, new AnnualMemoryGuideFragment$Companion$ensureCanShow$2$1(fragmentActivity, bizDataSchemaCompat, cancellableContinuationImpl, null), 2, null);
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return result;
        }

        public static void LIZIZ(FragmentActivity activity, int i, BizDataSchemaCompat bizDataSchemaCompat, Function1 onAggregated, Function0 onCanceled) {
            boolean zBooleanValue;
            YuandanBizData yuanDanConfig;
            Boolean displayRedPacket;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(onAggregated, "onAggregated");
            Intrinsics.checkNotNullParameter(onCanceled, "onCanceled");
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            AnnualMemoryGuideFragment annualMemoryGuideFragment = new AnnualMemoryGuideFragment();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            annualMemoryGuideFragment.setOnAggregateFinished(onAggregated);
            Bundle bundle = new Bundle();
            bundle.putInt("init_state", i);
            if (bizDataSchemaCompat != null && (yuanDanConfig = bizDataSchemaCompat.getYuanDanConfig()) != null && (displayRedPacket = yuanDanConfig.getDisplayRedPacket()) != null) {
                zBooleanValue = displayRedPacket.booleanValue();
            } else {
                zBooleanValue = false;
            }
            bundle.putBoolean("show_red_packet", zBooleanValue);
            bundle.putString(UserBox.TYPE, string);
            bundle.putParcelable("biz_data", bizDataSchemaCompat);
            annualMemoryGuideFragment.setArguments(bundle);
            annualMemoryGuideFragment.setOnCancel(onCanceled);
            annualMemoryGuideFragment.show(supportFragmentManager, "AnnualMemoryGuideFragment");
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.CharSequence, java.lang.String] */
    private final void makeLinks(final TextView textView, String str, Pair<Integer, Integer> pair, final String str2) {
        SpannableString spannableString = new SpannableString(str);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? LIZIZ = AnnualMemoryAggregateConfig.LIZ().LIZIZ();
        objectRef.element = LIZIZ;
        if (LIZIZ == 0 || StringsKt__StringsKt.isBlank(LIZIZ)) {
            objectRef.element = "https://api.amemv.com/magic/eco/runtime/release/6555c05f79a3f505e16cfc29?should_full_screen=1&hide_nav_bar=1&auto_play_bgm=1&container_bg_color=%23fcfcfc&loading_bg_color=%23fcfcfc&loading_duration=1000&awe_falcon=sh&_pia_=1&appType=douyin&magic_page_no=1";
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0537
            @Override // android.text.style.ClickableSpan
            public final void onClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                SmartRouter.buildRoute(textView.getContext(), objectRef.element).open();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                textPaint.setUnderlineText(true);
                String str3 = str2;
                if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                    textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
                }
            }
        }, pair.getFirst().intValue(), pair.getSecond().intValue(), 33);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableString, TextView.BufferType.SPANNABLE);
    }
}
