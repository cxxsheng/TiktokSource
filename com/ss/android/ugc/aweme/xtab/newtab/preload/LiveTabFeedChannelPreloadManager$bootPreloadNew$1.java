package com.ss.android.ugc.aweme.xtab.newtab.preload;

import X.C932210aG0;
import X.C932530aGW;
import X.C933560aIB;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.xtab.newtab.strategy.LiveTabRevisitLoadStrategyManager;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.preload.LiveTabFeedChannelPreloadManager$bootPreloadNew$1", f = "LiveTabFeedChannelPreloadManager.kt", i = {}, l = {368}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class LiveTabFeedChannelPreloadManager$bootPreloadNew$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $caller;
    public final /* synthetic */ Bundle $enterParams;
    public final /* synthetic */ RefreshMethod $preloadMethod;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabFeedChannelPreloadManager$bootPreloadNew$1(String str, Bundle bundle, RefreshMethod refreshMethod, Continuation<? super LiveTabFeedChannelPreloadManager$bootPreloadNew$1> continuation) {
        super(2, continuation);
        this.$caller = str;
        this.$enterParams = bundle;
        this.$preloadMethod = refreshMethod;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LiveTabFeedChannelPreloadManager$bootPreloadNew$1 liveTabFeedChannelPreloadManager$bootPreloadNew$1 = new LiveTabFeedChannelPreloadManager$bootPreloadNew$1(this.$caller, this.$enterParams, this.$preloadMethod, continuation);
        liveTabFeedChannelPreloadManager$bootPreloadNew$1.L$0 = obj;
        return liveTabFeedChannelPreloadManager$bootPreloadNew$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xt.new10.pre1.LiveTabFeedChannelPreloadManager$bootPreloadNew$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (i != 0) {
            if (i == 1) {
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            str = this.$caller;
            Bundle bundle = this.$enterParams;
            RefreshMethod refreshMethod = this.$preloadMethod;
            Set<String> set = C933560aIB.LIZ;
            C933560aIB.LJ = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new LiveTabFeedChannelPreloadManager$bootPreloadNew$1$1$1(str, bundle, refreshMethod, null), 3, null);
            LiveTabRevisitLoadStrategyManager liveTabRevisitLoadStrategyManager = LiveTabRevisitLoadStrategyManager.LIZ;
            if (LiveTabRevisitLoadStrategyManager.LIZLLL("LiveTabPreloadManager")) {
                C932530aGW.LJ("LiveTabPreloadManager", "需抑制复访区请求，本次复访区预加载不执行");
                Result.m1866constructorimpl(Unit.INSTANCE);
                return Unit.INSTANCE;
            }
            if (C932210aG0.LIZJ()) {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                LiveTabFeedChannelPreloadManager$bootPreloadNew$1$1$2 liveTabFeedChannelPreloadManager$bootPreloadNew$1$1$2 = new LiveTabFeedChannelPreloadManager$bootPreloadNew$1$1$2(refreshMethod, bundle, null);
                this.L$0 = str;
                this.label = 1;
                if (BuildersKt.withContext(main, liveTabFeedChannelPreloadManager$bootPreloadNew$1$1$2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                C933560aIB.LJFF = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new LiveTabFeedChannelPreloadManager$bootPreloadNew$1$1$3(str, refreshMethod, bundle, null), 3, null);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bootPreload revisit caller:");
        sb.append(str);
        sb.append(" task:");
        sb.append(C933560aIB.LJ);
        sb.append(", bootRevisitPreloadTask:");
        sb.append(C933560aIB.LJFF);
        sb.append(", isKMP: ");
        sb.append(C932210aG0.LIZJ());
        C932530aGW.LJ("LiveTabPreloadManager", StringBuilderCache.release(sb));
        Result.m1866constructorimpl(Unit.INSTANCE);
        return Unit.INSTANCE;
    }
}
