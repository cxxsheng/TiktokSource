package com.bytedance.minigame.webglgame.launch;

import X.C0HG2;
import X.C480980Imr;
import X.C491680J9v;
import X.InterfaceC481230InG;
import android.app.Application;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.download.BdpDownloadCallback;
import com.bytedance.bdp.appbase.network.download.BdpDownloadRequest;
import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.utils.ZipUtils;
import com.bytedance.minigame.webglgame.debug.StarkWebGLLocalDebug;
import com.bytedance.minigame.webglgame.model.StarkWebGLFileInfo;
import com.bytedance.minigame.webglgame.storage.StarkWebGLPaths;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class UnityWebGLResComm {
    public static final UnityWebGLResComm INSTANCE = new UnityWebGLResComm();

    public enum FileType {
        JSCore,
        Godot_JSCore,
        WebGLPackage,
        RuntimeLibrary,
        DownloadCache,
        Unknown
    }

    public static final class DownloadFileTask {
        public final StarkWebGLFileInfo fileInfo;
        public String filePath;
        public final FileType fileType;

        public final DownloadFileTask copy(StarkWebGLFileInfo fileInfo, FileType fileType, String str) {
            Intrinsics.checkNotNullParameter(fileInfo, "fileInfo");
            Intrinsics.checkNotNullParameter(fileType, "fileType");
            return new DownloadFileTask(fileInfo, fileType, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DownloadFileTask)) {
                return false;
            }
            DownloadFileTask downloadFileTask = (DownloadFileTask) obj;
            return Intrinsics.areEqual(this.fileInfo, downloadFileTask.fileInfo) && this.fileType == downloadFileTask.fileType && Intrinsics.areEqual(this.filePath, downloadFileTask.filePath);
        }

        public int hashCode() {
            int iHashCode = ((this.fileInfo.hashCode() * 31) + this.fileType.hashCode()) * 31;
            String str = this.filePath;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DownloadFileTask(fileInfo=");
            sb.append(this.fileInfo);
            sb.append(", fileType=");
            sb.append(this.fileType);
            sb.append(", filePath=");
            sb.append(this.filePath);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final StarkWebGLFileInfo getFileInfo() {
            return this.fileInfo;
        }

        public final String getFilePath() {
            return this.filePath;
        }

        public final FileType getFileType() {
            return this.fileType;
        }

        public final void setFilePath(String str) {
            this.filePath = str;
        }

        public DownloadFileTask(StarkWebGLFileInfo fileInfo, FileType fileType, String str) {
            Intrinsics.checkNotNullParameter(fileInfo, "fileInfo");
            Intrinsics.checkNotNullParameter(fileType, "fileType");
            this.fileInfo = fileInfo;
            this.fileType = fileType;
            this.filePath = str;
        }
    }

    public static final class DownloadResult {
        public String errMsg;
        public String path;

        private Object[] getObjects() {
            return new Object[]{this.path, this.errMsg};
        }

        public final DownloadResult copy(String path, String errMsg) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            return new DownloadResult(path, errMsg);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof DownloadResult) {
                return CheckNpe.checkEqual(((DownloadResult) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("UnityWebGLResComm$DownloadResult:%s,%s", getObjects());
        }

        public final String getErrMsg() {
            return this.errMsg;
        }

        public final String getPath() {
            return this.path;
        }

        public final void setErrMsg(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.errMsg = str;
        }

        public final void setPath(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.path = str;
        }

        public DownloadResult(String path, String errMsg) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            this.path = path;
            this.errMsg = errMsg;
        }
    }

    public final String newJsCoreCachePath() {
        return StarkWebGLPaths.INSTANCE.getJsCoreCacheDir("jscore_caches");
    }

    public final String godotJsCoreCacheHasPath() {
        return C480980Imr.LIZIZ(StarkWebGLPaths.INSTANCE.getGodotJsCoreDir(), ".download_cache_jscore");
    }

    public final String newJsCoreCacheHashPath() {
        return C480980Imr.LIZIZ(StarkWebGLPaths.INSTANCE.getJsCoreDir(), ".download_cache_jscore");
    }

    public final String getFileNameFromUrl(String str) {
        String url = str;
        Intrinsics.checkNotNullParameter(url, "url");
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) url, "/", 0, false, 6, (Object) null);
        if (iLastIndexOf$default >= 0) {
            url = url.substring(iLastIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(url, "substring(...)");
        }
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) url, "?", 0, false, 6, (Object) null);
        if (iIndexOf$default > 0) {
            String strSubstring = url.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return url;
    }

    public final Map<String, String> readDownloadCacheInfo(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String content = C491680J9v.LJIIIIZZ(path);
        if (content != null && content.length() != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Intrinsics.checkNotNullExpressionValue(content, "content");
            for (String str : StringsKt__StringsKt.split$default((CharSequence) content, new String[]{"\n"}, false, 0, 6, (Object) null)) {
                int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, ':', 0, false, 6, (Object) null);
                if (iLastIndexOf$default > 0) {
                    String strSubstring = str.substring(0, iLastIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String string = StringsKt__StringsKt.trim((CharSequence) strSubstring).toString();
                    String strSubstring2 = str.substring(iLastIndexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    String string2 = StringsKt__StringsKt.trim((CharSequence) strSubstring2).toString();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ready file ");
                    sb.append(path);
                    sb.append(' ');
                    sb.append(string);
                    sb.append(", md5: ");
                    sb.append(string2);
                    BdpLogger.d("UnityWebGLResComm", StringBuilderCache.release(sb));
                    linkedHashMap.put(string, string2);
                }
            }
            return linkedHashMap;
        }
        return new HashMap();
    }

    public final int versionCompare(String version1, String version2) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(version1, "version1");
        Intrinsics.checkNotNullParameter(version2, "version2");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) version1, new String[]{"."}, false, 0, 6, (Object) null);
        List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) version2, new String[]{"."}, false, 0, 6, (Object) null);
        int i = 0;
        do {
            int i2 = Integer.parseInt((String) listSplit$default.get(i));
            int i3 = Integer.parseInt((String) listSplit$default2.get(i));
            if (i2 > i3) {
                return 1;
            }
            if (i2 < i3) {
                return -1;
            }
            i++;
        } while (i < 3);
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void writeDownloadCacheInfo(java.lang.String r10, java.util.Map<java.lang.String, java.lang.String> r11) {
        /*
            r9 = this;
            java.lang.String r0 = "filePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "downloadedInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            boolean r0 = r11.isEmpty()
            r7 = 1
            java.lang.String r5 = "UnityWebGLResComm"
            r8 = 0
            if (r0 == 0) goto L1e
            java.lang.Object[] r1 = new java.lang.Object[r7]
            java.lang.String r0 = "no download infos."
            r1[r8] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.w(r5, r1)
            return
        L1e:
            java.util.Map r3 = r9.readDownloadCacheInfo(r10)
            java.util.Set r0 = r11.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L2a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            r3.put(r1, r0)
            goto L2a
        L42:
            java.util.Set r0 = r3.entrySet()
            java.util.Iterator r3 = r0.iterator()
            java.lang.String r6 = ""
        L4c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L80
            java.lang.Object r2 = r3.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            java.lang.Object r0 = r2.getKey()
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            java.lang.String r0 = ": "
            r1.append(r0)
            java.lang.Object r0 = r2.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            r0 = 10
            r1.append(r0)
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L4c
        L80:
            int r0 = X.C491680J9v.LIZ
            java.io.File r1 = new java.io.File
            r1.<init>(r10)
            boolean r0 = r1.exists()
            if (r0 != 0) goto L9d
            java.io.File r1 = r1.getParentFile()
            boolean r0 = r1.exists()
            if (r0 != 0) goto L9d
            boolean r0 = r1.mkdirs()
            if (r0 == 0) goto Lb8
        L9d:
            java.io.File r1 = new java.io.File
            r1.<init>(r10)
            boolean r0 = r1.exists()
            if (r0 != 0) goto Lb8
            r1.createNewFile()     // Catch: java.io.IOException -> Lac
            goto Lb8
        Lac:
            r4 = move-exception
            java.lang.String r3 = "java/io/IOException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.mi.me.min1.ubasicbase.uc.ut.FileUtil"
            java.lang.String r0 = "createNewFileAndParentDir"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lb8:
            java.lang.Object[] r2 = new java.lang.Object[r7]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "writeDownloadCacheInfo - path: "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = ", content: "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r8] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r5, r2)
            X.C491680J9v.LJIIIZ(r10, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.webglgame.launch.UnityWebGLResComm.writeDownloadCacheInfo(java.lang.String, java.util.Map):void");
    }

    public final boolean checkIfNeedDownload(Map<String, String> cacheInfo, String fileName, String url, String md5, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(cacheInfo, "cacheInfo");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(md5, "md5");
        if (StarkWebGLLocalDebug.INSTANCE.getForceDownload() || md5.length() == 0) {
            return true;
        }
        if (cacheInfo.containsKey(fileName) && (str = cacheInfo.get(fileName)) != null && str.length() != 0) {
            if (!Intrinsics.areEqual(cacheInfo.get(fileName), md5)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("need download ");
                sb.append(fileName);
                sb.append(", url: ");
                sb.append(url);
                sb.append(", md5: ");
                sb.append(md5);
                BdpLogger.i("UnityWebGLResComm", StringBuilderCache.release(sb));
                return true;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("not need download ");
            sb2.append(fileName);
            BdpLogger.i("UnityWebGLResComm", StringBuilderCache.release(sb2));
            return false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("has no md5 local, return needDownload=");
        sb3.append(z);
        sb3.append(", url: ");
        sb3.append(url);
        sb3.append(", md5: ");
        sb3.append(md5);
        BdpLogger.i("UnityWebGLResComm", StringBuilderCache.release(sb3));
        return z;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.bytedance.minigame.webglgame.launch.UnityWebGLResComm$downloadFile$downloadListener$1] */
    public final DownloadResult downloadFile(final String url, final String str, String outputDir, String saveFileName, final Function1<? super Integer, Unit> onProgress) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(outputDir, "outputDir");
        Intrinsics.checkNotNullParameter(saveFileName, "fileName");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start download ");
        sb.append(url);
        BdpLogger.d("UnityWebGLResComm", StringBuilderCache.release(sb));
        final String str2 = "";
        final DownloadResult downloadResult = new DownloadResult("", "");
        if (url.length() == 0) {
            downloadResult.setErrMsg("invalid url");
            return downloadResult;
        }
        if (saveFileName.length() == 0) {
            saveFileName = getFileNameFromUrl(url);
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final ?? r2 = new InterfaceC481230InG() { // from class: com.bytedance.minigame.webglgame.launch.UnityWebGLResComm$downloadFile$downloadListener$1
            @Override // X.InterfaceC481230InG
            public void onDownloadError(String url2, String errMsg) {
                Intrinsics.checkNotNullParameter(url2, "url");
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("download ");
                sb2.append(url2);
                sb2.append(" failed, error: ");
                sb2.append(errMsg);
                BdpLogger.e("UnityWebGLResComm", StringBuilderCache.release(sb2));
                downloadResult.setErrMsg(errMsg);
                countDownLatch.countDown();
            }

            @Override // X.InterfaceC481230InG
            public void onDownloadStart(String url2, String fp) {
                Intrinsics.checkNotNullParameter(url2, "url");
                Intrinsics.checkNotNullParameter(fp, "fp");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("download ");
                sb2.append(url2);
                sb2.append(" onStart");
                BdpLogger.d("UnityWebGLResComm", StringBuilderCache.release(sb2));
            }

            @Override // X.InterfaceC481230InG
            public void onDownloadSuccess(String url2, String fp) {
                Intrinsics.checkNotNullParameter(url2, "url");
                Intrinsics.checkNotNullParameter(fp, "fp");
                if (!TextUtils.isEmpty(str)) {
                    if (!C0HG2.LIZ(fp, str)) {
                        downloadResult.setErrMsg("md5 not match");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("download ");
                        sb2.append(url2);
                        sb2.append(" failed, md5 not match, expect md5: ");
                        sb2.append(str);
                        BdpLogger.e("UnityWebGLResComm", StringBuilderCache.release(sb2));
                    } else {
                        downloadResult.setPath(fp);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("download ");
                        sb3.append(url2);
                        sb3.append(" succeed, path: ");
                        sb3.append(fp);
                        BdpLogger.d("UnityWebGLResComm", StringBuilderCache.release(sb3));
                    }
                } else {
                    downloadResult.setPath(fp);
                }
                countDownLatch.countDown();
            }

            @Override // X.InterfaceC481230InG
            public void onDownloadProgress(String url2, int i, long j, long j2) {
                Intrinsics.checkNotNullParameter(url2, "url");
                onProgress.invoke(Integer.valueOf(i));
            }
        };
        Intrinsics.checkNotNullParameter(saveFileName, "saveFileName");
        if (saveFileName.length() == 0) {
            saveFileName = BdpDownloadFileTask.genFileName(url);
            Intrinsics.checkNotNullExpressionValue(saveFileName, "genFileName(url)");
        }
        if (outputDir.length() != 0 && saveFileName.length() != 0) {
            String absolutePath = new File(outputDir, saveFileName).getAbsolutePath();
            if (absolutePath != null) {
                str2 = absolutePath;
            }
            if (str2.length() == 0) {
                r2.onDownloadError(url, "file path is invalid");
            } else {
                BdpDownloadRequest.Builder builder = new BdpDownloadRequest.Builder(null, BdpFromSource.unity_pkg);
                builder.url(url);
                builder.requestLibType(BdpRequestType.OK);
                builder.targetFile(new File(outputDir, saveFileName));
                builder.enableHttp2(false);
                builder.httpDns(false);
                builder.progressInterval(500L);
                BdpDownloadRequest bdpDownloadRequestBuild = builder.build();
                BdpNetworkManager.Companion companion = BdpNetworkManager.Companion;
                Application application = BdpBaseApp.getApplication();
                Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
                companion.with(application).executeDownload(bdpDownloadRequestBuild, new BdpDownloadCallback() { // from class: X.0InE
                    @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                    public final void onStart(int i) {
                        InterfaceC481230InG interfaceC481230InG = r2;
                        if (interfaceC481230InG != null) {
                            interfaceC481230InG.onDownloadStart(url, str2);
                        }
                    }

                    @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                    public final void onCancel(int i, BdpDownloadRequest request) {
                        Intrinsics.checkNotNullParameter(request, "request");
                        InterfaceC481230InG interfaceC481230InG = r2;
                        if (interfaceC481230InG != null) {
                            interfaceC481230InG.onDownloadError(url, "download onCancel");
                        }
                    }

                    @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                    public final void onProgress(int i, long j, long j2) {
                        int i2;
                        if (j2 > 0) {
                            i2 = (int) ((100 * j) / j2);
                        } else {
                            i2 = 0;
                        }
                        InterfaceC481230InG interfaceC481230InG = r2;
                        if (interfaceC481230InG != null) {
                            interfaceC481230InG.onDownloadProgress(url, i2, j, j2);
                        }
                    }

                    @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                    public final void onFinish(int i, BdpDownloadRequest request, BdpDownloadResponse response) {
                        String message;
                        Intrinsics.checkNotNullParameter(request, "request");
                        Intrinsics.checkNotNullParameter(response, "response");
                        if (response.isSuccessful()) {
                            InterfaceC481230InG interfaceC481230InG = r2;
                            if (interfaceC481230InG != null) {
                                interfaceC481230InG.onDownloadSuccess(url, str2);
                                return;
                            }
                            return;
                        }
                        InterfaceC481230InG interfaceC481230InG2 = r2;
                        if (interfaceC481230InG2 == null) {
                            return;
                        }
                        String str3 = url;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("download fail: ");
                        Throwable throwable = response.getThrowable();
                        if (throwable != null) {
                            message = throwable.getMessage();
                        } else {
                            message = null;
                        }
                        sb2.append(message);
                        interfaceC481230InG2.onDownloadError(str3, StringBuilderCache.release(sb2));
                    }
                });
            }
        } else {
            r2.onDownloadError(url, "saveDir or fileName is invalid");
        }
        countDownLatch.await();
        return downloadResult;
    }

    public final boolean unzipFile(String filePath, String outDir, boolean z, boolean z2, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(outDir, "outDir");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unzip ");
        sb.append(filePath);
        sb.append(" to ");
        sb.append(outDir);
        BdpLogger.d("UnityWebGLResComm", StringBuilderCache.release(sb));
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("delDir ");
            sb2.append(outDir);
            BdpLogger.d("UnityWebGLResComm", StringBuilderCache.release(sb2));
            C491680J9v.LIZLLL(new File(outDir));
        }
        C491680J9v.LIZIZ(outDir);
        boolean zUnzipV2AndBrotliDecompress = ZipUtils.unzipV2AndBrotliDecompress(new File(filePath), new File(outDir), z2, map);
        if (zUnzipV2AndBrotliDecompress) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("unzip ");
            sb3.append(filePath);
            sb3.append(" succeed");
            BdpLogger.d("UnityWebGLResComm", StringBuilderCache.release(sb3));
            return zUnzipV2AndBrotliDecompress;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("unzip ");
        sb4.append(filePath);
        sb4.append(" failed");
        BdpLogger.e("UnityWebGLResComm", StringBuilderCache.release(sb4));
        return zUnzipV2AndBrotliDecompress;
    }
}
