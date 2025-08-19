package com.ss.android.ugc.aweme.xtab.newtab.preload;

import X.C932530aGW;
import X.C933560aIB;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshMethod;
import java.util.Set;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.preload.LiveTabFeedChannelPreloadManager$bootPreload$1", f = "LiveTabFeedChannelPreloadManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class LiveTabFeedChannelPreloadManager$bootPreload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $caller;
    public final /* synthetic */ Bundle $enterParams;
    public final /* synthetic */ RefreshMethod $preloadMethod;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabFeedChannelPreloadManager$bootPreload$1(String str, RefreshMethod refreshMethod, Bundle bundle, Continuation<? super LiveTabFeedChannelPreloadManager$bootPreload$1> continuation) {
        super(2, continuation);
        this.$caller = str;
        this.$preloadMethod = refreshMethod;
        this.$enterParams = bundle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LiveTabFeedChannelPreloadManager$bootPreload$1 liveTabFeedChannelPreloadManager$bootPreload$1 = new LiveTabFeedChannelPreloadManager$bootPreload$1(this.$caller, this.$preloadMethod, this.$enterParams, continuation);
        liveTabFeedChannelPreloadManager$bootPreload$1.L$0 = obj;
        return liveTabFeedChannelPreloadManager$bootPreload$1;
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
            String str = this.$caller;
            RefreshMethod refreshMethod = this.$preloadMethod;
            Bundle bundle = this.$enterParams;
            try {
                Set<String> set = C933560aIB.LIZ;
                C933560aIB.LJ = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new LiveTabFeedChannelPreloadManager$bootPreload$1$1$1(str, refreshMethod, bundle, null), 3, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bootPreload revisit caller:");
                sb.append(str);
                sb.append(" task:");
                sb.append(C933560aIB.LJ);
                sb.append(", bootRevisitPreloadTask:");
                sb.append(C933560aIB.LJFF);
                C932530aGW.LJ("LiveTabPreloadManager", StringBuilderCache.release(sb));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xt.new10.pre1.LiveTabFeedChannelPreloadManager$bootPreload$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
