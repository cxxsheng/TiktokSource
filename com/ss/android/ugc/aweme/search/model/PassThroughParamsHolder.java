package com.ss.android.ugc.aweme.search.model;

import X.C1181120gjT;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class PassThroughParamsHolder {
    public static final Lazy<PassThroughParamsHolder> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(775));
    public String LIZ = "";
    public final ConcurrentHashMap<String, HashMap<String, String>> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, HashMap<String, String>> LIZJ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, HashMap<String, String>> LIZLLL = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Boolean> LJ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Boolean> LJFF = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Boolean> LJI = new ConcurrentHashMap<>();

    public static boolean LJ(String str) {
        if (!Intrinsics.areEqual(str, "delivery_address_fresh") && !Intrinsics.areEqual(str, "tab_search") && !Intrinsics.areEqual(str, "calendar_filter_search_back")) {
            return false;
        }
        return true;
    }

    public final void LIZIZ(String passParams) {
        Intrinsics.checkNotNullParameter(passParams, "passParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[addPassThroughParams] passParams: ");
        sb.append(passParams);
        C1181120gjT.LIZ("PassThroughViewModel", StringBuilderCache.release(sb));
        if (passParams.length() == 0) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(passParams);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArray.get(i);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) obj;
                Object obj2 = jSONObject.get("pass_params_content");
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject2 = (JSONObject) obj2;
                HashMap<String, String> map = new HashMap<>();
                Iterator<String> itKeys = jSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj3 = jSONObject2.get(next);
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                    map.put(next, (String) obj3);
                }
                Object obj4 = jSONObject.get("pass_params_tabs");
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type org.json.JSONArray");
                JSONArray jSONArray2 = (JSONArray) obj4;
                ArrayList arrayList = new ArrayList();
                if (jSONArray2.length() > 0) {
                    int length2 = jSONArray2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        if (jSONArray2.get(i2) instanceof String) {
                            Object obj5 = jSONArray2.get(i2);
                            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                            arrayList.add((String) obj5);
                        }
                    }
                }
                LIZ(map, arrayList, JSONObjectProtectorUtils.getBoolean(jSONObject, "pass_after_life_filter"), JSONObjectProtectorUtils.getBoolean(jSONObject, "pass_all_later_search"));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mo.pas8", "apasthrp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[addPassThroughParams] 协议解析异常，请检查传参，passParams: ");
            sb2.append(passParams);
            C1181120gjT.LIZJ("PassThroughViewModel", StringBuilderCache.release(sb2), null);
        }
    }

    public final void LIZJ(String str, String str2, HashMap<String, String> map) {
        int iHashCode = str.hashCode();
        if (iHashCode != 3415681) {
            if (iHashCode != 802524083) {
                if (iHashCode == 1055923014 && str.equals("needInAll")) {
                    HashMap<String, String> map2 = this.LIZIZ.get(str2);
                    if (map2 != null) {
                        for (String str3 : map.keySet()) {
                            Intrinsics.checkNotNullExpressionValue(str3, "next(...)");
                            map2.remove(str3);
                        }
                    }
                    HashMap<String, String> map3 = this.LIZJ.get(str2);
                    if (map3 != null) {
                        for (String str4 : map.keySet()) {
                            Intrinsics.checkNotNullExpressionValue(str4, "next(...)");
                            map3.remove(str4);
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (str.equals("needInFilter")) {
                HashMap<String, String> map4 = this.LIZIZ.get(str2);
                if (map4 != null) {
                    for (String str5 : map.keySet()) {
                        Intrinsics.checkNotNullExpressionValue(str5, "next(...)");
                        map4.remove(str5);
                    }
                }
                HashMap<String, String> map5 = this.LIZLLL.get(str2);
                if (map5 != null) {
                    for (String str6 : map.keySet()) {
                        Intrinsics.checkNotNullExpressionValue(str6, "next(...)");
                        map5.remove(str6);
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (str.equals("once")) {
            HashMap<String, String> map6 = this.LIZJ.get(str2);
            if (map6 != null) {
                for (String str7 : map.keySet()) {
                    Intrinsics.checkNotNullExpressionValue(str7, "next(...)");
                    map6.remove(str7);
                }
            }
            HashMap<String, String> map7 = this.LIZLLL.get(str2);
            if (map7 != null) {
                for (String str8 : map.keySet()) {
                    Intrinsics.checkNotNullExpressionValue(str8, "next(...)");
                    map7.remove(str8);
                }
            }
        }
    }

    public final HashMap<String, String> LIZLLL(String tabType, NewRequestType requestType, String searchSource) {
        HashMap<String, String> map;
        HashMap<String, String> map2;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        HashMap<String, String> map3 = new HashMap<>();
        HashMap map4 = new HashMap();
        Boolean bool = this.LJ.get(tabType);
        if ((((requestType == NewRequestType.FIRST_BRUSH || requestType == NewRequestType.PULL_REFRESH) && Intrinsics.areEqual(bool, Boolean.FALSE)) || requestType == NewRequestType.LOAD_MORE) && (map2 = this.LIZIZ.get(tabType)) != null) {
            map4.putAll(map2);
        }
        map3.putAll(map4);
        HashMap map5 = new HashMap();
        Boolean bool2 = this.LJFF.get(tabType);
        if ((LJ(searchSource) || Intrinsics.areEqual(bool2, Boolean.FALSE) || requestType == NewRequestType.LOAD_MORE) && (map = this.LIZJ.get(tabType)) != null) {
            map5.putAll(map);
        }
        map3.putAll(map5);
        HashMap map6 = new HashMap();
        HashMap<String, String> map7 = this.LIZLLL.get(tabType);
        if (map7 != null) {
            map6.putAll(map7);
        }
        map3.putAll(map6);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getPassThroughParams-new] passParams: ");
        sb.append(FormatExtensionKtKt.toJSONString(map3));
        C1181120gjT.LIZ("PassThroughViewModel", StringBuilderCache.release(sb));
        if (map3.isEmpty()) {
            return null;
        }
        return map3;
    }

    public final void LIZ(HashMap<String, String> map, List<String> list, boolean z, boolean z2) {
        if (z2) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                String str = (String) next;
                LIZJ("needInAll", str, map);
                HashMap<String, String> map2 = this.LIZLLL.get(str);
                if (map2 != null) {
                    map2.putAll(map);
                } else {
                    this.LIZLLL.put(str, new HashMap<>(map));
                }
                this.LJI.put(str, Boolean.FALSE);
            }
            return;
        }
        if (z) {
            Iterator it2 = ((ArrayList) list).iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                String str2 = (String) next2;
                LIZJ("needInFilter", str2, map);
                HashMap<String, String> map3 = this.LIZJ.get(str2);
                if (map3 != null) {
                    map3.putAll(map);
                } else {
                    this.LIZJ.put(str2, new HashMap<>(map));
                }
                this.LJFF.put(str2, Boolean.FALSE);
                this.LIZ = "";
            }
            return;
        }
        Iterator it3 = ((ArrayList) list).iterator();
        while (it3.hasNext()) {
            Object next3 = it3.next();
            Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
            String str3 = (String) next3;
            LIZJ("once", str3, map);
            HashMap<String, String> map4 = this.LIZIZ.get(str3);
            if (map4 != null) {
                map4.putAll(map);
            } else {
                this.LIZIZ.put(str3, new HashMap<>(map));
            }
            this.LJ.put(str3, Boolean.FALSE);
            this.LIZ = "";
        }
    }
}
