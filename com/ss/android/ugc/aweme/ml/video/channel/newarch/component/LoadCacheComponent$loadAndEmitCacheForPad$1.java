package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C21331418Td;
import X.C2202991B3u;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CacheSetting;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.data.DataProcessManager;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.LoadCacheComponent$loadAndEmitCacheForPad$1", f = "LoadCacheComponent.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class LoadCacheComponent$loadAndEmitCacheForPad$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ LoadCacheComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadCacheComponent$loadAndEmitCacheForPad$1(LoadCacheComponent loadCacheComponent, Continuation<? super LoadCacheComponent$loadAndEmitCacheForPad$1> continuation) {
        super(2, continuation);
        this.this$0 = loadCacheComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoadCacheComponent$loadAndEmitCacheForPad$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LoadCacheComponent loadCacheComponent;
        Unit unit;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    loadCacheComponent = (LoadCacheComponent) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                loadCacheComponent = this.this$0;
                C2202991B3u.LIZIZ(loadCacheComponent.LJIILIIL());
                this.L$0 = loadCacheComponent;
                this.label = 1;
                obj = loadCacheComponent.LJJIIZI(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            List list = (List) obj;
            if (list != null) {
                if (PageMonitor.LJJLIIIJILLIZJL == 0) {
                    PageMonitor.LJJLIIIJILLIZJL = System.currentTimeMillis();
                }
                while (loadCacheComponent.b) {
                }
                if (PageMonitor.LJJLIIIJJI == 0) {
                    PageMonitor.LJJLIIIJJI = System.currentTimeMillis();
                }
                C21331418Td.LIZ(" 1009FeedChanneled 2.cache 上屏: ", list);
                DataProcessManager.LIZ(list);
                if (PageMonitor.LJJLIIIJJIZ == 0) {
                    PageMonitor.LJJLIIIJJIZ = System.currentTimeMillis();
                }
                loadCacheComponent.LJIILIIL().getDataContext().LJIILIIL(CollectionsKt___CollectionsKt.toMutableList((Collection) list), true, false);
                if (!CacheSetting.LIZ().LJI()) {
                    C2202991B3u.LIZ(loadCacheComponent.LJIILIIL());
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.new9.com3.LoadCacheComponent$loadAndEmitCacheForPad$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}
