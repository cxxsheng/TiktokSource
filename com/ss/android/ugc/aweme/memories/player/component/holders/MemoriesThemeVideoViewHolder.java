package com.ss.android.ugc.aweme.memories.player.component.holders;

import X.C1373670lk2;
import X.C1387360m67;
import X.C1387700m6f;
import X.C414940G8r;
import X.C530420KkP;
import X.InterfaceC1387400m6B;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.collection.RenamedLruCache;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.ForwardFeedReversionVideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.memories.player.component.holders.MemoriesThemeVideoViewHolder;
import com.ss.android.ugc.aweme.memories.player.model.MemoriesFeedParams;
import com.ss.android.ugc.aweme.memories.player.widgets.MemoriesRootModule;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideoConfig;
import com.ss.android.ugc.aweme.memories.utils.MemoUtils;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class MemoriesThemeVideoViewHolder extends ForwardFeedReversionVideoViewHolder {
    public static final Lazy<RenamedLruCache<MemoriesThemeVideoServerInfo, Bitmap>> t4 = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(396));
    public final HashSet<Function1<Float, Unit>> n4;
    public final HashSet<InterfaceC1387400m6B> o4;
    public int p4;
    public QUIManager q4;
    public Float r4;
    public Job s4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIJIL() {
        super.LJJIJIL();
        LJLJL();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIZ() {
        super.LJJIZ();
        LJLJL();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final List<QUIModule> getDynamicModules() {
        return super.getDynamicModules();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.ForwardFeedReversionVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void bindView() {
        super.bindView();
        QUIManager qUIManager = this.q4;
        if (qUIManager != null) {
            qUIManager.bind(MemoriesRootModule.class, this.H2);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJLIL() throws JSONException {
        String strLIZ;
        VideoUrlModel playAddr;
        super.LJLIL();
        QUIManager qUIManager = this.q4;
        if (qUIManager != null) {
            qUIManager.unbind(MemoriesRootModule.class);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MemoriesThemeVideoHolder] unBindUIManager aweme: ");
        Video video = this.mAweme.getVideo();
        if (video != null && (playAddr = video.getPlayAddr()) != null) {
            strLIZ = C414940G8r.LIZ(playAddr);
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        C1387700m6f.LIZJ(StringBuilderCache.release(sb));
    }

    public final CoroutineScope LJLJJLL() {
        LifecycleCoroutineScope lifecycleScope;
        Context contextP = this.H1.LIZLLL.getContextP();
        if (contextP == null) {
            contextP = this.H1.LIZ.getContext();
        }
        Intrinsics.checkNotNull(contextP);
        LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(contextP);
        if (lifecycleOwner != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
            return lifecycleScope;
        }
        return GlobalScope.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.ForwardFeedReversionVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() {
        String strLIZ;
        VideoUrlModel playAddr;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MemoriesThemeVideoHolder] unBind aweme: ");
        Video video = this.mAweme.getVideo();
        if (video != null && (playAddr = video.getPlayAddr()) != null) {
            strLIZ = C414940G8r.LIZ(playAddr);
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        C1387700m6f.LIZJ(StringBuilderCache.release(sb));
        super.unBind();
        this.r4 = null;
        Job job = this.s4;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.s4 = null;
    }

    public final void LJLJL() {
        if (this.q4 == null) {
            this.q4 = new QUIManager();
        }
        QUIManager qUIManager = this.q4;
        if (qUIManager != null) {
            FrameLayout mRootView = this.C;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            MemoriesRootModule memoriesRootModule = new MemoriesRootModule(mRootView, new C1387360m67(new ALambdaS860S0100000_29(this, 540), new ALambdaS885S0100000_1(this, 214), new ALambdaS885S0100000_1(this, 215), new ALambdaS913S0100000_29(this, 443), new ALambdaS913S0100000_29(this, 444)));
            Context mContext = this.I;
            Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
            qUIManager.init(memoriesRootModule, mContext);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.FullFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        String strLIZ;
        VideoUrlModel playAddr;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MemoriesThemeVideoHolder] onViewHolderUnselected aweme: ");
        Video video = this.mAweme.getVideo();
        if (video != null && (playAddr = video.getPlayAddr()) != null) {
            strLIZ = C414940G8r.LIZ(playAddr);
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        C1387700m6f.LIZJ(StringBuilderCache.release(sb));
        super.onViewHolderUnSelected();
        Iterator<InterfaceC1387400m6B> it = this.o4.iterator();
        while (it.hasNext()) {
            it.next().onViewHolderUnSelected();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesThemeVideoViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.n4 = new HashSet<>();
        this.o4 = new HashSet<>();
        this.p4 = -1;
    }

    public final void LJLJLJ(final float f) {
        Runnable runnable = new Runnable() { // from class: X.03S8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float fFloatValue;
                MemoriesThemeVideoViewHolder memoriesThemeVideoViewHolder = this.a;
                float f2 = f;
                Float f3 = memoriesThemeVideoViewHolder.r4;
                if (f3 != null) {
                    fFloatValue = f3.floatValue();
                } else {
                    fFloatValue = f2;
                }
                memoriesThemeVideoViewHolder.r4 = Float.valueOf(Math.max(f2, fFloatValue));
                HashSet<Function1<Float, Unit>> hashSet = this.a.n4;
                float f4 = f;
                Iterator<Function1<Float, Unit>> it = hashSet.iterator();
                while (it.hasNext()) {
                    it.next().invoke(Float.valueOf(f4));
                }
            }
        };
        if (C530420KkP.LIZ()) {
            runnable.run();
        } else {
            C530420KkP.LIZIZ(runnable);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.player.component.holders.MemoriesThemeVideoViewHolder$onViewHolderSelected$2", f = "MemoriesThemeVideoViewHolder.kt", i = {0, 1}, l = {208, 212}, m = "invokeSuspend", n = {"aweme", "aweme"}, s = {"L$0", "L$0"})
    /* renamed from: com.ss.android.ugc.aweme.memories.player.component.holders.MemoriesThemeVideoViewHolder$onViewHolderSelected$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2432352 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public Object L$0;
        public int label;

        public C2432352(Continuation<? super C2432352> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MemoriesThemeVideoViewHolder.this.new C2432352(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.player.component.holders.MemoriesThemeVideoViewHolder$onViewHolderSelected$2$1", f = "MemoriesThemeVideoViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.memories.player.component.holders.MemoriesThemeVideoViewHolder$onViewHolderSelected$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ LocalThemeVideoMemoryAweme $aweme;
            public final /* synthetic */ int $awemePosition;
            public int label;
            public final /* synthetic */ MemoriesThemeVideoViewHolder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(int i, MemoriesThemeVideoViewHolder memoriesThemeVideoViewHolder, LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$awemePosition = i;
                this.this$0 = memoriesThemeVideoViewHolder;
                this.$aweme = localThemeVideoMemoryAweme;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$awemePosition, this.this$0, this.$aweme, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IFeedViewHolder currentViewHolder;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.$awemePosition >= 0) {
                        this.this$0.H1.LIZLLL.feedDataContext().LJIILJJIL("tools", this.$aweme, this.$awemePosition);
                    }
                    this.this$0.LJJLJ();
                    this.this$0.LJLJLJ(1.0f);
                    IFeedViewHolder currentViewHolderP = this.this$0.H1.LIZLLL.getCurrentViewHolderP();
                    if (currentViewHolderP != null) {
                        currentViewHolder = currentViewHolderP.getCurrentViewHolder();
                    } else {
                        currentViewHolder = null;
                    }
                    if (Intrinsics.areEqual(currentViewHolder, this.this$0)) {
                        this.this$0.H1.LIZLLL.feedPlayerContext().LJJIJL(this.$aweme, false, this.this$0);
                    }
                    View coverView = this.this$0.getCoverView();
                    if (coverView == null) {
                        return null;
                    }
                    this.this$0.LJLJI(this.$aweme, coverView);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme;
            FeedParam feedParamP;
            MemoriesFeedParams memoriesFeedParams;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            LaunchConfig launchConfig = null;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        localThemeVideoMemoryAweme = (LocalThemeVideoMemoryAweme) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        feedParamP = MemoriesThemeVideoViewHolder.this.H1.LIZLLL.getFeedParamP();
                        if ((feedParamP instanceof MemoriesFeedParams) && (memoriesFeedParams = (MemoriesFeedParams) feedParamP) != null) {
                            launchConfig = memoriesFeedParams.getLaunchConfig();
                        }
                        MemoriesPlayerMob.LJJ(launchConfig, localThemeVideoMemoryAweme);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                localThemeVideoMemoryAweme = (LocalThemeVideoMemoryAweme) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                C1387700m6f.LIZJ("[MemoriesThemeVideoHolder] start to compile video");
                Aweme aweme = MemoriesThemeVideoViewHolder.this.mAweme;
                if ((aweme instanceof LocalThemeVideoMemoryAweme) && (localThemeVideoMemoryAweme = (LocalThemeVideoMemoryAweme) aweme) != null) {
                    IMemoriesThemeVideoService iMemoriesThemeVideoServiceThemeVideoService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().themeVideoService();
                    MemoriesThemeVideoServerInfo serverInfo = localThemeVideoMemoryAweme.getServerInfo();
                    this.L$0 = localThemeVideoMemoryAweme;
                    this.label = 1;
                    obj = iMemoriesThemeVideoServiceThemeVideoService.queryMemoriesThemeVideo(serverInfo, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            LocalData localData = (LocalData) obj;
            if (localData != null) {
                localThemeVideoMemoryAweme.updateCompileResult(localData);
                int i2 = MemoriesThemeVideoViewHolder.this.p4;
                MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(i2, MemoriesThemeVideoViewHolder.this, localThemeVideoMemoryAweme, null);
                this.L$0 = localThemeVideoMemoryAweme;
                this.label = 2;
                if (BuildersKt.withContext(immediate, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                MemoriesThemeVideoViewHolder.this.LJLJLJ(-1.0f);
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f116647, MemoriesThemeVideoViewHolder.this.H1.LIZ.getContext());
            }
            feedParamP = MemoriesThemeVideoViewHolder.this.H1.LIZLLL.getFeedParamP();
            if (feedParamP instanceof MemoriesFeedParams) {
                launchConfig = memoriesFeedParams.getLaunchConfig();
            }
            MemoriesPlayerMob.LJJ(launchConfig, localThemeVideoMemoryAweme);
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.player.component.holders.MemoriesThemeVideoViewHolder$bind$2", f = "MemoriesThemeVideoViewHolder.kt", i = {}, l = {108, 109}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.player.component.holders.MemoriesThemeVideoViewHolder$bind$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Aweme $aweme;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Aweme aweme, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$aweme = aweme;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$aweme, continuation);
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
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            IMemoriesThemeVideoService iMemoriesThemeVideoServiceThemeVideoService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().themeVideoService();
            MemoriesThemeVideoServerInfo serverInfo = ((LocalThemeVideoMemoryAweme) this.$aweme).getServerInfo();
            this.label = 2;
            if (iMemoriesThemeVideoServiceThemeVideoService.prepare(serverInfo, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.player.component.holders.MemoriesThemeVideoViewHolder$onViewHolderSelected$1", f = "MemoriesThemeVideoViewHolder.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.player.component.holders.MemoriesThemeVideoViewHolder$onViewHolderSelected$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MemoriesThemeVideoViewHolder.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                Aweme aweme = MemoriesThemeVideoViewHolder.this.mAweme;
                if ((aweme instanceof LocalThemeVideoMemoryAweme) && (localThemeVideoMemoryAweme = (LocalThemeVideoMemoryAweme) aweme) != null) {
                    MutableSharedFlow<Float> progressFlow = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().themeVideoService().getProgressFlow(localThemeVideoMemoryAweme.getServerInfo());
                    final MemoriesThemeVideoViewHolder memoriesThemeVideoViewHolder = MemoriesThemeVideoViewHolder.this;
                    FlowCollector<? super Float> flowCollector = new FlowCollector() { // from class: X.0KcN
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            float fFloatValue = ((Number) obj2).floatValue();
                            if (fFloatValue >= 1.0f) {
                                fFloatValue = 0.99f;
                            }
                            memoriesThemeVideoViewHolder.LJLJLJ(fFloatValue);
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (progressFlow.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.ForwardFeedReversionVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        String strLIZ;
        VideoUrlModel playAddr;
        super.bind(aweme);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MemoriesThemeVideoHolder] bind aweme: ");
        Video video = this.mAweme.getVideo();
        if (video != null && (playAddr = video.getPlayAddr()) != null) {
            strLIZ = C414940G8r.LIZ(playAddr);
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        C1387700m6f.LIZJ(StringBuilderCache.release(sb));
        if (!(aweme instanceof LocalThemeVideoMemoryAweme)) {
            return;
        }
        LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme = (LocalThemeVideoMemoryAweme) aweme;
        if (localThemeVideoMemoryAweme.getMemoryInfo().getValid()) {
            View coverView = getCoverView();
            if (coverView != null) {
                Object tag = coverView.getTag(R.id.zy2);
                if ((tag instanceof String) && tag != null && Intrinsics.areEqual(tag, localThemeVideoMemoryAweme.getAid())) {
                    C1373670lk2.LJI(coverView);
                    return;
                } else {
                    LJLJI(localThemeVideoMemoryAweme, coverView);
                    return;
                }
            }
            return;
        }
        View coverView2 = getCoverView();
        if (coverView2 != null) {
            coverView2.setVisibility(8);
        }
        if (this.p4 <= 0 || PastMemoryThemeVideoConfig.LIZ().LJII() <= 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LJLJJLL(), MemoUtils.LIZ(), null, new AnonymousClass2(aweme, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.ForwardFeedReversionVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.FullFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        String strLIZ;
        Boolean boolValueOf;
        LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme;
        LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme2;
        VideoUrlModel playAddr;
        super.onViewHolderSelected(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MemoriesThemeVideoHolder] onViewHolderSelected:");
        sb.append(i);
        sb.append(" aweme: ");
        Video video = this.mAweme.getVideo();
        if (video != null && (playAddr = video.getPlayAddr()) != null) {
            strLIZ = C414940G8r.LIZ(playAddr);
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        sb.append(" isValid:");
        Aweme aweme = this.mAweme;
        if ((aweme instanceof LocalThemeVideoMemoryAweme) && (localThemeVideoMemoryAweme2 = (LocalThemeVideoMemoryAweme) aweme) != null) {
            boolValueOf = Boolean.valueOf(localThemeVideoMemoryAweme2.isValid());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C1387700m6f.LIZJ(StringBuilderCache.release(sb));
        Aweme aweme2 = this.mAweme;
        if ((aweme2 instanceof LocalThemeVideoMemoryAweme) && (localThemeVideoMemoryAweme = (LocalThemeVideoMemoryAweme) aweme2) != null && localThemeVideoMemoryAweme.isValid()) {
            return;
        }
        this.s4 = BuildersKt__Builders_commonKt.launch$default(LJLJJLL(), Dispatchers.getMain(), null, new AnonymousClass1(null), 2, null);
        BuildersKt__Builders_commonKt.launch$default(LJLJJLL(), MemoUtils.LIZ(), null, new C2432352(null), 2, null);
        Iterator<InterfaceC1387400m6B> it = this.o4.iterator();
        while (it.hasNext()) {
            it.next().onViewHolderSelected(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.ForwardFeedReversionVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        String strLIZ;
        VideoUrlModel playAddr;
        this.p4 = i;
        super.bind(aweme, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MemoriesThemeVideoHolder] bind aweme position:");
        sb.append(i);
        sb.append(" aweme: ");
        Video video = this.mAweme.getVideo();
        if (video != null && (playAddr = video.getPlayAddr()) != null) {
            strLIZ = C414940G8r.LIZ(playAddr);
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        C1387700m6f.LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJLJI(final LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme, final View view) {
        final Bitmap bitmap = t4.getValue().get(localThemeVideoMemoryAweme.getServerInfo());
        if (bitmap != null && !bitmap.isRecycled()) {
            if ((view instanceof ImageView) && view != null) {
                Runnable runnable = new Runnable() { // from class: X.0m5x
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!bitmap.isRecycled()) {
                            ((ImageView) view).setImageBitmap(bitmap);
                        }
                        if (!this.H1.LIZLLL.feedPlayerContext().LJIJJLI(localThemeVideoMemoryAweme) && !this.H1.LIZLLL.feedPlayerContext().LJIJI(localThemeVideoMemoryAweme)) {
                            C1373670lk2.LJI(view);
                        }
                        view.setTag(R.id.zy2, localThemeVideoMemoryAweme.getAid());
                    }
                };
                runnable.run();
                TimonTransmit.android_view_View_postDelayed(this.H1.LIZ, runnable, 32L);
                return;
            }
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LJLJJLL(), MemoUtils.LIZ(), null, new MemoriesThemeVideoViewHolder$extractVideoCover$2(localThemeVideoMemoryAweme, this, view, null), 2, null);
    }
}
