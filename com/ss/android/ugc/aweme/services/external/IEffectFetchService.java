package com.ss.android.ugc.aweme.services.external;

import android.content.Context;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.FetchHotEffectResponse;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes5.dex */
public interface IEffectFetchService {

    /* loaded from: classes44.dex */
    public interface FetchHotEffectListener {
        void onFailed();

        void onSuccess(FetchHotEffectResponse fetchHotEffectResponse);
    }

    void checkCategoryIsUpdate(String str, String str2, Map<String, String> map, ICheckChannelListener iCheckChannelListener);

    void clearListener();

    void downloadEffect(List<? extends Effect> list, IFetchEffectListListener iFetchEffectListListener);

    void downloadMvEffect(Context context, Effect effect, IEffectDownloadProgressListener iEffectDownloadProgressListener);

    void fetchAndDownloadEffectById(String str, IEffectDownloadProgressListener iEffectDownloadProgressListener);

    void fetchAndDownloadEffects(List<String> list, boolean z, IFetchEffectListListener iFetchEffectListListener);

    void fetchAndDownloadProfileEffect(Context context, String str, String str2, String str3, Function2<? super Effect, ? super Effect, Unit> function2);

    void fetchCategoryEffect(String str, String str2, int i, int i2, int i3, String str3, Map<String, String> map, IFetchCategoryEffectListener iFetchCategoryEffectListener);

    void fetchCategoryEffectFromCache(String str, String str2, int i, int i2, int i3, String str3, IFetchCategoryEffectListener iFetchCategoryEffectListener);

    void fetchCategoryPagingEffect(String str, String str2, int i, int i2, int i3, String str3, Map<String, String> map, IFetchCategoryEffectListener iFetchCategoryEffectListener);

    void fetchCategoryPagingEffectFromCache(String str, String str2, int i, int i2, int i3, String str3, Map<String, String> map, IFetchCategoryEffectListener iFetchCategoryEffectListener);

    void fetchEffect(Effect effect, IFetchEffectListener iFetchEffectListener);

    void fetchEffectById(List<String> list, IFetchEffectListByIdsListener iFetchEffectListByIdsListener);

    void fetchEffectModelTask(ReuseMobParamModel reuseMobParamModel);

    void fetchHotEffect(Context context, FetchHotEffectListener fetchHotEffectListener);

    void fetchMvById(Context context, String str, IFetchEffectListByIdsListener iFetchEffectListByIdsListener);

    EffectListResponse getChildrenEffectListResponse();

    Effect getEffect(String str);

    Music getMusic(String str);

    void pausePreloadEffects(String str);

    void preDownloadEffect(String str);

    void preDownloadEffectUGC(String str, String str2);

    void preDownloadMusic(Music music);

    void preFetchBeauty();

    void preloadSticker(int i, String str, Map<String, ? extends Object> map);

    void setChildrenEffectListResponse(EffectListResponse effectListResponse);
}
