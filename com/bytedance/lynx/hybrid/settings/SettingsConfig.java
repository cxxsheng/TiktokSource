package com.bytedance.lynx.hybrid.settings;

import X.C2306131F8m;
import X.InterfaceC2306111F8k;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class SettingsConfig {
    public static final Companion Companion = new Companion();
    public final Companion.Builder builder;

    public static final class Companion {

        public static final class Builder {
            public Long absoluteInterval;
            public String host;
            public Long relativeInterval;
            public final Map<String, String> queries = new LinkedHashMap();
            public final Map<String, Function0<String>> queriesByExecution = new LinkedHashMap();
            public InterfaceC2306111F8k configParser = new InterfaceC2306111F8k() { // from class: X.1F8l
                @Override // X.InterfaceC2306111F8k
                public final C2306131F8m LIZ(String str) throws JSONException {
                    JSONObject jSONObjectLIZ = C1564480qhn.LIZ("data", new JSONObject(str));
                    if (jSONObjectLIZ != null) {
                        JSONObject jSONObject = new JSONObject();
                        Iterator<String> itKeys = jSONObjectLIZ.keys();
                        Intrinsics.checkExpressionValueIsNotNull(itKeys, "it.keys()");
                        while (itKeys.hasNext()) {
                            String key = itKeys.next();
                            Intrinsics.checkExpressionValueIsNotNull(key, "key");
                            JSONObject jSONObjectLIZ2 = C1564480qhn.LIZ(key, jSONObjectLIZ);
                            if (jSONObjectLIZ2 != null) {
                                jSONObject.put(key, JSONObjectProtectorUtils.getString(jSONObjectLIZ2, "val"));
                            }
                        }
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "res.toString()");
                        return new C2306131F8m(jSONObject, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    }
                    return null;
                }
            };

            public final Long getAbsoluteInterval$hybrid_settings_release() {
                return this.absoluteInterval;
            }

            public final InterfaceC2306111F8k getConfigParser$hybrid_settings_release() {
                return this.configParser;
            }

            public final Map<String, String> getQueries$hybrid_settings_release() {
                return this.queries;
            }

            public final Map<String, Function0<String>> getQueriesByExecution$hybrid_settings_release() {
                return this.queriesByExecution;
            }

            public final Long getRelativeInterval$hybrid_settings_release() {
                return this.relativeInterval;
            }

            public final SettingsConfig build() {
                return new SettingsConfig(this, null);
            }

            public final String getHost$hybrid_settings_release() {
                String str = this.host;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("host");
                }
                return str;
            }

            public final void setAbsoluteInterval$hybrid_settings_release(Long l) {
                this.absoluteInterval = l;
            }

            public final Builder setConfigParser(InterfaceC2306111F8k interfaceC2306111F8k) {
                this.configParser = interfaceC2306111F8k;
                return this;
            }

            public final void setConfigParser$hybrid_settings_release(InterfaceC2306111F8k interfaceC2306111F8k) {
                this.configParser = interfaceC2306111F8k;
            }

            public final void setHost$hybrid_settings_release(String str) {
                this.host = str;
            }

            public final void setRelativeInterval$hybrid_settings_release(Long l) {
                this.relativeInterval = l;
            }

            public final Builder addQueries(Map<String, String> map) {
                this.queries.putAll(map);
                return this;
            }

            public final Builder setAbsoluteInterval(long j) {
                this.absoluteInterval = Long.valueOf(j);
                return this;
            }

            public final Builder setRelativeInterval(long j) {
                this.relativeInterval = Long.valueOf(j);
                return this;
            }

            public final Builder setHost(String str) {
                if (!StringsKt__StringsKt.endsWith$default((CharSequence) str, '/', false, 2, (Object) null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append('/');
                    str = StringBuilderCache.release(sb);
                }
                this.host = str;
                return this;
            }

            public final Builder appendQuery(String str, String str2) {
                this.queries.put(str, str2);
                return this;
            }

            public final Builder appendQuery(String str, Function0<String> function0) {
                this.queriesByExecution.put(str, function0);
                return this;
            }
        }
    }

    public final Long getAbsoluteInterval() {
        return this.builder.getAbsoluteInterval$hybrid_settings_release();
    }

    public final Long getRelativeInterval() {
        return this.builder.getRelativeInterval$hybrid_settings_release();
    }

    public final String buildUrl() {
        StringBuilder sb = new StringBuilder(this.builder.getHost$hybrid_settings_release());
        boolean z = true;
        for (Map.Entry<String, String> entry : this.builder.getQueries$hybrid_settings_release().entrySet()) {
            if (z) {
                sb.append("?");
                z = false;
            } else {
                sb.append("&");
            }
            sb.append(entry.getKey());
            sb.append("=");
            sb.append(entry.getValue());
        }
        for (Map.Entry<String, Function0<String>> entry2 : this.builder.getQueriesByExecution$hybrid_settings_release().entrySet()) {
            if (z) {
                sb.append("?");
                z = false;
            } else {
                sb.append("&");
            }
            String strInvoke = entry2.getValue().invoke();
            if (strInvoke == null) {
                return null;
            }
            sb.append(entry2.getKey());
            sb.append("=");
            sb.append(strInvoke);
        }
        return sb.toString();
    }

    public SettingsConfig(Companion.Builder builder) {
        this.builder = builder;
    }

    public final C2306131F8m parseConfig(String str) {
        return this.builder.getConfigParser$hybrid_settings_release().LIZ(str);
    }

    public /* synthetic */ SettingsConfig(Companion.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }
}
