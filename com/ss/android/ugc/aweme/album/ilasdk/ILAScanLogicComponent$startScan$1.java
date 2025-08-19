package com.ss.android.ugc.aweme.album.ilasdk;

import X.InterfaceC676470QYo;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.ilasdk.jni.StringIntMap;
import com.bytedance.ilasdk.jni.StringVector;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.als.search.authority.AlbumAuthorityDataCenter;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKExt;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKExt$startScan$1;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKExt$startScan$2;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer;
import com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent;
import com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent$assetProvider$1;
import com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent$createScanProgressCallback$1;
import com.ss.android.ugc.aweme.album.ilasdk.callback.ILAScanObserver;
import com.ss.android.ugc.aweme.album.settings.AlbumOptiScan;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent$startScan$1", f = "ILAScanLogicComponent.kt", i = {}, l = {180}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ILAScanLogicComponent$startScan$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC676470QYo $callback;
    public final /* synthetic */ Ref.ObjectRef<Job> $jobRef;
    public int label;
    public final /* synthetic */ ILAScanLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILAScanLogicComponent$startScan$1(ILAScanLogicComponent iLAScanLogicComponent, Ref.ObjectRef<Job> objectRef, InterfaceC676470QYo interfaceC676470QYo, Continuation<? super ILAScanLogicComponent$startScan$1> continuation) {
        super(2, continuation);
        this.this$0 = iLAScanLogicComponent;
        this.$jobRef = objectRef;
        this.$callback = interfaceC676470QYo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILAScanLogicComponent$startScan$1(this.this$0, this.$jobRef, this.$callback, continuation);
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
            SharedFlow sharedFlow = (SharedFlow) this.this$0.d.getValue();
            final ILAScanLogicComponent iLAScanLogicComponent = this.this$0;
            final Ref.ObjectRef<Job> objectRef = this.$jobRef;
            final InterfaceC676470QYo interfaceC676470QYo = this.$callback;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.098B
                /* JADX WARN: Type inference failed for: r7v0, types: [X.0QYn] */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    String string;
                    List list = (List) obj2;
                    C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[ILAScanLogicComponent:startScan] collector before check can scan size:");
                    sb.append(list.size());
                    sb.append(". lastScanCount:");
                    sb.append(iLAScanLogicComponent.f);
                    sb.append(" curObserver:");
                    ILAScanObserver iLAScanObserver = iLAScanLogicComponent.h;
                    ILAScanLogicComponent$assetProvider$1 iLAScanLogicComponent$assetProvider$1 = null;
                    if (iLAScanObserver != null) {
                        string = iLAScanObserver.toString();
                    } else {
                        string = null;
                    }
                    sb.append(string);
                    StringBuilderCache.release(sb);
                    c1776240wDL.LIZJ();
                    Job job = objectRef.element;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    if (!AlbumAuthorityDataCenter.LIZ()) {
                        return Unit.INSTANCE;
                    }
                    boolean z = !iLAScanLogicComponent.s0().f.getReplayCache().isEmpty();
                    if ((list.size() > iLAScanLogicComponent.f || z != iLAScanLogicComponent.g) && iLAScanLogicComponent.h == null) {
                        iLAScanLogicComponent.f = list.size();
                        iLAScanLogicComponent.g = z;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[ILAScanLogicComponent:startScan] check can scan. collect data:");
                        sb2.append(list.size());
                        sb2.append(", isAllMediaLoaded:");
                        sb2.append(z);
                        c1776240wDL.LIZ(StringBuilderCache.release(sb2));
                        ILAScanLogicComponent lifecycleOwner = iLAScanLogicComponent;
                        LifecycleCoroutineScope scope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner);
                        ILASDKInitializer.LIZ.getClass();
                        SharedFlow triggerEvent = ILASDKInitializer.LIZ();
                        ILAScanLogicComponent iLAScanLogicComponent2 = iLAScanLogicComponent;
                        InterfaceC676470QYo interfaceC676470QYo2 = interfaceC676470QYo;
                        iLAScanLogicComponent2.getClass();
                        ILAScanLogicComponent$createScanProgressCallback$1 iLAScanLogicComponent$createScanProgressCallback$1 = new ILAScanLogicComponent$createScanProgressCallback$1(iLAScanLogicComponent2, interfaceC676470QYo2);
                        ILAScanLogicComponent iLAScanLogicComponent3 = iLAScanLogicComponent;
                        iLAScanLogicComponent3.getClass();
                        if (AlbumOptiScan.LIZ()) {
                            iLAScanLogicComponent$assetProvider$1 = new ILAScanLogicComponent$assetProvider$1(iLAScanLogicComponent3.e);
                        }
                        Lazy lazy = ILASDKExt.LIZ;
                        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                        Intrinsics.checkNotNullParameter(scope, "scope");
                        Intrinsics.checkNotNullParameter(triggerEvent, "triggerEvent");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[ILASDKExt:startScan] allMedia size:");
                        sb3.append(list.size());
                        sb3.append(". isAllMediaLoaded:");
                        sb3.append(z);
                        c1776240wDL.LIZ(StringBuilderCache.release(sb3));
                        String string2 = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        ?? r7 = new C676450QYm(string2, iLAScanLogicComponent$createScanProgressCallback$1) { // from class: X.0QYn
                            public final String LIZIZ;
                            public volatile boolean LIZJ;

                            @Override // X.C676450QYm, X.InterfaceC676470QYo
                            public final void LJFF() {
                                if (this.LIZJ) {
                                    return;
                                }
                                this.LIZJ = true;
                                ((ConcurrentHashMap) ILASDKExt.LIZIZ.getValue()).remove(this.LIZIZ);
                                super.LJFF();
                            }

                            {
                                super(iLAScanLogicComponent$createScanProgressCallback$1);
                                this.LIZIZ = string2;
                            }

                            @Override // X.C676450QYm, X.InterfaceC676470QYo
                            public final void LIZIZ(int i2, StringVector result, StringIntMap failed) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                Intrinsics.checkNotNullParameter(failed, "failed");
                                if (this.LIZJ) {
                                    return;
                                }
                                this.LIZJ = true;
                                ((ConcurrentHashMap) ILASDKExt.LIZIZ.getValue()).remove(this.LIZIZ);
                                super.LIZIZ(i2, result, failed);
                            }
                        };
                        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                        ILAScanObserver iLAScanObserver2 = new ILAScanObserver(r7, objectRef3);
                        objectRef2.element = (T) BuildersKt__Builders_commonKt.launch$default(scope, (CoroutineContext) ILASDKExt.LIZ.getValue(), null, new ILASDKExt$startScan$1(string2, triggerEvent, r7, list, iLAScanLogicComponent$assetProvider$1, objectRef3, iLAScanObserver2, objectRef2, z, null), 2, null);
                        Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                        objectRef4.element = (T) BuildersKt__Builders_commonKt.launch$default(scope, Dispatchers.getMain().getImmediate(), null, new ILASDKExt$startScan$2(triggerEvent, lifecycleOwner, iLAScanObserver2, objectRef4, null), 2, null);
                        lifecycleOwner.h = iLAScanObserver2;
                        return Unit.INSTANCE;
                    }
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
