package com.ss.android.ugc.aweme.playlet.playfailed;

import X.C0UJG;
import X.C1680080tiF;
import X.C1680090tiG;
import X.C1691390u0U;
import X.C1972707hK;
import X.C882420Ycn;
import Y.AConsumerS106S0100000_19;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.exp.PlayletPlayFailedRefreshSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.playlet.api.PlayletDetailApi;
import com.ss.android.ugc.aweme.playlet.model.PlayletList;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeriesRefreshVM extends QViewModel {
    public final PlayletDetailApi a = PlayletDetailApi.Companion.LIZ(PlayletDetailApi.LIZ);
    public final MutableLiveData<C1680080tiF> b = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final MutableLiveData<C1680090tiG> d = new MutableLiveData<>();
    public final MutableLiveData<Aweme> e = new MutableLiveData<>();
    public final MutableLiveData<Aweme> f = new MutableLiveData<>();

    public static C1680090tiG Yk1(Aweme aweme, FeedParam feedParam, Map map) {
        String requestId;
        String requestId2;
        String aid;
        LoadResultType loadResultType;
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        LogPbBean logPbBean = new LogPbBean();
        if (aweme != null) {
            requestId2 = aweme.getRequestId();
        } else {
            requestId2 = null;
        }
        logPbBean.setImprId(requestId2);
        c882420Ycn.LJII(logPbBean, requestId);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        String str = "";
        if (aid == null) {
            aid = "";
        }
        map.put("target_aid", aid);
        if (aweme != null) {
            String requestId3 = aweme.getRequestId();
            if (requestId3 != null) {
                str = requestId3;
            }
            map.put("request_id", str);
            if (PlayletPlayFailedRefreshSettings.LIZ().LIZIZ()) {
                if (PlayletPlayFailedUtils.LIZLLL(aweme, "after_single_query_isDataAvailable")) {
                    map.put("has_check_available", ProfileManager.VERSION);
                    C1691390u0U.LIZJ(aweme, feedParam, map);
                    loadResultType = LoadResultType.LOAD_RESULT_SUCESS;
                } else {
                    ALog.e("SeriesRefreshVM", "queryAweme is not available for replacement conditions");
                    map.put("error_msg", "check_invalid");
                    C1691390u0U.LIZIZ(aweme, feedParam, map);
                    loadResultType = LoadResultType.LOAD_RESULT_INVALID;
                }
            } else {
                map.put("has_check_available", "0");
                C1691390u0U.LIZJ(aweme, feedParam, map);
                loadResultType = LoadResultType.LOAD_RESULT_SUCESS;
            }
        } else {
            ALog.e("SeriesRefreshVM", "queryAweme is null");
            map.put("error_msg", "aweme_is_null");
            C1691390u0U.LIZIZ(aweme, feedParam, map);
            loadResultType = LoadResultType.LOAD_RESULT_NULL;
        }
        int i = C0UJG.LIZ[loadResultType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                C1680090tiG c1680090tiG = new C1680090tiG();
                c1680090tiG.LIZIZ = aweme;
                c1680090tiG.LIZ = true;
                c1680090tiG.LIZJ = null;
                return c1680090tiG;
            }
            ApiServerException apiServerException = new ApiServerException(4);
            apiServerException.setErrorMsg("queryAweme is null");
            C1680090tiG c1680090tiG2 = new C1680090tiG();
            c1680090tiG2.LIZIZ = null;
            c1680090tiG2.LIZ = false;
            c1680090tiG2.LIZJ = apiServerException;
            return c1680090tiG2;
        }
        RuntimeException runtimeException = new RuntimeException("queryAweme is not available for replacement conditions");
        C1680090tiG c1680090tiG3 = new C1680090tiG();
        c1680090tiG3.LIZIZ = aweme;
        c1680090tiG3.LIZ = false;
        c1680090tiG3.LIZJ = runtimeException;
        return c1680090tiG3;
    }

    public final void Zk1(Aweme aweme, String str, final Function1<? super Aweme, Unit> function1) {
        long jLongValue;
        String str2 = str;
        if (NetworkStateManager.getInstance().LIZ() && aweme != null) {
            String seriesId = aweme.getSeriesId();
            Long lValueOf = Long.valueOf(aweme.getSeriesCurrentEpisode());
            if (lValueOf.longValue() >= 0) {
                jLongValue = lValueOf.longValue();
            } else {
                jLongValue = 0;
            }
            long j = jLongValue - 1;
            PlayletDetailApi playletDetailApi = this.a;
            if (str2 == null) {
                str2 = "";
            }
            playletDetailApi.getPlayletListAweme(seriesId, j, 1, 2, "default", str2, 1, jLongValue, 0, null, 0, null, 0L, 0, 0, null, null, null, null, null, null, null, null).doOnError(new AConsumerS106S0100000_19((Function1) AFLambdaS383S0000000_25.get$arr$(473), 186)).subscribe(new Observer<PlayletList>() { // from class: X.0en5
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    function1.invoke(null);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.Observer
                public final void onNext(PlayletList playletList) {
                    Object objFirstOrNull;
                    PlayletList list = playletList;
                    Intrinsics.checkNotNullParameter(list, "list");
                    Function1<Aweme, Unit> function12 = function1;
                    List<Aweme> list2 = list.awemeList;
                    if (list2 != null) {
                        objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2);
                    } else {
                        objFirstOrNull = null;
                    }
                    function12.invoke(objFirstOrNull);
                }
            });
            return;
        }
        function1.invoke(null);
    }
}
