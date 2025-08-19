package com.bytedance.forest.model;

import X.AbstractC1530570pp6;
import X.AbstractC1531060ppt;
import X.C1528390pla;
import X.C1530670ppG;
import X.C1530940pph;
import android.content.res.AssetManager;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.chain.fetchers.CDNFetcher;
import com.bytedance.forest.model.ErrorInfo;
import com.bytedance.forest.pollyfill.ForestNetAPI;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.forest.utils.OfflineUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableBitmap;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public class Response {
    public boolean LIZ;
    public boolean LIZIZ;
    public final Map<String, Long> LIZJ;
    public volatile WebResourceResponse LIZLLL;
    public ForestNetAPI.HttpResponse LJ;
    public Map<String, String> LJFF;
    public String LJI;
    public AbstractC1530570pp6 LJII;
    public WeakReference<AbstractC1530570pp6> LJIIIIZZ;
    public String LJIIIZ;
    public volatile transient SoftReference<CloseableReference<CloseableBitmap>> LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public Request LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public String LJIJI;
    public final C1530670ppG LJIJJ;
    public final ErrorInfo errorInfo;
    public String filePath;
    public ResourceFrom from;
    public boolean isCache;
    public volatile boolean isSucceed;
    public ResourceFrom originFrom;
    public long version;

    public final ErrorInfo getErrorInfo() {
        return this.errorInfo;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final ResourceFrom getFrom() {
        return this.from;
    }

    public final ResourceFrom getOriginFrom() {
        return this.originFrom;
    }

    public final long getVersion() {
        return this.version;
    }

    public final boolean isCache() {
        return this.isCache;
    }

    public final boolean isSucceed() {
        return this.isSucceed;
    }

    public final String LJIIZILJ() {
        return super.toString();
    }

    public final String LIZIZ() {
        if (this.isSucceed) {
            return this.LJIIIZ;
        }
        return null;
    }

    public final CloseableReference<CloseableBitmap> LJ() {
        SoftReference<CloseableReference<CloseableBitmap>> softReference = this.LJIIJ;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public final AbstractC1530570pp6 LJFF() {
        AbstractC1530570pp6 abstractC1530570pp6 = this.LJII;
        if (abstractC1530570pp6 == null) {
            WeakReference<AbstractC1530570pp6> weakReference = this.LJIIIIZZ;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }
        return abstractC1530570pp6;
    }

    public final ForestNetAPI.HttpResponse LIZ() {
        final Map linkedHashMap;
        ForestNetAPI.HttpResponse httpResponse = this.LJ;
        if (httpResponse != null) {
            final int i = httpResponse.LIZ;
            if (i != 304) {
                return httpResponse;
            }
            final String str = httpResponse.LIZIZ;
            Map<String, String> map = this.LJFF;
            if (map == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map)) == null) {
                linkedHashMap = new LinkedHashMap();
            }
            final AbstractC1531060ppt abstractC1531060ppt = httpResponse.LIZLLL;
            final long j = httpResponse.LJ;
            return new ForestNetAPI.HttpResponse(i, str, linkedHashMap, abstractC1531060ppt, j) { // from class: X.0pp7
                @Override // com.bytedance.forest.pollyfill.ForestNetAPI.HttpResponse
                public final InputStream LIZ() {
                    return null;
                }
            };
        }
        return null;
    }

    public final String LIZJ() {
        if (this.isSucceed) {
            String str = this.LJI;
            if (str == null || str.length() == 0) {
                String strLIZLLL = LIZLLL();
                List<String> list = OfflineUtil.LIZ;
                String strLJ = OfflineUtil.LJ(strLIZLLL);
                if (strLJ == null) {
                    strLJ = "unknown";
                }
                this.LJI = strLJ;
            }
            return this.LJI;
        }
        return null;
    }

    public final String LIZLLL() {
        String str = this.filePath;
        if (str != null) {
            List<String> list = OfflineUtil.LIZ;
            String strLIZIZ = OfflineUtil.LIZIZ(str, true);
            if (strLIZIZ != null && StringsKt__StringsKt.contains$default((CharSequence) strLIZIZ, (CharSequence) CDNFetcher.DIR_NAME, false, 2, (Object) null)) {
                return OfflineUtil.LIZIZ(this.LJIILLIIL.getOriginUrl(), false);
            }
            return strLIZIZ;
        }
        List<String> list2 = OfflineUtil.LIZ;
        return OfflineUtil.LIZIZ(this.LJIILLIIL.getOriginUrl(), false);
    }

    public void LJII() {
        try {
            AbstractC1530570pp6 abstractC1530570pp6LJFF = LJFF();
            if (abstractC1530570pp6LJFF != null) {
                abstractC1530570pp6LJFF.tryLoadToMemory$forest_release(this);
                if (!abstractC1530570pp6LJFF.isCacheClear$forest_release()) {
                    return;
                }
            }
            this.isSucceed = false;
            ErrorInfo errorInfo = this.errorInfo;
            ErrorInfo.Type type = ErrorInfo.Type.Pipeline;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch succeeded but IO failed, cache cleared, inMemoryBuffer=");
            sb.append(this.LJII);
            errorInfo.LIZJ(type, 4, StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.for2.mo.Response", "loadToMemory", "java/lang/Throwable", ProfileManager.VERSION);
            this.isSucceed = false;
            ErrorInfo errorInfo2 = this.errorInfo;
            ErrorInfo.Type type2 = ErrorInfo.Type.Pipeline;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fetch succeeded but IO failed, occurred by ");
            sb2.append(th);
            errorInfo2.LIZJ(type2, 4, StringBuilderCache.release(sb2));
        }
    }

    public synchronized InputStream provideInputStream() {
        C1530940pph c1530940pphLIZIZ;
        AbstractC1530570pp6 abstractC1530570pp6;
        InputStream inputStreamProvideInputStream;
        InputStream fileInputStream;
        if (!this.isSucceed) {
            return null;
        }
        Forest forest = this.LJIILLIIL.getForest();
        AbstractC1530570pp6 abstractC1530570pp6LJFF = LJFF();
        if (abstractC1530570pp6LJFF != null) {
            byte[] bArrProvideBytes = abstractC1530570pp6LJFF.provideBytes();
            if (bArrProvideBytes != null) {
                return new ByteArrayInputStream(bArrProvideBytes);
            }
            return abstractC1530570pp6LJFF.provideInputStream(this);
        }
        if ((this.LJIILLIIL.getEnableMemoryCache() || this.LJIILLIIL.getEnableRequestReuse()) && (c1530940pphLIZIZ = forest.getMemoryManager$forest_release().LIZIZ(this.LJIILLIIL.getCacheKey$forest_release(), this.LJIILLIIL.getEnableRequestReuse())) != null && (abstractC1530570pp6 = c1530940pphLIZIZ.a) != null && (inputStreamProvideInputStream = abstractC1530570pp6.provideInputStream(this)) != null) {
            this.LJII = abstractC1530570pp6;
            return inputStreamProvideInputStream;
        }
        forest.getMemoryManager$forest_release().LIZLLL(this.LJIILLIIL.getCacheKey$forest_release());
        String str = this.filePath;
        if (str != null) {
            try {
                if (this.from == ResourceFrom.BUILTIN) {
                    Uri uri = Uri.parse(str);
                    Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
                    if (Intrinsics.areEqual(uri.getScheme(), "file")) {
                        fileInputStream = new FileInputStream(new File(uri.getPath()));
                    } else {
                        AssetManager assets = Forest.Companion.getApp().getAssets();
                        String path = uri.getPath();
                        Intrinsics.checkExpressionValueIsNotNull(path, "uri.path");
                        fileInputStream = assets.open(StringsKt__StringsKt.removePrefix(path, (CharSequence) "/"));
                    }
                } else {
                    fileInputStream = new FileInputStream(new File(str));
                }
                return fileInputStream;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.for2.mo.Response", "provideInputStream", "java/lang/Exception", ProfileManager.VERSION);
                C1530670ppG c1530670ppG = this.LJIJJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error occurs when getting input stream from response, file: ");
                sb.append(str);
                C1530670ppG.LIZ(c1530670ppG, 6, "provideInputStream", StringBuilderCache.release(sb), true, e, null, 32);
            }
        }
        this.LJII = null;
        C1530670ppG.LIZ(this.LJIJJ, 6, "provideInputStream", "fetch succeeded but IO failed", true, null, null, 48);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public byte[] provideBytes() {
        AbstractC1530570pp6 abstractC1530570pp6;
        Object objCreateFailure;
        byte[] bArrProvideBytes;
        byte[] bytes;
        byte[] bArrProvideBytes2;
        byte[] bArr = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Throwable th = null;
        if (!this.isSucceed) {
            return null;
        }
        AbstractC1530570pp6 abstractC1530570pp6LJFF = LJFF();
        if (abstractC1530570pp6LJFF != null && (bArrProvideBytes2 = abstractC1530570pp6LJFF.provideBytes()) != null) {
            return bArrProvideBytes2;
        }
        if (this.from == ResourceFrom.MEMORY || this.LJIILLIIL.getEnableRequestReuse() || this.LJIILLIIL.getEnableMemoryCache()) {
            C1530940pph c1530940pphLIZIZ = this.LJIILLIIL.getForest().getMemoryManager$forest_release().LIZIZ(this.LJIILLIIL.getCacheKey$forest_release(), this.LJIILLIIL.getEnableRequestReuse());
            if (c1530940pphLIZIZ != null && (abstractC1530570pp6 = c1530940pphLIZIZ.a) != null) {
                this.LJII = abstractC1530570pp6;
                byte[] bArrProvideBytes3 = abstractC1530570pp6.provideBytes();
                if (bArrProvideBytes3 != null) {
                    if (this.LJIILLIIL.getEnableRequestReuse()) {
                        this.LJIIJJI = true;
                    }
                    return bArrProvideBytes3;
                }
            }
            AbstractC1530570pp6 abstractC1530570pp6LJFF2 = LJFF();
            if (abstractC1530570pp6LJFF2 != null) {
                this.LJII = abstractC1530570pp6LJFF2;
                byte[] bArrProvideBytes4 = abstractC1530570pp6LJFF2.provideBytes();
                if (bArrProvideBytes4 != null) {
                    return bArrProvideBytes4;
                }
            }
        }
        AbstractC1530570pp6 abstractC1530570pp6LJFF3 = LJFF();
        if (abstractC1530570pp6LJFF3 != null) {
            try {
                abstractC1530570pp6LJFF3.tryLoadToMemory$forest_release(this);
                bArrProvideBytes = abstractC1530570pp6LJFF3.provideBytes();
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.for2.mo.Response", "provideBytes", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (bArrProvideBytes != null) {
                return bArrProvideBytes;
            }
            Result.m1866constructorimpl(null);
            objCreateFailure = null;
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1530670ppG.LIZ(this.LJIJJ, 6, "provideBytes", "error occurred when provide bytes from buffer", true, thM1869exceptionOrNullimpl, null, 32);
            }
        }
        LoaderUtils.INSTANCE.getClass();
        if (isSucceed()) {
            if (getFrom() == ResourceFrom.MEMORY) {
                LogUtils.INSTANCE.getClass();
                LogUtils.LIZJ(null, "resource from memory but call loadAsBytes", null, true, null, "", null);
                getErrorInfo().LIZJ(ErrorInfo.Type.Memory, 2, "resource from memory but call loadAsBytes");
                this.from = getOriginFrom();
            }
            Forest forest = this.LJIILLIIL.getForest();
            InputStream inputStreamProvideInputStream = provideInputStream();
            if (inputStreamProvideInputStream != null) {
                try {
                    bytes = ByteStreamsKt.readBytes(inputStreamProvideInputStream);
                } finally {
                    try {
                        CloseableKt.closeFinally(inputStreamProvideInputStream, null);
                    } finally {
                    }
                }
                CloseableKt.closeFinally(inputStreamProvideInputStream, null);
            } else {
                bytes = null;
            }
            if (bytes != null) {
                return bytes;
            }
            forest.getMemoryManager$forest_release().LIZLLL(this.LJIILLIIL.getCacheKey$forest_release());
        }
        return null;
    }

    public final WebResourceResponse provideWebResourceResponse() {
        boolean z;
        WebResourceResponse webResourceResponseLIZJ = null;
        if (this.isSucceed) {
            WebResourceResponse webResourceResponse = this.LIZLLL;
            if (webResourceResponse != null) {
                webResourceResponseLIZJ = webResourceResponse;
            } else {
                ResourceFrom resourceFrom = this.from;
                if (resourceFrom != null) {
                    int i = C1528390pla.LIZIZ[resourceFrom.ordinal()];
                    if (i != 1) {
                        if (i == 2 || i == 3 || i == 4) {
                            webResourceResponseLIZJ = LJIIIZ(this.filePath);
                        }
                    } else {
                        Uri uri = Uri.parse(this.filePath);
                        Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
                        if (Intrinsics.areEqual(uri.getScheme(), "file")) {
                            webResourceResponseLIZJ = LJIIIZ(uri.getPath());
                        } else {
                            List<String> list = OfflineUtil.LIZ;
                            AssetManager assets = Forest.Companion.getApp().getAssets();
                            String path = uri.getPath();
                            Intrinsics.checkExpressionValueIsNotNull(path, "uri.path");
                            String strRemovePrefix = StringsKt__StringsKt.removePrefix(path, (CharSequence) "/");
                            if (assets != null) {
                                if (strRemovePrefix != null && strRemovePrefix.length() != 0) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (!z) {
                                    String strLJ = OfflineUtil.LJ(OfflineUtil.LIZIZ(strRemovePrefix, true));
                                    if (strLJ == null) {
                                        strLJ = "";
                                    }
                                    webResourceResponseLIZJ = OfflineUtil.LIZJ(strLJ, "", assets.open(strRemovePrefix), strRemovePrefix, null);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (webResourceResponseLIZJ != null) {
            try {
                if (webResourceResponseLIZJ.getResponseHeaders() == null) {
                    webResourceResponseLIZJ.setResponseHeaders(new LinkedHashMap());
                }
                Map<String, String> headers = webResourceResponseLIZJ.getResponseHeaders();
                Intrinsics.checkExpressionValueIsNotNull(headers, "headers");
                headers.put("forest_res_load_start", String.valueOf(((ConcurrentHashMap) this.LIZJ).get("res_load_start")));
                headers.put("forest_res_load_finish", String.valueOf(((ConcurrentHashMap) this.LIZJ).get("res_load_finish")));
                headers.put("forest_res_from", getSourceType(this.from));
                return webResourceResponseLIZJ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.mo.Response", "provideWebResourceResponse", "java/lang/Throwable", ProfileManager.VERSION);
                C1530670ppG c1530670ppG = this.LJIJJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error occur cause by ");
                sb.append(th.getMessage());
                C1530670ppG.LIZ(c1530670ppG, 6, "provideWebResourceResponse", StringBuilderCache.release(sb), false, null, null, 56);
            }
        }
        return webResourceResponseLIZJ;
    }

    public String toString() {
        Integer numValueOf;
        InputStream data;
        Object message;
        InputStream data2;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            sb.append("(request=");
            sb.append(this.LJIILLIIL);
            sb.append(", isSucceed=");
            sb.append(this.isSucceed);
            sb.append(", errorInfo=");
            sb.append(this.errorInfo);
            sb.append(", filePath=");
            sb.append(this.filePath);
            sb.append(", from=");
            sb.append(this.from);
            sb.append(", originFrom=");
            sb.append(this.originFrom);
            sb.append(", isCache=");
            sb.append(this.isCache);
            sb.append(", version=");
            sb.append(this.version);
            sb.append(", successFetcher=");
            sb.append(this.LJIJI);
            sb.append(", isCanceled=");
            sb.append(this.LIZ);
            sb.append(", isRedirection=");
            sb.append(this.LJIJ);
            sb.append(", isNegotiation=");
            sb.append(this.LJIIZILJ);
            sb.append(", httpCode=");
            ForestNetAPI.HttpResponse httpResponse = this.LJ;
            AbstractC1530570pp6 abstractC1530570pp6 = null;
            if (httpResponse != null) {
                numValueOf = Integer.valueOf(httpResponse.LIZ);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", webResourceResponse=");
            sb.append(this.LIZLLL);
            sb.append("(data=");
            WebResourceResponse webResourceResponse = this.LIZLLL;
            if (webResourceResponse != null) {
                data = webResourceResponse.getData();
            } else {
                data = null;
            }
            sb.append(data);
            sb.append(", size=");
            try {
                WebResourceResponse webResourceResponse2 = this.LIZLLL;
                if (webResourceResponse2 != null && (data2 = webResourceResponse2.getData()) != null) {
                    message = Integer.valueOf(data2.available());
                } else {
                    message = null;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.mo.Response", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
                message = th.getMessage();
            }
            sb.append(message);
            sb.append("), image=");
            sb.append(LJ());
            sb.append(", inMemoryBuffer=");
            sb.append(this.LJII);
            sb.append(", weakReferredBuffer=(");
            sb.append(this.LJIIIIZZ);
            sb.append(", ");
            WeakReference<AbstractC1530570pp6> weakReference = this.LJIIIIZZ;
            if (weakReference != null) {
                abstractC1530570pp6 = weakReference.get();
            }
            sb.append(abstractC1530570pp6);
            sb.append("), dataType=");
            sb.append(LIZJ());
            sb.append(", charset=");
            sb.append(LIZIZ());
            sb.append(", isPreloaded=");
            sb.append(this.LJIIJJI);
            sb.append(", isRequestReused=");
            sb.append(this.LJIIL);
            sb.append(", isStreamLoaded=");
            sb.append(this.LJIILIIL);
            sb.append(')');
            return sb.toString();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.for2.mo.Response", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
            C1530670ppG.LIZ(this.LJIJJ, 6, "resp", "Response toString error", true, th2, null, 32);
            return super.toString();
        }
    }

    public final void LJIIJ(boolean z) {
        this.isCache = z;
    }

    public final void LJIIJJI(String str) {
        this.filePath = str;
    }

    public final void LJIIL(ResourceFrom resourceFrom) {
        this.from = resourceFrom;
    }

    public final void LJIILJJIL(ResourceFrom resourceFrom) {
        this.originFrom = resourceFrom;
    }

    public final void LJIILL(boolean z) {
        this.isSucceed = z;
    }

    public final void LJIILLIIL(long j) {
        this.version = j;
    }

    public static File LJIIIIZZ(Response response) {
        String str = response.filePath;
        if (str == null) {
            str = "";
        }
        ResourceFrom resourceFrom = response.from;
        if (resourceFrom != null && C1528390pla.LIZ[resourceFrom.ordinal()] == 1) {
            return new File(str);
        }
        return new File(str);
    }

    public final String getSourceType(ResourceFrom resourceFrom) {
        if (resourceFrom != null) {
            int i = C1528390pla.LIZJ[resourceFrom.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            if (this.isCache) {
                                return "cdn_cache";
                            }
                            return "cdn";
                        }
                        return "unknown";
                    }
                    return "builtin";
                }
                if (this.LJIILL) {
                    return "gecko_offline_cdn";
                }
                if (this.isCache) {
                    return "gecko";
                }
                return "gecko_update";
            }
            return "memory";
        }
        return "unknown";
    }

    public final WebResourceResponse LJIIIZ(String str) {
        boolean z;
        InputStream inputStreamProvideInputStream = provideInputStream();
        if (inputStreamProvideInputStream != null) {
            List<String> list = OfflineUtil.LIZ;
            String strLIZJ = LIZJ();
            String strLIZIZ = LIZIZ();
            if (str != null) {
                try {
                    File file = new File(str);
                    if (file.exists() && !file.isDirectory()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        file = null;
                    }
                    if (file != null) {
                        if (strLIZJ == null) {
                            strLIZJ = OfflineUtil.LJ(OfflineUtil.LIZIZ(str, true));
                        }
                        return OfflineUtil.LIZJ(strLIZJ, strLIZIZ, inputStreamProvideInputStream, str, null);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.for2.ut.OfflineUtil", "lolocres1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(null);
            return null;
        }
        return null;
    }

    public final void LJIILIIL(AbstractC1530570pp6 abstractC1530570pp6) {
        AbstractC1530570pp6 abstractC1530570pp62;
        Object objCreateFailure;
        if (abstractC1530570pp6 == null) {
            AbstractC1530570pp6 abstractC1530570pp63 = this.LJII;
            if (abstractC1530570pp63 != null) {
                this.LJIIIIZZ = new WeakReference<>(abstractC1530570pp63);
            }
            this.LJII = null;
            return;
        }
        if (this.LJII == abstractC1530570pp6) {
            return;
        }
        C1530940pph c1530940pphLIZIZ = this.LJIILLIIL.getForest().getMemoryManager$forest_release().LIZIZ(this.LJIILLIIL.getCacheKey$forest_release(), this.LJIILLIIL.isPreload());
        if (c1530940pphLIZIZ != null) {
            abstractC1530570pp62 = c1530940pphLIZIZ.a;
        } else {
            abstractC1530570pp62 = null;
        }
        if (abstractC1530570pp62 != this.LJII) {
            this.LJIJJ.LIZIZ(4, "setInMemoryBuffer", true, null, "", new ALambdaS862S0100000_31(this, 111));
            try {
                AbstractC1530570pp6 abstractC1530570pp64 = this.LJII;
                if (abstractC1530570pp64 != null) {
                    abstractC1530570pp64.close();
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.mo.Response", "setInMemoryBuffer$forest_release", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                this.LJIJJ.LIZIZ(6, "setInMemoryBuffer", false, thM1869exceptionOrNullimpl, "", new ALambdaS862S0100000_31(this, 110));
            }
        }
        this.LJIJJ.LIZIZ(4, "setInMemoryBuffer", true, null, "", new ALambdaS556S0200000_31(this, abstractC1530570pp6, 11));
        this.LJII = abstractC1530570pp6;
        this.LJIIIIZZ = null;
    }

    public /* synthetic */ Response(Request request, C1530670ppG c1530670ppG) {
        this(request, false, new ErrorInfo(0), null, null, null, false, false, false, 0L, "", c1530670ppG);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Response(Response response, C1530670ppG c1530670ppG) {
        C1530670ppG c1530670ppG2 = c1530670ppG;
        this(new Request(response.LJIILLIIL), response.isSucceed, response.errorInfo, response.filePath, response.from, response.originFrom, response.isCache, response.LJIIZILJ, response.LJIJ, response.version, response.LJIJI, c1530670ppG2 == null ? response.LJIJJ : c1530670ppG2);
        this.LIZ = response.LIZ;
        this.LIZIZ = response.LIZIZ;
        ((ConcurrentHashMap) this.LIZJ).putAll(response.LIZJ);
        this.LIZLLL = response.LIZLLL;
        this.LJ = response.LJ;
        this.LJFF = response.LJFF;
        this.LJI = response.LIZJ();
        this.LJII = response.LJII;
        this.LJIIIIZZ = response.LJIIIIZZ;
        this.LJIIIZ = response.LIZIZ();
        this.LJIIJ = response.LJIIJ;
        this.LJIIJJI = response.LJIIJJI;
        this.LJIIL = response.LJIIL;
        this.LJIILJJIL = response.LJIILJJIL;
        this.LJIILL = response.LJIILL;
    }

    public Response(Request request, boolean z, ErrorInfo errorInfo, String str, ResourceFrom resourceFrom, ResourceFrom resourceFrom2, boolean z2, boolean z3, boolean z4, long j, String str2, C1530670ppG c1530670ppG) {
        this.LJIILLIIL = request;
        this.isSucceed = z;
        this.errorInfo = errorInfo;
        this.filePath = str;
        this.from = resourceFrom;
        this.originFrom = resourceFrom2;
        this.isCache = z2;
        this.LJIIZILJ = z3;
        this.LJIJ = z4;
        this.version = j;
        this.LJIJI = str2;
        this.LJIJJ = c1530670ppG;
        this.LIZJ = new ConcurrentHashMap();
    }
}
