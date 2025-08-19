package com.tt.miniapp.jsbridge;

import O.O;
import X.C471900IVt;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginSources;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS142S1000000_11;
import kotlin.jvm.internal.ALambdaS145S1000000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* loaded from: classes4.dex */
public class JsLoaderBase {
    public static final Companion Companion = new Companion();
    public static final OkHttpClient okhttpClient = new OkHttpClient();
    public final BaseBundleModel baseBundle;
    public final Context context;
    public MiniAppFileDao mMiniFileDao;

    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getOkhttpClient$annotations() {
        }
    }

    public String getSchemePathPrefix() {
        return "ttfile://";
    }

    public enum LoadScriptErrorCode {
        FILE_NOT_FOUNT(0),
        NO_PKG(1),
        OTHER(6),
        SUB_PKG_ERROR(7),
        INTERNAL_ERROR(8);

        public final int code;

        public final int getCode() {
            return this.code;
        }

        LoadScriptErrorCode(int i) {
            this.code = i;
        }
    }

    public final BaseBundleModel getBaseBundle() {
        return this.baseBundle;
    }

    public final Context getContext() {
        return this.context;
    }

    public final MiniAppFileDao getMiniFileDao() throws IOException {
        MiniAppFileDao miniAppFileDao = this.mMiniFileDao;
        if (miniAppFileDao != null) {
            return miniAppFileDao;
        }
        throw new IOException("not bind MiniFileDao.");
    }

    public final MiniAppFileDao getMiniFileDaoForTest() throws IOException {
        MiniAppFileDao miniAppFileDao = this.mMiniFileDao;
        if (miniAppFileDao != null) {
            return miniAppFileDao;
        }
        throw new IOException("not bind MiniFileDao.");
    }

    public final void bindFileDao(MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        this.mMiniFileDao = fileDao;
    }

    public final Uri loadMedia(String str) {
        return redirectUrl(str);
    }

    public final Chain<JsData> getBaseBundleJsFileForTest(JsFileFromInfo fromInfo) {
        Intrinsics.checkNotNullParameter(fromInfo, "fromInfo");
        return getBaseBundleJsFile(fromInfo);
    }

    private final Chain<JsData> getIndustrySdkJsFile(JsFileFromInfo jsFileFromInfo) {
        return Chain.Companion.create().map(new ALambdaS948S0100000_11(jsFileFromInfo, 523));
    }

    public final Chain<JsData> getBaseBundleJsFile(JsFileFromInfo fromInfo) {
        Intrinsics.checkNotNullParameter(fromInfo, "fromInfo");
        return Chain.Companion.create().map(new ALambdaS587S0200000_11(fromInfo, this, 208));
    }

    private final Chain<PkgReader> getCachePkgReader(String str) {
        String strRegularPath = MiniAppSources.regularPath(str);
        String pluginName = PluginFileManager.getPluginName(strRegularPath);
        if (pluginName == null) {
            return Chain.Companion.create().map(new ALambdaS230S1100000_11(this, strRegularPath, 91));
        }
        return PluginSources.loadFileDaoAndCached(this.context, pluginName, TriggerType.normal).map(AFLambdaS424S0000000_11.get$arr$(187));
    }

    public final Chain<AsyncLoadData> asyncLoadPkgFile(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        BdpLogger.i("JsLoaderBase", "loader_load: ", path);
        return loadPkgFileData(path, false, false).map(new ALambdaS230S1100000_11(this, path, 90));
    }

    public final Chain<PkgReader> loadPkgReader(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String strRegularPath = MiniAppSources.regularPath(path);
        String pluginName = PluginFileManager.getPluginName(strRegularPath);
        if (pluginName == null) {
            return Chain.Companion.create().map(new ALambdaS230S1100000_11(this, strRegularPath, 94));
        }
        return PluginSources.loadFileDaoAndCached(this.context, pluginName, TriggerType.normal).map(AFLambdaS424S0000000_11.get$arr$(188));
    }

    private final String getExtractFile(String str) {
        Chain map;
        String strRegularPath = MiniAppSources.regularPath(str);
        String pluginName = PluginFileManager.getPluginName(strRegularPath);
        if (pluginName == null) {
            map = Chain.Companion.create().map(new ALambdaS230S1100000_11(this, strRegularPath, 92));
        } else {
            map = PluginSources.loadFileDaoAndCached(this.context, pluginName, TriggerType.normal).map(new ALambdaS142S1000000_11(strRegularPath, 51));
        }
        return (String) map.certain((AnonymousClass3) new Function3<Flow, String, Throwable, String>() { // from class: com.tt.miniapp.jsbridge.JsLoaderBase.getExtractFile.3
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ String invoke(Flow flow, String str2, Throwable th) {
                Flow certain = flow;
                String str3 = str2;
                Throwable th2 = th;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                if (th2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("syncExtractFile error:");
                    sb.append(Log.getStackTraceString(th2));
                    BdpLogger.e("JsLoaderBase", StringBuilderCache.release(sb));
                }
                return str3;
            }
        }).getOrNull();
    }

    public Chain<AsyncLoadData> asyncLoadUrl(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        BdpLogger.i("JsLoaderBase", "loader_loadUrl: ", path);
        if (StringsKt__StringsJVMKt.startsWith$default(path, getSchemePathPrefix(), false, 2, null)) {
            return asyncLoadPkgFile(path);
        }
        try {
            Request.Builder builder = new Request.Builder();
            builder.url(path);
            Request requestBuild = builder.build();
            if (requestBuild != null) {
                Chain<Object> chainCreate = Chain.Companion.create();
                chainCreate.runOnIO();
                return chainCreate.map(new ALambdaS180S1200000_11(this, path, requestBuild, 36));
            }
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.j.jsl", "aslour", "java/lang/RuntimeException", ProfileManager.VERSION);
            BdpLogger.e("JsLoaderBase", e);
        }
        return Chain.Companion.simple(new AsyncLoadData(null, null, new IOException(O.C("unexpected url: ", path))));
    }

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
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null)) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, getSchemePathPrefix(), false, 2, null)) {
                File file = new File(PathUtil.toRealPath(this.context, getMiniFileDao().metaInfo, str));
                if (!file.exists()) {
                    return null;
                }
                return Uri.fromFile(file);
            }
            String extractFile = getExtractFile(str);
            if (extractFile == null) {
                return null;
            }
            File file2 = new File(extractFile);
            if (!file2.exists()) {
                return null;
            }
            return Uri.fromFile(file2);
        }
        return Uri.parse(str);
    }

    public JsLoaderBase(Context context, BaseBundleModel baseBundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        this.context = context;
        this.baseBundle = baseBundle;
    }

    public Uri getAbsolutePath(String str, int i) {
        Uri uriFromFile = Uri.fromFile(new File(PathUtil.toRealPath(this.context, getMiniFileDao().metaInfo, str)));
        Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(File(realPath))");
        return uriFromFile;
    }

    public static final class AsyncLoadData {
        public final byte[] data;
        public final IOException err;
        public final File file;

        public final byte[] component1() {
            return this.data;
        }

        public final File component2() {
            return this.file;
        }

        public final IOException component3() {
            return this.err;
        }

        public final AsyncLoadData copy(byte[] bArr, File file, IOException iOException) {
            return new AsyncLoadData(bArr, file, iOException);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AsyncLoadData)) {
                return false;
            }
            AsyncLoadData asyncLoadData = (AsyncLoadData) obj;
            return Intrinsics.areEqual(this.data, asyncLoadData.data) && Intrinsics.areEqual(this.file, asyncLoadData.file) && Intrinsics.areEqual(this.err, asyncLoadData.err);
        }

        public int hashCode() {
            byte[] bArr = this.data;
            int iHashCode = (bArr == null ? 0 : Arrays.hashCode(bArr)) * 31;
            File file = this.file;
            int iHashCode2 = (iHashCode + (file == null ? 0 : file.hashCode())) * 31;
            IOException iOException = this.err;
            return iHashCode2 + (iOException != null ? iOException.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AsyncLoadData(data=");
            sb.append(Arrays.toString(this.data));
            sb.append(", file=");
            sb.append(this.file);
            sb.append(", err=");
            sb.append(this.err);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public AsyncLoadData(byte[] bArr, File file, IOException iOException) {
            this.data = bArr;
            this.file = file;
            this.err = iOException;
        }
    }

    public Chain<JsData> loadPkgFileData(final String path, final boolean z, final boolean z2) {
        Chain<PkgReader> chainLoadPkgReader;
        Intrinsics.checkNotNullParameter(path, "path");
        JsFileSourceHelper jsFileSourceHelper = JsFileSourceHelper.INSTANCE;
        JsFileFromInfo pathFrom = jsFileSourceHelper.parsePathFrom(path);
        if (jsFileSourceHelper.isFromInBundleLib(pathFrom.from)) {
            return getBaseBundleJsFile(pathFrom);
        }
        if (jsFileSourceHelper.isFromInManual(pathFrom.from)) {
            return Chain.Companion.simple(new JsData(new byte[0], "success", path, null));
        }
        if (jsFileSourceHelper.isFromInIndustry(pathFrom.from)) {
            return getIndustrySdkJsFile(pathFrom);
        }
        if (z2) {
            chainLoadPkgReader = getCachePkgReader(path);
        } else {
            chainLoadPkgReader = loadPkgReader(path);
        }
        return chainLoadPkgReader.join(new Function2<Flow, PkgReader, Chain<JsData>>() { // from class: com.tt.miniapp.jsbridge.JsLoaderBase.loadPkgFileData.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Chain<JsData> invoke(Flow flow, PkgReader pkgReader) {
                JsData jsData;
                String str;
                Flow join = flow;
                PkgReader pkgReader2 = pkgReader;
                Intrinsics.checkNotNullParameter(join, "$this$join");
                if (pkgReader2 == null) {
                    Chain.Companion companion = Chain.Companion;
                    StringBuilder sb = StringBuilderCache.get();
                    if (z2) {
                        str = "not loaded pkg";
                    } else {
                        str = "no pkg";
                    }
                    sb.append(str);
                    sb.append(':');
                    sb.append(path);
                    return companion.simple(new JsData(null, StringBuilderCache.release(sb), null, LoadScriptErrorCode.SUB_PKG_ERROR));
                }
                String strRegularPath = MiniAppSources.regularPath(path);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if ((pkgReader2 instanceof C471900IVt) && StringsKt__StringsJVMKt.endsWith$default(path, "app-service.js", false, 2, null) && Intrinsics.areEqual(pkgReader2.LJJII.getValue(), path)) {
                    objectRef.element = pkgReader2.LJJII.getValue();
                }
                if (z) {
                    byte[] fileData = pkgReader2.getFileData(strRegularPath);
                    if (fileData != null) {
                        jsData = new JsData(fileData, "success", (String) objectRef.element, null);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("no file:");
                        sb2.append(strRegularPath);
                        jsData = new JsData(null, StringBuilderCache.release(sb2), null, LoadScriptErrorCode.FILE_NOT_FOUNT);
                    }
                    return Chain.Companion.simple(jsData);
                }
                return pkgReader2.loadFileData(strRegularPath).map(new ALambdaS230S1100000_11(strRegularPath, (String) objectRef, (Ref.ObjectRef<String>) 93));
            }
        }).certain(new ALambdaS145S1000000_11(path, 3));
    }

    public static final class JsData {
        public final byte[] data;
        public final LoadScriptErrorCode errorCode;
        public final String keyJsPath;
        public final String msg;

        public final byte[] component1() {
            return this.data;
        }

        public final String component2() {
            return this.msg;
        }

        public final String component3() {
            return this.keyJsPath;
        }

        public final LoadScriptErrorCode component4() {
            return this.errorCode;
        }

        public final JsData copy(byte[] bArr, String msg, String str, LoadScriptErrorCode loadScriptErrorCode) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new JsData(bArr, msg, str, loadScriptErrorCode);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof JsData)) {
                return false;
            }
            JsData jsData = (JsData) obj;
            return Intrinsics.areEqual(this.data, jsData.data) && Intrinsics.areEqual(this.msg, jsData.msg) && Intrinsics.areEqual(this.keyJsPath, jsData.keyJsPath) && this.errorCode == jsData.errorCode;
        }

        public int hashCode() {
            byte[] bArr = this.data;
            int iHashCode = (((bArr == null ? 0 : Arrays.hashCode(bArr)) * 31) + this.msg.hashCode()) * 31;
            String str = this.keyJsPath;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            LoadScriptErrorCode loadScriptErrorCode = this.errorCode;
            return iHashCode2 + (loadScriptErrorCode != null ? loadScriptErrorCode.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("JsData(data=");
            sb.append(Arrays.toString(this.data));
            sb.append(", msg=");
            sb.append(this.msg);
            sb.append(", keyJsPath=");
            sb.append(this.keyJsPath);
            sb.append(", errorCode=");
            sb.append(this.errorCode);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public JsData(byte[] bArr, String msg, String str, LoadScriptErrorCode loadScriptErrorCode) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.data = bArr;
            this.msg = msg;
            this.keyJsPath = str;
            this.errorCode = loadScriptErrorCode;
        }
    }
}
