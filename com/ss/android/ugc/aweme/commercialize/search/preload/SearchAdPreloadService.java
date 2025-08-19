package com.ss.android.ugc.aweme.commercialize.search.preload;

import X.InterfaceC1570070qqo;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.search.preload.ab.SearchAdLynxPagePreloadExp;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdPreloadService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes26.dex */
public final class SearchAdPreloadService implements ISearchAdPreloadService {
    public static volatile SearchAdPreloadService LIZIZ;
    public final ConcurrentHashMap<AwemeRawAd, InterfaceC1570070qqo> LIZ = new ConcurrentHashMap<>();

    public static SearchAdPreloadService LIZJ() {
        if (LIZIZ == null) {
            synchronized (SearchAdPreloadService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchAdPreloadService();
                }
            }
        }
        return LIZIZ;
    }

    public static ISearchAdPreloadService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchAdPreloadService.class, false);
        if (serviceFromMap != null) {
            return (ISearchAdPreloadService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdPreloadService
    public final void clear(AwemeRawAd awemeRawAd) {
        if (awemeRawAd != null && LIZLLL(awemeRawAd)) {
            LIZ(awemeRawAd).release();
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdPreloadService
    public final void destoryPreload(AwemeRawAd awemeRawAd) {
        if (awemeRawAd != null && LIZLLL(awemeRawAd)) {
            LIZ(awemeRawAd).clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdPreloadService
    public final void fetchWebViewRes(AwemeRawAd awemeRawAd) {
        if (awemeRawAd != null && LIZLLL(awemeRawAd)) {
            LIZ(awemeRawAd).checkUpdate();
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdPreloadService
    public final void preloadWebViewRes(AwemeRawAd awemeRawAd) {
        if (awemeRawAd != null && LIZLLL(awemeRawAd)) {
            LIZ(awemeRawAd).LIZ();
        }
    }

    public static boolean LIZLLL(AwemeRawAd awemeRawAd) {
        if (awemeRawAd != null && awemeRawAd.getPreloadWeb() == 12) {
            return StringExtKt.isNotNullOrEmpty(awemeRawAd.getWebUrl());
        }
        if (((Boolean) SearchAdLynxPagePreloadExp.LIZ.getValue()).booleanValue() && awemeRawAd != null && awemeRawAd.getPreloadWeb() == 9) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdPreloadService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1570070qqo LIZ(com.ss.android.ugc.aweme.feed.model.AwemeRawAd r7) {
        /*
            r6 = this;
            java.lang.String r0 = "awemeRawAd"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = r7.getChannelName()
            r2 = 1
            if (r0 == 0) goto L53
            int r0 = r0.length()
            if (r0 == 0) goto L53
            r0 = 0
        L13:
            r5 = 0
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService r4 = com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl.LJIILL()
            if (r4 == 0) goto L36
            com.ss.android.ugc.aweme.commercialize.feed.preload.PreloadData r0 = r7.getPreloadData()
            if (r0 == 0) goto L51
            java.lang.String r3 = r0.getSiteId()
        L26:
            java.lang.Long r2 = r7.getCreativeId()
            java.lang.String r1 = "feed"
            java.lang.String r0 = r7.getChannelName()
            java.lang.String r2 = r4.LJI(r2, r3, r1, r0)
            if (r2 != 0) goto L38
        L36:
            java.lang.String r2 = "jianzhan"
        L38:
            java.util.concurrent.ConcurrentHashMap<com.ss.android.ugc.aweme.feed.model.AwemeRawAd, X.0qqo> r0 = r6.LIZ
            java.lang.Object r1 = r0.get(r7)
            X.0qqo r1 = (X.InterfaceC1570070qqo) r1
            if (r1 != 0) goto L50
            com.ss.android.ugc.aweme.commercialize.search.preload.SearchAdPreloadSessionConfig r0 = new com.ss.android.ugc.aweme.commercialize.search.preload.SearchAdPreloadSessionConfig
            r0.<init>(r7)
            com.bytedance.android.ad.preload.session.AdPreloadSession r1 = X.C1569900qqX.LIZ(r2, r0, r5)
            java.util.concurrent.ConcurrentHashMap<com.ss.android.ugc.aweme.feed.model.AwemeRawAd, X.0qqo> r0 = r6.LIZ
            r0.put(r7, r1)
        L50:
            return r1
        L51:
            r3 = r5
            goto L26
        L53:
            r0 = 1
            goto L13
        L55:
            java.util.concurrent.ConcurrentHashMap<com.ss.android.ugc.aweme.feed.model.AwemeRawAd, X.0qqo> r0 = r6.LIZ
            java.lang.Object r1 = r0.get(r7)
            X.0qqo r1 = (X.InterfaceC1570070qqo) r1
            if (r1 != 0) goto L6d
            com.ss.android.ugc.aweme.commercialize.search.preload.SearchAdPreloadSessionConfig r0 = new com.ss.android.ugc.aweme.commercialize.search.preload.SearchAdPreloadSessionConfig
            r0.<init>(r7)
            X.0qqo r1 = X.C1569900qqX.LIZIZ(r0, r2, r5)
            java.util.concurrent.ConcurrentHashMap<com.ss.android.ugc.aweme.feed.model.AwemeRawAd, X.0qqo> r0 = r6.LIZ
            r0.put(r7, r1)
        L6d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.search.preload.SearchAdPreloadService.LIZ(com.ss.android.ugc.aweme.feed.model.AwemeRawAd):X.0qqo");
    }
}
