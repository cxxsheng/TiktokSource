package com.ss.android.ugc.aweme.poi.anchor.poi.publish;

import X.C1490100olp;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.poi.bean.SearchTab;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension$initComboPoiList$2$1", f = "PoiPublishExtension.kt", i = {}, l = {936}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PoiPublishExtension$initComboPoiList$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $this_apply;
    public int label;
    public final /* synthetic */ PoiPublishExtension this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiPublishExtension$initComboPoiList$2$1(String str, PoiPublishExtension poiPublishExtension, Continuation<? super PoiPublishExtension$initComboPoiList$2$1> continuation) {
        super(2, continuation);
        this.$this_apply = str;
        this.this$0 = poiPublishExtension;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiPublishExtension$initComboPoiList$2$1(this.$this_apply, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objWithContext);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            PoiPublishExtension$initComboPoiList$2$1$poiListInfo$1 poiPublishExtension$initComboPoiList$2$1$poiListInfo$1 = new PoiPublishExtension$initComboPoiList$2$1$poiListInfo$1(this.$this_apply, null);
            this.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, poiPublishExtension$initComboPoiList$2$1$poiListInfo$1, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C1490100olp c1490100olp = (C1490100olp) objWithContext;
        if (c1490100olp != null) {
            PoiPublishExtension poiPublishExtension = this.this$0;
            c1490100olp.LJI = true;
            poiPublishExtension.n.LJIILLIIL(new PoiStruct(), c1490100olp, null, SearchTab.Mix, "", "", null, null, null);
        }
        return Unit.INSTANCE;
    }
}
