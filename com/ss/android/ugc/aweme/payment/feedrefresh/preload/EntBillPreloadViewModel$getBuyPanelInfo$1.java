package com.ss.android.ugc.aweme.payment.feedrefresh.preload;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.feedrefresh.preload.EntBillPreloadViewModel$getBuyPanelInfo$1", f = "EntBillPreloadViewModel.kt", i = {0, 0, 1, 1, 2, 2}, l = {312, 324, 327, 351}, m = "invokeSuspend", n = {"productId", "requestStartTime", "productId", "requestStartTime", "productId", "requestStartTime"}, s = {"L$0", "J$0", "L$0", "J$0", "L$0", "J$0"})
/* loaded from: classes45.dex */
public final class EntBillPreloadViewModel$getBuyPanelInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aid;
    public final /* synthetic */ String $apiType;
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ int $buySource;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $eventType;
    public final /* synthetic */ Object $videoItemParams;
    public long J$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ EntBillPreloadViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntBillPreloadViewModel$getBuyPanelInfo$1(String str, Aweme aweme, Object obj, EntBillPreloadViewModel entBillPreloadViewModel, String str2, int i, Context context, String str3, Continuation<? super EntBillPreloadViewModel$getBuyPanelInfo$1> continuation) {
        super(2, continuation);
        this.$apiType = str;
        this.$aweme = aweme;
        this.$videoItemParams = obj;
        this.this$0 = entBillPreloadViewModel;
        this.$aid = str2;
        this.$buySource = i;
        this.$context = context;
        this.$eventType = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EntBillPreloadViewModel$getBuyPanelInfo$1(this.$apiType, this.$aweme, this.$videoItemParams, this.this$0, this.$aid, this.$buySource, this.$context, this.$eventType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00dc  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 729
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feedrefresh.preload.EntBillPreloadViewModel$getBuyPanelInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
