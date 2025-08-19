package com.bytedance.ttcjpaysdk.code.common.nfc;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class NfcPreloadError {
    public final String LIZ;

    public static final class NetError extends NfcPreloadError {
        public final String LIZIZ;
        public final String LIZJ;

        public NetError() {
            this(null, 3);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NetError)) {
                return false;
            }
            NetError netError = (NetError) obj;
            return Intrinsics.areEqual(this.LIZIZ, netError.LIZIZ) && Intrinsics.areEqual(this.LIZJ, netError.LIZJ);
        }

        public final int hashCode() {
            int iHashCode = this.LIZIZ.hashCode() * 31;
            String str = this.LIZJ;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NetError(errorCode=");
            sb.append(this.LIZIZ);
            sb.append(", errorMsg=");
            sb.append(this.LIZJ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getErrorCode() {
            return this.LIZIZ;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public NetError(String str, int i) {
            String errorCode;
            if ((i & 1) != 0) {
                errorCode = "NP100002";
            } else {
                errorCode = null;
            }
            str = (i & 2) != 0 ? "net error" : str;
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            super(errorCode);
            this.LIZIZ = errorCode;
            this.LIZJ = str;
        }
    }

    public final String getErrCode() {
        return this.LIZ;
    }

    public static final class DisablePreload extends NfcPreloadError {
        public static final DisablePreload LIZIZ = new DisablePreload();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DisablePreload);
        }

        public final int hashCode() {
            return 1854966415;
        }

        public final String toString() {
            return "DisablePreload";
        }

        public DisablePreload() {
            super("NP100003");
        }
    }

    public static final class NotLogin extends NfcPreloadError {
        public static final NotLogin LIZIZ = new NotLogin();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NotLogin);
        }

        public final int hashCode() {
            return 2125029220;
        }

        public final String toString() {
            return "NotLogin";
        }

        public NotLogin() {
            super("NP100001");
        }
    }

    public NfcPreloadError(String str) {
        this.LIZ = str;
    }

    public static final class OtherError extends NfcPreloadError {
        public final String LIZIZ;
        public final String LIZJ;

        public OtherError() {
            this(null, 3);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OtherError)) {
                return false;
            }
            OtherError otherError = (OtherError) obj;
            return Intrinsics.areEqual(this.LIZIZ, otherError.LIZIZ) && Intrinsics.areEqual(this.LIZJ, otherError.LIZJ);
        }

        public final int hashCode() {
            int iHashCode = this.LIZIZ.hashCode() * 31;
            String str = this.LIZJ;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OtherError(errorCode=");
            sb.append(this.LIZIZ);
            sb.append(", errorMsg=");
            sb.append(this.LIZJ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public OtherError(String str, int i) {
            String errorCode;
            if ((i & 1) != 0) {
                errorCode = "";
            } else {
                errorCode = null;
            }
            str = (i & 2) != 0 ? "" : str;
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            super(errorCode);
            this.LIZIZ = errorCode;
            this.LIZJ = str;
        }
    }
}
