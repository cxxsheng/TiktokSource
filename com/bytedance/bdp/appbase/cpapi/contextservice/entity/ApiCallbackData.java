package com.bytedance.bdp.appbase.cpapi.contextservice.entity;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ApiCallbackData {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final JSONObject LIZIZ;
    public String LIZJ;
    public final boolean LIZLLL;
    public long LJ;

    public static final class Companion {
    }

    public final String getApiName() {
        return this.LIZ;
    }

    public final long getBackFgTs() {
        return this.LJ;
    }

    public final JSONObject getCallbackDataJson() {
        return this.LIZIZ;
    }

    public final boolean isFail() {
        return this.LIZLLL;
    }

    public static final class Builder {
        public static final Companion Companion = new Companion();
        public final String LIZ;
        public final String LIZIZ;
        public final boolean LIZJ;
        public String LIZLLL;
        public SandboxJsonObject LJ;
        public int LJFF;
        public int LJI;
        public String LJII;

        @JvmStatic
        public static final Builder createCancel(String str) {
            return Companion.createCancel(str);
        }

        @JvmStatic
        public static final Builder createFail(String str, String str2, int i) {
            return Companion.createFail(str, str2, i);
        }

        @JvmStatic
        public static final Builder createFail(String str, String str2, int i, int i2, String str3) {
            return Companion.createFail(str, str2, i, i2, str3);
        }

        @JvmStatic
        public static final Builder createFail(String str, String str2, int i, String str3) {
            return Companion.createFail(str, str2, i, str3);
        }

        @JvmStatic
        public static final Builder createOk(String str) {
            return Companion.createOk(str);
        }

        @JvmStatic
        public static final Builder createOk(String str, SandboxJsonObject sandboxJsonObject) {
            return Companion.createOk(str, sandboxJsonObject);
        }

        public String toString() {
            BdpLogger.e("ApiCallbackData", "should not use toString method of Builder");
            return build().toString();
        }

        public final ApiCallbackData build() {
            SandboxJsonObject sandboxJsonObject = this.LJ;
            if (sandboxJsonObject == null) {
                sandboxJsonObject = new SandboxJsonObject();
            }
            sandboxJsonObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, Companion.buildErrMsg(this.LIZ, this.LIZIZ, this.LIZLLL));
            int i = this.LJFF;
            if (i != 0) {
                sandboxJsonObject.put("errNo", Integer.valueOf(i));
            }
            int i2 = this.LJI;
            if (i2 != 0) {
                sandboxJsonObject.put("errorCode", Integer.valueOf(i2));
                sandboxJsonObject.put("errorType", this.LJII);
            }
            return new ApiCallbackData(this.LIZ, sandboxJsonObject.toJson(), this.LIZJ, null);
        }

        public final Builder errorCode(int i) {
            this.LJI = i;
            return this;
        }

        public final Builder errorNo(int i) {
            this.LJFF = i;
            return this;
        }

        public final Builder errorType(String str) {
            this.LJII = str;
            return this;
        }

        public final Builder extraInfo(String str) {
            this.LIZLLL = str;
            return this;
        }

        public final Builder responseData(SandboxJsonObject sandboxJsonObject) {
            this.LJ = sandboxJsonObject;
            return this;
        }

        public static final class Companion {
            @JvmStatic
            public final Builder createCancel(String apiName) {
                Intrinsics.checkNotNullParameter(apiName, "apiName");
                return new Builder(apiName, "cancel", null);
            }

            @JvmStatic
            public final Builder createOk(String apiName) {
                Intrinsics.checkNotNullParameter(apiName, "apiName");
                return new Builder(apiName, "ok", null);
            }

            @JvmStatic
            public final Builder createOk(String apiName, SandboxJsonObject sandboxJsonObject) {
                Intrinsics.checkNotNullParameter(apiName, "apiName");
                Builder builder = new Builder(apiName, "ok", null);
                builder.responseData(sandboxJsonObject);
                return builder;
            }

            @JvmStatic
            public final Builder createFail(String apiName, String extraInfo, int i) {
                Intrinsics.checkNotNullParameter(apiName, "apiName");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                Builder builder = new Builder(apiName, "fail", null);
                builder.extraInfo(extraInfo);
                builder.errorNo(i);
                return builder;
            }

            public final String buildErrMsg(String str, String str2, String str3) {
                if (TextUtils.isEmpty(str3)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(':');
                    sb.append(str2);
                    return StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(':');
                sb2.append(str2);
                sb2.append(' ');
                sb2.append(str3);
                return StringBuilderCache.release(sb2);
            }

            @JvmStatic
            public final Builder createFail(String apiName, String extraInfo, int i, String errorType) {
                Intrinsics.checkNotNullParameter(apiName, "apiName");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                Builder builder = new Builder(apiName, "fail", null);
                builder.extraInfo(extraInfo);
                builder.errorCode(i);
                builder.errorType(errorType);
                return builder;
            }

            @JvmStatic
            public final Builder createFail(String apiName, String extraInfo, int i, int i2, String errorType) {
                Intrinsics.checkNotNullParameter(apiName, "apiName");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                Builder builder = new Builder(apiName, "fail", null);
                builder.extraInfo(extraInfo);
                builder.errorNo(i);
                builder.errorCode(i2);
                builder.errorType(errorType);
                return builder;
            }
        }

        public final Builder appendResponseData(String key, Object obj) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (this.LJ == null) {
                this.LJ = new SandboxJsonObject();
            }
            try {
                SandboxJsonObject sandboxJsonObject = this.LJ;
                Intrinsics.checkNotNull(sandboxJsonObject);
                sandboxJsonObject.put(key, obj);
                return this;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.cp.con8.ent1.api32", "apres1d", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("ApiCallbackData", "append", e);
                return this;
            }
        }

        public Builder(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z;
            this.LIZ = str;
            this.LIZIZ = str2;
            if (str2 == "fail") {
                z = true;
            } else {
                z = false;
            }
            this.LIZJ = z;
            this.LJII = "";
        }
    }

    public String toString() {
        String str = this.LIZJ;
        if (str == null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LIZIZ);
            this.LIZJ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "callbackDataJson.toStrin…CallbackDataString = it }");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        return str;
    }

    public final void setBackFgTs(long j) {
        this.LJ = j;
    }

    public ApiCallbackData(String str, JSONObject jSONObject, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this.LIZ = str;
        this.LIZIZ = jSONObject;
        this.LIZLLL = z;
    }
}
