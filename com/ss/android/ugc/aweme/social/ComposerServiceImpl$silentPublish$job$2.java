package com.ss.android.ugc.aweme.social;

import android.app.Activity;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.publish.SilentPublishCallback;
import com.ss.android.ugc.aweme.services.composer.publish.SilentPublishJob;
import com.ss.ugc.aweme.creation.BizData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl$silentPublish$job$2", f = "ComposerServiceImpl.kt", i = {0, 0, 1, 1}, l = {1040, 1046}, m = "invokeSuspend", n = {"configParser", "intent", "intent", "creationData"}, s = {"L$0", "L$1", "L$0", "L$5"})
/* loaded from: classes5.dex */
public final class ComposerServiceImpl$silentPublish$job$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SilentPublishJob.ActionHandler $actionHandler;
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ BizData $bizData;
    public final /* synthetic */ Creation $creation;
    public final /* synthetic */ SilentPublishCallback $spCallback;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerServiceImpl$silentPublish$job$2(Activity activity, Creation creation, SilentPublishCallback silentPublishCallback, SilentPublishJob.ActionHandler actionHandler, BizData bizData, Continuation<? super ComposerServiceImpl$silentPublish$job$2> continuation) {
        super(2, continuation);
        this.$activity = activity;
        this.$creation = creation;
        this.$spCallback = silentPublishCallback;
        this.$actionHandler = actionHandler;
        this.$bizData = bizData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ComposerServiceImpl$silentPublish$job$2 composerServiceImpl$silentPublish$job$2 = new ComposerServiceImpl$silentPublish$job$2(this.$activity, this.$creation, this.$spCallback, this.$actionHandler, this.$bizData, continuation);
        composerServiceImpl$silentPublish$job$2.L$0 = obj;
        return composerServiceImpl$silentPublish$job$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003b  */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, android.content.Intent] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.ComposerServiceImpl$silentPublish$job$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
