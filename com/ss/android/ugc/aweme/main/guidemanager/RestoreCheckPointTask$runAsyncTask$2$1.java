package com.ss.android.ugc.aweme.main.guidemanager;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.main.guidemanager.awemepaas_adapt.DefaultGuideManagerDialogFlavorService;
import com.ss.android.ugc.aweme.main.guidemanager.awemepaas_adapt.IGuideManagerDialogFlavorAdaptService;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.main.guidemanager.RestoreCheckPointTask$runAsyncTask$2$1", f = "RestoreCheckPointDialog.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class RestoreCheckPointTask$runAsyncTask$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $appContext;
    public final /* synthetic */ RestoreCheckPointTask $this_runCatching;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestoreCheckPointTask$runAsyncTask$2$1(RestoreCheckPointTask restoreCheckPointTask, Context context, Continuation<? super RestoreCheckPointTask$runAsyncTask$2$1> continuation) {
        super(2, continuation);
        this.$this_runCatching = restoreCheckPointTask;
        this.$appContext = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RestoreCheckPointTask$runAsyncTask$2$1(this.$this_runCatching, this.$appContext, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IGuideManagerDialogFlavorAdaptService iGuideManagerDialogFlavorAdaptServiceLIZ;
        IExternalService orNull;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = false;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGuideManagerDialogFlavorAdaptService.class, false);
            if (serviceFromMap != null) {
                iGuideManagerDialogFlavorAdaptServiceLIZ = (IGuideManagerDialogFlavorAdaptService) serviceFromMap;
            } else {
                iGuideManagerDialogFlavorAdaptServiceLIZ = DefaultGuideManagerDialogFlavorService.LIZ();
            }
            if (iGuideManagerDialogFlavorAdaptServiceLIZ.enableLoadPluginInRestoreCheckPointDialog()) {
                this.$this_runCatching.LJI("before dyliteLoadPluginOrTimeout invoked");
                RestoreCheckPointTask restoreCheckPointTask = this.$this_runCatching;
                this.label = 1;
                restoreCheckPointTask.getClass();
                obj = TimeoutKt.withTimeoutOrNull(PageSessionHandleDelay.DEFAULT, new RestoreCheckPointTask$dyliteLoadPluginOrTimeout$2(restoreCheckPointTask, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                orNull = IExternalService.Companion.getOrNull();
                this.$this_runCatching.LJI("before executeAsync invoked");
                this.$this_runCatching.LJFF(orNull);
                return Unit.INSTANCE;
            }
        }
        RestoreCheckPointTask restoreCheckPointTask2 = this.$this_runCatching;
        orNull = (IExternalService) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dyliteLoadPluginOrTimeout isNull: ");
        if (orNull == null) {
            z = true;
        }
        sb.append(z);
        restoreCheckPointTask2.LJI(StringBuilderCache.release(sb));
        if (orNull == null) {
            orNull = IExternalService.Companion.getOrNull();
        }
        this.$this_runCatching.LJI("before executeAsync invoked");
        this.$this_runCatching.LJFF(orNull);
        return Unit.INSTANCE;
    }
}
