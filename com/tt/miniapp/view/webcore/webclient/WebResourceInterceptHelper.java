package com.tt.miniapp.view.webcore.webclient;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class WebResourceInterceptHelper {
    public static final WebResourceInterceptHelper INSTANCE = new WebResourceInterceptHelper();
    public static final Lazy interceptEnable$delegate = LazyKt__LazyJVMKt.lazy((WebResourceInterceptHelper$interceptEnable$2) new Function0<Boolean>() { // from class: com.tt.miniapp.view.webcore.webclient.WebResourceInterceptHelper$interceptEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zOptBoolean;
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("web_component_referer_policy_ab");
            if (settingJson != null) {
                zOptBoolean = settingJson.optBoolean("intercept_enable");
            } else {
                zOptBoolean = false;
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });

    public static final class MediaWebResourceRequest implements WebResourceRequest {
        public final String modifiedUrl;
        public final WebResourceRequest originRequest;
        public final boolean shouldAddReferer;

        public final boolean shouldAddReferer() {
            return this.shouldAddReferer;
        }

        @Override // android.webkit.WebResourceRequest
        public boolean hasGesture() {
            return this.originRequest.hasGesture();
        }

        @Override // android.webkit.WebResourceRequest
        public boolean isForMainFrame() {
            return this.originRequest.isForMainFrame();
        }

        @Override // android.webkit.WebResourceRequest
        public boolean isRedirect() {
            return this.originRequest.isRedirect();
        }

        @Override // android.webkit.WebResourceRequest
        public String getMethod() {
            String method = this.originRequest.getMethod();
            Intrinsics.checkNotNullExpressionValue(method, "originRequest.method");
            return method;
        }

        @Override // android.webkit.WebResourceRequest
        public Map<String, String> getRequestHeaders() {
            Map<String, String> requestHeaders = this.originRequest.getRequestHeaders();
            Intrinsics.checkNotNullExpressionValue(requestHeaders, "originRequest.requestHeaders");
            return requestHeaders;
        }

        @Override // android.webkit.WebResourceRequest
        public Uri getUrl() {
            Uri uri = Uri.parse(this.modifiedUrl);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(modifiedUrl)");
            return uri;
        }

        public MediaWebResourceRequest(WebResourceRequest originRequest, String modifiedUrl, boolean z) {
            Intrinsics.checkNotNullParameter(originRequest, "originRequest");
            Intrinsics.checkNotNullParameter(modifiedUrl, "modifiedUrl");
            this.originRequest = originRequest;
            this.modifiedUrl = modifiedUrl;
            this.shouldAddReferer = z;
        }
    }

    public final boolean getInterceptEnable() {
        return ((Boolean) interceptEnable$delegate.getValue()).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00df, code lost:
    
        if (kotlin.text.StringsKt__StringsJVMKt.startsWith$default(r0, "image", false, 2, null) == true) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00be A[Catch: UnsupportedOperationException -> 0x0190, TRY_LEAVE, TryCatch #0 {UnsupportedOperationException -> 0x0190, blocks: (B:6:0x000d, B:18:0x0088, B:20:0x0096, B:23:0x009e, B:29:0x00ab, B:31:0x00be, B:34:0x00c6, B:36:0x00cc, B:38:0x00db), top: B:71:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0138 A[PHI: r6
      0x0138: PHI (r6v3 boolean) = (r6v1 boolean), (r6v0 boolean) binds: [B:65:0x018c, B:54:0x0136] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.webkit.WebResourceRequest parseRealRequest(android.webkit.WebResourceRequest r10, com.bytedance.bdp.appbase.context.BdpAppContext r11) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.view.webcore.webclient.WebResourceInterceptHelper.parseRealRequest(android.webkit.WebResourceRequest, com.bytedance.bdp.appbase.context.BdpAppContext):android.webkit.WebResourceRequest");
    }
}
