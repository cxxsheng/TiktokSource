package com.tt.miniapp.video.plugin.feature.poster;

import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Base64;
import android.util.Size;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.network.BdpHostResponse;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.util.UriUtil;
import com.tt.miniapp.jsworker.preload.WebImageCachePool;
import java.util.Map;
import java.util.regex.Matcher;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;

/* loaded from: classes43.dex */
public class PosterLayoutImageRequest {

    public static class PosterLayoutImageResponse {
        public Bitmap bitmap;
        public int sourceType;
    }

    private WebResourceRequest generateWebResourceRequest(final Uri uri) {
        return new WebResourceRequest() { // from class: com.tt.miniapp.video.plugin.feature.poster.PosterLayoutImageRequest.1
            @Override // android.webkit.WebResourceRequest
            public String getMethod() {
                return null;
            }

            @Override // android.webkit.WebResourceRequest
            public Map<String, String> getRequestHeaders() {
                return null;
            }

            @Override // android.webkit.WebResourceRequest
            public boolean hasGesture() {
                return false;
            }

            @Override // android.webkit.WebResourceRequest
            public boolean isForMainFrame() {
                return false;
            }

            @Override // android.webkit.WebResourceRequest
            public boolean isRedirect() {
                return false;
            }

            @Override // android.webkit.WebResourceRequest
            public Uri getUrl() {
                return uri;
            }
        };
    }

    public static Bitmap getBitmapFromBase64(Uri uri) {
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("data:([^;]+);base64,(.*)").matcher(uri.toString());
            if (matcher.matches()) {
                byte[] bArrDecode = Base64.decode(matcher.group(2), 0);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode, 0, bArrDecode.length);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.vi.plu.fea.pos4.pos5", "gbitfbas2", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getBitmapFromBase64 failed! ");
            sb.append(th.getMessage());
            sb.append(" ");
            sb.append(uri);
            BdpLogger.e("video_PosterLayout", StringBuilderCache.release(sb));
            return null;
        }
    }

    private Bitmap scaleBitmap(Bitmap bitmap, Size size) {
        if (bitmap != null && size != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int width2 = size.getWidth();
            int height2 = size.getHeight();
            if (width <= width2 && height <= height2) {
                return bitmap;
            }
            float f = width;
            float f2 = width2 / f;
            float f3 = height;
            float fMin = Math.min(f2, height2 / f3);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, (int) (f * fMin), (int) (f3 * fMin), true);
        }
        return bitmap;
    }

    private Bitmap requestBitmapByUri(Uri uri, PosterLayoutImageResponse posterLayoutImageResponse) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = null;
        if (uri == null) {
            return null;
        }
        try {
            if (UriUtil.isDataUri(uri)) {
                return getBitmapFromBase64(uri);
            }
            WebImageCachePool webImageCachePool = WebImageCachePool.INSTANCE;
            if (webImageCachePool.getUseTTNetOkHttp()) {
                BdpHostResponse bdpHostResponseExecute = ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).newCall(webImageCachePool.newRequestWithOk(uri.toString(), false, null)).execute();
                if (!bdpHostResponseExecute.isSuccessful() || bdpHostResponseExecute.getBody() == null) {
                    return null;
                }
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(bdpHostResponseExecute.getBody().getRealStream());
                posterLayoutImageResponse.sourceType = 1000;
                bdpHostResponseExecute.getBody().safeClose();
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream2;
            }
            Request.Builder builder = new Request.Builder();
            builder.get();
            builder.url(uri.toString());
            Response responseExecute = webImageCachePool.getClient().newCall(builder.build()).execute();
            if (responseExecute.isSuccessful() && responseExecute.body() != null) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(responseExecute.body().byteStream());
                posterLayoutImageResponse.sourceType = 0;
            }
            Util.closeQuietly(responseExecute);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.vi.plu.fea.pos4.pos5", "rebitburi", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestBitmapByUri failed! ");
            sb.append(th.getMessage());
            sb.append(" ");
            sb.append(uri);
            BdpLogger.e("video_PosterLayout", StringBuilderCache.release(sb));
            BdpLogger.printStacktrace(th);
            return null;
        }
    }

    public PosterLayoutImageResponse getBitmapFromCache(BdpAppContext bdpAppContext, Uri uri, String str, Size size) {
        Bitmap bitmapRequestBitmapByUri;
        if (bdpAppContext != null && uri != null && str != null) {
            PosterLayoutImageResponse posterLayoutImageResponse = new PosterLayoutImageResponse();
            WebResourceResponse webImageCacheResp = WebImageCachePool.getWebImageCacheResp(bdpAppContext, generateWebResourceRequest(uri), AppConfigParser.getPagePath(str), false);
            if (webImageCacheResp != null && webImageCacheResp.getData() != null) {
                bitmapRequestBitmapByUri = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(webImageCacheResp.getData());
                posterLayoutImageResponse.sourceType = 1;
            } else {
                bitmapRequestBitmapByUri = requestBitmapByUri(uri, posterLayoutImageResponse);
            }
            posterLayoutImageResponse.bitmap = scaleBitmap(bitmapRequestBitmapByUri, size);
            return posterLayoutImageResponse;
        }
        return null;
    }
}
