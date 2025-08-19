package com.ss.android.ugc.aweme.music.network;

import com.ss.android.ugc.aweme.choosemusic.model.MusicSearchSugResponse;
import com.ss.android.ugc.aweme.choosemusic.model.MusicSearchSuggestWordsResponse;
import com.ss.android.ugc.aweme.music.network.bean.AwemeSearchMusicList;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* loaded from: classes38.dex */
public final class SearchMusicApiRx {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(223));

    /* loaded from: classes44.dex */
    public interface API {
        @GET("/aweme/v1/search/sug/")
        Observable<MusicSearchSugResponse> getSearchSugList(@Query("keyword") String str, @Query("source") String str2);

        @GET("/api/suggest_words/?business_id=30087")
        Observable<MusicSearchSuggestWordsResponse> getSearchSugWords(@com.bytedance.retrofit2.http.Query("need_personal_recommend") int i);

        @GET
        Observable<AwemeSearchMusicList> search(@Url String str);
    }
}
