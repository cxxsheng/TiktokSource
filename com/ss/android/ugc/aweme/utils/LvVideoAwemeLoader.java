package com.ss.android.ugc.aweme.utils;

import Y.AConsumerS127S0100000_40;
import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.network.RelatedApi;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS37S0000100_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class LvVideoAwemeLoader {
    public static final LruCache<String, Aweme> LIZ = new LruCache<>(5);
    public static String LIZIZ;

    public static void LIZ(String aid, String str) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aid);
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(strRelease, LIZIZ)) {
            return;
        }
        LIZIZ = strRelease;
        long jCurrentTimeMillis = System.currentTimeMillis();
        RelatedApi.LIZ.getClass();
        RelatedApi relatedApiLIZIZ = RelatedApi.Companion.LIZIZ();
        if (str == null) {
            str = "";
        }
        relatedApiLIZIZ.loadProfileVideoCard(aid, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS37S0000100_40(jCurrentTimeMillis, 1), 77), new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(NitaOptAB.OPEN_ALL), 77));
    }
}
