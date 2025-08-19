package com.ss.android.ugc.aweme.bizlogic.imcontact;

import X.C377300Ek1;
import X.C378740EmL;
import X.C378790EmQ;
import com.ss.android.ugc.aweme.bizlogic.imcontact.datacheck.IMContactDataDiffCheckParser;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizlogic.imcontact.SocialContactDataServiceImpl$updateIMUserByNetworkOnePage$3", f = "SocialContactDataServiceImpl.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SocialContactDataServiceImpl$updateIMUserByNetworkOnePage$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C378740EmL $readParam;
    public final /* synthetic */ List<C377300Ek1> $reportItems;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialContactDataServiceImpl$updateIMUserByNetworkOnePage$3(C378740EmL c378740EmL, List<C377300Ek1> list, Continuation<? super SocialContactDataServiceImpl$updateIMUserByNetworkOnePage$3> continuation) {
        super(2, continuation);
        this.$readParam = c378740EmL;
        this.$reportItems = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SocialContactDataServiceImpl$updateIMUserByNetworkOnePage$3(this.$readParam, this.$reportItems, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            IMContactDataDiffCheckParser iMContactDataDiffCheckParser = new IMContactDataDiffCheckParser();
            C378740EmL c378740EmL = this.$readParam;
            this.label = 1;
            obj = iMContactDataDiffCheckParser.LIZ(c378740EmL, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<C377300Ek1> list = this.$reportItems;
        for (C378790EmQ c378790EmQ : (List) obj) {
            C377300Ek1 c377300Ek1 = c378790EmQ.LIZ;
            if (c377300Ek1 != null) {
                list.add(c377300Ek1);
            }
            C377300Ek1 c377300Ek12 = c378790EmQ.LIZIZ;
            if (c377300Ek12 != null) {
                list.add(c377300Ek12);
            }
        }
        return Unit.INSTANCE;
    }
}
