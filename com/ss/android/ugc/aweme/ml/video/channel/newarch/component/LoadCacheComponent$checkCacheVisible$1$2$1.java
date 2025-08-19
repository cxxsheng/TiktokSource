package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C20201113uI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.LoadCacheComponent$checkCacheVisible$1$2$1", f = "LoadCacheComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LoadCacheComponent$checkCacheVisible$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ArrayList<C20201113uI> $requestItemList;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LoadCacheComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadCacheComponent$checkCacheVisible$1$2$1(LoadCacheComponent loadCacheComponent, ArrayList<C20201113uI> arrayList, Continuation<? super LoadCacheComponent$checkCacheVisible$1$2$1> continuation) {
        super(2, continuation);
        this.this$0 = loadCacheComponent;
        this.$requestItemList = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LoadCacheComponent$checkCacheVisible$1$2$1 loadCacheComponent$checkCacheVisible$1$2$1 = new LoadCacheComponent$checkCacheVisible$1$2$1(this.this$0, this.$requestItemList, continuation);
        loadCacheComponent$checkCacheVisible$1$2$1.L$0 = obj;
        return loadCacheComponent$checkCacheVisible$1$2$1;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            try {
                this.this$0.f = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new LoadCacheComponent$checkCacheVisible$1$2$1$1$1(this.$requestItemList, null), 3, null);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.new9.com3.LoadCacheComponent$checkCacheVisible$1$2$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
