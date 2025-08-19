package com.ss.android.ugc.aweme.lvideo.theater.guide;

import X.C09I5;
import X.C09I9;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LVTBaseResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.guide.TheaterGuideComponent$sendAdd$2", f = "TheaterGuideComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class TheaterGuideComponent$sendAdd$2 extends SuspendLambda implements Function2<C09I5<? extends LVTBaseResponse>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ String $previousPage;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterGuideComponent$sendAdd$2(String str, String str2, Continuation<? super TheaterGuideComponent$sendAdd$2> continuation) {
        super(2, continuation);
        this.$previousPage = str;
        this.$enterFrom = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TheaterGuideComponent$sendAdd$2 theaterGuideComponent$sendAdd$2 = new TheaterGuideComponent$sendAdd$2(this.$previousPage, this.$enterFrom, continuation);
        theaterGuideComponent$sendAdd$2.L$0 = obj;
        return theaterGuideComponent$sendAdd$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C09I5<? extends LVTBaseResponse> c09i5, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c09i5, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object logPB;
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C09I5 c09i5 = (C09I5) this.L$0;
            String str2 = this.$previousPage;
            String str3 = this.$enterFrom;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (c09i5 instanceof C09I9) {
                logPB = ((LVTBaseResponse) ((C09I9) c09i5).LIZIZ).getLogPB();
            } else {
                logPB = "";
            }
            eventMapBuilderNewBuilder.appendParam("log_pb", logPB);
            eventMapBuilderNewBuilder.appendParam("previous_page", str2);
            eventMapBuilderNewBuilder.appendParam("enter_from", str3);
            eventMapBuilderNewBuilder.appendParam("section", "button");
            eventMapBuilderNewBuilder.appendParam("button_name", "add_lvideo_homepage");
            if (com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJ(c09i5)) {
                str = "success";
            } else {
                str = "fail";
            }
            eventMapBuilderNewBuilder.appendParam("click_result", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("lv_button_click_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.guide.TheaterGuideComponent", "com.ss.android.ugc.aweme.lvideo.theater.guide.TheaterGuideComponent$sendAdd$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
