package com.bytedance.bdp.appbase.request.contextservice;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Arrays;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class CpUploadService extends ContextService<BdpAppContext> {

    public static final class UploadTask {
        public final String LIZ;
        public final String LIZIZ;
        public final Boolean LIZJ;
        public final byte[] LIZLLL;
        public final JSONObject LJ;
        public final JSONObject LJFF;
        public final String LJI;
        public final String LJII;
        public final String LJIIIIZZ;
        public final ExtraParams LJIIIZ;
        public final Function1<UploadResult, Unit> LJIIJ;
        public final Function1<UploadState, Unit> LJIIJJI;

        public final UploadTask copy(String url, String str, Boolean bool, byte[] bArr, JSONObject jSONObject, JSONObject jSONObject2, String name, String filePath, String str2, ExtraParams extraParams, Function1<? super UploadResult, Unit> onFinish, Function1<? super UploadState, Unit> onProgress) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(extraParams, "extraParams");
            Intrinsics.checkNotNullParameter(onFinish, "onFinish");
            Intrinsics.checkNotNullParameter(onProgress, "onProgress");
            return new UploadTask(url, str, bool, bArr, jSONObject, jSONObject2, name, filePath, str2, extraParams, onFinish, onProgress);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UploadTask)) {
                return false;
            }
            UploadTask uploadTask = (UploadTask) obj;
            return Intrinsics.areEqual(this.LIZ, uploadTask.LIZ) && Intrinsics.areEqual(this.LIZIZ, uploadTask.LIZIZ) && Intrinsics.areEqual(this.LIZJ, uploadTask.LIZJ) && Intrinsics.areEqual(this.LIZLLL, uploadTask.LIZLLL) && Intrinsics.areEqual(this.LJ, uploadTask.LJ) && Intrinsics.areEqual(this.LJFF, uploadTask.LJFF) && Intrinsics.areEqual(this.LJI, uploadTask.LJI) && Intrinsics.areEqual(this.LJII, uploadTask.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, uploadTask.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, uploadTask.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, uploadTask.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, uploadTask.LJIIJJI);
        }

        public int hashCode() {
            int iHashCode = this.LIZ.hashCode() * 31;
            String str = this.LIZIZ;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool = this.LIZJ;
            int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
            byte[] bArr = this.LIZLLL;
            int iHashCode4 = (iHashCode3 + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
            JSONObject jSONObject = this.LJ;
            int iHashCode5 = (iHashCode4 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
            JSONObject jSONObject2 = this.LJFF;
            int iHashCode6 = (((((iHashCode5 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
            String str2 = this.LJIIIIZZ;
            return ((((((iHashCode6 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode();
        }

        public String toString() {
            return "UploadTask(url=" + this.LIZ + ", method=" + this.LIZIZ + ", useDouyinCloud=" + this.LIZJ + ", originStream=" + Arrays.toString(this.LIZLLL) + ", header=" + this.LJ + ", formData=" + this.LJFF + ", name=" + this.LJI + ", filePath=" + this.LJII + ", pluginId=" + this.LJIIIIZZ + ", extraParams=" + this.LJIIIZ + ", onFinish=" + this.LJIIJ + ", onProgress=" + this.LJIIJJI + ')';
        }

        public static final class ExtraParams {
            public final boolean LIZ;
            public final boolean LIZIZ;
            public final boolean LIZJ;
            public final long LIZLLL;
            public final Long LJ;

            public final ExtraParams copy(boolean z, boolean z2, boolean z3, long j, Long l) {
                return new ExtraParams(z, z2, z3, j, l);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ExtraParams)) {
                    return false;
                }
                ExtraParams extraParams = (ExtraParams) obj;
                return this.LIZ == extraParams.LIZ && this.LIZIZ == extraParams.LIZIZ && this.LIZJ == extraParams.LIZJ && this.LIZLLL == extraParams.LIZLLL && Intrinsics.areEqual(this.LJ, extraParams.LJ);
            }

            public int hashCode() {
                int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
                long j = this.LIZLLL;
                int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
                Long l = this.LJ;
                return i2 + (l == null ? 0 : l.hashCode());
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ExtraParams(useCloud=");
                sb.append(this.LIZ);
                sb.append(", appendHostCookie=");
                sb.append(this.LIZIZ);
                sb.append(", isDeveloperRequest=");
                sb.append(this.LIZJ);
                sb.append(", timeout=");
                sb.append(this.LIZLLL);
                sb.append(", uploadVideoTimeout=");
                sb.append(this.LJ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final boolean getAppendHostCookie() {
                return this.LIZIZ;
            }

            public final long getTimeout() {
                return this.LIZLLL;
            }

            public final Long getUploadVideoTimeout() {
                return this.LJ;
            }

            public final boolean getUseCloud() {
                return this.LIZ;
            }

            public final boolean isDeveloperRequest() {
                return this.LIZJ;
            }

            public ExtraParams(boolean z, boolean z2, boolean z3, long j) {
                this(z, z2, z3, j, null);
            }

            public ExtraParams(boolean z, boolean z2, boolean z3, long j, Long l) {
                this.LIZ = z;
                this.LIZIZ = z2;
                this.LIZJ = z3;
                this.LIZLLL = j;
                this.LJ = l;
            }
        }

        public final ExtraParams getExtraParams() {
            return this.LJIIIZ;
        }

        public final String getFilePath() {
            return this.LJII;
        }

        public final JSONObject getFormData() {
            return this.LJFF;
        }

        public final JSONObject getHeader() {
            return this.LJ;
        }

        public final String getMethod() {
            return this.LIZIZ;
        }

        public final String getName() {
            return this.LJI;
        }

        public final Function1<UploadResult, Unit> getOnFinish() {
            return this.LJIIJ;
        }

        public final Function1<UploadState, Unit> getOnProgress() {
            return this.LJIIJJI;
        }

        public final byte[] getOriginStream() {
            return this.LIZLLL;
        }

        public final String getPluginId() {
            return this.LJIIIIZZ;
        }

        public final String getUrl() {
            return this.LIZ;
        }

        public final Boolean getUseDouyinCloud() {
            return this.LIZJ;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public UploadTask(String url, String str, Boolean bool, byte[] bArr, JSONObject jSONObject, JSONObject jSONObject2, String name, String filePath, String str2, ExtraParams extraParams, Function1<? super UploadResult, Unit> onFinish, Function1<? super UploadState, Unit> onProgress) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(extraParams, "extraParams");
            Intrinsics.checkNotNullParameter(onFinish, "onFinish");
            Intrinsics.checkNotNullParameter(onProgress, "onProgress");
            this.LIZ = url;
            this.LIZIZ = str;
            this.LIZJ = bool;
            this.LIZLLL = bArr;
            this.LJ = jSONObject;
            this.LJFF = jSONObject2;
            this.LJI = name;
            this.LJII = filePath;
            this.LJIIIIZZ = str2;
            this.LJIIIZ = extraParams;
            this.LJIIJ = onFinish;
            this.LJIIJJI = onProgress;
        }
    }

    public abstract void operateTask(int i, String str);

    public abstract int uploadFile(UploadTask uploadTask);

    public static final class UploadResult {
        public static final Companion Companion = new Companion();
        public final boolean LIZ;
        public final int LIZIZ;
        public final Integer LIZJ;
        public final String LIZLLL;
        public final String LJ;
        public final JSONObject LJFF;
        public final JSONObject LJI;
        public final Throwable LJII;
        public final String LJIIIIZZ;
        public final Integer LJIIIZ;
        public final Integer LJIIJ;
        public final String LJIIJJI;

        @JvmStatic
        public static final UploadResult abort(int i, JSONObject jSONObject) {
            return Companion.abort(i, jSONObject);
        }

        @JvmStatic
        public static final UploadResult certificateError(int i, JSONObject jSONObject) {
            return Companion.certificateError(i, jSONObject);
        }

        @JvmStatic
        public static final UploadResult connectionError(int i, JSONObject jSONObject) {
            return Companion.connectionError(i, jSONObject);
        }

        @JvmStatic
        public static final UploadResult dnsError(int i, JSONObject jSONObject) {
            return Companion.dnsError(i, jSONObject);
        }

        @JvmStatic
        public static final UploadResult interrupted(int i, JSONObject jSONObject) {
            return Companion.interrupted(i, jSONObject);
        }

        @JvmStatic
        public static final UploadResult nativeException(int i, JSONObject jSONObject, Throwable th, String str) {
            return Companion.nativeException(i, jSONObject, th, str);
        }

        @JvmStatic
        public static final UploadResult network(int i, JSONObject jSONObject, String str) {
            return Companion.network(i, jSONObject, str);
        }

        @JvmStatic
        public static final UploadResult networkChanged(int i, JSONObject jSONObject) {
            return Companion.networkChanged(i, jSONObject);
        }

        @JvmStatic
        public static final UploadResult networkNotAvailable(int i, JSONObject jSONObject) {
            return Companion.networkNotAvailable(i, jSONObject);
        }

        @JvmStatic
        public static final UploadResult sslError(int i, JSONObject jSONObject) {
            return Companion.sslError(i, jSONObject);
        }

        @JvmStatic
        public static final UploadResult timeout(int i, JSONObject jSONObject) {
            return Companion.timeout(i, jSONObject);
        }

        @JvmStatic
        public static final UploadResult urlError(int i, JSONObject jSONObject) {
            return Companion.urlError(i, jSONObject);
        }

        public final UploadResult copy(boolean z, int i, Integer num, String str, String body, JSONObject jSONObject, JSONObject jSONObject2, Throwable th, String str2, Integer num2, Integer num3, String str3) {
            Intrinsics.checkNotNullParameter(body, "body");
            return new UploadResult(z, i, num, str, body, jSONObject, jSONObject2, th, str2, num2, num3, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UploadResult)) {
                return false;
            }
            UploadResult uploadResult = (UploadResult) obj;
            return this.LIZ == uploadResult.LIZ && this.LIZIZ == uploadResult.LIZIZ && Intrinsics.areEqual(this.LIZJ, uploadResult.LIZJ) && Intrinsics.areEqual(this.LIZLLL, uploadResult.LIZLLL) && Intrinsics.areEqual(this.LJ, uploadResult.LJ) && Intrinsics.areEqual(this.LJFF, uploadResult.LJFF) && Intrinsics.areEqual(this.LJI, uploadResult.LJI) && Intrinsics.areEqual(this.LJII, uploadResult.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, uploadResult.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, uploadResult.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, uploadResult.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, uploadResult.LJIIJJI);
        }

        public int hashCode() {
            int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
            Integer num = this.LIZJ;
            int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.LIZLLL;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJ.hashCode()) * 31;
            JSONObject jSONObject = this.LJFF;
            int iHashCode3 = (iHashCode2 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
            JSONObject jSONObject2 = this.LJI;
            int iHashCode4 = (iHashCode3 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
            Throwable th = this.LJII;
            int iHashCode5 = (iHashCode4 + (th == null ? 0 : th.hashCode())) * 31;
            String str2 = this.LJIIIIZZ;
            int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num2 = this.LJIIIZ;
            int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.LJIIJ;
            int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
            String str3 = this.LJIIJJI;
            return iHashCode8 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "UploadResult(isSuccess=" + this.LIZ + ", taskId=" + this.LIZIZ + ", statusCode=" + this.LIZJ + ", filePath=" + this.LIZLLL + ", body=" + this.LJ + ", profile=" + this.LJFF + ", networkInfo=" + this.LJI + ", throwable=" + this.LJII + ", errMsg=" + this.LJIIIIZZ + ", errNo=" + this.LJIIIZ + ", errCode=" + this.LJIIJ + ", errType=" + this.LJIIJJI + ')';
        }

        public final String getBody() {
            return this.LJ;
        }

        public final Integer getErrCode() {
            return this.LJIIJ;
        }

        public final String getErrMsg() {
            return this.LJIIIIZZ;
        }

        public final Integer getErrNo() {
            return this.LJIIIZ;
        }

        public final String getErrType() {
            return this.LJIIJJI;
        }

        public final String getFilePath() {
            return this.LIZLLL;
        }

        public final JSONObject getNetworkInfo() {
            return this.LJI;
        }

        public final JSONObject getProfile() {
            return this.LJFF;
        }

        public final Integer getStatusCode() {
            return this.LIZJ;
        }

        public final int getTaskId() {
            return this.LIZIZ;
        }

        public final Throwable getThrowable() {
            return this.LJII;
        }

        public final boolean isSuccess() {
            return this.LIZ;
        }

        public static final class Companion {
            @JvmStatic
            public final UploadResult abort(int i, JSONObject jSONObject) {
                return new UploadResult(false, i, 21104, null, "", null, jSONObject, null, "upload file abort", 21104, 22, "U");
            }

            @JvmStatic
            public final UploadResult certificateError(int i, JSONObject jSONObject) {
                return new UploadResult(false, i, 21102, null, "", null, jSONObject, null, "certificate error", 21102, 28, "D");
            }

            @JvmStatic
            public final UploadResult connectionError(int i, JSONObject jSONObject) {
                return new UploadResult(false, i, 21102, null, "", null, jSONObject, null, "connection error", 21102, 26, "U");
            }

            @JvmStatic
            public final UploadResult dnsError(int i, JSONObject jSONObject) {
                return new UploadResult(false, i, 21102, null, "", null, jSONObject, null, "dns error", 21102, 24, "U");
            }

            @JvmStatic
            public final UploadResult interrupted(int i, JSONObject jSONObject) {
                return new UploadResult(false, i, 21102, null, "", null, jSONObject, null, "interrupted", 21102, 27, "U");
            }

            @JvmStatic
            public final UploadResult networkChanged(int i, JSONObject jSONObject) {
                return new UploadResult(false, i, 21102, null, "", null, jSONObject, null, "network changed", 21102, 23, "U");
            }

            @JvmStatic
            public final UploadResult networkNotAvailable(int i, JSONObject jSONObject) {
                return new UploadResult(false, i, 21102, null, "", null, jSONObject, null, "network not available", 21102, 85, "U");
            }

            @JvmStatic
            public final UploadResult sslError(int i, JSONObject jSONObject) {
                return new UploadResult(false, i, 21102, null, "", null, jSONObject, null, "ssl error", 21102, 25, "U");
            }

            @JvmStatic
            public final UploadResult timeout(int i, JSONObject jSONObject) {
                return new UploadResult(false, i, 21103, null, "", null, jSONObject, null, "request time out", 21103, 20, "D");
            }

            @JvmStatic
            public final UploadResult urlError(int i, JSONObject jSONObject) {
                return new UploadResult(false, i, 21102, null, "", null, jSONObject, null, "url error", 21102, 29, "D");
            }

            @JvmStatic
            public final UploadResult network(int i, JSONObject jSONObject, String str) {
                String strRelease;
                if (!TextUtils.isEmpty(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("network error:");
                    sb.append(str);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = "network error";
                }
                return new UploadResult(false, i, 21102, null, "", null, jSONObject, null, strRelease, 21102, 91, "F");
            }

            @JvmStatic
            public final UploadResult nativeException(int i, JSONObject jSONObject, Throwable th, String str) {
                String message = str;
                if (message == null) {
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                }
                return new UploadResult(false, i, 10402, null, "", null, jSONObject, th, message, 10402, 92, "F");
            }
        }

        public UploadResult(boolean z, int i, Integer num, String str, String body, JSONObject jSONObject, JSONObject jSONObject2, Throwable th, String str2, Integer num2, Integer num3, String str3) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.LIZ = z;
            this.LIZIZ = i;
            this.LIZJ = num;
            this.LIZLLL = str;
            this.LJ = body;
            this.LJFF = jSONObject;
            this.LJI = jSONObject2;
            this.LJII = th;
            this.LJIIIIZZ = str2;
            this.LJIIIZ = num2;
            this.LJIIJ = num3;
            this.LJIIJJI = str3;
        }
    }

    /* loaded from: classes4.dex */
    public static final class UploadState {
        public final int LIZ;
        public final int LIZIZ;
        public final long LIZJ;
        public final long LIZLLL;

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
        }

        public final UploadState copy(int i, int i2, long j, long j2) {
            return new UploadState(i, i2, j, j2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof UploadState) {
                return CheckNpe.checkEqual(((UploadState) obj).LIZ(), LIZ());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(LIZ());
        }

        public String toString() {
            return CheckNpe.toStringFormat("CpUploadService$UploadState:%s,%s,%s,%s", LIZ());
        }

        public final int getProgress() {
            return this.LIZIZ;
        }

        public final int getTaskId() {
            return this.LIZ;
        }

        public final long getTotalBytesExpectedToSend() {
            return this.LIZLLL;
        }

        public final long getTotalBytesSent() {
            return this.LIZJ;
        }

        public UploadState(int i, int i2, long j, long j2) {
            this.LIZ = i;
            this.LIZIZ = i2;
            this.LIZJ = j;
            this.LIZLLL = j2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpUploadService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
