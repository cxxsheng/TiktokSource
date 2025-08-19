package com.ss.android.ugc.aweme.im.incentive_chat.impl.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.task.IncentiveTaskHelper$requestTaskFinishAsync$1", f = "IncentiveTaskHelper.kt", i = {1}, l = {65, 66}, m = "invokeSuspend", n = {"popSchema"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class IncentiveTaskHelper$requestTaskFinishAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $convId;
    public final /* synthetic */ String $group;
    public final /* synthetic */ String $scene;
    public final /* synthetic */ String $taskId;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveTaskHelper$requestTaskFinishAsync$1(String str, String str2, String str3, String str4, Continuation<? super IncentiveTaskHelper$requestTaskFinishAsync$1> continuation) {
        super(2, continuation);
        this.$taskId = str;
        this.$group = str2;
        this.$scene = str3;
        this.$convId = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveTaskHelper$requestTaskFinishAsync$1(this.$taskId, this.$group, this.$scene, this.$convId, continuation);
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
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    str = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    IMModuleTag iMModuleTag = IMModuleTag.MANGO_INCENTIVE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("requestTaskFinishAsync hasSchema: ");
                    sb.append(IMExtensionsKt.isNonNullOrEmpty(str));
                    sb.append(" inChatRoom: ");
                    sb.append(zBooleanValue);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    if (str.length() > 0 && zBooleanValue) {
                        LuckyDogSDK.openSchema(ActivityStack.getTopActivity(), str);
                    }
                    ((ArrayList) IncentiveTaskHelper.LIZIZ).remove(this.$taskId);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = (ArrayList) IncentiveTaskHelper.LIZIZ;
            if (arrayList.contains(this.$taskId)) {
                return Unit.INSTANCE;
            }
            arrayList.add(this.$taskId);
            IncentiveTaskHelper incentiveTaskHelper = IncentiveTaskHelper.LIZ;
            String str2 = this.$group;
            String str3 = this.$scene;
            String str4 = this.$taskId;
            this.label = 1;
            obj = incentiveTaskHelper.LIZ(str2, str3, str4, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str5 = (String) obj;
        MainCoroutineDispatcher main = Dispatchers.getMain();
        IncentiveTaskHelper$requestTaskFinishAsync$1$inChatRoom$1 incentiveTaskHelper$requestTaskFinishAsync$1$inChatRoom$1 = new IncentiveTaskHelper$requestTaskFinishAsync$1$inChatRoom$1(this.$convId, null);
        this.L$0 = str5;
        this.label = 2;
        Object objWithContext = BuildersKt.withContext(main, incentiveTaskHelper$requestTaskFinishAsync$1$inChatRoom$1, this);
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        str = str5;
        obj = objWithContext;
        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
        IMModuleTag iMModuleTag2 = IMModuleTag.MANGO_INCENTIVE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("requestTaskFinishAsync hasSchema: ");
        sb2.append(IMExtensionsKt.isNonNullOrEmpty(str));
        sb2.append(" inChatRoom: ");
        sb2.append(zBooleanValue2);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        if (str.length() > 0) {
            LuckyDogSDK.openSchema(ActivityStack.getTopActivity(), str);
        }
        ((ArrayList) IncentiveTaskHelper.LIZIZ).remove(this.$taskId);
        return Unit.INSTANCE;
    }
}
