package com.ss.android.ugc.aweme.platform.collect.imp.music;

import X.C0G0A;
import X.InterfaceC1340790kt0;
import Y.AConsumerS97S0100000_9;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.DefaultCollectRequester;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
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

/* loaded from: classes2.dex */
public final class MusicCardCollectRequester extends DefaultCollectRequester<C0G0A, BaseResponse> {
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(349));

    public interface IApi {
        @GET("/aweme/v1/music/collect/")
        Observable<BaseResponse> musicCollect(@Query("music_id") String str, @Query("action") int i, @Query("aweme_id") String str2, @Query(Scene.SCENE_SERVICE) int i2);
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.DefaultCollectRequester
    public final Function0 LIZJ(InterfaceC1340790kt0 interfaceC1340790kt0, final boolean z, String enterFrom, final Function2<? super Boolean, ? super BaseResponse, Unit> function2, Function2 function22) {
        String mid;
        C0G0A collectData = (C0G0A) interfaceC1340790kt0;
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Aweme aweme = collectData.LIZ;
        IApi iApi = (IApi) this.LJFF.getValue();
        Music music = aweme.getMusic();
        if (music == null || (mid = music.getMid()) == null) {
            mid = "";
        }
        return new ALambdaS840S0100000_9(iApi.musicCollect(mid, z ? 1 : 0, "", 155).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectRequester$realRequest$dispose$1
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
        }, 37), new AConsumerS97S0100000_9((Function1) new ALambdaS75S0110000_4(function22, (Function2<? super Boolean, ? super Exception, Unit>) z, true), 37)), 73);
    }
}
