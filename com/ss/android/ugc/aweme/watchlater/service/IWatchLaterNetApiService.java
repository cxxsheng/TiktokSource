package com.ss.android.ugc.aweme.watchlater.service;

import bolts.Task;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.watchlater.network.model.response.WatchLaterStruct;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes45.dex */
public interface IWatchLaterNetApiService {
    Task<WatchLaterStruct> LIZ(Map<String, ? extends Object> map);

    Object LIZIZ(Map<String, ? extends Object> map, Continuation<? super List<? extends Aweme>> continuation);

    Object LIZJ(Map<String, ? extends Object> map, Continuation<? super WatchLaterStruct> continuation);

    Object LIZLLL(List list, Continuation continuation);

    Object LJ(Map<String, ? extends Object> map, Continuation<? super WatchLaterStruct> continuation);
}
