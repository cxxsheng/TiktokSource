package com.ss.android.ugc.aweme.app.event;

import X.C747990TFq;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public class EventMapBuilder {
    public Map<String, String> params = new HashMap();

    /* loaded from: classes.dex */
    public interface ParamRule {
        public static final ParamRule DEFAULT = new ParamRule() { // from class: X.01bL
            @Override // com.ss.android.ugc.aweme.app.event.EventMapBuilder.ParamRule
            public final String LIZ(String str) {
                if (!TextUtils.isEmpty(str) && !"null".equals(str)) {
                    return str;
                }
                return "";
            }
        };

        String LIZ(String str);
    }

    public Map<String, String> builder() {
        return this.params;
    }

    public static EventMapBuilder newBuilder() {
        return new EventMapBuilder();
    }

    public EventMapBuilder appendStagingFlag() {
        appendParam("_staging_flag", ProfileManager.VERSION);
        return this;
    }

    public EventMapBuilder clear() {
        this.params.clear();
        return this;
    }

    public boolean containsKey(String str) {
        return this.params.containsKey(str);
    }

    public String getValue(String str) {
        return this.params.get(str);
    }

    public EventMapBuilder appendParam(Map<? extends String, ? extends String> map) {
        if (map != null) {
            this.params.putAll(map);
        }
        return this;
    }

    public EventMapBuilder appendParam(HashMap<? extends String, ? extends String> map) {
        if (map != null) {
            this.params.putAll(map);
        }
        return this;
    }

    public EventMapBuilder appendParam(String str, String str2) {
        appendParam(str, str2, ParamRule.DEFAULT);
        return this;
    }

    public EventMapBuilder appendParam(String str, int i) {
        appendParam(str, String.valueOf(i), ParamRule.DEFAULT);
        return this;
    }

    public EventMapBuilder appendParamIfNotEmpty(String str, String str2) {
        if (str2 != null && !str2.isEmpty()) {
            appendParam(str, str2, ParamRule.DEFAULT);
            return this;
        }
        return this;
    }

    public EventMapBuilder appendParamIfNotNull(String str, String str2) {
        if (str2 != null) {
            appendParam(str, str2, ParamRule.DEFAULT);
            return this;
        }
        return this;
    }

    public EventMapBuilder appendParam(String str, long j) {
        appendParam(str, String.valueOf(j), ParamRule.DEFAULT);
        return this;
    }

    public EventMapBuilder appendParam(String str, Object obj) {
        if (obj != null) {
            if (obj instanceof String) {
                appendParam(str, (String) obj);
                return this;
            }
            if (obj instanceof Integer) {
                appendParam(str, ((Integer) obj).intValue());
                return this;
            }
            if (obj instanceof Long) {
                appendParam(str, ((Long) obj).longValue());
                return this;
            }
            appendParam(str, GsonProtectorUtils.toJson(GsonUtil.getGson(), obj));
        }
        return this;
    }

    public EventMapBuilder setBtm(String str, boolean z) {
        boolean z2;
        String strRelease;
        C747990TFq c747990TFq;
        if (str != null && str.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((String) null);
            sb.append('.');
            sb.append((String) null);
            sb.append(".c0.d0");
            c747990TFq = new C747990TFq(StringBuilderCache.release(sb), null, null);
        } else {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
            if (listSplit$default.size() >= 2) {
                if (listSplit$default.size() == 2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append((String) null);
                    sb2.append('.');
                    sb2.append((String) null);
                    sb2.append('.');
                    sb2.append((String) listSplit$default.get(0));
                    sb2.append('.');
                    sb2.append((String) listSplit$default.get(1));
                    strRelease = StringBuilderCache.release(sb2);
                } else if (listSplit$default.size() == 3) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append((String) null);
                    sb3.append('.');
                    sb3.append((String) listSplit$default.get(0));
                    sb3.append('.');
                    sb3.append((String) listSplit$default.get(1));
                    sb3.append('.');
                    sb3.append((String) listSplit$default.get(2));
                    strRelease = StringBuilderCache.release(sb3);
                } else if (listSplit$default.size() == 4) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append((String) listSplit$default.get(0));
                    sb4.append('.');
                    sb4.append((String) listSplit$default.get(1));
                    sb4.append('.');
                    sb4.append((String) listSplit$default.get(2));
                    sb4.append('.');
                    sb4.append((String) listSplit$default.get(3));
                    strRelease = StringBuilderCache.release(sb4);
                } else {
                    throw new IllegalArgumentException("BTM Arguments size > 4");
                }
                c747990TFq = new C747990TFq(strRelease, null, null);
            } else {
                throw new IllegalArgumentException("BTM at least has C.D ");
            }
        }
        appendParam("btm", c747990TFq.LIZ);
        appendParam("btm_pre", c747990TFq.LIZIZ);
        appendParam("btm_ppre", c747990TFq.LIZJ);
        return this;
    }

    public EventMapBuilder appendParam(String str, String str2, ParamRule paramRule) {
        this.params.put(str, paramRule.LIZ(str2));
        return this;
    }
}
