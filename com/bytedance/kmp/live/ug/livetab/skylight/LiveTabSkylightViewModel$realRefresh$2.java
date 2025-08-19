package com.bytedance.kmp.live.ug.livetab.skylight;

import X.C384370EvQ;
import com.bytedance.kmp.live.bean.base.LiveResponse;
import com.bytedance.kmp.live.bean.live_tab.LiveTabData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightViewModel$realRefresh$2", f = "LiveTabSkylightViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LiveTabSkylightViewModel$realRefresh$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LiveTabData $liveTab;
    public final /* synthetic */ C384370EvQ $refreshInfo;
    public final /* synthetic */ LiveResponse<LiveTabData> $response;
    public int label;
    public final /* synthetic */ LiveTabSkylightViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabSkylightViewModel$realRefresh$2(LiveResponse<LiveTabData> liveResponse, LiveTabSkylightViewModel liveTabSkylightViewModel, LiveTabData liveTabData, C384370EvQ c384370EvQ, Continuation<? super LiveTabSkylightViewModel$realRefresh$2> continuation) {
        super(2, continuation);
        this.$response = liveResponse;
        this.this$0 = liveTabSkylightViewModel;
        this.$liveTab = liveTabData;
        this.$refreshInfo = c384370EvQ;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveTabSkylightViewModel$realRefresh$2(this.$response, this.this$0, this.$liveTab, this.$refreshInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x013b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightViewModel$realRefresh$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
