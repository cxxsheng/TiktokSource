package com.bytedance.ies.ugc.aweme.script.core.method.buildin;

import X.C599302Fg;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class UrlScriptMethodModule extends AbsScriptMethodModule {
    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public String name() {
        return "URL";
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public void loadModule() {
        registerMethod("stringify", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.UrlScriptMethodModule.1
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) throws NumberFormatException {
                Map map;
                String str;
                String str2;
                int iIntValue;
                String str3;
                if (list != null) {
                    try {
                        if (list.size() > 0) {
                            if (list.get(0) instanceof Map) {
                                map = (Map) list.get(0);
                            } else {
                                map = null;
                            }
                            if (map != null) {
                                Object obj = map.get("scheme");
                                String str4 = "";
                                if (!(obj instanceof String)) {
                                    str = "";
                                } else {
                                    str = (String) obj;
                                }
                                Object obj2 = map.get("host");
                                if (!(obj2 instanceof String)) {
                                    str2 = "";
                                } else {
                                    str2 = (String) obj2;
                                }
                                Object obj3 = map.get("port");
                                if (obj3 instanceof String) {
                                    try {
                                        iIntValue = Integer.parseInt((String) obj3);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.scr8.co.met.bui2.UrlScriptMethodModule$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                } else if (obj3 instanceof Number) {
                                    iIntValue = ((Integer) obj3).intValue();
                                } else {
                                    iIntValue = Integer.MIN_VALUE;
                                }
                                Object obj4 = map.get(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                                if (!(obj4 instanceof String)) {
                                    str3 = "";
                                } else {
                                    str3 = (String) obj4;
                                }
                                Object obj5 = map.get("fragment");
                                if (obj5 instanceof String) {
                                    str4 = (String) obj5;
                                }
                                Uri.Builder builder = new Uri.Builder();
                                if (!TextUtils.isEmpty(str)) {
                                    builder.scheme(str);
                                }
                                StringBuilder sb = new StringBuilder();
                                if (!TextUtils.isEmpty(str2)) {
                                    sb.append(Uri.encode(str2));
                                }
                                if (Integer.MIN_VALUE != iIntValue && iIntValue != -1) {
                                    sb.append(Constants.COLON_SEPARATOR);
                                    sb.append(iIntValue);
                                }
                                builder.encodedAuthority(sb.toString());
                                if (!TextUtils.isEmpty(str3)) {
                                    builder.path(str3);
                                }
                                Object obj6 = map.get("query");
                                if (obj6 instanceof Map) {
                                    for (Map.Entry entry : ((Map) obj6).entrySet()) {
                                        Object value = entry.getValue();
                                        if (value != null) {
                                            builder.appendQueryParameter((String) entry.getKey(), value.toString());
                                        }
                                    }
                                }
                                if (!TextUtils.isEmpty(str4)) {
                                    builder.fragment(str4);
                                }
                                return builder.build().toString();
                            }
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.scr8.co.met.bui2.UrlScriptMethodModule$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                return null;
            }
        });
        registerMethod("parse", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.UrlScriptMethodModule.2
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                String str;
                if (list != null) {
                    try {
                        if (list.size() > 0) {
                            if (list.get(0) instanceof String) {
                                str = (String) list.get(0);
                            } else {
                                str = "";
                            }
                            if (!TextUtils.isEmpty(str)) {
                                HashMap map = new HashMap();
                                Uri uri = Uri.parse(str);
                                map.put("scheme", uri.getScheme());
                                map.put("host", uri.getHost());
                                if (uri.getPort() != -1) {
                                    map.put("port", Integer.valueOf(uri.getPort()));
                                }
                                map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, uri.getPath());
                                HashMap map2 = new HashMap();
                                for (String str2 : uri.getQueryParameterNames()) {
                                    map2.put(str2, uri.getQueryParameter(str2));
                                }
                                map.put("query", map2);
                                map.put("fragment", uri.getFragment());
                                return map;
                            }
                            return null;
                        }
                        return null;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.scr8.co.met.bui2.UrlScriptMethodModule$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
                return null;
            }
        });
        registerMethod("appendQuery", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.UrlScriptMethodModule.3
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) throws JSONException {
                String str;
                JSONObject jSONObject;
                if (list != null && list.size() > 0) {
                    if (!(list.get(0) instanceof String)) {
                        str = "";
                    } else {
                        str = (String) list.get(0);
                    }
                    if (!TextUtils.isEmpty(str)) {
                        if (list.get(1) instanceof Map) {
                            jSONObject = C599302Fg.LIZIZ((Map) list.get(1));
                        } else {
                            jSONObject = new JSONObject();
                        }
                        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            builderBuildUpon.appendQueryParameter(next, jSONObject.optString(next));
                        }
                        return builderBuildUpon.build().toString();
                    }
                }
                return "";
            }
        });
        registerMethod("decodeURIComponent", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.UrlScriptMethodModule.4
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                String str = "";
                if (list != null && list.size() > 0) {
                    if (list.get(0) instanceof String) {
                        str = (String) list.get(0);
                    }
                    try {
                        return URLDecoder.decode(str, "UTF-8");
                    } catch (UnsupportedEncodingException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.scr8.co.met.bui2.UrlScriptMethodModule$4", "inv1", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                return str;
            }
        });
        registerMethod("encodeURIComponent", new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.script.core.method.buildin.UrlScriptMethodModule.5
            @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
            public Object invoke(List<?> list) {
                String str = "";
                if (list != null && list.size() > 0) {
                    if (list.get(0) instanceof String) {
                        str = (String) list.get(0);
                    }
                    try {
                        return URLEncoder.encode(str, "UTF-8");
                    } catch (UnsupportedEncodingException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.scr8.co.met.bui2.UrlScriptMethodModule$5", "inv1", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                return str;
            }
        });
    }
}
