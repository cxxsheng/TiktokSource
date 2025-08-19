package com.tt.miniapp.view.webcore.webclient;

import android.util.Log;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginSources;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.bdptask.TracePoint;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.util.MimeTypeUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class PkgSourceInterceptor implements BaseWebInterceptor {
    public final String TAG;
    public final BaseBundleInfo baseBundleInfo;
    public final MiniAppFileDao fileDao;

    private final Chain<PkgReader> loadPkgReader(String str) {
        String strRegularPath = MiniAppSources.regularPath(str);
        String pluginName = PluginFileManager.getPluginName(strRegularPath);
        if (pluginName == null) {
            return Chain.Companion.simple(this.fileDao.getPkgReaderAndCached(this.fileDao.getPkgInfoDependByFilePath(strRegularPath)));
        }
        return PluginSources.loadFileDaoAndCached(this.fileDao.LIZ, pluginName, TriggerType.normal).map(AFLambdaS424S0000000_11.get$arr$(230));
    }

    public PkgSourceInterceptor(BaseBundleInfo baseBundleInfo, MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(baseBundleInfo, "baseBundleInfo");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        this.baseBundleInfo = baseBundleInfo;
        this.fileDao = fileDao;
        this.TAG = "PkgSourceInterceptor";
    }

    private final Chain<byte[]> loadPkgFileData(final String str, final boolean z) {
        return loadPkgReader(str).join(new Function2<Flow, PkgReader, Chain<byte[]>>() { // from class: com.tt.miniapp.view.webcore.webclient.PkgSourceInterceptor.loadPkgFileData.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Chain<byte[]> invoke(Flow flow, PkgReader pkgReader) {
                Flow join = flow;
                PkgReader pkgReader2 = pkgReader;
                Intrinsics.checkNotNullParameter(join, "$this$join");
                Intrinsics.checkNotNullParameter(pkgReader2, "pkgReader");
                String strRegularPath = MiniAppSources.regularPath(str);
                if (z) {
                    return Chain.Companion.simple(pkgReader2.getFileData(strRegularPath));
                }
                return pkgReader2.loadFileData(strRegularPath);
            }
        }).certain((AnonymousClass2) new Function3<Flow, byte[], Throwable, byte[]>() { // from class: com.tt.miniapp.view.webcore.webclient.PkgSourceInterceptor.loadPkgFileData.2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ byte[] invoke(Flow flow, byte[] bArr, Throwable th) {
                Flow certain = flow;
                byte[] bArr2 = bArr;
                Throwable th2 = th;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                if (th2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getPkgFileData error:");
                    sb.append(Log.getStackTraceString(th2));
                    BdpLogger.e("JsLoader", StringBuilderCache.release(sb));
                }
                return bArr2;
            }
        });
    }

    private final InputStream getInputStreamFromLoader(WebView webView, String str) throws IOException {
        byte[] orThrow = loadPkgFileData(str, true).getOrThrow();
        if (orThrow != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(orThrow);
            if (!BdpTrace.ENABLE) {
                return byteArrayInputStream;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get_file_content_from_ttpkg_begin url:");
            sb.append(str);
            TracePoint tracePoint = new TracePoint(StringBuilderCache.release(sb), "", 3);
            LinkedList<TracePoint> linkedListCopyTraceList = BdpTrace.copyTraceList();
            if (linkedListCopyTraceList == null) {
                linkedListCopyTraceList = new LinkedList<>();
            }
            BdpTrace.addNewPointToList(linkedListCopyTraceList, tracePoint);
            PkgSourceInterceptor$getInputStreamFromLoader$streamWrapper$1 pkgSourceInterceptor$getInputStreamFromLoader$streamWrapper$1 = new PkgSourceInterceptor$getInputStreamFromLoader$streamWrapper$1(str, linkedListCopyTraceList, this);
            pkgSourceInterceptor$getInputStreamFromLoader$streamWrapper$1.setInputStream(byteArrayInputStream);
            return pkgSourceInterceptor$getInputStreamFromLoader$streamWrapper$1;
        }
        throw new IOException("interceptLoader_originStream_is_null:realUrl");
    }

    @Override // com.tt.miniapp.view.webcore.webclient.BaseWebInterceptor
    public InterceptorResult handleRequest(WebView view, String urlString) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        if (!StringsKt__StringsJVMKt.startsWith$default(urlString, this.baseBundleInfo.getBaseBundlePath(), false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(urlString, this.baseBundleInfo.getPathFrameUrlPrefix(), false, 2, null)) {
            return null;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.baseBundleInfo.getBaseBundlePath());
            sb.append('/');
            String strRelease = StringBuilderCache.release(sb);
            String realUrl = URI.create(strRelease).relativize(URI.create(urlString)).getPath();
            BdpLogger.i(this.TAG, urlString, strRelease, realUrl);
            HashMap map = new HashMap();
            map.put("Access-Control-Allow-Origin", "*");
            String mimeType = MimeTypeUtil.getMimeType(realUrl);
            Intrinsics.checkNotNullExpressionValue(realUrl, "realUrl");
            return new InterceptorResult(new WebResourceResponse(mimeType, "UTF-8", CameraPositionSearchWaitTime.DEFAULT, "ok", map, getInputStreamFromLoader(view, realUrl)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.v.web8.web10.pkg8", "hre", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.TAG, e);
            InterceptorResult interceptorResult = new InterceptorResult(new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0])));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PkgSourceInterceptor__illegalUrl");
            sb2.append(urlString);
            sb2.append(',');
            sb2.append(Log.getStackTraceString(e));
            interceptorResult.errMsg = StringBuilderCache.release(sb2);
            return interceptorResult;
        }
    }
}
