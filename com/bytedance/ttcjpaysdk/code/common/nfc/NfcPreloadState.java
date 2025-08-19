package com.bytedance.ttcjpaysdk.code.common.nfc;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class NfcPreloadState {
    public /* synthetic */ NfcPreloadState(int i) {
        this();
    }

    public static final class PreLoadFail extends NfcPreloadState {
        public final NfcPreloadError LIZ;

        public final NfcPreloadError getError() {
            return this.LIZ;
        }

        public final int hashCode() {
            return Objects.hash(this.LIZ);
        }

        public final String toString() {
            return CheckNpe.toStringFormat("NfcPreloadState$PreLoadFail:%s", this.LIZ);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PreLoadFail(NfcPreloadError error) {
            super(0);
            Intrinsics.checkNotNullParameter(error, "error");
            this.LIZ = error;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PreLoadFail)) {
                return false;
            }
            return CheckNpe.checkEqual(new Object[]{((PreLoadFail) obj).LIZ}, new Object[]{this.LIZ});
        }
    }

    public static final class PreLoadFinish extends NfcPreloadState {
        public final JSONObject LIZ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PreLoadFinish) && Intrinsics.areEqual(this.LIZ, ((PreLoadFinish) obj).LIZ);
        }

        public final int hashCode() {
            JSONObject jSONObject = this.LIZ;
            if (jSONObject == null) {
                return 0;
            }
            return jSONObject.hashCode();
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PreLoadFinish(resp=");
            sb.append(this.LIZ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final JSONObject getResp() {
            return this.LIZ;
        }

        public PreLoadFinish(JSONObject jSONObject) {
            super(0);
            this.LIZ = jSONObject;
        }
    }

    public static final class PreLoadStart extends NfcPreloadState {
        public final long LIZ;

        public final Object[] LIZ() {
            return new Object[]{Long.valueOf(this.LIZ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PreLoadStart) {
                return CheckNpe.checkEqual(((PreLoadStart) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("NfcPreloadState$PreLoadStart:%s", LIZ());
        }

        public final long getTimestamp() {
            return this.LIZ;
        }

        public PreLoadStart(long j) {
            super(0);
            this.LIZ = j;
        }
    }

    public static final class Init extends NfcPreloadState {
        public static final Init INSTANCE = new Init();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Init);
        }

        public final int hashCode() {
            return -109078987;
        }

        public final String toString() {
            return "Init";
        }

        public Init() {
            super(0);
        }
    }

    public NfcPreloadState() {
    }
}
