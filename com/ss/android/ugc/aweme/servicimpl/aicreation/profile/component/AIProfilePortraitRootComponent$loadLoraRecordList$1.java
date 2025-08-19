package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component;

import X.C0GP0;
import X.C419180GOz;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.aicreation.homepage.FetchTaskStatus;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.AIProfilePortraitCache;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo;
import java.util.List;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitRootComponent$loadLoraRecordList$1", f = "AIProfilePortraitRootComponent.kt", i = {}, l = {296}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIProfilePortraitRootComponent$loadLoraRecordList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $forceRefresh;
    public final /* synthetic */ boolean $hasAIEffect;
    public int label;
    public final /* synthetic */ AIProfilePortraitRootComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIProfilePortraitRootComponent$loadLoraRecordList$1(boolean z, AIProfilePortraitRootComponent aIProfilePortraitRootComponent, boolean z2, Continuation<? super AIProfilePortraitRootComponent$loadLoraRecordList$1> continuation) {
        super(2, continuation);
        this.$forceRefresh = z;
        this.this$0 = aIProfilePortraitRootComponent;
        this.$hasAIEffect = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIProfilePortraitRootComponent$loadLoraRecordList$1(this.$forceRefresh, this.this$0, this.$hasAIEffect, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        FetchTaskStatus fetchTaskStatus;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (this.$forceRefresh) {
                this.this$0.s.set(TuplesKt.to(Boxing.boxInt(0), Boxing.boxBoolean(true)));
            }
            LoraRecordRepo loraRecordRepo = (LoraRecordRepo) this.this$0.f12257t.getValue();
            int iIntValue = this.this$0.s.get().getFirst().intValue() + 15;
            List<Integer> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            List<String> listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            boolean z = this.$forceRefresh;
            boolean z2 = this.$hasAIEffect;
            this.label = 1;
            obj = loraRecordRepo.LIZIZ(0, iIntValue, listEmptyList, listEmptyList2, z, "record_list", z2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C0GP0 c0gp0 = (C0GP0) obj;
        if (this.this$0.s.get().getFirst().intValue() == 0) {
            AIProfilePortraitCache.LIZIZ().clear();
            AIProfilePortraitCache.LIZIZ().addAll(c0gp0.LIZ);
        }
        this.this$0.s.set(TuplesKt.to(Boxing.boxInt(c0gp0.LIZIZ), Boxing.boxBoolean(c0gp0.LIZJ)));
        MutableLiveData<C419180GOz> mutableLiveData = this.this$0.i;
        if (c0gp0.LIZJ) {
            fetchTaskStatus = FetchTaskStatus.SUCCESS;
        } else {
            fetchTaskStatus = FetchTaskStatus.NO_MORE;
        }
        mutableLiveData.postValue(new C419180GOz(fetchTaskStatus, c0gp0.LIZ, c0gp0.LIZLLL, c0gp0.LJ));
        return Unit.INSTANCE;
    }
}
