package com.ss.android.ugc.flow.impl;

import X.C011I;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.flow.api.IFlowPluginService;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.flow.impl.FlowBizServiceImpl$loadOnDemand$1", f = "FlowBizServiceImpl.kt", i = {}, l = {227}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes21.dex */
public final class FlowBizServiceImpl$loadOnDemand$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $flowImDataFromKV;
    public int label;
    public final /* synthetic */ FlowBizServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowBizServiceImpl$loadOnDemand$1(FlowBizServiceImpl flowBizServiceImpl, Context context, String str, Continuation<? super FlowBizServiceImpl$loadOnDemand$1> continuation) {
        super(2, continuation);
        this.this$0 = flowBizServiceImpl;
        this.$context = context;
        this.$flowImDataFromKV = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlowBizServiceImpl$loadOnDemand$1(this.this$0, this.$context, this.$flowImDataFromKV, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Boolean boolBoxBoolean;
        long jMax;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        do {
            IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
            Object value = null;
            if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null) {
                boolBoxBoolean = Boxing.boxBoolean(iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled(IFlowPluginService.Companion.getPLUGIN_NAME()));
            } else {
                boolBoxBoolean = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#loadOnDemand#fakeLoad loop... flowPluginInstalled: ");
            sb.append(boolBoxBoolean);
            ALog.i("FlowBizServiceImpl", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(boolBoxBoolean, Boxing.boxBoolean(true))) {
                Map.Entry entryLIZJ = IMExtKt.LIZJ(this.this$0.LIZIZ.getConversation(20001, IIMBusinessSessionService.Source.FLOW));
                if (entryLIZJ != null) {
                    value = entryLIZJ.getValue();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#loadOnDemand#fakeLoad imCell exists: ");
                if (value == null) {
                    z = false;
                }
                sb2.append(z);
                ALog.i("FlowBizServiceImpl", StringBuilderCache.release(sb2));
                if (value == null) {
                    FlowBizServiceImpl flowBizServiceImpl = this.this$0;
                    Context context = this.$context;
                    String str = this.$flowImDataFromKV;
                    Intrinsics.checkNotNull(str);
                    flowBizServiceImpl.LJJI(context, str);
                }
                return Unit.INSTANCE;
            }
            int i2 = C011I.LIZIZ;
            jMax = Math.max(C011I.LIZ, 2000L);
            this.label = 1;
        } while (DelayKt.delay(jMax, this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
