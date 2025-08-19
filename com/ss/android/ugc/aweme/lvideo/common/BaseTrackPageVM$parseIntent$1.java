package com.ss.android.ugc.aweme.lvideo.common;

import X.C09HG;
import android.os.Bundle;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.common.BaseTrackPageVM$parseIntent$1", f = "BaseTrackPageVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class BaseTrackPageVM$parseIntent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bundle $args;
    public int label;
    public final /* synthetic */ BaseTrackPageVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTrackPageVM$parseIntent$1(Bundle bundle, BaseTrackPageVM baseTrackPageVM, Continuation<? super BaseTrackPageVM$parseIntent$1> continuation) {
        super(2, continuation);
        this.$args = bundle;
        this.this$0 = baseTrackPageVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseTrackPageVM$parseIntent$1(this.$args, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C09HG.LJIIIZ(this.$args.getString("tracker_params"), this.this$0.f);
            String str = (String) ((LinkedHashMap) this.this$0.f).get("entrance");
            BaseTrackPageVM baseTrackPageVM = this.this$0;
            if (str == null) {
                str = "lvideo";
            }
            baseTrackPageVM.getClass();
            baseTrackPageVM.a = str;
            BaseTrackPageVM baseTrackPageVM2 = this.this$0;
            baseTrackPageVM2.b = (String) ((LinkedHashMap) baseTrackPageVM2.f).get("parent_group_id");
            BaseTrackPageVM baseTrackPageVM3 = this.this$0;
            baseTrackPageVM3.c = (String) ((LinkedHashMap) baseTrackPageVM3.f).get("parent_author_id");
            BaseTrackPageVM baseTrackPageVM4 = this.this$0;
            baseTrackPageVM4.d = (String) ((LinkedHashMap) baseTrackPageVM4.f).get("parent_video_is_following");
            BaseTrackPageVM baseTrackPageVM5 = this.this$0;
            baseTrackPageVM5.Yk1(this.$args, baseTrackPageVM5.f);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
