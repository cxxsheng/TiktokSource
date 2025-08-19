package com.ss.android.ugc.aweme.longervideo.landscape.model;

import X.C414090G5k;
import X.InterfaceC1340790kt0;
import Y.AConsumerS97S0100000_9;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.DefaultCollectRequester;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS75S0110000_4;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public final class LongVideoCollectRequester extends DefaultCollectRequester<C414090G5k, BaseResponse> {
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(318));

    public interface IApi {
        @POST("/aweme/v1/lvideo/collect/")
        Single<BaseResponse> collectLongVideo(@Query("album_id") String str, @Query("action") int i);
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.DefaultCollectRequester
    public final Function0 LIZJ(InterfaceC1340790kt0 interfaceC1340790kt0, final boolean z, String enterFrom, final Function2<? super Boolean, ? super BaseResponse, Unit> function2, Function2 function22) {
        C414090G5k collectData = (C414090G5k) interfaceC1340790kt0;
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        String strId = collectData.id();
        if (strId.length() == 0) {
            function22.invoke(Boolean.FALSE, new Exception("invalid id"));
            return AFLambdaS305S0000000_9.get$arr$(319);
        }
        Disposable disposableSubscribe = ((IApi) this.LJFF.getValue()).collectLongVideo(strId, z ? 1 : 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.longervideo.landscape.model.LongVideoCollectRequester$realRequest$response$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                BaseResponse baseResponse2 = baseResponse;
                Function2<Boolean, BaseResponse, Unit> function23 = function2;
                if (function23 != null) {
                    Boolean boolValueOf = Boolean.valueOf(z);
                    Intrinsics.checkNotNull(baseResponse2);
                    function23.invoke(boolValueOf, baseResponse2);
                }
                return Unit.INSTANCE;
            }
        }, 35), new AConsumerS97S0100000_9((Function1) new ALambdaS75S0110000_4(function22, (Function2<? super Boolean, ? super Exception, Unit>) z, true), 35));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return new ALambdaS840S0100000_9(disposableSubscribe, 66);
    }
}
