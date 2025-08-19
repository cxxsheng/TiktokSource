package com.ss.android.ugc.aweme.ecg;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* loaded from: classes35.dex */
public final class BBoxUploader {

    /* loaded from: classes.dex */
    public static final class ResponseParams {
        public final int code;
        public final Object msg;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.code), this.msg};
        }

        public final ResponseParams copy(int i, Object msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new ResponseParams(i, msg);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ResponseParams) {
                return CheckNpe.checkEqual(((ResponseParams) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("BBoxUploader$ResponseParams:%s,%s", getObjects());
        }

        public final int getCode() {
            return this.code;
        }

        public final Object getMsg() {
            return this.msg;
        }

        public ResponseParams(int i, Object msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.code = i;
            this.msg = msg;
        }
    }

    public BBoxUploader() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.callTimeout(20L, TimeUnit.SECONDS);
        GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
    }
}
