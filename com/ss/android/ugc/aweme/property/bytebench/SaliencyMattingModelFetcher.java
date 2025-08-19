package com.ss.android.ugc.aweme.property.bytebench;

import X.C0QVA;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.ui.task.ITask;
import com.ss.android.ugc.aweme.sticker.custom.CustomStickerMobHelper;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class SaliencyMattingModelFetcher implements ITask {
    public final Function1<Boolean, Unit> a;

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final boolean directlyRun() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final void run() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SaliencyMattingModelFetcher(Function1<? super Boolean, Unit> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.a = result;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.property.bytebench.SaliencyMattingModelFetcher$run$1", f = "SaliencyMattingModelFetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.property.bytebench.SaliencyMattingModelFetcher$run$1, reason: invalid class name */
    /* loaded from: classes9.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SaliencyMattingModelFetcher.this.new AnonymousClass1(continuation);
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
                final SaliencyMattingModelFetcher saliencyMattingModelFetcher = SaliencyMattingModelFetcher.this;
                saliencyMattingModelFetcher.getClass();
                final long jCurrentTimeMillis = System.currentTimeMillis();
                CustomStickerMobHelper.LJI();
                DownloadableModelSupport.getInstance().fetchResourcesWithModelNames(0, C0QVA.LIZ().LIZIZ(), new FetchResourcesListener() { // from class: X.0QVC
                    @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
                    public final void onSuccess() {
                        saliencyMattingModelFetcher.a.invoke(Boolean.TRUE);
                        CustomStickerMobHelper.LJII();
                        CustomStickerMobHelper.LJIIJ(true);
                        C418520GMl tag = C418520GMl.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[SaliencyCutout:fetchModel] down model success, cost:");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        StringBuilderCache.release(sb);
                        int i = C1G59.LIZ;
                        Intrinsics.checkNotNullParameter(tag, "tag");
                    }

                    @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
                    public final void onFailed(Exception exc) {
                        String message;
                        saliencyMattingModelFetcher.a.invoke(Boolean.FALSE);
                        CustomStickerMobHelper.LJIIJ(false);
                        C418520GMl c418520GMl = C418520GMl.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("down model fail,msg: ");
                        if (exc != null) {
                            message = exc.getMessage();
                        } else {
                            message = null;
                        }
                        sb.append(message);
                        C1G59.LJI(c418520GMl, StringBuilderCache.release(sb));
                    }
                });
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
