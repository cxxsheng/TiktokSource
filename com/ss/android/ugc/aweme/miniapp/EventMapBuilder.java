package com.ss.android.ugc.aweme.miniapp;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes30.dex */
public class EventMapBuilder {
    public final Map<String, String> LIZ = new HashMap();

    public Map<String, String> builder() {
        return this.LIZ;
    }

    public static EventMapBuilder newBuilder() {
        return new EventMapBuilder();
    }

    public interface ParamRule {
        public static final ParamRule LIZ = new AnonymousClass1();

        static {
            new ParamRule() { // from class: com.ss.android.ugc.aweme.miniapp.EventMapBuilder.ParamRule.2
            };
        }

        /* renamed from: com.ss.android.ugc.aweme.miniapp.EventMapBuilder$ParamRule$1, reason: invalid class name */
        public class AnonymousClass1 implements ParamRule {
            public final String LIZ(String str) {
                if (!TextUtils.isEmpty(str) && !"null".equals(str)) {
                    return str;
                }
                return "";
            }
        }
    }

    public EventMapBuilder appendParam(String str, String str2) {
        ParamRule paramRule = ParamRule.LIZ;
        ((HashMap) this.LIZ).put(str, ((ParamRule.AnonymousClass1) paramRule).LIZ(str2));
        return this;
    }

    public EventMapBuilder appendParam(String str, int i) {
        String strValueOf = String.valueOf(i);
        ParamRule paramRule = ParamRule.LIZ;
        ((HashMap) this.LIZ).put(str, ((ParamRule.AnonymousClass1) paramRule).LIZ(strValueOf));
        return this;
    }
}
