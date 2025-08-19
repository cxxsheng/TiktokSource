package com.tt.miniapp.view.webcore.webclient;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.collection.RenamedArraySet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.MimeTypeUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.tt.miniapp.offlinezip.OfflineZipFileHelper;
import com.tt.miniapp.offlinezip.OfflineZipManager;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class OfflineScriptInterceptor implements BaseWebInterceptor {
    public final Context context;
    public final String TAG = "OfflineScriptInterceptor";
    public final String TTOFFLINE_SCHEMA = "ttoffline://";
    public final Lazy offlineFiles$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(640));

    public final Context getContext() {
        return this.context;
    }

    private final RenamedArraySet<String> getOfflineFiles() {
        return (RenamedArraySet) this.offlineFiles$delegate.getValue();
    }

    public OfflineScriptInterceptor(Context context) {
        this.context = context;
    }

    private final byte[] readFileSafely(String str) {
        try {
            return IOUtils.readBytes(str);
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.v.web8.web10.off12", "reafisaf1", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            String str2 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#handleRequest (catch OOM) file=");
            sb.append(str);
            BdpLogger.e(str2, StringBuilderCache.release(sb), e);
            try {
                System.gc();
                return IOUtils.readBytes(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.v.web8.web10.off12", "reafisaf1", "java/lang/Throwable", ProfileManager.VERSION);
                String str3 = this.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#handleRequest (catch tr2) file=");
                sb2.append(str);
                BdpLogger.e(str3, StringBuilderCache.release(sb2), th);
                return null;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.tt.m.v.web8.web10.off12", "reafisaf1", "java/lang/Throwable", ProfileManager.VERSION);
            String str4 = this.TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("#handleRequest (catch tr1) file=");
            sb3.append(str);
            BdpLogger.e(str4, StringBuilderCache.release(sb3), th2);
            return null;
        }
    }

    @Override // com.tt.miniapp.view.webcore.webclient.BaseWebInterceptor
    public InterceptorResult handleRequest(WebView view, String urlString) {
        byte[] fileSafely;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        if (this.context == null || !StringsKt__StringsJVMKt.startsWith$default(urlString, this.TTOFFLINE_SCHEMA, false, 2, null) || urlString.length() <= this.TTOFFLINE_SCHEMA.length()) {
            return null;
        }
        String strSubstring = urlString.substring(this.TTOFFLINE_SCHEMA.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String str = (String) StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{"?"}, false, 0, 6, (Object) null).get(0);
        boolean zContains = getOfflineFiles().contains(str);
        File file = new File(OfflineZipFileHelper.INSTANCE.getOfflineDir(this.context), str);
        if (!zContains) {
            if (file.exists()) {
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "targetFile.absolutePath");
                fileSafely = readFileSafely(absolutePath);
                if (fileSafely != null) {
                    getOfflineFiles().add(str);
                }
            } else {
                String separator = File.separator;
                Intrinsics.checkNotNullExpressionValue(separator, "separator");
                String str2 = (String) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{separator}, false, 0, 6, (Object) null).get(0);
                if (!TextUtils.isEmpty(str2)) {
                    OfflineZipManager.INSTANCE.loadOfflineResource(this.context, str2, "micro_app", null);
                }
                String str3 = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Intercept file not exist: ");
                sb.append(file.getAbsolutePath());
                BdpLogger.e(str3, StringBuilderCache.release(sb));
            }
            return null;
        }
        fileSafely = new byte[0];
        HashMap map = new HashMap();
        map.put("Access-Control-Allow-Origin", "*");
        return new InterceptorResult(new WebResourceResponse(MimeTypeUtil.getMimeType(file), "UTF-8", CameraPositionSearchWaitTime.DEFAULT, "ok", map, new ByteArrayInputStream(fileSafely)));
    }
}
