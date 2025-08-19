package com.tt.miniapp.net.preconnect;

import O.O;
import X.C483300Iqb;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.business.net.impl.CpRequestHelper;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.preconnect.PreConnectManager;
import com.bytedance.bdp.bdpbase.core.BdpNetOptAb;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class TTRequestPreConnect {
    public static final TTRequestPreConnect INSTANCE = new TTRequestPreConnect();
    public static final Lazy preConnectCount$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(567));

    private final int getPreConnectCount() {
        return ((Number) preConnectCount$delegate.getValue()).intValue();
    }

    public final void preConnectWebResourceHost(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        BdpNetOptAb bdpNetOptAb = BdpNetOptAb.INSTANCE;
        if (bdpNetOptAb.isPreConnImgHostByOkhttp()) {
            PreConnectManager preConnectManager = PreConnectManager.INSTANCE;
            BdpFromSource bdpFromSource = BdpFromSource.preconnect_cp;
            List<String> cpImgHosts = getCpImgHosts(appContext);
            BdpRequestType bdpRequestType = BdpRequestType.OK;
            CpRequestHelper.INSTANCE.getClass();
            preConnectManager.preConnect(appContext, bdpFromSource, cpImgHosts, bdpRequestType, true, CpRequestHelper.LJIIIIZZ(), false, null);
        }
        if (bdpNetOptAb.isPreConnImgHostByTTWebView()) {
            Iterator<T> it = getCpImgHosts(appContext).iterator();
            while (it.hasNext()) {
                C483300Iqb.b.preConnectHost((String) it.next(), 1);
            }
        }
    }

    @JvmStatic
    public static final List<String> getCpImgHosts(BdpAppContext bdpAppContext) {
        String strDomains;
        int preConnImgHostCount = BdpNetOptAb.INSTANCE.getPreConnImgHostCount();
        if (preConnImgHostCount <= 0) {
            return new ArrayList(0);
        }
        try {
            MetaInfo metaInfo = bdpAppContext.getAppInfo().getMetaInfo();
            if (metaInfo != null && (strDomains = metaInfo.domains()) != null) {
                JSONArray jSONArrayOptJSONArray = new JSONObject(strDomains).optJSONArray("pre_hosts_img");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i);
                        if (!TextUtils.isEmpty(strOptString) && !arrayList.contains(strOptString)) {
                            new StringBuilder();
                            arrayList.add(O.C("https://", strOptString));
                            preConnImgHostCount--;
                            if (preConnImgHostCount <= 0) {
                                break;
                            }
                        }
                    }
                    return arrayList;
                }
                return new ArrayList(0);
            }
            return new ArrayList(0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.ne.pre15.ttr", "gcpimghos2", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("TTRequestPreConnect", "#getCpImgHosts catch error", th);
            return new ArrayList(0);
        }
    }

    public final void preConnect(BdpAppContext appContext) {
        String strDomains;
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        preConnectWebResourceHost(appContext);
        if (getPreConnectCount() <= 0) {
            return;
        }
        BdpRequestType bdpRequestTypeLJI = CpRequestHelper.LJI(appContext.getAppInfo().getAppId(), false, false);
        try {
            MetaInfo metaInfo = appContext.getAppInfo().getMetaInfo();
            if (metaInfo != null && (strDomains = metaInfo.domains()) != null) {
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#preConnect domainsString=");
                    sb.append(strDomains);
                    BdpLogger.i("TTRequestPreConnect", StringBuilderCache.release(sb));
                }
                JSONObject jSONObject = new JSONObject(strDomains);
                if (!BdpNetOptAb.INSTANCE.isPathPreHosts() || (jSONArrayOptJSONArray = getPathPreHosts(appContext, jSONObject)) == null) {
                    jSONArrayOptJSONArray = jSONObject.optJSONArray("pre_hosts");
                    if (jSONArrayOptJSONArray == null) {
                        return;
                    }
                }
                if (jSONArrayOptJSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        arrayList.add(jSONArrayOptJSONArray.optString(i));
                    }
                    PreConnectManager preConnectManager = PreConnectManager.INSTANCE;
                    BdpFromSource bdpFromSource = BdpFromSource.preconnect_cp;
                    List<String> listTake = CollectionsKt___CollectionsKt.take(arrayList, getPreConnectCount());
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
                    for (String str : listTake) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("https://");
                        sb2.append(str);
                        arrayList2.add(StringBuilderCache.release(sb2));
                    }
                    CpRequestHelper.INSTANCE.getClass();
                    preConnectManager.preConnect(appContext, bdpFromSource, arrayList2, bdpRequestTypeLJI, true, CpRequestHelper.LJIIIIZZ(), false, null);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.ne.pre15.ttr", "pre1con9", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final JSONArray getPathPreHosts(BdpAppContext appContext, JSONObject domainsJo) {
        String startPagePath;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(domainsJo, "domainsJo");
        SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (startPagePath = schemeInfo.getStartPagePath()) == null || startPagePath.length() == 0 || (jSONObjectOptJSONObject = domainsJo.optJSONObject("path_pre_hosts")) == null || jSONObjectOptJSONObject.length() <= 0 || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(startPagePath)) == null || jSONArrayOptJSONArray.length() <= 0) {
            return null;
        }
        return jSONArrayOptJSONArray;
    }
}
