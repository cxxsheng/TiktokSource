package com.bytedance.bdp.app.miniapp.pkg.app;

import X.C0IVI;
import X.C0IX6;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaReserveConst;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.PluginContext;
import com.tt.miniapp.PluginManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppMetaInfo extends MetaInfo {
    public static final /* synthetic */ int LJJJLZIJ = 0;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public final boolean LJIJJLI;
    public String LJIL;
    public final Lazy LJJ;
    public final Lazy LJJI;
    public final Lazy LJJIFFI;
    public final Lazy LJJII;
    public boolean LJJIII;
    public long LJJIIJ;
    public long LJJIIJZLJL;
    public long LJJIIZ;
    public long LJJIIZI;
    public String LJJIJ;
    public final Lazy LJJIJIIJI;
    public final Lazy LJJIJIIJIL;
    public final Lazy LJJIJIL;
    public final Lazy LJJIJL;
    public final Lazy LJJIJLIJ;
    public final Lazy LJJIL;
    public final Lazy LJJIZ;
    public final Lazy LJJJ;
    public final Lazy LJJJI;
    public final Lazy LJJJIL;
    public JSONObject LJJJJ;
    public final Lazy LJJJJI;
    public final Lazy LJJJJIZL;
    public final Lazy LJJJJJ;
    public final Lazy LJJJJJL;
    public final Lazy LJJJJL;
    public final MiniAppMetaInfo$pluginContextCache$1 LJJJJLI;
    public final Lazy LJJJJLL;
    public final Map<String, PluginManager.PluginEntry> LJJJJZ;
    public final Map<String, PluginManager.PluginEntry> LJJJJZI;
    public final Map<String, AbsentValue<AppConfig>> LJJJLIIL;
    public final Lazy LJJJLL;
    public final MetaSource source;
    public final TriggerType triggerType;

    @JvmStatic
    public static final MiniAppMetaInfo create(JSONObject jSONObject, String str, String str2, SchemaInfo.VersionType versionType, TriggerType triggerType, MetaSource metaSource) {
        return C0IX6.LIZ(jSONObject, str, str2, versionType, triggerType, metaSource);
    }

    public final String getInteractionSchema() {
        return this.LJIL;
    }

    public final String getRequestUrl() {
        return this.LJJIJ;
    }

    public final long getStartCpuTime() {
        return this.LJJIIJZLJL;
    }

    public final long getStartTimeStamp() {
        return this.LJJIIJ;
    }

    public final long getStopCpuTime() {
        return this.LJJIIZI;
    }

    public final long getStopTimeStamp() {
        return this.LJJIIZ;
    }

    public final boolean isLatestMeta() {
        return this.LJJIII;
    }

    public final PluginContext LJIIIZ() {
        return this.LJJJJLI.getValue();
    }

    public final List<XPluginPkgInfo> LJI() {
        return (List) this.LJJJJIZL.getValue();
    }

    public final Map<String, C0IVI> LJII() {
        return (Map) this.LJIJ.getValue();
    }

    public final String LJIIIIZZ() {
        Object value = this.LJJIFFI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-metaBuildTag>(...)");
        return (String) value;
    }

    public final boolean LJIIJ() {
        return ((Boolean) this.LJJJJLL.getValue()).booleanValue();
    }

    public final boolean LJIIJJI() {
        return ((Boolean) this.LJJIJIIJI.getValue()).booleanValue();
    }

    public final List<MiniAppPkgInfo> getPkgList() {
        return (List) this.LJIILLIIL.getValue();
    }

    public final RequestType getReqType() {
        return (RequestType) this.LJJI.getValue();
    }

    public final SchemaInfo.VersionType getVersionType() {
        return (SchemaInfo.VersionType) this.LJJ.getValue();
    }

    @Override // com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo
    public final String toString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(getOriginData());
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "originData.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void LJ() {
        MiniAppMetaInfo$pluginContextCache$1 miniAppMetaInfo$pluginContextCache$1 = this.LJJJJLI;
        synchronized (miniAppMetaInfo$pluginContextCache$1) {
            PluginContext pluginContext = miniAppMetaInfo$pluginContextCache$1.a;
            if (pluginContext != null) {
                miniAppMetaInfo$pluginContextCache$1.a = null;
                pluginContext.pluginGroup.close();
            }
        }
    }

    public final void replaceInteractionSchema(String str) {
        this.LJIL = str;
    }

    public final boolean LJIIL(String str) {
        if (str == null) {
            return false;
        }
        return LJII().containsKey(AppConfigParser.getPagePath(str));
    }

    public final PluginManager.PluginEntry LJIILJJIL(String pagePath) {
        Intrinsics.checkNotNullParameter(pagePath, "pagePath");
        String pagePath2 = AppConfigParser.getPagePath(pagePath);
        synchronized (this.LJJJJZ) {
            if (this.LJJJJZ.containsKey(pagePath2)) {
                return (PluginManager.PluginEntry) ((LinkedHashMap) this.LJJJJZ).get(pagePath2);
            }
            PluginManager.PluginEntry pluginEntryMatchXPluginPage = PluginManager.matchXPluginPage(pagePath2, this);
            synchronized (this.LJJJJZ) {
                this.LJJJJZ.put(pagePath2, pluginEntryMatchXPluginPage);
            }
            return pluginEntryMatchXPluginPage;
        }
    }

    public final String LJFF(String str) {
        String str2;
        if (str == null) {
            return null;
        }
        String[] pagePathAndQuery = AppConfigParser.getPagePathAndQuery(AppConfigParser.LJII(str));
        C0IVI c0ivi = LJII().get(pagePathAndQuery[0]);
        if (c0ivi == null || (str2 = c0ivi.LIZ) == null) {
            return null;
        }
        if (StringsKt__StringsKt.indexOf$default((CharSequence) str2, "?", 0, false, 6, (Object) null) > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append('&');
            sb.append(pagePathAndQuery[1]);
            return StringBuilderCache.release(sb);
        }
        if (pagePathAndQuery[1].length() > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append('?');
            sb2.append(pagePathAndQuery[1]);
            return StringBuilderCache.release(sb2);
        }
        return str2;
    }

    public final Chain<AppConfig> LJIILIIL(String xPluginId) {
        AbsentValue<AppConfig> absentValue;
        Intrinsics.checkNotNullParameter(xPluginId, "xPluginId");
        synchronized (this.LJJJLIIL) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.LJJJLIIL;
            Object absentValue2 = linkedHashMap.get(xPluginId);
            if (absentValue2 == null) {
                absentValue2 = new AbsentValue();
                linkedHashMap.put(xPluginId, absentValue2);
            }
            absentValue = (AbsentValue) absentValue2;
        }
        AbsentValue<AppConfig>.Value<AppConfig> value = absentValue.getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        Throwable error = absentValue.getError();
        if (error != null) {
            return Chain.Companion.create(new ALambdaS895S0100000_11(error, 14));
        }
        return LJIIIZ().loadXPluginConfig(xPluginId, absentValue);
    }

    public final void setAsyncUpdateMeta(MiniAppMetaInfo newMetaInfo) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(newMetaInfo, "newMetaInfo");
        this.latestUpdateTimeStamp = newMetaInfo.latestUpdateTimeStamp;
        JSONObject originData = getOriginData();
        JSONObject originData2 = newMetaInfo.getOriginData();
        String encryKey = getEncryKey();
        String encryIV = getEncryIV();
        String encryKey2 = newMetaInfo.getEncryKey();
        String encryIV2 = newMetaInfo.getEncryIV();
        String[] strArr = {"share_level", "state", "version_state", "ad", "biz_custom_xconfig", "rit_relation", "ad_tag"};
        int i = 0;
        do {
            String str = strArr[i];
            originData.put(str, originData2.opt(str));
            i++;
        } while (i < 7);
        if (this.isGame) {
            String[] strArr2 = {"preview_plugin", "ma_plugin_list"};
            int i2 = 0;
            do {
                String str2 = strArr2[i2];
                originData.put(str2, originData2.opt(str2));
                i2++;
            } while (i2 < 2);
            JSONObject jSONObjectOptJSONObject2 = originData.optJSONObject("mix_json");
            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = originData2.optJSONObject("mix_json")) != null) {
                int i3 = 0;
                do {
                    String str3 = strArr2[i3];
                    jSONObjectOptJSONObject2.put(str3, jSONObjectOptJSONObject.opt(str3));
                    i3++;
                } while (i3 < 2);
            }
        }
        String[] needReEncryptUpdateKeys = MetaReserveConst.META_ENCRYPT_KEY;
        Intrinsics.checkNotNullExpressionValue(needReEncryptUpdateKeys, "needReEncryptUpdateKeys");
        for (String str4 : needReEncryptUpdateKeys) {
            String strOptString = originData2.optString(str4);
            Intrinsics.checkNotNullExpressionValue(strOptString, "newOriginData.optString(key)");
            originData.put(str4, SafetyUtil.AESEncrypt(encryKey, encryIV, SafetyUtil.AESDecrypt(encryKey2, encryIV2, strOptString)));
        }
        if (newMetaInfo.versionCode != this.versionCode) {
            this.LJJIII = false;
        }
        setAsyncUpdateMeta();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppMetaInfo(JSONObject allData, TriggerType triggerType, MetaSource source) {
        super(allData, source.LIZ);
        Intrinsics.checkNotNullParameter(allData, "allData");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        Intrinsics.checkNotNullParameter(source, "source");
        this.triggerType = triggerType;
        this.source = source;
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 86));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 84));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 74));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 82));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 91));
        JSONObject jSONObject = this.appConfig;
        this.LJIJJLI = jSONObject != null ? jSONObject.optBoolean("usePackageAppConfig", false) : false;
        this.LJIL = getOriginData().optString("interactive_url");
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(allData, 93));
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(allData, 92));
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 85));
        this.LJJII = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo$latestCloudVersion$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(this.this$0.getOriginData().optInt("latest_cloud_version", 0));
            }
        });
        this.LJJIII = true;
        this.LJJIJIIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 81));
        this.LJJIJIIJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 78));
        this.LJJIJIL = LazyKt__LazyJVMKt.lazy(new Function0<JSONObject>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo$extensionInfo$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JSONObject invoke() {
                try {
                    JSONObject jSONObject2 = this.this$0.appConfig;
                    String strOptString = null;
                    if (jSONObject2 != null) {
                        strOptString = jSONObject2.optString("extension_info", null);
                    }
                    if (strOptString == null) {
                        return new JSONObject();
                    }
                    return new JSONObject(strOptString);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.pk.ap.MiniAppMetaInfo$extensionInfo$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    return new JSONObject();
                }
            }
        });
        this.LJJIJL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 83));
        this.LJJIJLIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 79));
        this.LJJIL = LazyKt__LazyJVMKt.lazy(new Function0<Map<String, Set<? extends Integer>>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo$lcpImagePathMap$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, Set<? extends Integer>> invoke() {
                String strOptString;
                JSONObject jSONObjectOptJSONObject = this.this$0.getOriginData().optJSONObject("lcp_image");
                if (jSONObjectOptJSONObject == null) {
                    return Collections.emptyMap();
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("resources");
                if (jSONObjectOptJSONObject2 == null) {
                    return Collections.emptyMap();
                }
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "resources.keys()");
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    HashSet hashSet = new HashSet();
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray(key);
                    if (jSONArrayOptJSONArray != null) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject3 != null && (strOptString = jSONObjectOptJSONObject3.optString("url")) != null && strOptString.length() != 0) {
                                hashSet.add(Integer.valueOf(strOptString.hashCode()));
                            }
                        }
                        if (!hashSet.isEmpty()) {
                            Intrinsics.checkNotNullExpressionValue(key, "key");
                            map.put(key, hashSet);
                        }
                    }
                }
                return map;
            }
        });
        this.LJJIZ = LazyKt__LazyJVMKt.lazy(new Function0<Map<String, ArrayList<Pair<? extends String, ? extends Integer>>>>() { // from class: com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo$launchRoutePath$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, ArrayList<Pair<? extends String, ? extends Integer>>> invoke() {
                JSONObject jSONObjectOptJSONObject;
                JSONObject jSONObjectOptJSONObject2 = this.this$0.getOriginData().optJSONObject("launch_route_path");
                if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("page_paths")) != null) {
                    HashMap map = new HashMap();
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "pagePaths.keys()");
                    while (itKeys.hasNext()) {
                        String key = itKeys.next();
                        ArrayList arrayList = new ArrayList();
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(key);
                        if (jSONArrayOptJSONArray != null) {
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject3 != null) {
                                    String routePath = jSONObjectOptJSONObject3.optString("route_path");
                                    Intrinsics.checkNotNullExpressionValue(routePath, "routePath");
                                    if (routePath.length() != 0) {
                                        double dOptDouble = jSONObjectOptJSONObject3.optDouble("ratio", 0.0d);
                                        if (dOptDouble != 0.0d) {
                                            arrayList.add(TuplesKt.to(routePath, Integer.valueOf(Math.min(100, Math.max(0, (int) Math.round(dOptDouble * 100))))));
                                        }
                                    }
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02Cb
                                    @Override // java.util.Comparator
                                    public final int compare(Object obj, Object obj2) {
                                        return ((Number) ((Pair) obj2).getSecond()).intValue() - ((Number) ((Pair) obj).getSecond()).intValue();
                                    }
                                });
                                Intrinsics.checkNotNullExpressionValue(key, "key");
                                map.put(key, arrayList);
                            }
                        }
                    }
                    return map;
                }
                return Collections.emptyMap();
            }
        });
        this.LJJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 88));
        this.LJJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 89));
        this.LJJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 76));
        this.LJJJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 90));
        this.LJJJJIZL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 73));
        this.LJJJJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 72));
        this.LJJJJJL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 80));
        this.LJJJJL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 77));
        this.LJJJJLI = new MiniAppMetaInfo$pluginContextCache$1(this);
        this.LJJJJLL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 94));
        this.LJJJJZ = new LinkedHashMap();
        this.LJJJJZI = new LinkedHashMap();
        this.LJJJLIIL = new LinkedHashMap();
        this.LJJJLL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 75));
    }
}
