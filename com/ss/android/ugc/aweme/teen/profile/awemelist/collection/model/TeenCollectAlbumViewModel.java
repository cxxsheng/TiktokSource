package com.ss.android.ugc.aweme.teen.profile.awemelist.collection.model;

import X.C1305130jxU;
import Y.AConsumerS115S0100000_28;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.albumfeed.api.TeenAlbumService;
import com.ss.android.ugc.aweme.teen.base.model.TeenCollectAlbumsResponse;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenCollectAlbumViewModel extends ViewModel {
    public static final /* synthetic */ int h = 0;
    public long d;
    public String e;
    public boolean f;
    public final MutableLiveData<Integer> a = new MutableLiveData<>();
    public final MutableLiveData<Integer> b = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final MutableLiveData<C1305130jxU<TeenAlbumInfo>> g = new MutableLiveData<>();

    public final void Yk1() {
        Observable<TeenCollectAlbumsResponse> observableSubscribeOn;
        Observable<TeenCollectAlbumsResponse> observableObserveOn;
        if (this.f) {
            return;
        }
        this.f = true;
        Observable<TeenCollectAlbumsResponse> collectedAlbums = TeenAlbumService.INSTANCE.getCollectedAlbums(this.d, 20, this.e);
        if (collectedAlbums != null && (observableSubscribeOn = collectedAlbums.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 509), 114), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR), 114));
        }
    }

    public final void Zk1() {
        Observable<TeenCollectAlbumsResponse> observableSubscribeOn;
        Observable<TeenCollectAlbumsResponse> observableObserveOn;
        this.d = 0L;
        this.e = null;
        this.f = true;
        Observable<TeenCollectAlbumsResponse> collectedAlbums = TeenAlbumService.INSTANCE.getCollectedAlbums(0L, 20, null);
        if (collectedAlbums != null && (observableSubscribeOn = collectedAlbums.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME), 114), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 512), 114));
        }
    }

    public final void al1(C1305130jxU<TeenAlbumInfo> notifyModel) {
        Intrinsics.checkNotNullParameter(notifyModel, "notifyModel");
        this.g.setValue(notifyModel);
    }
}
