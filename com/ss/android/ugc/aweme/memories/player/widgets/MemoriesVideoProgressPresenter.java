package com.ss.android.ugc.aweme.memories.player.widgets;

import X.AbstractC677700QbN;
import X.C0QY6;
import X.C1397050mLk;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.memories.player.model.MemoriesFeedParams;
import com.ss.android.ugc.aweme.memories.player.widgets.MemoriesVideoProgressPresenter;
import com.ss.android.ugc.aweme.memories.player.widgets.MemoriesVideoProgressPresenter$onProgressChanged$1;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes24.dex */
public final class MemoriesVideoProgressPresenter extends DetailFeedQPresenter<MemoriesFeedParams> {
    public final Function1<QModel, Unit> a;
    public final Function0<Unit> b;
    public CoroutineScope c;
    public ToolsCustomizedUISeekBar d;
    public TextView e;
    public TextView f;
    public RelativeLayout g;
    public RelativeLayout h;
    public long i;
    public float j;
    public float k;
    public ValueAnimator l;

    /* renamed from: m, reason: collision with root package name */
    public int f11232m;
    public final float n;
    public boolean o;
    public float p;
    public final FeedPlayerContext q;
    public final MutableSharedFlow<Float> r;
    public final SharedFlow<Float> s;

    /* renamed from: t, reason: collision with root package name */
    public long f11233t;
    public final C1397050mLk u;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.b.invoke();
        CoroutineScope coroutineScope = this.c;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        this.c = null;
        this.q.removeObserverForever(this.u);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.player.widgets.MemoriesVideoProgressPresenter$onBind$1", f = "MemoriesVideoProgressModule.kt", i = {}, l = {204}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.player.widgets.MemoriesVideoProgressPresenter$onBind$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MemoriesVideoProgressPresenter.this.new AnonymousClass1(continuation);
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
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                final MemoriesVideoProgressPresenter memoriesVideoProgressPresenter = MemoriesVideoProgressPresenter.this;
                SharedFlow<Float> sharedFlow = memoriesVideoProgressPresenter.s;
                FlowCollector<? super Float> flowCollector = new FlowCollector() { // from class: X.0EYU
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        memoriesVideoProgressPresenter.q.LJJIIZ(((Number) obj2).floatValue());
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (sharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void T(boolean z) {
        Aweme aweme;
        if (z) {
            V(ToolsSeekBarState.Action.DRAG);
            RelativeLayout relativeLayout = this.h;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            this.q.LJJIII();
            return;
        }
        V(ToolsSeekBarState.Action.RELEASE);
        RelativeLayout relativeLayout2 = this.h;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        FeedPlayerContext feedPlayerContext = this.q;
        IFeedViewHolder currentViewHolderP = getFeedContext().getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            aweme = currentViewHolderP.getAweme();
        } else {
            aweme = null;
        }
        feedPlayerContext.LJJIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        CoroutineScope coroutineScopeMainScope = CoroutineScopeKt.MainScope();
        this.c = coroutineScopeMainScope;
        if (coroutineScopeMainScope != null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScopeMainScope, null, null, new AnonymousClass1(null), 3, null);
        }
        this.a.invoke(qModel);
        this.q.observerForever(this.u);
    }

    public final void V(ToolsSeekBarState.Action action) {
        RelativeLayout relativeLayout;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(action, "action");
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.d;
        if (toolsCustomizedUISeekBar != null) {
            toolsCustomizedUISeekBar.LIZLLL(action);
        }
        if (action == ToolsSeekBarState.Action.DRAG) {
            RelativeLayout relativeLayout2 = this.g;
            if (relativeLayout2 != null && (layoutParams2 = relativeLayout2.getLayoutParams()) != null) {
                layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 148, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                return;
            }
            return;
        }
        if (action != ToolsSeekBarState.Action.RESUME || (relativeLayout = this.g) == null || (layoutParams = relativeLayout.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) {
        final FragmentActivity fragmentActivity;
        final ToolsCustomizedUISeekBar toolsCustomizedUISeekBar;
        this.d = (ToolsCustomizedUISeekBar) getQuery().find(R.id.progress_bar).viewNullable();
        this.e = (TextView) getQuery().find(R.id.d8r).viewNullable();
        this.h = (RelativeLayout) getQuery().find(R.id._0i9_res_0x7f0aacd9).viewNullable();
        this.f = (TextView) getQuery().find(R.id._03a_res_0x7f0ab016).viewNullable();
        this.g = (RelativeLayout) getQuery().find(R.id.u2p).viewNullable();
        Activity activityP = getFeedContext().getActivityP();
        if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null && (toolsCustomizedUISeekBar = this.d) != null) {
            toolsCustomizedUISeekBar.setExpandBounding(new Rect(0, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            View viewFindViewById = fragmentActivity.findViewById(R.id.root_layout);
            if (viewFindViewById != null) {
                viewFindViewById.setTouchDelegate(new TouchDelegate(fragmentActivity, toolsCustomizedUISeekBar) { // from class: X.0lji
                    public final ToolsCustomizedUISeekBar LIZ;
                    public boolean LIZIZ;
                    public boolean LIZJ;

                    @Override // android.view.TouchDelegate
                    public final boolean onTouchEvent(MotionEvent event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (!Float.isNaN(event.getX()) && !Float.isNaN(event.getY())) {
                            int rawX = (int) event.getRawX();
                            int rawY = (int) event.getRawY();
                            int actionMasked = event.getActionMasked();
                            if (actionMasked != 0) {
                                if (actionMasked != 1) {
                                    if (actionMasked != 2) {
                                        if (actionMasked != 3) {
                                            return false;
                                        }
                                        if (this.LIZIZ) {
                                            this.LIZ.LIZ(LiveAudienceAvatarConfig.DEFAULT, event);
                                        }
                                        boolean z = this.LIZJ;
                                        this.LIZJ = false;
                                        this.LIZIZ = false;
                                        return z;
                                    }
                                    if (this.LIZIZ) {
                                        this.LIZJ = this.LIZ.LIZ(LiveAudienceAvatarConfig.DEFAULT, event);
                                    }
                                    return this.LIZJ;
                                }
                                if (this.LIZIZ) {
                                    this.LIZ.LIZ(LiveAudienceAvatarConfig.DEFAULT, event);
                                }
                                boolean z2 = this.LIZJ;
                                this.LIZIZ = false;
                                this.LIZJ = false;
                                return z2;
                            }
                            this.LIZIZ = this.LIZ.getDelegateBound().contains(rawX, rawY);
                            event.getX();
                            event.getY();
                            if (this.LIZIZ) {
                                this.LIZ.LIZ(LiveAudienceAvatarConfig.DEFAULT, event);
                            }
                        }
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(toolsCustomizedUISeekBar.getDelegateBound(), toolsCustomizedUISeekBar);
                        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
                        Intrinsics.checkNotNullParameter(toolsCustomizedUISeekBar, "seekBar");
                        this.LIZ = toolsCustomizedUISeekBar;
                    }
                });
            }
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar2 = this.d;
        if (toolsCustomizedUISeekBar2 != null) {
            toolsCustomizedUISeekBar2.setOnSeekBarChangeListener(new AbstractC677700QbN() { // from class: X.0m5c
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                }

                @Override // X.AbstractC677700QbN
                public final void LIZ(float f) {
                    MemoriesVideoProgressPresenter memoriesVideoProgressPresenter = this.a;
                    memoriesVideoProgressPresenter.p = f;
                    memoriesVideoProgressPresenter.U(f * 100, true);
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar) {
                    this.a.T(true);
                    this.a.o = true;
                    EventBusWrapper.post(new C0USA(true));
                    ValueAnimator valueAnimator = this.a.l;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }

                @Override // X.AbstractC677700QbN
                public final void LIZIZ(SeekBar seekBar, boolean z) {
                    this.a.o = false;
                    if (seekBar != null) {
                        seekBar.getProgress();
                        MemoriesVideoProgressPresenter memoriesVideoProgressPresenter = this.a;
                        float f = memoriesVideoProgressPresenter.p * 100.0f;
                        CoroutineScope coroutineScope = memoriesVideoProgressPresenter.c;
                        if (coroutineScope != null) {
                            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new MemoriesVideoProgressPresenter$onProgressChanged$1(memoriesVideoProgressPresenter, f, null), 3, null);
                        }
                    }
                    this.a.T(false);
                    EventBusWrapper.post(new C0USA(false));
                }
            });
        }
    }

    public final void U(float f, boolean z) {
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar;
        int i = (int) ((f * this.f11233t) / 100);
        if (!z && (toolsCustomizedUISeekBar = this.d) != null) {
            toolsCustomizedUISeekBar.setProgress(i);
        }
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(C0QY6.LIZ(i));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0mLk] */
    public MemoriesVideoProgressPresenter(Function1<? super QModel, Unit> onBindCallback, Function0<Unit> onUnbindCallback, IDetailFeedContext<MemoriesFeedParams> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(onBindCallback, "onBindCallback");
        Intrinsics.checkNotNullParameter(onUnbindCallback, "onUnbindCallback");
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = onBindCallback;
        this.b = onUnbindCallback;
        this.n = TypedValue.applyDimension(1, (float) 0.7d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.q = getFeedContext().feedPlayerContext();
        MutableSharedFlow<Float> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 2, BufferOverflow.DROP_OLDEST, 1, null);
        this.r = mutableSharedFlowMutableSharedFlow$default;
        this.s = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        this.u = new FeedPlayListener() { // from class: X.0mLk
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayListener.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nm(FeedPlayCompletedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam param) {
                long j;
                int i;
                Intrinsics.checkNotNullParameter(param, "param");
                MemoriesVideoProgressPresenter memoriesVideoProgressPresenter = this.a;
                PlayerEvent playerEventLJI = param.LJI();
                if (playerEventLJI != null) {
                    j = playerEventLJI.LIZJ;
                } else {
                    j = 0;
                }
                memoriesVideoProgressPresenter.f11233t = j;
                ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.a.d;
                int i2 = 0;
                if (toolsCustomizedUISeekBar != null) {
                    PlayerEvent playerEventLJI2 = param.LJI();
                    if (playerEventLJI2 != null) {
                        i = (int) playerEventLJI2.LIZJ;
                    } else {
                        i = 0;
                    }
                    toolsCustomizedUISeekBar.setMax(i);
                }
                TextView textView = this.a.f;
                if (textView != null) {
                    PlayerEvent playerEventLJI3 = param.LJI();
                    if (playerEventLJI3 != null) {
                        i2 = (int) playerEventLJI3.LIZJ;
                    }
                    textView.setText(C0QY6.LIZ(i2));
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam param) {
                float f;
                final float f2;
                int i;
                Intrinsics.checkNotNullParameter(param, "param");
                final MemoriesVideoProgressPresenter memoriesVideoProgressPresenter = this.a;
                if (memoriesVideoProgressPresenter.o) {
                    memoriesVideoProgressPresenter.U(param.LJFF() / 100, false);
                    return;
                }
                float f3 = 100;
                float fLJFF = param.LJFF() / f3;
                memoriesVideoProgressPresenter.getClass();
                float f4 = fLJFF * f3;
                if (f4 > 100.0f) {
                    f = 100.0f;
                } else {
                    f = f4;
                }
                long j = memoriesVideoProgressPresenter.f11233t;
                long jCurrentTimeMillis = System.currentTimeMillis() - memoriesVideoProgressPresenter.i;
                if (jCurrentTimeMillis > 500) {
                    jCurrentTimeMillis = 300;
                }
                boolean z = true;
                if (j < 30000 && 1 <= (i = (int) (((100.0f - f4) / f3) * j)) && i < 300) {
                    jCurrentTimeMillis = i + 300;
                    f = 100.0f;
                }
                Pair pair = new Pair(Float.valueOf(f), Long.valueOf(jCurrentTimeMillis));
                final float fFloatValue = ((Number) pair.getFirst()).floatValue();
                float f5 = memoriesVideoProgressPresenter.j;
                if (fFloatValue >= f5) {
                    f2 = fFloatValue - f5;
                } else {
                    f2 = (100.0f - f5) + fFloatValue;
                }
                if (memoriesVideoProgressPresenter.k <= 0.0f) {
                    if (memoriesVideoProgressPresenter.f11232m <= 0) {
                        memoriesVideoProgressPresenter.f11232m = DuxUnitExtensionKt.LIZJ(C765500Tth.LIZIZ());
                    }
                    memoriesVideoProgressPresenter.k = (memoriesVideoProgressPresenter.n * 100.0f) / memoriesVideoProgressPresenter.f11232m;
                }
                if (f2 >= memoriesVideoProgressPresenter.k / 2) {
                    memoriesVideoProgressPresenter.i = System.currentTimeMillis();
                    if (((Number) pair.getSecond()).longValue() < 50) {
                        z = false;
                    }
                    if (f2 > 20.0f || f2 < memoriesVideoProgressPresenter.k * 1.5d) {
                        z = false;
                    }
                    ValueAnimator valueAnimator = memoriesVideoProgressPresenter.l;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    memoriesVideoProgressPresenter.l = null;
                    if (z) {
                        memoriesVideoProgressPresenter.U(memoriesVideoProgressPresenter.j, false);
                        final Ref.FloatRef floatRef = new Ref.FloatRef();
                        floatRef.element = memoriesVideoProgressPresenter.j;
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        valueAnimatorOfFloat.setDuration(((Number) pair.getSecond()).longValue());
                        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0m5d
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                Object animatedValue = it.getAnimatedValue();
                                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                float fFloatValue2 = ((Float) animatedValue).floatValue();
                                float f6 = fFloatValue - (f2 * fFloatValue2);
                                if (f6 < 0.0f) {
                                    f6 += 100.0f;
                                }
                                if (fFloatValue2 >= 0.08f) {
                                    float f7 = f6 - floatRef.element;
                                    if (f7 < memoriesVideoProgressPresenter.k && f7 >= 0.0f) {
                                        return;
                                    }
                                }
                                memoriesVideoProgressPresenter.U(f6, false);
                                floatRef.element = f6;
                            }
                        });
                        memoriesVideoProgressPresenter.l = valueAnimatorOfFloat;
                        valueAnimatorOfFloat.start();
                    } else {
                        memoriesVideoProgressPresenter.U(fFloatValue, false);
                    }
                    memoriesVideoProgressPresenter.j = fFloatValue;
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam param, String str) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }
}
