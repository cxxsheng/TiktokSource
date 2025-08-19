package com.ss.android.ugc.aweme.playlet.preload;

import Y.AConsumerS120S0100000_33;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.playlet.api.CampaignAdExtra;
import com.ss.android.ugc.aweme.playlet.api.PlayletDetailApi;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;

/* loaded from: classes28.dex */
public final class SeriesDataPrefetchManager {
    public static String LIZIZ;
    public static String LIZJ;
    public static Disposable LIZLLL;
    public static final HashMap<String, String> LIZ = new HashMap<>();
    public static final PlayletDetailApi LJ = PlayletDetailApi.Companion.LIZ(PlayletDetailApi.LIZ);

    @JvmStatic
    public static final void LIZ(String str, long j, String str2, boolean z, String str3, CampaignAdExtra campaignAdExtra) {
        if (str != null && str.length() != 0) {
            if (TextUtils.equals(LIZIZ, str) && (LIZLLL != null || StringExtKt.isNotNullOrEmpty(LIZJ))) {
                return;
            }
            HashMap<String, String> map = LIZ;
            if (map.containsKey(str) && AwemeService.LJIJI().getAwemeById(map.get(str)) != null) {
                return;
            }
            Disposable disposable = LIZLLL;
            if (disposable != null) {
                disposable.dispose();
            }
            LIZLLL = null;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prefetch, seriesId: ");
            sb.append(str);
            ALog.i("SeriesDataPrefetchManager", StringBuilderCache.release(sb));
            LIZIZ = str;
            LIZJ = null;
            LIZLLL = LJ.getPlayletListAweme(str, Math.max(j, 1L) - 1, 1, 2, "preload", str2, 0, 0L, z ? 1 : 0, null, 0, campaignAdExtra, 0L, 0, 0, null, null, null, str3, null, null, null, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(234), 78)).doOnError(new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(235), 78)).subscribe();
        }
    }
}
