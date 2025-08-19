package com.bytedance.locallife.aweme.groupon.container.impl.refresh;

import X.C972310bIg;
import X.C973600bKl;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RefreshHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RefreshHandler$refresh$1$doRefreshAsync$2", f = "NearbyC2RefreshHandler.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyC2RefreshHandler$refresh$1$doRefreshAsync$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C972310bIg>, Object> {
    public final /* synthetic */ C973600bKl $event;
    public final /* synthetic */ NearbyC2RefreshHandler.RefreshHandler<?, ?> $this_doRefreshAsync;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2RefreshHandler$refresh$1$doRefreshAsync$2(C973600bKl c973600bKl, NearbyC2RefreshHandler.RefreshHandler<?, ?> refreshHandler, Continuation<? super NearbyC2RefreshHandler$refresh$1$doRefreshAsync$2> continuation) {
        super(2, continuation);
        this.$event = c973600bKl;
        this.$this_doRefreshAsync = refreshHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2RefreshHandler$refresh$1$doRefreshAsync$2(this.$event, this.$this_doRefreshAsync, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C972310bIg> continuation) {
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
            NearbyC2RefreshHandler.RefreshHandler<?, ?> refreshHandler = this.$this_doRefreshAsync;
            C973600bKl c973600bKl = this.$event;
            this.label = 1;
            refreshHandler.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NearbyC2 ; NearbyC2RefreshHandler ;  - ");
            sb.append(refreshHandler.LIZIZ);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("refresh : ");
            sb2.append(c973600bKl);
            CrashlyticsWrapper.log(strRelease, StringBuilderCache.release(sb2));
            RefreshScene refreshScene = c973600bKl.LIZ;
            if (refreshScene == RefreshScene.NOW) {
                obj = refreshHandler.LIZIZ(c973600bKl, this);
            } else if (((CopyOnWriteArraySet) refreshHandler.LJIIIIZZ).contains(refreshScene)) {
                refreshHandler.LJII = null;
                obj = refreshHandler.LIZIZ(c973600bKl, this);
            } else {
                refreshHandler.LJII = c973600bKl;
                obj = new C972310bIg(refreshHandler.LIZIZ, null);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
