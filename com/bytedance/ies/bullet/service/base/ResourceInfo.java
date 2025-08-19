package com.bytedance.ies.bullet.service.base;

import X.C1530180poT;
import Y.ACallableS16S1300000_31;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.ies.argus.api.ArgusResourceType;
import com.bytedance.ies.bullet.kit.resourceloader.loggger.Logger;
import com.bytedance.ies.bullet.kit.resourceloader.loggger.RLLogger;
import com.bytedance.ies.bullet.kit.resourceloader.model.RLChannelBundleModel;
import com.bytedance.ies.bullet.kit.resourceloader.monitor.RLReportInfo;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes26.dex */
public class ResourceInfo {
    public static final Companion Companion = new Companion();
    public String accessKey;
    public ArgusResourceType argusResourceType;
    public String buldinFailedMessage;
    public String bundle;
    public byte[] byteArray;
    public String cacheKey;
    public String cdnFailedMessage;
    public String cdnSafeUrl;
    public String channel;
    public RLReportInfo commonReportInfo;
    public boolean enableMemory;
    public String filePath;
    public InputStream fileStream;
    public ResourceFrom from;
    public String geckoFailMessage;
    public boolean isCache;
    public boolean isFromMemory;
    public LoaderName loaderName;
    public List<String> loaders;
    public String memoryCachePriority;
    public String memoryMessage;
    public RLChannelBundleModel model;
    public RLReportInfo performanceInfo;
    public JSONArray pipelineStatus;
    public String preloadFailMessage;
    public String resTag;
    public String sdkVersion;
    public String sessionId;
    public final Uri srcUri;
    public long startLoadTime;
    public boolean statisic;
    public String successLoader;
    public ResourceType type;
    public boolean usePreloadCache;
    public long version;
    public WebResourceResponse webResourceResponse;

    public static final class Companion {
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ResourceType.values().length];
            try {
                iArr[ResourceType.ASSET.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.ResourceInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ResourceFrom.values().length];
            try {
                iArr2[ResourceFrom.GECKO.ordinal()] = 1;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.bul.se.ba.ResourceInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr2[ResourceFrom.BUILTIN.ordinal()] = 2;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.ie.bul.se.ba.ResourceInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr2[ResourceFrom.CDN.ordinal()] = 3;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.ie.bul.se.ba.ResourceInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr2[ResourceFrom.LOCAL_FILE.ordinal()] = 4;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.ie.bul.se.ba.ResourceInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr2[ResourceFrom.PRELOAD.ordinal()] = 5;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.b.ie.bul.se.ba.ResourceInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final ArgusResourceType getArgusResourceType() {
        return this.argusResourceType;
    }

    public final String getBuldinFailedMessage() {
        return this.buldinFailedMessage;
    }

    public final String getBundle() {
        return this.bundle;
    }

    public final byte[] getByteArray() {
        return this.byteArray;
    }

    public final String getCacheKey() {
        return this.cacheKey;
    }

    public final String getCdnFailedMessage() {
        return this.cdnFailedMessage;
    }

    public final String getCdnSafeUrl() {
        return this.cdnSafeUrl;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final RLReportInfo getCommonReportInfo() {
        return this.commonReportInfo;
    }

    public final boolean getEnableMemory() {
        return this.enableMemory;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final InputStream getFileStream() {
        return this.fileStream;
    }

    public final ResourceFrom getFrom() {
        return this.from;
    }

    public final String getGeckoFailMessage() {
        return this.geckoFailMessage;
    }

    public final LoaderName getLoaderName() {
        return this.loaderName;
    }

    public final List<String> getLoaders() {
        return this.loaders;
    }

    public final String getMemoryCachePriority() {
        return this.memoryCachePriority;
    }

    public final String getMemoryMessage() {
        return this.memoryMessage;
    }

    public final RLChannelBundleModel getModel() {
        return this.model;
    }

    public final RLReportInfo getPerformanceInfo() {
        return this.performanceInfo;
    }

    public final JSONArray getPipelineStatus() {
        return this.pipelineStatus;
    }

    public final String getPreloadFailMessage() {
        return this.preloadFailMessage;
    }

    public final String getResTag() {
        return this.resTag;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final Uri getSrcUri() {
        return this.srcUri;
    }

    public final long getStartLoadTime() {
        return this.startLoadTime;
    }

    public final boolean getStatisic() {
        return this.statisic;
    }

    public final String getSuccessLoader() {
        return this.successLoader;
    }

    public final ResourceType getType() {
        return this.type;
    }

    public final boolean getUsePreloadCache() {
        return this.usePreloadCache;
    }

    public final long getVersion() {
        return this.version;
    }

    public final WebResourceResponse getWebResourceResponse() {
        return this.webResourceResponse;
    }

    public final boolean isCache() {
        return this.isCache;
    }

    public final boolean isFromMemory() {
        return this.isFromMemory;
    }

    public final InputStream provideResourceInputStream() {
        final InputStream inputStreamProvideInputStream = provideInputStream();
        if (inputStreamProvideInputStream == null) {
            return null;
        }
        if (inputStreamProvideInputStream instanceof C1530180poT) {
            return inputStreamProvideInputStream;
        }
        return new InputStream(this, inputStreamProvideInputStream) { // from class: X.0poT
            public final ResourceInfo a;
            public final InputStream b;
            public boolean c;
            public final List<Byte> d;
            public boolean e;

            @Override // java.io.InputStream
            public final int available() throws Exception {
                try {
                    return this.b.available();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.res1.res6", "ava", "java/lang/Exception", ProfileManager.VERSION);
                    LIZ(e);
                    throw e;
                }
            }

            @Override // java.io.InputStream
            public final boolean markSupported() throws Exception {
                try {
                    return this.b.markSupported();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.res1.res6", "marsup1", "java/lang/Exception", ProfileManager.VERSION);
                    LIZ(e);
                    throw e;
                }
            }

            @Override // java.io.InputStream
            public final void reset() throws Exception {
                try {
                    this.b.reset();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.res1.res6", "res6", "java/lang/Exception", ProfileManager.VERSION);
                    LIZ(e);
                    throw e;
                }
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws Exception {
                try {
                    this.b.close();
                    if (this.c) {
                        if ((Intrinsics.areEqual(this.a.getResTag(), "template") || Intrinsics.areEqual(this.a.getResTag(), "external_js")) && this.e) {
                            C1529780pnp.LJ.getClass();
                            C1529780pnp c1529780pnpLIZ = C1529800pnr.LIZ();
                            ResourceInfo info = this.a;
                            List<Byte> origin = this.d;
                            c1529780pnpLIZ.getClass();
                            Intrinsics.checkNotNullParameter(info, "info");
                            Intrinsics.checkNotNullParameter(origin, "origin");
                            String cacheKey = info.getCacheKey();
                            if (cacheKey == null) {
                                cacheKey = "";
                            }
                            if (cacheKey.length() != 0) {
                                ArrayList arrayList = (ArrayList) origin;
                                if (!arrayList.isEmpty()) {
                                    Task.call(new ACallableS16S1300000_31(info, arrayList, c1529780pnpLIZ, cacheKey, 4), Task.BACKGROUND_EXECUTOR);
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.res1.res6", "clo", "java/lang/Exception", ProfileManager.VERSION);
                    LIZ(e);
                    throw e;
                }
            }

            @Override // java.io.InputStream
            public final int read() throws Exception {
                try {
                    int i = this.b.read();
                    if (!this.a.getEnableMemory()) {
                        this.e = false;
                        return i;
                    }
                    if (i != -1) {
                        C1529780pnp.LJ.getClass();
                        if (C1529800pnr.LIZ().LIZIZ(this.a) == null) {
                            try {
                                ((ArrayList) this.d).add(Byte.valueOf((byte) i));
                                return i;
                            } catch (OutOfMemoryError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.res1.res6", "rea", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                                ((ArrayList) this.d).clear();
                                this.e = false;
                            }
                        }
                    }
                    return i;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.bul.ki.res1.res6", "rea", "java/lang/Exception", ProfileManager.VERSION);
                    LIZ(e2);
                    throw e2;
                }
            }

            public final void LIZ(Exception exc) {
                this.c = false;
                RLLogger.INSTANCE.getClass();
                RLLogger.LIZJ("ResourceInputStream: onException", exc);
            }

            @Override // java.io.InputStream
            public final void mark(int i) throws Exception {
                try {
                    this.b.mark(i);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.res1.res6", "mar", "java/lang/Exception", ProfileManager.VERSION);
                    LIZ(e);
                    throw e;
                }
            }

            @Override // java.io.InputStream
            public final long skip(long j) throws Exception {
                try {
                    return this.b.skip(j);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.res1.res6", "sk", "java/lang/Exception", ProfileManager.VERSION);
                    LIZ(e);
                    throw e;
                }
            }

            @Override // java.io.InputStream
            public final int read(byte[] bArr) throws Exception {
                try {
                    int i = this.b.read(bArr);
                    if (!this.a.getEnableMemory()) {
                        this.e = false;
                        return i;
                    }
                    if (bArr != null && bArr.length != 0 && i > 0) {
                        C1529780pnp.LJ.getClass();
                        if (C1529800pnr.LIZ().LIZIZ(this.a) == null) {
                            try {
                                if (i == bArr.length) {
                                    ((ArrayList) this.d).addAll(ArraysKt___ArraysKt.toList(bArr));
                                    return i;
                                }
                                ((ArrayList) this.d).addAll(ArraysKt___ArraysKt.toList(bArr).subList(0, i));
                                return i;
                            } catch (OutOfMemoryError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.res1.res6", "rea", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                                ((ArrayList) this.d).clear();
                                this.e = false;
                            }
                        }
                    }
                    return i;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.bul.ki.res1.res6", "rea", "java/lang/Exception", ProfileManager.VERSION);
                    LIZ(e2);
                    throw e2;
                }
            }

            {
                Intrinsics.checkNotNullParameter(this, "info");
                Intrinsics.checkNotNullParameter(inputStreamProvideInputStream, "origin");
                this.a = this;
                this.b = inputStreamProvideInputStream;
                this.c = true;
                this.d = new ArrayList();
                this.e = true;
            }

            @Override // java.io.InputStream
            public final int read(byte[] bArr, int i, int i2) throws Exception {
                try {
                    int i3 = this.b.read(bArr, i, i2);
                    if (!this.a.getEnableMemory()) {
                        this.e = false;
                        return i3;
                    }
                    if (bArr != null && bArr.length != 0 && i3 > 0) {
                        C1529780pnp.LJ.getClass();
                        if (C1529800pnr.LIZ().LIZIZ(this.a) == null) {
                            try {
                                if (i3 == bArr.length) {
                                    ((ArrayList) this.d).addAll(ArraysKt___ArraysKt.toList(bArr));
                                    return i3;
                                }
                                ((ArrayList) this.d).addAll(ArraysKt___ArraysKt.toList(bArr).subList(0, i3));
                                return i3;
                            } catch (OutOfMemoryError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.res1.res6", "rea", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                                ((ArrayList) this.d).clear();
                                this.e = false;
                            }
                        }
                    }
                    return i3;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.bul.ki.res1.res6", "rea", "java/lang/Exception", ProfileManager.VERSION);
                    LIZ(e2);
                    throw e2;
                }
            }
        };
    }

    public final InputStream provideInputStream() {
        String str = this.filePath;
        if (str == null) {
            str = "";
        }
        File file = new File(str);
        InputStream inputStream = this.fileStream;
        if (inputStream == null) {
            if (file.exists() && !file.isDirectory()) {
                return new FileInputStream(file);
            }
            return null;
        }
        return inputStream;
    }

    public final String getStatisticFrom() {
        int i;
        if (this.usePreloadCache) {
            return "preload";
        }
        ResourceFrom resourceFrom = this.from;
        if (resourceFrom == null) {
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$1[resourceFrom.ordinal()];
            if (i == 1) {
                if (this.isCache) {
                    return "gecko";
                }
                return "geckoUpdate";
            }
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i == 5) {
                        return "preload";
                    }
                    return "custom";
                }
            } else {
                if (this.isCache) {
                    return "cdnCache";
                }
                return "cdn";
            }
        } else if (this.type == ResourceType.ASSET) {
            return "buildIn";
        }
        return BuiltinFetcher.BUILTIN_DIR;
    }

    public byte[] provideByteArray() {
        if (this.byteArray != null) {
            RLLogger rLLogger = RLLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("命中内存缓存 ByteArray, ");
            sb.append(this.resTag);
            sb.append(", ");
            sb.append(this.srcUri);
            sb.append(", ");
            sb.append(this.filePath);
            String msg = StringBuilderCache.release(sb);
            rLLogger.getClass();
            Intrinsics.checkNotNullParameter(msg, "msg");
            Logger logger = RLLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[ResourceLoader] PreloadV2 ");
            sb2.append(msg);
            logger.d(StringBuilderCache.release(sb2));
            return this.byteArray;
        }
        InputStream inputStreamProvideInputStream = provideInputStream();
        if (inputStreamProvideInputStream != null) {
            return ByteStreamsKt.readBytes(inputStreamProvideInputStream);
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[srcUri=");
        sb.append(this.srcUri);
        sb.append(", filePath=");
        sb.append(this.filePath);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(",from=");
        sb.append(this.from);
        sb.append(", fileStream=");
        sb.append(this.fileStream);
        sb.append(", model=");
        sb.append(this.model);
        sb.append(", accessKey=");
        sb.append(this.accessKey);
        sb.append("}]");
        return StringBuilderCache.release(sb);
    }

    public final void setByteArray(byte[] bArr) {
        this.byteArray = bArr;
    }

    public final void setCache(boolean z) {
        this.isCache = z;
    }

    public final void setCacheKey(String str) {
        this.cacheKey = str;
    }

    public final void setCdnSafeUrl(String str) {
        this.cdnSafeUrl = str;
    }

    public final void setEnableMemory(boolean z) {
        this.enableMemory = z;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public final void setFileStream(InputStream inputStream) {
        this.fileStream = inputStream;
    }

    public final void setFrom(ResourceFrom resourceFrom) {
        this.from = resourceFrom;
    }

    public final void setFromMemory(boolean z) {
        this.isFromMemory = z;
    }

    public final void setGeckoFailMessage(String str) {
        this.geckoFailMessage = str;
    }

    public final void setMemoryCachePriority(String str) {
        this.memoryCachePriority = str;
    }

    public final void setModel(RLChannelBundleModel rLChannelBundleModel) {
        this.model = rLChannelBundleModel;
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    public final void setStartLoadTime(long j) {
        this.startLoadTime = j;
    }

    public final void setStatisic(boolean z) {
        this.statisic = z;
    }

    public final void setType(ResourceType resourceType) {
        this.type = resourceType;
    }

    public final void setUsePreloadCache(boolean z) {
        this.usePreloadCache = z;
    }

    public final void setVersion(long j) {
        this.version = j;
    }

    public final void setWebResourceResponse(WebResourceResponse webResourceResponse) {
        this.webResourceResponse = webResourceResponse;
    }

    public final void setAccessKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessKey = str;
    }

    public final void setArgusResourceType(ArgusResourceType argusResourceType) {
        Intrinsics.checkNotNullParameter(argusResourceType, "<set-?>");
        this.argusResourceType = argusResourceType;
    }

    public final void setBuldinFailedMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.buldinFailedMessage = str;
    }

    public final void setBundle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bundle = str;
    }

    public final void setCdnFailedMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cdnFailedMessage = str;
    }

    public final void setChannel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.channel = str;
    }

    public final void setCommonReportInfo(RLReportInfo rLReportInfo) {
        Intrinsics.checkNotNullParameter(rLReportInfo, "<set-?>");
        this.commonReportInfo = rLReportInfo;
    }

    public final void setLoaderName(LoaderName loaderName) {
        Intrinsics.checkNotNullParameter(loaderName, "<set-?>");
        this.loaderName = loaderName;
    }

    public final void setLoaders(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.loaders = list;
    }

    public final void setMemoryMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.memoryMessage = str;
    }

    public final void setPerformanceInfo(RLReportInfo rLReportInfo) {
        Intrinsics.checkNotNullParameter(rLReportInfo, "<set-?>");
        this.performanceInfo = rLReportInfo;
    }

    public final void setPipelineStatus(JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "<set-?>");
        this.pipelineStatus = jSONArray;
    }

    public final void setPreloadFailMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.preloadFailMessage = str;
    }

    public final void setResTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resTag = str;
    }

    public final void setSdkVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sdkVersion = str;
    }

    public final void setSuccessLoader(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.successLoader = str;
    }

    public final File provideFile(File file) {
        String str = this.filePath;
        if (str == null) {
            str = "";
        }
        ResourceType resourceType = this.type;
        if (resourceType != null && WhenMappings.$EnumSwitchMapping$0[resourceType.ordinal()] == 1) {
            if (file != null) {
                return new File(file, str);
            }
            return new File(str);
        }
        return new File(str);
    }

    public ResourceInfo(Uri srcUri, String str, ResourceType resourceType, ResourceFrom resourceFrom, boolean z, long j, boolean z2, InputStream inputStream, RLChannelBundleModel rLChannelBundleModel, String successLoader, long j2, String str2) {
        Intrinsics.checkNotNullParameter(srcUri, "srcUri");
        Intrinsics.checkNotNullParameter(successLoader, "successLoader");
        this.srcUri = srcUri;
        this.filePath = str;
        this.type = resourceType;
        this.from = resourceFrom;
        this.isCache = z;
        this.version = j;
        this.statisic = z2;
        this.fileStream = inputStream;
        this.model = rLChannelBundleModel;
        this.successLoader = successLoader;
        this.startLoadTime = j2;
        this.sessionId = str2;
        this.buldinFailedMessage = "";
        this.cdnFailedMessage = "";
        this.preloadFailMessage = "";
        this.memoryMessage = "";
        this.resTag = "";
        this.channel = "";
        this.bundle = "";
        this.accessKey = "";
        this.sdkVersion = "";
        this.commonReportInfo = new RLReportInfo("bdx_resourceloader_fetch");
        this.performanceInfo = new RLReportInfo("bdx_resourceloader_performance");
        this.pipelineStatus = new JSONArray() { // from class: com.bytedance.ies.bullet.service.base.ResourceInfo$pipelineStatus$1
            @Override // org.json.JSONArray
            public String toString() {
                try {
                    String string = super.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "{\n                super.toString()\n            }");
                    return string;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.ba.ResourceInfo$pipelineStatus$1", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
                    return "";
                }
            }
        };
        this.loaders = new ArrayList();
        this.loaderName = LoaderName.ResourceLoader;
        this.argusResourceType = ArgusResourceType.UNKNOWN;
    }
}
