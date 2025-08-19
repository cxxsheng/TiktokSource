package com.ss.android.ugc.aweme.im.picker.rips.service;

import X.C0LQO;
import X.C0MQ6;
import X.C1842120xvb;
import com.ss.android.ugc.aweme.im.picker.ChangeType;
import com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.rips.service.PickerCellStateServiceLogic$loadDefaultData$1", f = "PickerCellStateServiceLogic.kt", i = {}, l = {106, BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PickerCellStateServiceLogic$loadDefaultData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ChangeType $changeType;
    public final /* synthetic */ PickerRepository $repository;
    public int label;
    public final /* synthetic */ PickerCellStateServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerCellStateServiceLogic$loadDefaultData$1(PickerRepository pickerRepository, ChangeType changeType, PickerCellStateServiceLogic pickerCellStateServiceLogic, Continuation<? super PickerCellStateServiceLogic$loadDefaultData$1> continuation) {
        super(2, continuation);
        this.$repository = pickerRepository;
        this.$changeType = changeType;
        this.this$0 = pickerCellStateServiceLogic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PickerCellStateServiceLogic$loadDefaultData$1(this.$repository, this.$changeType, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objLJFF;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objLJFF = ((Result) obj).m1875unboximpl();
        } else {
            ResultKt.throwOnFailure(obj);
            PickerRepository pickerRepository = this.$repository;
            this.label = 1;
            objLJFF = pickerRepository.LJFF(UserPublishActiveness.INVALID_VALUE, false, this);
            if (objLJFF == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (Result.m1872isFailureimpl(objLJFF)) {
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLJFF);
            if (thM1869exceptionOrNullimpl == null) {
                throw new Exception("unknown error");
            }
            throw thM1869exceptionOrNullimpl;
        }
        if (Result.m1872isFailureimpl(objLJFF)) {
            objLJFF = null;
        }
        List<C1842120xvb> list = (List) objLJFF;
        if (list != null) {
            ChangeType changeType = this.$changeType;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C1842120xvb c1842120xvbLIZ : list) {
                int i2 = C0LQO.LIZ[changeType.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        c1842120xvbLIZ = C1842120xvb.LIZ(c1842120xvbLIZ, false, 95);
                    }
                } else {
                    c1842120xvbLIZ = C1842120xvb.LIZ(c1842120xvbLIZ, true, 111);
                }
                arrayList.add(new C0MQ6(c1842120xvbLIZ, "defaultSelectedResult", changeType));
            }
            PickerCellStateServiceLogic pickerCellStateServiceLogic = this.this$0;
            MainCoroutineDispatcher main = Dispatchers.getMain();
            PickerCellStateServiceLogic$loadDefaultData$1$2$1 pickerCellStateServiceLogic$loadDefaultData$1$2$1 = new PickerCellStateServiceLogic$loadDefaultData$1$2$1(pickerCellStateServiceLogic, arrayList, null);
            this.label = 2;
            if (BuildersKt.withContext(main, pickerCellStateServiceLogic$loadDefaultData$1$2$1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
