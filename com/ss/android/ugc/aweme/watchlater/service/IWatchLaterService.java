package com.ss.android.ugc.aweme.watchlater.service;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes42.dex */
public interface IWatchLaterService {
    Object LIZ(Context context, Aweme aweme, boolean z, boolean z2, Map<String, ? extends Object> map, Continuation<? super Boolean> continuation);

    void LIZIZ(Context context, List<? extends Aweme> list, Bundle bundle);

    boolean LIZJ(Aweme aweme);

    IWatchLaterNetApiService LIZLLL();

    boolean LJ(long j, Aweme aweme);

    void LJFF();

    boolean LJI();

    void LJII(Context context, Bundle bundle, List<? extends Aweme> list, boolean z);

    void LJIIIIZZ(String str);

    boolean LJIIIZ(String str);

    void LJIIJ();

    boolean LJIIJJI();

    boolean enable();
}
