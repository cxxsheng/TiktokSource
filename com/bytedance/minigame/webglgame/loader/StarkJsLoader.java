package com.bytedance.minigame.webglgame.loader;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.webglgame.service.path.UnityWebGLGamePathUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.jsbridge.JsFileFromInfo;
import com.tt.miniapp.jsbridge.JsFileSourceHelper;
import com.tt.miniapp.jsbridge.JsLoaderBase;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.MiniAppJsLoader;
import java.io.File;
import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class StarkJsLoader extends MiniAppJsLoader {
    public static final Companion Companion = new Companion();
    public static final String TAG = "StarkJsLoader";

    public static final class Companion {
    }

    @Override // com.tt.miniapp.jsbridge.JsLoaderBase
    public String getSchemePathPrefix() {
        return "scfile://";
    }

    private final boolean isNative() {
        try {
            return ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).isNativeGame(getMiniFileDao().metaInfo);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.web4.loa.sta15", "isNative", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    public final String getAppId() {
        Object objCreateFailure;
        try {
            objCreateFailure = getMiniFileDao().metaInfo.appId;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.web4.loa.sta15", "gappid", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            BdpLogger.e(TAG, "getAppId error", thM1869exceptionOrNullimpl);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        return (String) objCreateFailure;
    }

    public final String getVersion() {
        Object objCreateFailure;
        try {
            objCreateFailure = getMiniFileDao().metaInfo.version;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.web4.loa.sta15", "gve", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            BdpLogger.e(TAG, "getAppId error", thM1869exceptionOrNullimpl);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        return (String) objCreateFailure;
    }

    public final String getVersionType() {
        Object objCreateFailure;
        try {
            objCreateFailure = getMiniFileDao().metaInfo.getVersionType().name();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.web4.loa.sta15", "gvety", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            BdpLogger.e(TAG, "getAppId error", thM1869exceptionOrNullimpl);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        return (String) objCreateFailure;
    }

    private final Chain<JsLoaderBase.JsData> loadSync(String str) {
        return Chain.Companion.create().join(new ALambdaS230S1100000_11(str, this, 67));
    }

    private final byte[] decodeDataUrl(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" decodeDataUrl: ");
        sb.append(str);
        BdpLogger.i(TAG, StringBuilderCache.release(sb));
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "base64,", 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            BdpLogger.w(TAG, "data url decode not base64");
            return null;
        }
        try {
            String strSubstring = str.substring(iIndexOf$default + 7);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return Base64.decode(strSubstring, 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.web4.loa.sta15", "decdur", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("data url decode throw exception ");
            sb2.append(e);
            BdpLogger.w(TAG, StringBuilderCache.release(sb2));
            return null;
        }
    }

    @Override // com.tt.miniapp.jsbridge.JsLoaderBase
    public Chain<JsLoaderBase.AsyncLoadData> asyncLoadUrl(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" asyncLoadUrl: ");
        sb.append(path);
        BdpLogger.i(TAG, StringBuilderCache.release(sb));
        if (StringsKt__StringsJVMKt.startsWith$default(path, "data://", false, 2, null)) {
            byte[] bArrDecodeDataUrl = decodeDataUrl(path);
            if (bArrDecodeDataUrl == null) {
                Chain.Companion companion = Chain.Companion;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("data url ");
                sb2.append(path);
                sb2.append(" parse error");
                return companion.simple(new JsLoaderBase.AsyncLoadData(null, null, new IOException(StringBuilderCache.release(sb2))));
            }
            return Chain.Companion.simple(new JsLoaderBase.AsyncLoadData(bArrDecodeDataUrl, null, null));
        }
        return super.asyncLoadUrl(path);
    }

    @Override // com.tt.miniapp.jsbridge.JsLoaderBase
    public Uri redirectUrl(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        BdpLogger.i("JsLoaderBase", "loader_redirectUrl: ", str);
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "https", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "data://", false, 2, null)) {
            if (!StringsKt__StringsJVMKt.startsWith$default(str, getSchemePathPrefix(), false, 2, null)) {
                return null;
            }
            File file = new File(UnityWebGLGamePathUtil.toRealPath(getAppId(), getVersionType(), getVersion(), str));
            if (!file.exists()) {
                return null;
            }
            return Uri.fromFile(file);
        }
        return Uri.parse(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StarkJsLoader(Context context, JsRuntime jsRuntime) {
        super(context, jsRuntime);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
    }

    @Override // com.tt.miniapp.jsbridge.JsLoaderBase
    public Uri getAbsolutePath(String str, int i) {
        if (str == null) {
            Uri EMPTY = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            return EMPTY;
        }
        Uri uriFromFile = Uri.fromFile(new File(UnityWebGLGamePathUtil.toRealPath(getAppId(), getVersionType(), getVersion(), str)));
        Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(File(realPath))");
        return uriFromFile;
    }

    @Override // com.tt.miniapp.jsbridge.JsLoaderBase
    public Chain<JsLoaderBase.JsData> loadPkgFileData(String path, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" loadPkgFileData: ");
        sb.append(path);
        BdpLogger.i(TAG, StringBuilderCache.release(sb));
        JsFileSourceHelper jsFileSourceHelper = JsFileSourceHelper.INSTANCE;
        JsFileFromInfo pathFrom = jsFileSourceHelper.parsePathFrom(path);
        if (jsFileSourceHelper.isFromInBundleLib(pathFrom.from)) {
            return getBaseBundleJsFile(pathFrom);
        }
        if (!isNative()) {
            return loadSync(path);
        }
        return Chain.Companion.simple(new JsLoaderBase.JsData(null, "native type can not use asyncLoadPkgFile", null, null));
    }
}
