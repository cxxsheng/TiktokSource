package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.delete;

import X.C0LSB;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.teen.detailfeed.api.TeenDetailApi;
import com.ss.android.ugc.aweme.teen.detailfeed.model.AwemeV1AwemeDeleteResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.teen.detailfeed.mine.work.delete.TeenDetailFeedMineWorkDeleteFragmentVM$deleteAwemeInner$2", f = "TeenDetailFeedMineWorkDeleteFragmentVM.kt", i = {}, l = {GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class TeenDetailFeedMineWorkDeleteFragmentVM$deleteAwemeInner$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AwemeV1AwemeDeleteResponse>, Object> {
    public final /* synthetic */ String $aid;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenDetailFeedMineWorkDeleteFragmentVM$deleteAwemeInner$2(String str, Continuation<? super TeenDetailFeedMineWorkDeleteFragmentVM$deleteAwemeInner$2> continuation) {
        super(2, continuation);
        this.$aid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TeenDetailFeedMineWorkDeleteFragmentVM$deleteAwemeInner$2(this.$aid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AwemeV1AwemeDeleteResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        int i;
        AwemeStatus status;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Aweme awemeById = AwemeService.LJIJI().getAwemeById(this.$aid);
            if (awemeById != null && (status = awemeById.getStatus()) != null) {
                i = status.enableSoftDelete;
            } else {
                i = 0;
            }
            Deferred<AwemeV1AwemeDeleteResponse> deferredDeleteAweme = TeenDetailApi.LIZ.deleteAweme(this.$aid, i);
            this.label = 1;
            obj = deferredDeleteAweme.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AwemeV1AwemeDeleteResponse awemeV1AwemeDeleteResponse = (AwemeV1AwemeDeleteResponse) obj;
        if (awemeV1AwemeDeleteResponse == null) {
            return null;
        }
        String str = this.$aid;
        C0LSB c0lsb = new C0LSB(awemeV1AwemeDeleteResponse, "aid", null);
        JSONObject extraJson = c0lsb.LIZ.getExtraJson();
        if (extraJson != null) {
            extraJson.put(c0lsb.LIZIZ, str);
        }
        return awemeV1AwemeDeleteResponse;
    }
}
