package com.ss.android.ugc.aweme.socialnotice.utils;

import X.C19853212fH;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class NoticeMobParams implements INoticeMobParams {
    public static final C19853212fH Companion = new C19853212fH();
    public final Lazy logMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(934));
    public String mEvent;

    @JvmStatic
    public static final INoticeMobParams create(INoticeMobParams iNoticeMobParams) {
        Companion.getClass();
        return C19853212fH.LIZ(iNoticeMobParams);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public String getEvent() {
        return this.mEvent;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public String getAccountType() {
        return get("account_type");
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public String getActionType() {
        return get("action_type");
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public String getContainGraph() {
        return get("contain_graph");
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public String getEnterFrom() {
        return get("enter_from");
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public String getEnterMethod() {
        return get("enter_method");
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public String getFilterType() {
        return get("filter_type");
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public String getIsItemAuthor() {
        return get("is_item_author");
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public String getPreviousPage() {
        return get("previous_page");
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public String getTabName() {
        return get("tab_name");
    }

    public final Map<String, String> LIZ() {
        return (Map) this.logMap$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public Set<Map.Entry<String, String>> getEntrySet() {
        return LIZ().entrySet();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public Set<String> getKeys() {
        return LIZ().keySet();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public int size() {
        return LIZ().size();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        insertToJson(jSONObject);
        return jSONObject;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public Map<String, String> toMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = getEntrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            String str = (String) key;
            if (str != null && !StringsKt__StringsKt.isBlank(str) && key != null) {
                linkedHashMap.put(key, entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @JvmStatic
    public static final INoticeMobParams create() {
        Companion.getClass();
        return new NoticeMobParams();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public INoticeMobParams setEvent(String str) {
        this.mEvent = str;
        return this;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public void insertToBundle(Bundle bundle) {
        if (bundle != null) {
            bundle.putSerializable("notice_mob_log_params", this);
        }
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public void insertToIntent(Intent intent) {
        if (intent != null) {
            intent.putExtra("notice_mob_log_params", this);
        }
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public INoticeMobParams setAccountType(String str) {
        setAccountType(str, true);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public INoticeMobParams setActionType(String str) {
        setActionType(str, true);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public INoticeMobParams setContainGraph(String str) {
        put("contain_graph", str);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public INoticeMobParams setEnterFrom(String str) {
        setEnterFrom(str, true);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public INoticeMobParams setEnterMethod(String str) {
        setEnterMethod(str, true);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public INoticeMobParams setFilterType(String str) {
        put("filter_type", str);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public INoticeMobParams setPreviousPage(String str) {
        setPreviousPage(str, true);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public INoticeMobParams setTabName(String str) {
        setTabName(str, true);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams, X.InterfaceC2242271Cik
    public String get(String str) {
        return LIZ().get(str);
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public INoticeMobParams remove(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            LIZ().remove(str);
        }
        return this;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public INoticeMobParams setIsItemAuthor(String isItemAuthor) {
        Intrinsics.checkNotNullParameter(isItemAuthor, "isItemAuthor");
        put("is_item_author", isItemAuthor);
        return this;
    }

    @JvmStatic
    public static final JSONObject toJson(INoticeMobParams iNoticeMobParams) {
        JSONObject json;
        Companion.getClass();
        if (iNoticeMobParams == null || (json = iNoticeMobParams.toJson()) == null) {
            return new JSONObject();
        }
        return json;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams, X.InterfaceC2242271Cik
    public void onEventV3(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, LIZ(), "com.ss.android.ugc.aweme.socialnotice.utils.NoticeMobParams", "com.ss.android.ugc.aweme.socialnotice.utils.NoticeMobParams", "onEventV3", "(Ljava/lang/String;)V", "0");
    }

    @JvmStatic
    public static final INoticeMobParams create(HashMap<String, String> map) {
        Companion.getClass();
        NoticeMobParams noticeMobParams = new NoticeMobParams();
        noticeMobParams.put(map);
        return noticeMobParams;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public void forEach(Function2<? super String, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        for (Map.Entry<String, String> entry : LIZ().entrySet()) {
            callback.invoke(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public void insertParamsToBundle(Bundle bundle) {
        if (bundle != null) {
            Iterator<T> it = getEntrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                CharSequence charSequence = (CharSequence) entry.getKey();
                if (charSequence != null && charSequence.length() != 0) {
                    bundle.putString((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public void insertToJson(JSONObject jSONObject) throws JSONException {
        String str;
        if (jSONObject != null) {
            Iterator<T> it = getEntrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                CharSequence charSequence = (CharSequence) entry.getKey();
                if (charSequence != null && charSequence.length() != 0 && (str = (String) entry.getKey()) != null) {
                    jSONObject.put(str, entry.getValue());
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public INoticeMobParams put(Map<String, ? extends Object> map) {
        if (map != null && (!map.isEmpty())) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                put(entry.getKey(), entry.getValue().toString());
            }
        }
        return this;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public INoticeMobParams tryPut(INoticeMobParams iNoticeMobParams) {
        Set<Map.Entry<String, String>> entrySet;
        if (iNoticeMobParams != null && (entrySet = iNoticeMobParams.getEntrySet()) != null) {
            Iterator<T> it = entrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                tryPut((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return this;
    }

    @JvmStatic
    public static final INoticeMobParams create(JSONObject jSONObject) {
        Companion.getClass();
        NoticeMobParams noticeMobParams = new NoticeMobParams();
        noticeMobParams.put(jSONObject);
        return noticeMobParams;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public INoticeMobParams put(INoticeMobParams iNoticeMobParams) {
        Set<Map.Entry<String, String>> entrySet;
        if (iNoticeMobParams != null && (entrySet = iNoticeMobParams.getEntrySet()) != null) {
            Iterator<T> it = entrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                put((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return this;
    }

    @JvmStatic
    public static final INoticeMobParams create(Uri uri) {
        Companion.getClass();
        NoticeMobParams noticeMobParams = new NoticeMobParams();
        noticeMobParams.put(uri);
        return noticeMobParams;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public String addToUrl(String str) {
        CharSequence charSequence;
        Iterator<T> it = getEntrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            CharSequence charSequence2 = (CharSequence) entry.getKey();
            if (charSequence2 != null && charSequence2.length() != 0 && (charSequence = (CharSequence) entry.getValue()) != null && charSequence.length() != 0) {
                Object value = entry.getValue();
                Intrinsics.checkNotNull(value);
                if (!StringsKt__StringsJVMKt.startsWith$default((String) value, "http://", false, 2, null)) {
                    Object value2 = entry.getValue();
                    Intrinsics.checkNotNull(value2);
                    if (!StringsKt__StringsJVMKt.startsWith$default((String) value2, "https://", false, 2, null)) {
                        String str2 = (String) entry.getKey();
                        String str3 = (String) entry.getValue();
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str3)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("&");
                            sb.append(str2);
                            sb.append("=");
                            if (!str.contains(StringBuilderCache.release(sb))) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("?");
                                sb2.append(str2);
                                sb2.append("=");
                                if (!str.contains(StringBuilderCache.release(sb2))) {
                                    if (!str.contains("?")) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(str);
                                        sb3.append("?");
                                        str = StringBuilderCache.release(sb3);
                                    }
                                    if (!str.endsWith("?")) {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append(str);
                                        sb4.append("&");
                                        str = StringBuilderCache.release(sb4);
                                    }
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append(str);
                                    sb5.append(str2);
                                    String strRelease = StringBuilderCache.release(sb5);
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append(strRelease);
                                    sb6.append("=");
                                    String strRelease2 = StringBuilderCache.release(sb6);
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append(strRelease2);
                                    sb7.append(str3);
                                    str = StringBuilderCache.release(sb7);
                                }
                            }
                        }
                    }
                }
            }
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public INoticeMobParams put(JSONObject jSONObject) {
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                put(next, JSONObjectProtectorUtils.getString(jSONObject, next));
            }
        }
        return this;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public INoticeMobParams put(Uri uri) {
        if (uri != null) {
            String scheme = uri.getScheme();
            String host = uri.getHost();
            if (scheme != null && scheme.length() != 0) {
                put("scheme", scheme);
            }
            if (host != null && host.length() != 0) {
                put("host", host);
            }
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames != null) {
                for (String str : queryParameterNames) {
                    put(str, uri.getQueryParameter(str));
                }
            }
        }
        return this;
    }

    @JvmStatic
    public static final INoticeMobParams create(String str) {
        Uri uri;
        Companion.getClass();
        NoticeMobParams noticeMobParams = new NoticeMobParams();
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            try {
                uri = Uri.parse(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc.ut.not58", "c", "java/lang/Throwable", ProfileManager.VERSION);
                uri = null;
            }
            NoticeMobParams noticeMobParams2 = new NoticeMobParams();
            noticeMobParams2.put(uri);
            return noticeMobParams2;
        }
        return noticeMobParams;
    }

    @JvmStatic
    public static final String addToUrl(String str, INoticeMobParams iNoticeMobParams) {
        String strAddToUrl;
        Companion.getClass();
        if (iNoticeMobParams != null && (strAddToUrl = iNoticeMobParams.addToUrl(str)) != null) {
            return strAddToUrl;
        }
        return str;
    }

    @JvmStatic
    public static final void insertToIntent(Intent intent, INoticeMobParams iNoticeMobParams) {
        Companion.getClass();
        if (iNoticeMobParams != null) {
            iNoticeMobParams.insertToIntent(intent);
        }
    }

    @JvmStatic
    public static final void insertToJson(JSONObject jSONObject, INoticeMobParams iNoticeMobParams) {
        Companion.getClass();
        if (iNoticeMobParams != null) {
            iNoticeMobParams.insertToJson(jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams
    public void insertToBundle(Bundle bundle, String str) {
        if (str != null && str.length() != 0 && bundle != null) {
            bundle.putSerializable(str, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams, X.InterfaceC2242271Cik
    public INoticeMobParams setAccountType(String str, boolean z) {
        put("account_type", str, z);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams, X.InterfaceC2242271Cik
    public INoticeMobParams setActionType(String str, boolean z) {
        put("action_type", str, z);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams, X.InterfaceC2242271Cik
    public INoticeMobParams setEnterFrom(String str, boolean z) {
        put("enter_from", str, z);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams, X.InterfaceC2242271Cik
    public INoticeMobParams setEnterMethod(String str, boolean z) {
        put("enter_method", str, z);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams, X.InterfaceC2242271Cik
    public INoticeMobParams setPreviousPage(String str, boolean z) {
        put("previous_page", str, z);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams, X.InterfaceC2242271Cik
    public INoticeMobParams setTabName(String str, boolean z) {
        put("tab_name", str, z);
        return this;
    }

    @JvmStatic
    public static final INoticeMobParams create(String str, String str2) {
        Companion.getClass();
        NoticeMobParams noticeMobParams = new NoticeMobParams();
        noticeMobParams.put(str, str2);
        return noticeMobParams;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams, X.InterfaceC2242271Cik
    public INoticeMobParams put(String str, String str2) {
        if (str != null && str.length() != 0) {
            LIZ().put(str, str2);
        }
        return this;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams, X.InterfaceC2242271Cik
    public INoticeMobParams tryPut(String str, String str2) {
        if (str != null && str.length() != 0 && !LIZ().containsKey(str)) {
            LIZ().put(str, str2);
        }
        return this;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams, X.InterfaceC2242271Cik
    public INoticeMobParams put(String str, String str2, boolean z) {
        if (z) {
            put(str, str2);
            return this;
        }
        tryPut(str, str2);
        return this;
    }
}
