package com.tt.miniapp.view.webcore.webclient;

import android.content.Context;
import android.util.Log;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.MimeTypeUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.tt.miniapp.base.path.PathServiceImpl;
import com.tt.miniapp.base.path.PathUtil;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class TTFileInterceptor implements BaseWebInterceptor {
    public final Context context;
    public final MetaInfo metaInfo;

    public final Context getContext() {
        return this.context;
    }

    public final MetaInfo getMetaInfo() {
        return this.metaInfo;
    }

    private final File getBaseDir(String str) {
        if (StringsKt__StringsJVMKt.startsWith$default(str, "ttfile://user", false, 2, null)) {
            return PathUtil.getAppUserDir(this.context, this.metaInfo.appId);
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "ttfile://temp", false, 2, null)) {
            return PathUtil.getAppTempDir(this.context, this.metaInfo.appId);
        }
        Context context = this.context;
        MetaInfo metaInfo = this.metaInfo;
        return PathUtil.getAppInstallDir(context, metaInfo.appId, metaInfo.versionCode);
    }

    public TTFileInterceptor(Context context, MetaInfo metaInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        this.context = context;
        this.metaInfo = metaInfo;
    }

    @Override // com.tt.miniapp.view.webcore.webclient.BaseWebInterceptor
    public InterceptorResult handleRequest(WebView view, String urlString) throws IOException {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        String strRelease = null;
        if (!StringsKt__StringsJVMKt.startsWith$default(urlString, "ttfile", false, 2, null)) {
            return null;
        }
        try {
            File baseDir = getBaseDir(urlString);
            PathServiceImpl.Companion companion = PathServiceImpl.Companion;
            String realPath = companion.toRealPath(this.context, this.metaInfo, urlString);
            File file = new File(realPath);
            String canonicalPath = file.getCanonicalPath();
            Intrinsics.checkNotNullExpressionValue(canonicalPath, "file.canonicalPath");
            String canonicalPath2 = baseDir.getCanonicalPath();
            Intrinsics.checkNotNullExpressionValue(canonicalPath2, "baseFile.canonicalPath");
            if (StringsKt__StringsJVMKt.startsWith$default(canonicalPath, canonicalPath2, false, 2, null) && file.exists() && file.isFile() && companion.isReadable(this.context, this.metaInfo, file)) {
                InputStream inputStreamOpenStream = IOUtils.openStream(file);
                if (inputStreamOpenStream == null) {
                    inputStreamOpenStream = new ByteArrayInputStream(new byte[0]);
                }
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Origin", "*");
                return new InterceptorResult(new WebResourceResponse(MimeTypeUtil.getMimeType(realPath), "UTF-8", CameraPositionSearchWaitTime.DEFAULT, "ok", map, inputStreamOpenStream));
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.v.web8.web10.TTFileInterceptor", "hre", "java/io/IOException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onInterceptRequest ");
            sb.append(Log.getStackTraceString(e));
            strRelease = StringBuilderCache.release(sb);
        }
        InterceptorResult interceptorResult = new InterceptorResult(new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0])));
        interceptorResult.errMsg = strRelease;
        return interceptorResult;
    }
}
