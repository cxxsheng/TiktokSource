package com.ss.android.ugc.aweme.tools.infini.effect.slide.apply;

import X.C091O;
import X.C091P;
import com.bytedance.creationkit.jni.NPTTSSlotInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS73S0210000_4;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt$doRequestTTS$1", f = "OptimizeApplyGenericTemplateActionWithProcess.kt", i = {}, l = {1091}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class OptimizeApplyGenericTemplateActionWithProcessKt$doRequestTTS$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Deferred<C091P>> $allTask;
    public final /* synthetic */ C091O $callback;
    public final /* synthetic */ CreationData $creationData;
    public final /* synthetic */ ArrayList<NPTTSSlotInfo> $slotInfos;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptimizeApplyGenericTemplateActionWithProcessKt$doRequestTTS$1(ArrayList<NPTTSSlotInfo> arrayList, List<Deferred<C091P>> list, CreationData creationData, C091O c091o, Continuation<? super OptimizeApplyGenericTemplateActionWithProcessKt$doRequestTTS$1> continuation) {
        super(2, continuation);
        this.$slotInfos = arrayList;
        this.$allTask = list;
        this.$creationData = creationData;
        this.$callback = c091o;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OptimizeApplyGenericTemplateActionWithProcessKt$doRequestTTS$1 optimizeApplyGenericTemplateActionWithProcessKt$doRequestTTS$1 = new OptimizeApplyGenericTemplateActionWithProcessKt$doRequestTTS$1(this.$slotInfos, this.$allTask, this.$creationData, this.$callback, continuation);
        optimizeApplyGenericTemplateActionWithProcessKt$doRequestTTS$1.L$0 = obj;
        return optimizeApplyGenericTemplateActionWithProcessKt$doRequestTTS$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ArrayList<NPTTSSlotInfo> arrayList = this.$slotInfos;
            if (arrayList != null) {
                List<Deferred<C091P>> list = this.$allTask;
                CreationData creationData = this.$creationData;
                Iterator<NPTTSSlotInfo> it = arrayList.iterator();
                while (it.hasNext()) {
                    list.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new OptimizeApplyGenericTemplateActionWithProcessKt$genAsync$1(new ALambdaS510S0200000_37(it.next(), creationData, 80), null), 3, null));
                }
            }
            List<Deferred<C091P>> list2 = this.$allTask;
            this.label = 1;
            obj = AwaitKt.awaitAll(list2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List list3 = (List) obj;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator it2 = list3.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (!((C091P) it2.next()).LIZ) {
                    z = false;
                    break;
                }
            }
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS73S0210000_4(z, (boolean) this.$callback, (C091O) list3, (List<C091P>) 2));
        return Unit.INSTANCE;
    }
}
