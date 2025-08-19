package com.ss.android.ugc.aweme.xtab.newtab.preload;

import X.C09I5;
import android.os.Bundle;
import com.ss.android.ugc.aweme.xtab.newtab.response.LiveTabFeedChannelResponse;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshMethod;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.preload.LiveTabFeedChannelPreloadManager$bootPreloadNew$1$1$3", f = "LiveTabFeedChannelPreloadManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class LiveTabFeedChannelPreloadManager$bootPreloadNew$1$1$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C09I5<? extends LiveTabFeedChannelResponse>>, Object> {
    public final /* synthetic */ String $caller;
    public final /* synthetic */ Bundle $enterParams;
    public final /* synthetic */ RefreshMethod $preloadMethod;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabFeedChannelPreloadManager$bootPreloadNew$1$1$3(String str, RefreshMethod refreshMethod, Bundle bundle, Continuation<? super LiveTabFeedChannelPreloadManager$bootPreloadNew$1$1$3> continuation) {
        super(2, continuation);
        this.$caller = str;
        this.$preloadMethod = refreshMethod;
        this.$enterParams = bundle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveTabFeedChannelPreloadManager$bootPreloadNew$1$1$3(this.$caller, this.$preloadMethod, this.$enterParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super C09I5<? extends LiveTabFeedChannelResponse>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super C09I5<LiveTabFeedChannelResponse>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super C09I5<LiveTabFeedChannelResponse>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r44) {
        /*
            Method dump skipped, instructions count: 611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xtab.newtab.preload.LiveTabFeedChannelPreloadManager$bootPreloadNew$1$1$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
