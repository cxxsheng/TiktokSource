package com.bytedance.bdp.appbase.request.contextservice;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.bdp.appbase.request.contextservice.entity.RequestHeaders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class CpDownloadService extends ContextService<BdpAppContext> {
    public abstract int asyncDownload(DownloadTask downloadTask);

    public abstract void operateTask(int i, String str);

    /* loaded from: classes43.dex */
    public static final class DownloadResult {
        public static final Companion Companion = new Companion();
        public final boolean LIZ;
        public final int LIZIZ;
        public final Integer LIZJ;
        public final String LIZLLL;
        public final String LJ;
        public final RequestHeaders LJFF;
        public final JSONObject LJI;
        public final JSONObject LJII;
        public final Throwable LJIIIIZZ;
        public final String LJIIIZ;
        public final Integer LJIIJ;
        public final Integer LJIIJJI;
        public final String LJIIL;
        public int LJIILIIL;

        @JvmStatic
        public static final DownloadResult abort(int i, JSONObject jSONObject) {
            return Companion.abort(i, jSONObject);
        }

        @JvmStatic
        public static final DownloadResult certificateError(int i, JSONObject jSONObject) {
            return Companion.certificateError(i, jSONObject);
        }

        @JvmStatic
        public static final DownloadResult connectionError(int i, JSONObject jSONObject) {
            return Companion.connectionError(i, jSONObject);
        }

        @JvmStatic
        public static final DownloadResult dnsError(int i, JSONObject jSONObject) {
            return Companion.dnsError(i, jSONObject);
        }

        @JvmStatic
        public static final DownloadResult exceedMaxDownloadSize(int i, JSONObject jSONObject) {
            return Companion.exceedMaxDownloadSize(i, jSONObject);
        }

        @JvmStatic
        public static final DownloadResult interrupted(int i, JSONObject jSONObject) {
            return Companion.interrupted(i, jSONObject);
        }

        @JvmStatic
        public static final DownloadResult nativeException(int i, JSONObject jSONObject, Throwable th) {
            return Companion.nativeException(i, jSONObject, th);
        }

        @JvmStatic
        public static final DownloadResult network(int i, JSONObject jSONObject, String str) {
            return Companion.network(i, jSONObject, str);
        }

        @JvmStatic
        public static final DownloadResult networkChanged(int i, JSONObject jSONObject) {
            return Companion.networkChanged(i, jSONObject);
        }

        @JvmStatic
        public static final DownloadResult networkNotAvailable(int i, JSONObject jSONObject) {
            return Companion.networkNotAvailable(i, jSONObject);
        }

        @JvmStatic
        public static final DownloadResult sizeTooBig(int i, JSONObject jSONObject) {
            return Companion.sizeTooBig(i, jSONObject);
        }

        @JvmStatic
        public static final DownloadResult sslError(int i, JSONObject jSONObject) {
            return Companion.sslError(i, jSONObject);
        }

        @JvmStatic
        public static final DownloadResult timeout(int i, JSONObject jSONObject) {
            return Companion.timeout(i, jSONObject);
        }

        @JvmStatic
        public static final DownloadResult urlError(int i, JSONObject jSONObject) {
            return Companion.urlError(i, jSONObject);
        }

        public final DownloadResult copy(boolean z, int i, Integer num, String str, String str2, RequestHeaders requestHeaders, JSONObject jSONObject, JSONObject jSONObject2, Throwable th, String str3, Integer num2, Integer num3, String errType) {
            Intrinsics.checkNotNullParameter(errType, "errType");
            return new DownloadResult(z, i, num, str, str2, requestHeaders, jSONObject, jSONObject2, th, str3, num2, num3, errType);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DownloadResult)) {
                return false;
            }
            DownloadResult downloadResult = (DownloadResult) obj;
            return this.LIZ == downloadResult.LIZ && this.LIZIZ == downloadResult.LIZIZ && Intrinsics.areEqual(this.LIZJ, downloadResult.LIZJ) && Intrinsics.areEqual(this.LIZLLL, downloadResult.LIZLLL) && Intrinsics.areEqual(this.LJ, downloadResult.LJ) && Intrinsics.areEqual(this.LJFF, downloadResult.LJFF) && Intrinsics.areEqual(this.LJI, downloadResult.LJI) && Intrinsics.areEqual(this.LJII, downloadResult.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, downloadResult.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, downloadResult.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, downloadResult.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, downloadResult.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, downloadResult.LJIIL);
        }

        public int hashCode() {
            int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
            Integer num = this.LIZJ;
            int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.LIZLLL;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.LJ;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            RequestHeaders requestHeaders = this.LJFF;
            int iHashCode4 = (iHashCode3 + (requestHeaders == null ? 0 : requestHeaders.hashCode())) * 31;
            JSONObject jSONObject = this.LJI;
            int iHashCode5 = (iHashCode4 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
            JSONObject jSONObject2 = this.LJII;
            int iHashCode6 = (iHashCode5 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
            Throwable th = this.LJIIIIZZ;
            int iHashCode7 = (iHashCode6 + (th == null ? 0 : th.hashCode())) * 31;
            String str3 = this.LJIIIZ;
            int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num2 = this.LJIIJ;
            int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.LJIIJJI;
            return ((iHashCode9 + (num3 != null ? num3.hashCode() : 0)) * 31) + this.LJIIL.hashCode();
        }

        public String toString() {
            return "DownloadResult(isSuccess=" + this.LIZ + ", taskId=" + this.LIZIZ + ", statusCode=" + this.LIZJ + ", filePath=" + this.LIZLLL + ", tempFilePath=" + this.LJ + ", header=" + this.LJFF + ", profile=" + this.LJI + ", networkInfo=" + this.LJII + ", throwable=" + this.LJIIIIZZ + ", errMsg=" + this.LJIIIZ + ", errNo=" + this.LJIIJ + ", errCode=" + this.LJIIJJI + ", errType=" + this.LJIIL + ')';
        }

        public final int getCode() {
            return this.LJIILIIL;
        }

        public final Integer getErrCode() {
            return this.LJIIJJI;
        }

        public final String getErrMsg() {
            return this.LJIIIZ;
        }

        public final Integer getErrNo() {
            return this.LJIIJ;
        }

        public final String getErrType() {
            return this.LJIIL;
        }

        public final String getFilePath() {
            return this.LIZLLL;
        }

        public final RequestHeaders getHeader() {
            return this.LJFF;
        }

        public final JSONObject getNetworkInfo() {
            return this.LJII;
        }

        public final JSONObject getProfile() {
            return this.LJI;
        }

        public final Integer getStatusCode() {
            return this.LIZJ;
        }

        public final int getTaskId() {
            return this.LIZIZ;
        }

        public final String getTempFilePath() {
            return this.LJ;
        }

        public final Throwable getThrowable() {
            return this.LJIIIIZZ;
        }

        public final boolean isSuccess() {
            return this.LIZ;
        }

        public final void setCode(int i) {
            this.LJIILIIL = i;
        }

        public static final class Companion {
            @JvmStatic
            public final DownloadResult abort(int i, JSONObject jSONObject) {
                return new DownloadResult(false, i, 21106, null, null, null, null, jSONObject, null, "download file abort", 21106, 22, "U");
            }

            @JvmStatic
            public final DownloadResult certificateError(int i, JSONObject jSONObject) {
                return new DownloadResult(false, i, 21105, null, null, null, null, jSONObject, null, "certificate error", 21105, 28, "D");
            }

            @JvmStatic
            public final DownloadResult connectionError(int i, JSONObject jSONObject) {
                return new DownloadResult(false, i, 21105, null, null, null, null, jSONObject, null, "connection error", 21105, 26, "U");
            }

            @JvmStatic
            public final DownloadResult dnsError(int i, JSONObject jSONObject) {
                return new DownloadResult(false, i, 21105, null, null, null, null, jSONObject, null, "dns error", 21105, 24, "U");
            }

            @JvmStatic
            public final DownloadResult exceedMaxDownloadSize(int i, JSONObject jSONObject) {
                return new DownloadResult(false, i, 21102, null, null, null, null, jSONObject, null, "file size exceeds 200MB", 21102, 21, "D");
            }

            @JvmStatic
            public final DownloadResult interrupted(int i, JSONObject jSONObject) {
                return new DownloadResult(false, i, 21105, null, null, null, null, jSONObject, null, "interrupted", 21105, 27, "U");
            }

            @JvmStatic
            public final DownloadResult networkChanged(int i, JSONObject jSONObject) {
                return new DownloadResult(false, i, 21105, null, null, null, null, jSONObject, null, "network changed", 21105, 23, "U");
            }

            @JvmStatic
            public final DownloadResult networkNotAvailable(int i, JSONObject jSONObject) {
                return new DownloadResult(false, i, 21105, null, null, null, null, jSONObject, null, "network not available", 21105, 85, "U");
            }

            @JvmStatic
            public final DownloadResult sizeTooBig(int i, JSONObject jSONObject) {
                return new DownloadResult(false, i, 21102, null, null, null, null, jSONObject, null, "user dir saved file size limit exceeded", 21102, 30, "D");
            }

            @JvmStatic
            public final DownloadResult sslError(int i, JSONObject jSONObject) {
                return new DownloadResult(false, i, 21105, null, null, null, null, jSONObject, null, "ssl error", 21105, 25, "U");
            }

            @JvmStatic
            public final DownloadResult timeout(int i, JSONObject jSONObject) {
                return new DownloadResult(false, i, 21103, null, null, null, null, jSONObject, null, "request time out", 21103, 20, "D");
            }

            @JvmStatic
            public final DownloadResult urlError(int i, JSONObject jSONObject) {
                return new DownloadResult(false, i, 21105, null, null, null, null, jSONObject, null, "url error", 21105, 29, "D");
            }

            @JvmStatic
            public final DownloadResult nativeException(int i, JSONObject jSONObject, Throwable th) {
                String message;
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                return new DownloadResult(false, i, 10402, null, null, null, null, jSONObject, th, message, 10402, 92, "F");
            }

            @JvmStatic
            public final DownloadResult network(int i, JSONObject jSONObject, String str) {
                String strRelease;
                if (!TextUtils.isEmpty(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("network error:");
                    sb.append(str);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = "network error";
                }
                return new DownloadResult(false, i, 21105, null, "", null, null, jSONObject, null, strRelease, 21105, 91, "F");
            }
        }

        public DownloadResult(boolean z, int i, Integer num, String str, String str2, RequestHeaders requestHeaders, JSONObject jSONObject, JSONObject jSONObject2, Throwable th, String str3, Integer num2, Integer num3, String errType) {
            Intrinsics.checkNotNullParameter(errType, "errType");
            this.LIZ = z;
            this.LIZIZ = i;
            this.LIZJ = num;
            this.LIZLLL = str;
            this.LJ = str2;
            this.LJFF = requestHeaders;
            this.LJI = jSONObject;
            this.LJII = jSONObject2;
            this.LJIIIIZZ = th;
            this.LJIIIZ = str3;
            this.LJIIJ = num2;
            this.LJIIJJI = num3;
            this.LJIIL = errType;
            this.LJIILIIL = -100;
        }
    }

    public static final class DownloadState {
        public final int LIZ;
        public final float LIZIZ;
        public final long LIZJ;
        public final long LIZLLL;

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
        }

        public final DownloadState copy(int i, float f, long j, long j2) {
            return new DownloadState(i, f, j, j2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof DownloadState) {
                return CheckNpe.checkEqual(((DownloadState) obj).LIZ(), LIZ());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(LIZ());
        }

        public String toString() {
            return CheckNpe.toStringFormat("CpDownloadService$DownloadState:%s,%s,%s,%s", LIZ());
        }

        public final float getProgress() {
            return this.LIZIZ;
        }

        public final int getTaskId() {
            return this.LIZ;
        }

        public final long getTotalBytesExpectedToWrite() {
            return this.LIZLLL;
        }

        public final long getTotalBytesWritten() {
            return this.LIZJ;
        }

        public DownloadState(int i, float f, long j, long j2) {
            this.LIZ = i;
            this.LIZIZ = f;
            this.LIZJ = j;
            this.LIZLLL = j2;
        }
    }

    /* loaded from: classes43.dex */
    public static final class DownloadTask {
        public final String LIZ;
        public final RequestHeaders LIZIZ;
        public final boolean LIZJ;
        public final boolean LIZLLL;
        public final boolean LJ;
        public final String LJFF;
        public final String LJI;
        public final long LJII;
        public final Boolean LJIIIIZZ;
        public final Function1<DownloadResult, Unit> LJIIIZ;
        public final Function1<DownloadState, Unit> LJIIJ;
        public final Function1<BdpDownloadResponse, Unit> LJIIJJI;
        public final boolean LJIIL;

        public final DownloadTask copy(String url, RequestHeaders header, boolean z, boolean z2, boolean z3, String str, String str2, long j, Boolean bool, Function1<? super DownloadResult, Unit> onFinish, Function1<? super DownloadState, Unit> onProgress, Function1<? super BdpDownloadResponse, Unit> function1, boolean z4) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(onFinish, "onFinish");
            Intrinsics.checkNotNullParameter(onProgress, "onProgress");
            return new DownloadTask(url, header, z, z2, z3, str, str2, j, bool, onFinish, onProgress, function1, z4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DownloadTask)) {
                return false;
            }
            DownloadTask downloadTask = (DownloadTask) obj;
            return Intrinsics.areEqual(this.LIZ, downloadTask.LIZ) && Intrinsics.areEqual(this.LIZIZ, downloadTask.LIZIZ) && this.LIZJ == downloadTask.LIZJ && this.LIZLLL == downloadTask.LIZLLL && this.LJ == downloadTask.LJ && Intrinsics.areEqual(this.LJFF, downloadTask.LJFF) && Intrinsics.areEqual(this.LJI, downloadTask.LJI) && this.LJII == downloadTask.LJII && Intrinsics.areEqual(this.LJIIIIZZ, downloadTask.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, downloadTask.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, downloadTask.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, downloadTask.LJIIJJI) && this.LJIIL == downloadTask.LJIIL;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
            String str = this.LJFF;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.LJI;
            int iHashCode3 = str2 == null ? 0 : str2.hashCode();
            long j = this.LJII;
            int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
            Boolean bool = this.LJIIIIZZ;
            int iHashCode4 = (((((i + (bool == null ? 0 : bool.hashCode())) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31;
            Function1<BdpDownloadResponse, Unit> function1 = this.LJIIJJI;
            return ((iHashCode4 + (function1 != null ? function1.hashCode() : 0)) * 31) + (this.LJIIL ? 1231 : 1237);
        }

        public String toString() {
            return "DownloadTask(url=" + this.LIZ + ", header=" + this.LIZIZ + ", isDeveloperRequest=" + this.LIZJ + ", useCloud=" + this.LIZLLL + ", appendHostCookie=" + this.LJ + ", filePath=" + this.LJFF + ", pluginId=" + this.LJI + ", timeout=" + this.LJII + ", useDouyinCloud=" + this.LJIIIIZZ + ", onFinish=" + this.LJIIIZ + ", onProgress=" + this.LJIIJ + ", onResponse=" + this.LJIIJJI + ", isPreloadFile=" + this.LJIIL + ')';
        }

        public final boolean getAppendHostCookie() {
            return this.LJ;
        }

        public final String getFilePath() {
            return this.LJFF;
        }

        public final RequestHeaders getHeader() {
            return this.LIZIZ;
        }

        public final Function1<DownloadResult, Unit> getOnFinish() {
            return this.LJIIIZ;
        }

        public final Function1<DownloadState, Unit> getOnProgress() {
            return this.LJIIJ;
        }

        public final Function1<BdpDownloadResponse, Unit> getOnResponse() {
            return this.LJIIJJI;
        }

        public final String getPluginId() {
            return this.LJI;
        }

        public final long getTimeout() {
            return this.LJII;
        }

        public final String getUrl() {
            return this.LIZ;
        }

        public final boolean getUseCloud() {
            return this.LIZLLL;
        }

        public final Boolean getUseDouyinCloud() {
            return this.LJIIIIZZ;
        }

        public final boolean isDeveloperRequest() {
            return this.LIZJ;
        }

        public final boolean isPreloadFile() {
            return this.LJIIL;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public DownloadTask(String url, RequestHeaders header, boolean z, boolean z2, boolean z3, String str, String str2, long j, Boolean bool, Function1<? super DownloadResult, Unit> onFinish, Function1<? super DownloadState, Unit> onProgress, Function1<? super BdpDownloadResponse, Unit> function1, boolean z4) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(onFinish, "onFinish");
            Intrinsics.checkNotNullParameter(onProgress, "onProgress");
            this.LIZ = url;
            this.LIZIZ = header;
            this.LIZJ = z;
            this.LIZLLL = z2;
            this.LJ = z3;
            this.LJFF = str;
            this.LJI = str2;
            this.LJII = j;
            this.LJIIIIZZ = bool;
            this.LJIIIZ = onFinish;
            this.LJIIJ = onProgress;
            this.LJIIJJI = function1;
            this.LJIIL = z4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpDownloadService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
