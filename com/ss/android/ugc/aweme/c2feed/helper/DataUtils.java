package com.ss.android.ugc.aweme.c2feed.helper;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttnet.http.RequestContext;
import com.ss.android.ugc.aweme.audio.AudioUtils;
import com.ss.android.ugc.aweme.feed.FeedParamsDelayComposeHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DataUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(474));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(476));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(475));

    public static double LIZ() {
        int iIntValue = ((Number) LIZ.getValue()).intValue();
        Lazy lazy = FeedParamsDelayComposeHelper.LIZ;
        if ((iIntValue & 2) > 0) {
            return 0.0d;
        }
        return AudioUtils.getVolume();
    }

    public static RequestContext LJ() {
        if (!((Boolean) LIZIZ.getValue()).booleanValue() && !((Boolean) LIZJ.getValue()).booleanValue()) {
            return null;
        }
        RequestContext requestContext = new RequestContext();
        requestContext.bypassCookie = true;
        return requestContext;
    }

    public static String LIZIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (TextUtils.isEmpty(eventType)) {
            return "double_column_feed_avatar";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("double_column_feed_avatar_");
        sb.append(eventType);
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (TextUtils.isEmpty(eventType)) {
            return "double_column_feed_cover";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("double_column_feed_cover_");
        sb.append(eventType);
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ(eventType));
        sb.append("_preload");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            if (r5 == 0) goto L39
            boolean r1 = r5.isLive()
            r0 = 1
            if (r1 != r0) goto L39
        L9:
            r4 = 0
            java.lang.String r3 = "homepage_square"
            if (r0 == 0) goto L3b
            if (r5 == 0) goto L37
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r5.getLiveRoom()
            if (r0 == 0) goto L37
            com.bytedance.android.live.api.IImageModel r2 = r0.getCover()
        L1a:
            X.08hE r1 = new X.08hE
            if (r2 == 0) goto L35
            java.lang.String r0 = r2.getUri()
            java.util.List r4 = r2.getUrls()
        L26:
            r1.<init>(r0, r4)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r1)
            java.lang.String r0 = LIZLLL(r3)
            r1.callerId(r0)
            return
        L35:
            r0 = r4
            goto L26
        L37:
            r2 = r4
            goto L1a
        L39:
            r0 = 0
            goto L9
        L3b:
            X.08hE r2 = new X.08hE
            if (r5 == 0) goto L74
            com.ss.android.ugc.aweme.feed.model.Video r0 = r5.getVideo()
            if (r0 == 0) goto L74
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getCover()
            if (r0 == 0) goto L74
            java.lang.String r1 = r0.getUri()
        L4f:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r5.getVideo()
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getCover()
            if (r0 == 0) goto L5f
            java.util.List r4 = r0.getUrlList()
        L5f:
            r2.<init>(r1, r4)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r2)
            java.lang.String r0 = LIZLLL(r3)
            r1.callerId(r0)
            X.C14WT.LIZ(r1)
            r1.loadBitmap()
            return
        L74:
            r1 = r4
            if (r5 == 0) goto L5f
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2feed.helper.DataUtils.LJFF(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
