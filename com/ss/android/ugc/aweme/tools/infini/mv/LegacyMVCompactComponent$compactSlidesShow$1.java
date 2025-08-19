package com.ss.android.ugc.aweme.tools.infini.mv;

import X.C0GU1;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipEndTransitionDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.mv.LegacyMVCompactComponent$compactSlidesShow$1", f = "LegacyMVCompatComponent.kt", i = {}, l = {74, 76}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class LegacyMVCompactComponent$compactSlidesShow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ LegacyMVCompactComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyMVCompactComponent$compactSlidesShow$1(LegacyMVCompactComponent legacyMVCompactComponent, Continuation<? super LegacyMVCompactComponent$compactSlidesShow$1> continuation) {
        super(2, continuation);
        this.this$0 = legacyMVCompactComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LegacyMVCompactComponent$compactSlidesShow$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.mv.LegacyMVCompactComponent$compactSlidesShow$1$1", f = "LegacyMVCompatComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.mv.LegacyMVCompactComponent$compactSlidesShow$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $path;
        public int label;
        public final /* synthetic */ LegacyMVCompactComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LegacyMVCompactComponent legacyMVCompactComponent, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = legacyMVCompactComponent;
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
                LegacyMVCompactComponent legacyMVCompactComponent = this.this$0;
                InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.firstOrNull((List) ((InfiniWindowsPreviewApi) legacyMVCompactComponent.c.getValue(legacyMVCompactComponent, LegacyMVCompactComponent.f[0])).Ae().LJJIJLIJ());
                if (interfaceC741680SwN != null) {
                    String str = this.$path;
                    PackEditor.LIZ(interfaceC741680SwN.getEditor());
                    Iterator<T> it = interfaceC741680SwN.getEditor().LJIIJ().LLJ().iterator();
                    while (it.hasNext()) {
                        ((InterfaceC732090Sgu) it.next()).LJJIIZ(new ClipEndTransitionDecoration(500L, false, str));
                    }
                    interfaceC741680SwN.getEditor().LIZIZ();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
            LegacyMVCompactComponent legacyMVCompactComponent = this.this$0;
            final Lazy<C0GU1> lazy = this.this$0.e;
            PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(lazy) { // from class: com.ss.android.ugc.aweme.tools.infini.mv.LegacyMVCompactComponent$compactSlidesShow$1$path$1
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((Lazy) this.receiver).getValue();
                }
            };
            this.label = 1;
            legacyMVCompactComponent.getClass();
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ((C0GU1) propertyReference0Impl.invoke()).LIZJ(CollectionsKt__CollectionsKt.mutableListOf("1443842"), true, null, new IFetchEffectListListener() { // from class: X.0GE8
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                public final void onFail(ExceptionResult exceptionResult) {
                    String msg = null;
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<String> cancellableContinuation = cancellableContinuationImpl;
                        Result.m1866constructorimpl(null);
                        cancellableContinuation.resumeWith(null);
                    }
                    C20726415wp c20726415wp = C20726415wp.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download failed, cost = ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb.append(", error msg = ");
                    if (exceptionResult != null) {
                        msg = exceptionResult.getMsg();
                    }
                    sb.append(msg);
                    C1G59.LJII(c20726415wp, "downloadTranstionEffect", StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(List<Effect> list) {
                    List<Effect> list2 = list;
                    C20726415wp c20726415wp = C20726415wp.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download transtion effect success, cost = ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    C1G59.LIZLLL(c20726415wp, "downloadTranstionEffect", StringBuilderCache.release(sb));
                    if (cancellableContinuationImpl.isActive()) {
                        if (list2 != null && !list2.isEmpty() && !TextUtils.isEmpty(list2.get(0).getUnzipPath())) {
                            CancellableContinuation<String> cancellableContinuation = cancellableContinuationImpl;
                            String unzipPath = list2.get(0).getUnzipPath();
                            Result.m1866constructorimpl(unzipPath);
                            cancellableContinuation.resumeWith(unzipPath);
                            return;
                        }
                        CancellableContinuation<String> cancellableContinuation2 = cancellableContinuationImpl;
                        Result.m1866constructorimpl(null);
                        cancellableContinuation2.resumeWith(null);
                    }
                }
            });
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = (String) obj;
        if (str != null) {
            MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, str, null);
            this.label = 2;
            if (BuildersKt.withContext(immediate, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
