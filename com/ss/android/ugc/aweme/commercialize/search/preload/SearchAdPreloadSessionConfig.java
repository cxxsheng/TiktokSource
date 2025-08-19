package com.ss.android.ugc.aweme.commercialize.search.preload;

import X.C1561240qcZ;
import X.C1561390qco;
import X.C1561420qcr;
import X.C1569890qqW;
import X.C1569930qqa;
import X.InterfaceC1561150qcQ;
import X.InterfaceC1570150qqw;
import android.content.Context;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lynx.webview.TTWebSdk;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.FeedAdLandPagePreloadUseHandlerThread;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig;
import com.ss.android.ugc.aweme.commercialize.search.preload.ab.SearchAdLandPagePreloadMemoryLimit;
import com.ss.android.ugc.aweme.commercialize.search.preload.ab.SearchAdLandPagePreloadNetworkLimitType;
import com.ss.android.ugc.aweme.commercialize.search.preload.ab.SearchAdLandPagePreloadPreConnect;
import com.ss.android.ugc.aweme.commercialize.search.preload.ab.SearchAdLynxPagePreloadExp;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.gecko.GeckoXNetImpl;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class SearchAdPreloadSessionConfig extends C1569930qqa {

    /* renamed from: com.ss.android.ugc.aweme.commercialize.search.preload.SearchAdPreloadSessionConfig$3, reason: invalid class name */
    public static final class AnonymousClass3 implements InterfaceC1561150qcQ {
        public AnonymousClass3() {
            C1561240qcZ.LIZJ = "search_aweme_ad";
        }

        @Override // X.InterfaceC1561150qcQ
        public final Function0<GeckoConfig.Builder> LIZIZ() {
            return new ALambdaS862S0100000_31(this, 343);
        }

        @Override // X.InterfaceC1561150qcQ
        public final Context getContext() {
            return AppContextManager.INSTANCE.getApplicationContext();
        }

        @Override // X.InterfaceC1561150qcQ
        public final GeckoXNetImpl LIZ() {
            getContext();
            return new GeckoXNetImpl();
        }

        @Override // X.InterfaceC1561150qcQ
        public final C1561420qcr getConfig() {
            return new C1561420qcr(((Number) SearchAdLandPagePreloadMemoryLimit.LIZ.getValue()).intValue(), ((Number) SearchAdLandPagePreloadNetworkLimitType.LIZ.getValue()).intValue(), ((Boolean) SearchAdLandPagePreloadPreConnect.LIZ.getValue()).booleanValue(), ((Boolean) FeedAdLandPagePreloadUseHandlerThread.LIZ.getValue()).booleanValue(), 24);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchAdPreloadSessionConfig(AwemeRawAd awemeRawAd) {
        List<String> geckoChannel;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        C1569890qqW c1569890qqWLJJIFFI = CommonAdDataBaseUtils.LJJIFFI(awemeRawAd);
        NativeSiteConfig nativeSiteConfig = awemeRawAd.getNativeSiteConfig();
        if (nativeSiteConfig != null) {
            geckoChannel = nativeSiteConfig.getGeckoChannel();
        } else {
            geckoChannel = null;
        }
        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
        String strLJIILJJIL = iAdLandPagePreloadServiceLJIILL != null ? iAdLandPagePreloadServiceLJIILL.LJIILJJIL("lynx_feed") : null;
        if (geckoChannel != null && strLJIILJJIL != null && ((Boolean) SearchAdLynxPagePreloadExp.LIZ.getValue()).booleanValue()) {
            c1569890qqWLJJIFFI.LJIIIZ = new C1561390qco(geckoChannel, strLJIILJJIL);
            c1569890qqWLJJIFFI.LIZJ((String) CollectionsKt___CollectionsKt.getOrNull(geckoChannel, 0));
        }
        super(c1569890qqWLJJIFFI, new ALambdaS915S0100000_31(awemeRawAd, 148), null, new AnonymousClass3(), new InterfaceC1570150qqw() { // from class: X.0qql
            @Override // X.InterfaceC1570150qqw
            public final void preconnectUrl(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                if (TTWebSdk.isTTWebView()) {
                    TTWebSdk.preconnectUrl(url, 5);
                }
            }
        }, 26);
    }
}
