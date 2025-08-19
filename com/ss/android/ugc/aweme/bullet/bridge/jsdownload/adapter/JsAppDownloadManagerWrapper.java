package com.ss.android.ugc.aweme.bullet.bridge.jsdownload.adapter;

import O.O;
import X.C11U9;
import X.C11UZ;
import X.InterfaceC1568610qoS;
import X.InterfaceC19538311Pm;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.aweme.ad.download.api.JsDownloadListener;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import com.ss.android.ugc.aweme.bullet.bridge.jsdownload.adapter.JsAppDownloadManagerWrapper;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class JsAppDownloadManagerWrapper implements IJsAppDownloadManager, JsDownloadListener, InterfaceC19538311Pm {
    public final Context a;
    public final JsDownloadListener b;
    public final Lazy c;
    public final Lazy d;

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
    public final void LIZJ() {
        LJIIIZ().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
    public final void LIZLLL() {
        LJIIIZ().LIZLLL();
    }

    public final IJsAppDownloadManager LJIIIZ() {
        return (IJsAppDownloadManager) this.c.getValue();
    }

    public final InterfaceC1568610qoS LJIIJ() {
        return (InterfaceC1568610qoS) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
    public final void onDestroy() {
        LJIIIZ().onDestroy();
        LJIIJ().onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
    public final void onPause() {
        LJIIIZ().onPause();
        LJIIJ().onPause();
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
    public final void LIZIZ(JSONObject jSONObject) {
        LJIIIZ().LIZIZ(jSONObject);
    }

    @Override // X.InterfaceC19538311Pm
    public final void LJI(JSONObject jSONObject) {
        this.b.sendJsMsg("app_ad_event", jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
    public final void LIZ(Context context) {
        LJIIIZ().LIZ(context);
        LJIIJ().LIZ(context);
    }

    public static boolean LJIIJJI(JSONObject jSONObject) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("download_url")) == null) {
            return false;
        }
        return StringsKt__StringsJVMKt.startsWith$default(strOptString, "gametaskkey://", false, 2, null);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
    public final void cancelDownload(JSONObject jSONObject) {
        Intrinsics.checkNotNull(jSONObject);
        if (LJIIJJI(jSONObject)) {
            LJIIJ().cancelDownload(jSONObject);
        } else {
            LJIIIZ().cancelDownload(jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
    public final void unSubscribe(JSONObject jSONObject) {
        Intrinsics.checkNotNull(jSONObject);
        if (LJIIJJI(jSONObject)) {
            LJIIJ().unSubscribe(jSONObject);
        } else {
            LJIIIZ().unSubscribe(jSONObject);
        }
    }

    public static Map LJIIIIZZ(JSONArray jSONArray) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONArray != null && jSONArray.length() != 0) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    String strOptString = jSONObject.optString("download_url");
                    long jOptLong = jSONObject.optLong("click_download_time");
                    Intrinsics.checkNotNull(strOptString);
                    linkedHashMap.put(strOptString, Long.valueOf(jOptLong));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.jsd.ada.JsAppDownloadManagerWrapper", "genClickDownloadTimeMap", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
    public final void LJ(JSONObject jSONObject, C11UZ c11uz) {
        LJIIIZ().LJ(jSONObject, c11uz);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
    public final void LJII(JSONObject jSONObject, C11UZ c11uz) {
        LJIIIZ().LJII(jSONObject, c11uz);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.JsDownloadListener
    public final void sendJsMsg(String str, JSONObject jSONObject) {
        this.b.sendJsMsg(str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
    public final void LJFF(JSONObject jSONObject, final C11UZ c11uz) {
        C11U9 c11u9 = new C11U9(c11uz) { // from class: X.02Cw
            @Override // X.C11U9
            public final JSONObject LIZIZ(JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
                JSONArray jSONArrayOptJSONArray;
                JSONArray jSONArrayOptJSONArray2;
                JSONArray jSONArrayOptJSONArray3;
                if (jSONObject3 != null && jSONObject3.optInt("count") != 0) {
                    JSONObject jSONObject4 = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    JsAppDownloadManagerWrapper jsAppDownloadManagerWrapper = this;
                    JSONArray jSONArrayOptJSONArray4 = null;
                    if (jSONObject3 != null) {
                        jSONArrayOptJSONArray = jSONObject3.optJSONArray("data");
                    } else {
                        jSONArrayOptJSONArray = null;
                    }
                    jsAppDownloadManagerWrapper.getClass();
                    Map mapLJIIIIZZ = JsAppDownloadManagerWrapper.LJIIIIZZ(jSONArrayOptJSONArray);
                    JsAppDownloadManagerWrapper jsAppDownloadManagerWrapper2 = this;
                    if (jSONObject2 != null) {
                        jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("data");
                    } else {
                        jSONArrayOptJSONArray2 = null;
                    }
                    jsAppDownloadManagerWrapper2.getClass();
                    Map mapLJIIIIZZ2 = JsAppDownloadManagerWrapper.LJIIIIZZ(jSONArrayOptJSONArray2);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    JsAppDownloadManagerWrapper jsAppDownloadManagerWrapper3 = this;
                    if (jSONObject3 != null) {
                        jSONArrayOptJSONArray3 = jSONObject3.optJSONArray("data");
                    } else {
                        jSONArrayOptJSONArray3 = null;
                    }
                    jsAppDownloadManagerWrapper3.getClass();
                    JsAppDownloadManagerWrapper.LJIIL(jSONArrayOptJSONArray3, true, mapLJIIIIZZ2, arrayList, arrayList2, arrayList3);
                    JsAppDownloadManagerWrapper jsAppDownloadManagerWrapper4 = this;
                    if (jSONObject2 != null) {
                        jSONArrayOptJSONArray4 = jSONObject2.optJSONArray("data");
                    }
                    jsAppDownloadManagerWrapper4.getClass();
                    JsAppDownloadManagerWrapper.LJIIL(jSONArrayOptJSONArray4, false, mapLJIIIIZZ, arrayList, arrayList2, arrayList3);
                    if (arrayList.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02Ct
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t2, T t3) {
                                String strOptString = ((JSONObject) t3).optString("sort_time");
                                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                Long lValueOf = Long.valueOf(Long.parseLong(strOptString));
                                String strOptString2 = ((JSONObject) t2).optString("sort_time");
                                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(Long.parseLong(strOptString2)));
                            }
                        });
                    }
                    if (arrayList2.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new Comparator() { // from class: X.02Cu
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t2, T t3) {
                                String strOptString = ((JSONObject) t3).optString("sort_time");
                                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                Long lValueOf = Long.valueOf(Long.parseLong(strOptString));
                                String strOptString2 = ((JSONObject) t2).optString("sort_time");
                                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(Long.parseLong(strOptString2)));
                            }
                        });
                    }
                    if (arrayList3.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList3, new Comparator() { // from class: X.02Cv
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t2, T t3) {
                                String strOptString = ((JSONObject) t3).optString("sort_time");
                                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                Long lValueOf = Long.valueOf(Long.parseLong(strOptString));
                                String strOptString2 = ((JSONObject) t2).optString("sort_time");
                                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(Long.parseLong(strOptString2)));
                            }
                        });
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next());
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        jSONArray.put(it2.next());
                    }
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        jSONArray.put(it3.next());
                    }
                    jSONObject4.putOpt("count", Integer.valueOf(jSONArray.length()));
                    jSONObject4.putOpt("data", jSONArray);
                    jSONObject4.putOpt("code", 1);
                    return jSONObject4;
                }
                if (jSONObject2 != null) {
                    return jSONObject2;
                }
                return new JSONObject();
            }
        };
        LJIIJ().LIZIZ(c11u9.LJFF);
        LJIIIZ().LJFF(jSONObject, c11u9.LJ);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
    public final AdDownloadModel download(Context context, JSONObject jSONObject) {
        Intrinsics.checkNotNull(jSONObject);
        if (LJIIJJI(jSONObject)) {
            LJIIJ().download(context, jSONObject);
            return null;
        }
        return LJIIIZ().download(context, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
    public final void subscribe(Context context, JSONObject jSONObject) {
        Intrinsics.checkNotNull(jSONObject);
        if (LJIIJJI(jSONObject)) {
            LJIIJ().subscribe(context, jSONObject);
        } else {
            LJIIIZ().subscribe(context, jSONObject);
        }
    }

    public JsAppDownloadManagerWrapper(Context context, JsDownloadListener jsListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsListener, "jsListener");
        this.a = context;
        this.b = jsListener;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 297));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 298));
    }

    public static void LJIIL(JSONArray jSONArray, boolean z, Map map, List list, List list2, List list3) throws JSONException {
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    int iOptInt = jSONObject.optInt("tab_type");
                    String strOptString = jSONObject.optString("download_url");
                    long jOptLong = jSONObject.optLong("click_download_time");
                    Long l = (Long) ((LinkedHashMap) map).get(strOptString);
                    if (l == null || l.longValue() == 0 || l.longValue() <= jOptLong) {
                        if (z) {
                            new StringBuilder();
                            jSONObject.put("download_url", O.C("gametaskkey://", strOptString));
                        }
                        if (iOptInt != 1 && iOptInt != 2) {
                            if (iOptInt != 3) {
                                if (iOptInt == 4) {
                                    Intrinsics.checkNotNull(jSONObject);
                                    ((ArrayList) list3).add(jSONObject);
                                }
                            } else {
                                Intrinsics.checkNotNull(jSONObject);
                                ((ArrayList) list2).add(jSONObject);
                            }
                        } else {
                            Intrinsics.checkNotNull(jSONObject);
                            ((ArrayList) list).add(jSONObject);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.jsd.ada.JsAppDownloadManagerWrapper", "tabAdd", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }
}
