package com.ss.android.ugc.aweme.im.sdk.relations.core.active.view;

import X.C0FF8;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ActiveStatusAccurateHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder$reportShowForMetric$1", f = "ActiveStatusViewHolderHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ActiveStatusViewHolderHolder$reportShowForMetric$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $lastActiveTime;
    public final /* synthetic */ String $secUid;
    public final /* synthetic */ boolean $showOnline;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActiveStatusViewHolderHolder$reportShowForMetric$1(String str, boolean z, long j, Continuation<? super ActiveStatusViewHolderHolder$reportShowForMetric$1> continuation) {
        super(2, continuation);
        this.$secUid = str;
        this.$showOnline = z;
        this.$lastActiveTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ActiveStatusViewHolderHolder$reportShowForMetric$1(this.$secUid, this.$showOnline, this.$lastActiveTime, continuation);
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
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZIZ = this.$secUid;
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "updateActiveStatus_report_showUI";
            IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
            if (iMUserLJIILJJIL == null) {
                return Unit.INSTANCE;
            }
            if (ActiveStatusAccurateHelper.LIZ(iMUserLJIILJJIL)) {
                IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("holderholder updateActiveStatus,id=");
                sb.append(this.$secUid);
                sb.append(",showOnline=");
                sb.append(this.$showOnline);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                ActiveStatusAccurateHelper.LIZJ(0, Boxing.boxLong(this.$lastActiveTime), "share_panel", iMUserLJIILJJIL.getUid(), this.$showOnline);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
