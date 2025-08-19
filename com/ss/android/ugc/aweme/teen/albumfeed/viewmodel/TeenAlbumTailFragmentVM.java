package com.ss.android.ugc.aweme.teen.albumfeed.viewmodel;

import Y.AConsumerS92S0100000_4;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.albumfeed.api.TeenAlbumApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TeenAlbumTailFragmentVM extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final MutableLiveData<List<TeenAlbumInfo>> a = new MutableLiveData<>();
    public final MutableLiveData<Integer> b = new MutableLiveData<>();

    public final void Yk1(TeenAlbumInfo teenAlbumInfo, String str, Function0<Unit> function0) {
        String albumId;
        if (teenAlbumInfo != null && (albumId = teenAlbumInfo.getAlbumId()) != null && albumId.length() != 0) {
            Lazy lazy = TeenAlbumApi.LIZ;
            Intrinsics.checkNotNullParameter(albumId, "albumId");
            ((TeenAlbumApi.ITeenAlbumApi) TeenAlbumApi.LIZ.getValue()).fetchRecommendAlbum(albumId, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS477S0200000_4(this, (TeenAlbumTailFragmentVM) function0, (Function0<Unit>) 110), 41), new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4(this, 716), 41));
        }
    }
}
