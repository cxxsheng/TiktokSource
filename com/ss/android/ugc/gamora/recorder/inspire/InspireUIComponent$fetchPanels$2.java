package com.ss.android.ugc.gamora.recorder.inspire;

import X.C2268221DjV;
import X.C420420GTt;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.InspireCategoryResponse;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.inspire.InspireUIComponent$fetchPanels$2", f = "InspireUIStateComponent.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InspireUIComponent$fetchPanels$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ InspireUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspireUIComponent$fetchPanels$2(InspireUIComponent inspireUIComponent, Continuation<? super InspireUIComponent$fetchPanels$2> continuation) {
        super(2, continuation);
        this.this$0 = inspireUIComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InspireUIComponent$fetchPanels$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<InspireCategory> categoryList;
        InterfaceC497690JWy accountService;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean zIsLogin = false;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            InspireRequestApi.Companion companion = InspireRequestApi.LIZ;
            this.label = 1;
            obj = companion.LIZJ(false, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        InspireCategoryResponse inspireCategoryResponse = (InspireCategoryResponse) obj;
        if (inspireCategoryResponse != null && inspireCategoryResponse.getStatusCode() == 0 && (categoryList = inspireCategoryResponse.getCategoryList()) != null) {
            InspireUIComponent inspireUIComponent = this.this$0;
            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                zIsLogin = accountService.isLogin();
            }
            new C420420GTt(zIsLogin);
            if (zIsLogin) {
                inspireUIComponent.setState(new ALambdaS893S0100000_9((List) categoryList, 1139));
            }
            if (!zIsLogin) {
                inspireUIComponent.setState(new ALambdaS893S0100000_9((List) categoryList, 1140));
            }
            inspireUIComponent.s0().F20().clear();
            Boxing.boxBoolean(inspireUIComponent.s0().F20().addAll(categoryList));
        } else {
            this.this$0.setState(AFLambdaS362S0000000_9.get$arr$(613));
        }
        return Unit.INSTANCE;
    }
}
