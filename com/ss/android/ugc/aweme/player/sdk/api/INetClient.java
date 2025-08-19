package com.ss.android.ugc.aweme.player.sdk.api;

import X.C13US;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public interface INetClient {
    void LIZ(String str, Map<String, String> map, C13US c13us);

    void LIZIZ(String str, C13US c13us);

    void LIZJ();

    void LIZLLL(String str, Map<String, String> map, JSONObject jSONObject, int i, C13US c13us);

    void cancel();

    String getBackupDomain(String str);

    Map<String, String> getRequestHeader(String str);

    public static class NetError extends Error {
        public int code;

        @Override // java.lang.Throwable
        public String toString() {
            String name = getClass().getName();
            String localizedMessage = getLocalizedMessage();
            if (localizedMessage != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name);
                sb.append(", message: ");
                sb.append(localizedMessage);
                name = StringBuilderCache.release(sb);
            }
            if (getCause() != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(name);
                sb2.append(", cause: ");
                sb2.append(Log.getStackTraceString(getCause()));
                return StringBuilderCache.release(sb2);
            }
            return name;
        }

        public NetError(int i, String str, Throwable th) {
            super(str, th);
            this.code = i;
        }
    }
}
