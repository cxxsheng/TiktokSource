package com.ss.android.ugc.aweme.feed;

import X.C997103oM;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.cache.experiment.BootFeedMarkExp;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes21.dex */
public class FeedPreloadEnsureInterceptor implements Interceptor {
    public static void LIZ(List<Header> list) {
        String str = (String) BootFeedMarkExp.LIZ.getValue();
        if (!TextUtils.isEmpty(str)) {
            FeedCacheLoader.LIZ.getClass();
            if (TextUtils.isEmpty(FeedCacheLoader.LJFF())) {
                Header header = new Header("rpc-persist-lane-c-feed", str);
                ArrayList arrayList = (ArrayList) list;
                if (arrayList.contains(header)) {
                    return;
                }
                arrayList.add(header);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0059  */
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.retrofit2.SsResponse intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.FeedPreloadEnsureInterceptor.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
    }

    public static void LIZIZ(long j, String str) {
        C997103oM.LIZ.LJ(SystemClock.uptimeMillis() - j, str);
    }
}
