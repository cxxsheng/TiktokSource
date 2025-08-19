package com.ss.android.ugc.aweme.infoSticker;

import X.C0GU1;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.infoSticker.WeatherModel;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import retrofit2.http.GET;

/* loaded from: classes24.dex */
public final class InfoStickerRepository {
    public final C0GU1 LIZ;
    public final RetrofitService LIZIZ;
    public final Queue<Effect> LIZJ;

    public interface RetrofitService {
        @GET("/aweme/v1/info/sticker/")
        ListenableFuture<WeatherModel> getTemperature(@Query("citycode") String str);
    }

    public final MutableLiveData LIZ(String str) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        Futures.addCallback(this.LIZIZ.getTemperature(str), new FutureCallback<WeatherModel>() { // from class: X.0lFQ
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable th) {
                mutableLiveData.setValue(LiveDataWrapper.LIZ(LiveDataWrapper.STATUS.ERROR, th));
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(WeatherModel weatherModel) {
                mutableLiveData.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.SUCCESS, weatherModel));
            }
        }, Task.UI_THREAD_EXECUTOR);
        return mutableLiveData;
    }

    public InfoStickerRepository(Context context) {
        if (StoryOptimizeSwitch.LJII()) {
            this.LIZ = EffectPlatformExtension.LIZLLL();
        } else {
            this.LIZ = EffectPlatformExtension.LIZ(context);
        }
        this.LIZIZ = (RetrofitService) CreativeNetworkFactory.LIZ(AVApiImpl.LIZ().LIZIZ(), RetrofitService.class, 1108, null);
        this.LIZJ = new LinkedBlockingQueue();
    }
}
