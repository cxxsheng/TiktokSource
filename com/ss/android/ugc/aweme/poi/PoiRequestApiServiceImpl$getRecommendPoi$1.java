package com.ss.android.ugc.aweme.poi;

import X.C1101620efF;
import X.C15C4;
import X.C16B2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.anchor.common.AnchorRepository;
import com.ss.android.ugc.aweme.poi.model.SearchPOI;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.PoiRequestApiServiceImpl$getRecommendPoi$1", f = "PoiRequestApiServiceImpl.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class PoiRequestApiServiceImpl$getRecommendPoi$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C15C4 $callback;
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ String $latitude;
    public final /* synthetic */ String $longitude;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiRequestApiServiceImpl$getRecommendPoi$1(String str, String str2, String str3, C15C4 c15c4, Continuation<? super PoiRequestApiServiceImpl$getRecommendPoi$1> continuation) {
        super(2, continuation);
        this.$longitude = str;
        this.$latitude = str2;
        this.$creationId = str3;
        this.$callback = c15c4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiRequestApiServiceImpl$getRecommendPoi$1(this.$longitude, this.$latitude, this.$creationId, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLIZ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(objLIZ);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(objLIZ);
                AnchorRepository anchorRepository = C16B2.LIZ;
                String str = this.$longitude;
                String str2 = this.$latitude;
                String str3 = this.$creationId;
                this.label = 1;
                try {
                    objLIZ = anchorRepository.LIZ(str, str2, null, null, null, null, null, null, null, null, str3, null, null, null, null, null, null, "effect_poi", null, this);
                    if (objLIZ == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.PoiRequestApiServiceImpl$getRecommendPoi$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                    ((C1101620efF) this.$callback).LIZ.onSuccess(null);
                    return Unit.INSTANCE;
                }
            }
            SearchPOI searchPOI = (SearchPOI) objLIZ;
            try {
                C15C4 c15c4 = this.$callback;
                ((C1101620efF) c15c4).LIZ.onSuccess(searchPOI.getPoiList());
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.PoiRequestApiServiceImpl$getRecommendPoi$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                ((C1101620efF) this.$callback).LIZ.onSuccess(null);
                return Unit.INSTANCE;
            }
        } catch (Exception e3) {
            e = e3;
        }
        return Unit.INSTANCE;
    }
}
