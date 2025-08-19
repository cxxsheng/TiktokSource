package com.ss.android.ugc.gamora.recorder.inspire.search;

import X.C0TRM;
import com.ss.android.ugc.aweme.inspire.model.InspireSearchSugResponse;
import com.ss.android.ugc.aweme.inspire.model.SearchSugDetail;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.LogPb;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS21S2000000_9;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchComponent$refreshSugList$1", f = "InspireSearchComponent.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InspireSearchComponent$refreshSugList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $searchWord;
    public int label;
    public final /* synthetic */ InspireSearchComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspireSearchComponent$refreshSugList$1(String str, InspireSearchComponent inspireSearchComponent, Continuation<? super InspireSearchComponent$refreshSugList$1> continuation) {
        super(2, continuation);
        this.$searchWord = str;
        this.this$0 = inspireSearchComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InspireSearchComponent$refreshSugList$1(this.$searchWord, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LogPb logPb;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String imprId = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (C0TRM.LJIJI() && !StringsKt__StringsKt.isBlank(this.$searchWord)) {
                InspireRequestApi.Companion companion = InspireRequestApi.LIZ;
                String str = this.$searchWord;
                this.label = 1;
                obj = companion.LJIIJ(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                InspireSearchComponent inspireSearchComponent = this.this$0;
                String str2 = this.$searchWord;
                KProperty<Object>[] kPropertyArr = InspireSearchComponent.o;
                inspireSearchComponent.setState(new ALambdaS21S2000000_9(str2, null, 36));
                return Unit.INSTANCE;
            }
        }
        InspireSearchSugResponse inspireSearchSugResponse = (InspireSearchSugResponse) obj;
        if (inspireSearchSugResponse != null && inspireSearchSugResponse.getStatusCode() == 0) {
            List<SearchSugDetail> sugList = inspireSearchSugResponse.getSugList();
            if (sugList != null) {
                this.this$0.setState(new ALambdaS91S1200000_9(this.$searchWord, (String) sugList, (List<SearchSugDetail>) inspireSearchSugResponse, (InspireSearchSugResponse) 53));
            } else {
                InspireSearchComponent inspireSearchComponent2 = this.this$0;
                String str3 = this.$searchWord;
                LogPb logPb2 = inspireSearchSugResponse.getLogPb();
                if (logPb2 != null) {
                    imprId = logPb2.getImprId();
                }
                KProperty<Object>[] kPropertyArr2 = InspireSearchComponent.o;
                inspireSearchComponent2.setState(new ALambdaS21S2000000_9(str3, imprId, 36));
            }
        } else {
            InspireSearchComponent inspireSearchComponent3 = this.this$0;
            String str4 = this.$searchWord;
            if (inspireSearchSugResponse != null && (logPb = inspireSearchSugResponse.getLogPb()) != null) {
                imprId = logPb.getImprId();
            }
            KProperty<Object>[] kPropertyArr3 = InspireSearchComponent.o;
            inspireSearchComponent3.setState(new ALambdaS21S2000000_9(str4, imprId, 36));
        }
        return Unit.INSTANCE;
    }
}
