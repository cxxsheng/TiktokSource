package com.ss.android.ugc.aweme.search.vision.result.v1;

import O.O;
import X.C0K75;
import X.C1168290gOm;
import X.C1184050goC;
import X.C877770YOu;
import X.C894550YwM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1$onRequestComplete$1$1", f = "PhotoSearchModelV1.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class PhotoSearchModelV1$onRequestComplete$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ PhotoEnterModel $it;
    public int label;
    public final /* synthetic */ PhotoSearchModelV1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoSearchModelV1$onRequestComplete$1$1(PhotoEnterModel photoEnterModel, PhotoSearchModelV1 photoSearchModelV1, Continuation<? super PhotoSearchModelV1$onRequestComplete$1$1> continuation) {
        super(2, continuation);
        this.$it = photoEnterModel;
        this.this$0 = photoSearchModelV1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhotoSearchModelV1$onRequestComplete$1$1(this.$it, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C894550YwM c894550YwMLJJIJIL;
        CachalotContext cachalotContext;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                String searchImageUrl = this.$it.getSearchImageUrl();
                if (searchImageUrl == null) {
                    searchImageUrl = this.$it.getLocalFilePath();
                }
                C0K75.LIZLLL(searchImageUrl);
                ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                if (iCommodityBusinessServiceLIZ != null && (c894550YwMLJJIJIL = iCommodityBusinessServiceLIZ.LJJIJIL(new JSONObject(), "searchTransferRefreshForPhoto")) != null && (cachalotContext = C1168290gOm.LIZ) != null) {
                    cachalotContext.LJI(c894550YwMLJJIJIL);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.PhotoSearchModelV1$onRequestComplete$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                new StringBuilder();
                C1184050goC.LIZIZ(O.C(this.this$0.d, ": onRequestComplete, try to saveEcomPhotoSearchHistory failed"));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
