package com.ss.android.ugc.aweme.feed.ui;

import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.location.LocationService;
import com.ss.android.ugc.aweme.feed.service.ILocationService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.ui.FamiliarFullFeedFragmentPanel$viewPagerAddPageChangeListener$1$onPageSelected$1", f = "FamiliarFullFeedFragmentPanel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FamiliarFullFeedFragmentPanel$viewPagerAddPageChangeListener$1$onPageSelected$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $position;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarFullFeedFragmentPanel$viewPagerAddPageChangeListener$1$onPageSelected$1(int i, Continuation<? super FamiliarFullFeedFragmentPanel$viewPagerAddPageChangeListener$1$onPageSelected$1> continuation) {
        super(2, continuation);
        this.$position = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FamiliarFullFeedFragmentPanel$viewPagerAddPageChangeListener$1$onPageSelected$1(this.$position, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ILocationService iLocationServiceLIZIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILocationService.class, false);
            if (serviceFromMap != null) {
                iLocationServiceLIZIZ = (ILocationService) serviceFromMap;
            } else {
                iLocationServiceLIZIZ = LocationService.LIZIZ();
            }
            iLocationServiceLIZIZ.LIZ(this.$position, TokenCert.Companion.with("bpea-familiar_feed_tryToLocate_index"));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
