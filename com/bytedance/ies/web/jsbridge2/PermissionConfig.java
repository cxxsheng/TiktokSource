package com.bytedance.ies.web.jsbridge2;

import X.C1519850pXo;
import X.C1520210pYO;
import X.C1520220pYP;
import X.C1520270pYU;
import X.C1520280pYV;
import X.InterfaceC1520390pYg;
import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class PermissionConfig {
    public final InterfaceC1520390pYg LIZJ;
    public final String LIZLLL;
    public Map<String, List<C1520210pYO>> LIZ = new ConcurrentHashMap();
    public volatile boolean LJ = false;
    public final LruCache<String, C1520270pYU> LIZIZ = new LruCache<>(128);

    public static class IllegalRemoteConfigException extends IllegalStateException {
        public IllegalRemoteConfigException(String str) {
            super(str);
        }
    }

    public final List<C1520210pYO> LIZIZ(String str) {
        if (this.LJ) {
            return this.LIZ.get(str);
        }
        throw new IllegalRemoteConfigException("Permission config is outdated!");
    }

    public static String LIZLLL(String str) {
        String[] strArrSplit;
        int length;
        if (str == null || (length = (strArrSplit = str.split("[.]")).length) < 2) {
            return null;
        }
        if (length == 2) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strArrSplit[length - 2]);
        sb.append(".");
        sb.append(strArrSplit[length - 1]);
        return StringBuilderCache.release(sb);
    }

    public static C1520210pYO LJFF(JSONObject jSONObject) {
        C1520210pYO c1520210pYO = new C1520210pYO();
        c1520210pYO.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(JSONObjectProtectorUtils.getString(jSONObject, "pattern"));
        c1520210pYO.LIZIZ = PermissionGroup.from(JSONObjectProtectorUtils.getString(jSONObject, "group"));
        c1520210pYO.LIZJ = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("included_methods");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                c1520210pYO.LIZJ.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
            }
        }
        c1520210pYO.LIZLLL = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("excluded_methods");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                c1520210pYO.LIZLLL.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray2, i2));
            }
        }
        return c1520210pYO;
    }

    public final C1520270pYU LIZ(String str) {
        C1520270pYU c1520270pYU = new C1520270pYU();
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        String authority = uri.getAuthority();
        String strLIZLLL = LIZLLL(authority);
        if (!TextUtils.isEmpty(scheme) && !TextUtils.isEmpty(authority) && strLIZLLL != null) {
            List<C1520210pYO> listLIZIZ = LIZIZ(strLIZLLL);
            if (listLIZIZ == null) {
                c1520270pYU.LIZ = PermissionGroup.PUBLIC;
                this.LIZIZ.put(str, c1520270pYU);
                return c1520270pYU;
            }
            for (C1520210pYO c1520210pYO : listLIZIZ) {
                if (c1520210pYO.LIZ.matcher(str).find()) {
                    if (c1520210pYO.LIZIZ.compareTo(c1520270pYU.LIZ) >= 0) {
                        c1520270pYU.LIZ = c1520210pYO.LIZIZ;
                    }
                    c1520270pYU.LIZIZ.addAll(c1520210pYO.LIZJ);
                    c1520270pYU.LIZJ.addAll(c1520210pYO.LIZLLL);
                }
            }
            this.LIZIZ.put(str, c1520270pYU);
            return c1520270pYU;
        }
        this.LIZIZ.put(str, c1520270pYU);
        return c1520270pYU;
    }

    public final void LJ(List list, JSONObject jSONObject) {
        try {
            C1519850pXo c1519850pXo = new C1519850pXo();
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, MiPushMessage.KEY_CONTENT);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject2, next);
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    copyOnWriteArrayList.add(LJFF(JSONArrayProtectorUtils.getJSONObject(jSONArray, i)));
                }
                concurrentHashMap.put(next, copyOnWriteArrayList);
                c1519850pXo.LIZJ(Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "package_version")), JSONObjectProtectorUtils.getString(jSONObject, "channel"));
            }
            this.LIZ = concurrentHashMap;
            c1519850pXo.LIZ("label_parse_config", list);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.PermissionConfig", "parseConfigurations", "org/json/JSONException", ProfileManager.VERSION);
            if (list != null) {
                C1519850pXo c1519850pXo2 = new C1519850pXo();
                c1519850pXo2.LIZJ(e.getClass().getSimpleName(), "exception_name");
                c1519850pXo2.LIZJ(e.getMessage(), "exception_message");
                c1519850pXo2.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "value");
                c1519850pXo2.LIZ("label_parse_config_exception", list);
            }
        }
        this.LIZIZ.evictAll();
        this.LJ = true;
    }

    public final C1520270pYU LIZJ(String str, List<TimeLineEvent> list) {
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        String authority = uri.getAuthority();
        String string = new Uri.Builder().scheme(scheme).authority(authority).path(uri.getPath()).toString();
        C1520270pYU c1520270pYU = new C1520270pYU();
        Object objValueOf = "null";
        if (authority != null && !authority.isEmpty()) {
            C1520270pYU c1520270pYU2 = this.LIZIZ.get(string);
            if (c1520270pYU2 != null) {
                C1519850pXo c1519850pXo = new C1519850pXo();
                c1519850pXo.LIZJ("from_cache", "from");
                c1519850pXo.LIZJ(c1520270pYU2.LIZ.toString(), "rule_permission_group");
                c1519850pXo.LIZJ(c1520270pYU2.LIZIZ.toString(), "rule_included_method");
                c1519850pXo.LIZJ(c1520270pYU2.LIZJ.toString(), "rule_excluded_method");
                c1519850pXo.LIZ("label_permission_checker_cache_rule", list);
                return c1520270pYU2;
            }
            C1520270pYU c1520270pYU3 = new C1520270pYU();
            Uri uri2 = Uri.parse(string);
            String scheme2 = uri2.getScheme();
            String authority2 = uri2.getAuthority();
            String strLIZLLL = LIZLLL(authority2);
            if (!TextUtils.isEmpty(scheme2) && !TextUtils.isEmpty(authority2) && strLIZLLL != null) {
                List<C1520210pYO> listLIZIZ = LIZIZ(strLIZLLL);
                C1519850pXo c1519850pXo2 = new C1519850pXo();
                c1519850pXo2.LIZJ(strLIZLLL, "shortened_host");
                if (listLIZIZ != null) {
                    objValueOf = Integer.valueOf(listLIZIZ.size());
                }
                c1519850pXo2.LIZJ(objValueOf, "config_size");
                c1519850pXo2.LIZ("label_permission_checker_remote_config", list);
                if (listLIZIZ == null) {
                    c1520270pYU3.LIZ = PermissionGroup.PUBLIC;
                    this.LIZIZ.put(string, c1520270pYU3);
                } else {
                    for (C1520210pYO c1520210pYO : listLIZIZ) {
                        if (c1520210pYO.LIZ.matcher(string).find()) {
                            if (c1520210pYO.LIZIZ.compareTo(c1520270pYU3.LIZ) >= 0) {
                                c1520270pYU3.LIZ = c1520210pYO.LIZIZ;
                            }
                            c1520270pYU3.LIZIZ.addAll(c1520210pYO.LIZJ);
                            c1520270pYU3.LIZJ.addAll(c1520210pYO.LIZLLL);
                        }
                    }
                    this.LIZIZ.put(string, c1520270pYU3);
                    C1519850pXo c1519850pXo3 = new C1519850pXo();
                    c1519850pXo3.LIZJ("from_merge", "from");
                    c1519850pXo3.LIZJ(c1520270pYU3.LIZ.toString(), "rule_permission_group");
                    c1519850pXo3.LIZJ(c1520270pYU3.LIZIZ.toString(), "rule_included_method");
                    c1519850pXo3.LIZJ(c1520270pYU3.LIZJ.toString(), "rule_excluded_method");
                    c1519850pXo3.LIZ("label_permission_checker_merge_remote_config", list);
                }
            } else {
                this.LIZIZ.put(string, c1520270pYU3);
            }
            C1519850pXo c1519850pXo4 = new C1519850pXo();
            c1519850pXo4.LIZJ("from_create", "from");
            c1519850pXo4.LIZ("label_permission_checker", list);
            return c1520270pYU3;
        }
        C1519850pXo c1519850pXo5 = new C1519850pXo();
        c1519850pXo5.LIZJ("null", "host");
        c1519850pXo5.LIZ("label_permission_checker_null_host", list);
        c1520270pYU.LIZ = PermissionGroup.PUBLIC;
        return c1520270pYU;
    }

    public PermissionConfig(String str, C1520280pYV c1520280pYV, Executor executor, JSONObject jSONObject, List list) {
        this.LIZLLL = str;
        this.LIZJ = c1520280pYV;
        if (jSONObject == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("com.bytedance.ies.web.jsbridge2.PermissionConfig.");
            sb.append(str);
            c1520280pYV.LIZ(StringBuilderCache.release(sb), new C1520220pYP(this, list, executor));
            return;
        }
        LJ(list, jSONObject);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("com.bytedance.ies.web.jsbridge2.PermissionConfig.");
        sb2.append(str);
        c1520280pYV.write(StringBuilderCache.release(sb2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }
}
