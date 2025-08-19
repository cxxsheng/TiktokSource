package com.ss.android.ugc.aweme.rewarded_ad.download;

import X.C12VK;
import X.C12VO;
import X.C12VQ;
import X.C19807512Va;
import X.C19807612Vb;
import X.C19808712Vm;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class RewardedAdDownloadHelperKt {
    public static final void replaceBackUrlForDownloadModelIfNeed(DownloadModel downloadModel) {
        String openUrl;
        if (downloadModel instanceof AdDownloadModel) {
            AdDownloadModel adDownloadModel = (AdDownloadModel) downloadModel;
            DeepLink deepLink = adDownloadModel.getDeepLink();
            if (deepLink != null) {
                openUrl = deepLink.getOpenUrl();
            } else {
                openUrl = null;
            }
            if (openUrl != null && StringsKt__StringsKt.contains$default((CharSequence) openUrl, (CharSequence) "__back_url__", false, 2, (Object) null)) {
                C12VO c12vo = new C12VO();
                c12vo.LIZ.LIZIZ = adDownloadModel.getId();
                String logExtra = adDownloadModel.getLogExtra();
                Intrinsics.checkNotNullExpressionValue(logExtra, "getLogExtra(...)");
                c12vo.LJFF(logExtra);
                String openUrl2 = adDownloadModel.getDeepLink().getOpenUrl();
                Intrinsics.checkNotNullExpressionValue(openUrl2, "getOpenUrl(...)");
                c12vo.LIZ.LJFF = openUrl2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("snssdk");
                sb.append(AppContextManager.INSTANCE.getAppId());
                sb.append("://adx");
                String rawBackUrl = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(rawBackUrl, "rawBackUrl");
                c12vo.LIZ.LJII = rawBackUrl;
                C12VK c12vkLIZ = c12vo.LIZ();
                C12VQ c12vq = new C12VQ();
                c12vq.LIZ.LIZLLL = "landing_ad";
                C19807512Va c19807512Va = new C19807512Va(c12vkLIZ, c12vq.LIZ());
                adDownloadModel.getDeepLink().setOpenUrl(C19808712Vm.LIZJ(c19807512Va));
                C19807612Vb.LIZ.getClass();
                C19807612Vb.LIZ(c19807512Va);
            }
        }
    }
}
