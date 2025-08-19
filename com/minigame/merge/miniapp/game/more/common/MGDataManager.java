package com.minigame.merge.miniapp.game.more.common;

import O.O;
import X.C0IVV;
import X.C0J16;
import X.C0J18;
import X.C0J19;
import X.C0J1C;
import X.C0J4H;
import X.C0J4N;
import X.C0J4S;
import X.C472530IYe;
import X.C484670Iso;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.minigame.merge.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS423S0000000_10;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MGDataManager extends ContextService<C484670Iso> {
    public static final C0J1C Companion = new Object() { // from class: X.0J1C
    };
    public final C0IVV a;
    public final Lazy b;
    public boolean configAppIdListRequestFinish;
    public final ArrayList<String> mConfigAppIdList;
    public final List<C0J18> mConfigAppIdModels;

    public final MetaInfo getBoxMetaInfo() {
        return null;
    }

    public final List<String> getConfigAppIdList() {
        return this.mConfigAppIdList;
    }

    public final boolean getConfigAppIdListRequestFinish() {
        return this.configAppIdListRequestFinish;
    }

    public final List<C0J18> getConfigAppIdModels() {
        return this.mConfigAppIdModels;
    }

    public final JSONArray getLaunchOptionsOrigin() {
        return this.a.LIZIZ;
    }

    public final JSONObject getReadContent() {
        return this.a.LIZJ;
    }

    public final MetaInfo getTargetMetaInfo() {
        return ((C0J19) this.b.getValue()).LJ;
    }

    public final void preload() {
        fetchDialogRecData().start(null);
    }

    public final boolean isFixedEntranceHidden() {
        return ((ApiPermissionManager) getAppContext().getService(ApiPermissionManager.class)).isApiInBlockList("__HiddenFixedMG");
    }

    public final C0J4S takeGuideData() {
        C0J19 c0j19 = (C0J19) this.b.getValue();
        if (c0j19.LIZLLL != null) {
            return c0j19.LIZLLL;
        }
        if (c0j19.LIZJ != null) {
            return c0j19.LIZJ;
        }
        return new C0J4S();
    }

    public final boolean removeGuide() {
        C0J19 c0j19 = (C0J19) this.b.getValue();
        if (!c0j19.LIZIZ) {
            return false;
        }
        c0j19.LIZIZ = false;
        c0j19.LIZLLL = c0j19.LIZJ;
        c0j19.LIZJ = new C0J4S();
        C472530IYe.LIZ(c0j19.LIZ, null);
        return true;
    }

    public final Chain<C0J4N> fetchGuide() {
        C0J19 c0j19 = (C0J19) this.b.getValue();
        c0j19.LIZIZ = false;
        final BdpAppContext bdpAppContext = c0j19.LIZ;
        final boolean[] zArr = new boolean[1];
        Chain<NetResult<String>> chainFetchOpenId = ((UserInfoManager) bdpAppContext.getService(UserInfoManager.class)).fetchOpenId(zArr);
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(((UserInfoManager) bdpAppContext.getService(UserInfoManager.class)).getSingleGroupId());
        chainFetchOpenId.postOnTask(builder);
        Chain chainJoin = chainFetchOpenId.map(new ICnCall() { // from class: X.0J4O
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) throws JSONException {
                String string;
                C0J4N c0j4nLIZLLL;
                BdpAppContext bdpAppContext2 = bdpAppContext;
                boolean[] zArr2 = zArr;
                NetResult netResult = (NetResult) obj;
                T t2 = netResult.data;
                if (t2 != 0) {
                    String str = (String) t2;
                    C0J4R c0j4r = new C0J4R(bdpAppContext2);
                    SharedPreferencesC490270J4k sharedPreferencesC490270J4k = C0J4R.LIZIZ;
                    if (sharedPreferencesC490270J4k != null && sharedPreferencesC490270J4k.getBoolean("mg_guide_visited", false)) {
                        if (zArr2[0]) {
                            AppBrandLogger.d("_MG_Req", "requestGuideData Remove Visitor Visited");
                            C472530IYe.LIZ(bdpAppContext2, str);
                            SharedPreferences.Editor editorLIZIZ = c0j4r.LIZIZ();
                            if (editorLIZIZ != null) {
                                editorLIZIZ.putBoolean("mg_guide_visited", false);
                            }
                            c0j4r.LIZ();
                        }
                        AppBrandLogger.d("_MG_Req", "requestGuideData Visitor after Visited");
                        return C0J4N.LIZLLL;
                    }
                    SharedPreferencesC490270J4k sharedPreferencesC490270J4k2 = C0J4R.LIZIZ;
                    String string2 = "";
                    if (sharedPreferencesC490270J4k2 == null) {
                        string = "";
                    } else {
                        string = sharedPreferencesC490270J4k2.getString("mg_guide_id", "");
                    }
                    Iterator it = ((ArrayList) new C0J4N().LIZ).iterator();
                    int iLIZ = 0;
                    while (it.hasNext()) {
                        AbstractC490240J4h abstractC490240J4h = (AbstractC490240J4h) it.next();
                        if (abstractC490240J4h.LIZIZ(bdpAppContext2)) {
                            iLIZ += 1 << abstractC490240J4h.LIZ();
                        }
                    }
                    if (TextUtils.equals(str, string)) {
                        SharedPreferencesC490270J4k sharedPreferencesC490270J4k3 = C0J4R.LIZIZ;
                        if (sharedPreferencesC490270J4k3 != null) {
                            string2 = sharedPreferencesC490270J4k3.getString("mg_guide_data", "");
                        }
                        c0j4nLIZLLL = C0J4N.LIZLLL(bdpAppContext2, string2);
                        Iterator it2 = ((ArrayList) c0j4nLIZLLL.LIZ).iterator();
                        iLIZ = 0;
                        while (it2.hasNext()) {
                            AbstractC490240J4h abstractC490240J4h2 = (AbstractC490240J4h) it2.next();
                            if (abstractC490240J4h2.LIZJ(bdpAppContext2)) {
                                iLIZ += 1 << abstractC490240J4h2.LIZ();
                            }
                        }
                        if (iLIZ == 0) {
                            AppBrandLogger.d("_MG_Req", "requestGuideData Hit Cache");
                            return c0j4nLIZLLL;
                        }
                    } else {
                        c0j4nLIZLLL = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("https://minigame.zijieapi.com/mgplatform/api/apps/reddot?index=");
                    sb.append(iLIZ);
                    sb.append("&open_id=");
                    sb.append(str);
                    sb.append("&aid=");
                    sb.append(HostAppInfoUtil.getInstance().getAppId());
                    sb.append("&mp_id=");
                    sb.append(bdpAppContext2.getAppInfo().getAppId());
                    JSONObject jSONObjectLIZ = new C477550IhK(BdpNetworkManager.with(HostAppInfoUtil.getHostApplication()).get(bdpAppContext2, StringBuilderCache.release(sb), BdpFromSource.merge).stringBody()).LIZ();
                    JSONObject jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject("data");
                    if (jSONObjectLIZ.optInt("error", -1) == 0 && jSONObjectOptJSONObject != null && !TextUtils.isEmpty(String.valueOf(jSONObjectOptJSONObject))) {
                        C0J4N c0j4nLIZLLL2 = C0J4N.LIZLLL(bdpAppContext2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
                        C0J4N.LIZJ(c0j4nLIZLLL, c0j4nLIZLLL2, iLIZ);
                        c0j4r.LJFF(str);
                        c0j4r.LIZJ(c0j4nLIZLLL2.toString());
                        c0j4r.LIZ();
                        AppBrandLogger.d("_MG_Req", "requestGuideData Request Remote");
                        return c0j4nLIZLLL2;
                    }
                    AppBrandLogger.e("_MG_Req", "requestGuideData Response Error");
                    return C0J4N.LIZLLL;
                }
                ErrorInfo errorInfo = netResult.errInfo;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(errorInfo.msg);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb2.append(errorInfo.errCode);
                AppBrandLogger.d("_MG_Req", StringBuilderCache.release(sb2));
                return C0J4N.LIZLLL;
            }
        }).catchJava(Throwable.class, new ICnCall() { // from class: X.0J1B
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) {
                return null;
            }
        }).join(new C0J16(c0j19));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(144);
        return chainJoin.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hp0
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    public final C0J4H getSetting() {
        C484670Iso appContext = getAppContext();
        C0J4H c0j4h = C0J4H.LJJII;
        if (c0j4h == null || !c0j4h.LIZ) {
            synchronized (C0J4H.class) {
                c0j4h = C0J4H.LJJII;
                if (c0j4h == null || !c0j4h.LIZ) {
                    C0J4H.LJJII = C0J4H.LIZ(appContext);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("buildSetting: ");
                    sb.append(C0J4H.LJJII);
                    BdpLogger.d("_MG_Setting", StringBuilderCache.release(sb));
                    c0j4h = C0J4H.LJJII;
                }
            }
        }
        Intrinsics.checkNotNullExpressionValue(c0j4h, "buildSetting(appContext)");
        return c0j4h;
    }

    public final Chain<List<C0J18>> fetchDialogRecData() {
        Chain map;
        if (this.mConfigAppIdList.size() >= getSetting().LJJI) {
            int size = this.mConfigAppIdList.size();
            C0J4H setting = getSetting();
            if (size <= setting.LJJIFFI + setting.LJIJI.size()) {
                Chain<N> map2 = C472530IYe.LIZIZ(this.mConfigAppIdList).map(AFLambdaS424S0000000_11.get$arr$(143));
                final ArrayList<String> arrayList = this.mConfigAppIdList;
                if (arrayList != null && !arrayList.isEmpty()) {
                    Chain<Object> chainCreate = Chain.create();
                    chainCreate.runOnIO();
                    map = chainCreate.map((ICnCall<Object, N>) new ICnCall<Object, JSONArray>() { // from class: X.0J1D
                        @Override // com.bytedance.bdp.appbase.chain.ICnCall
                        public final JSONArray call(Object obj, Flow flow) throws UnsupportedEncodingException {
                            String strEncode;
                            String[] strArr = new String[arrayList.size()];
                            Iterator it = arrayList.iterator();
                            int i = 0;
                            while (it.hasNext()) {
                                strArr[i] = O.C("\"", (String) it.next(), "\"");
                                i++;
                            }
                            try {
                                strEncode = URLEncoder.encode(Arrays.toString(strArr), "UTF-8");
                            } catch (UnsupportedEncodingException e) {
                                CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.mor.com.MGRequestUtil$2", "cal", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                                strEncode = URLEncoder.encode(Arrays.toString(strArr));
                            }
                            BdpNetResponse bdpNetResponse = BdpNetworkManager.with(HostAppInfoUtil.getHostApplication()).get(null, O.C("https://i.snssdk.com/ttg_backend/game_resource?resource_type=1&game_ids=", strEncode, "&aid=", HostAppInfoUtil.getInstance().getAppId(), "&version_code=", HostAppInfoUtil.getInstance().getVersionCode(), "&tma_version=", MiniAppVersionHelper.INSTANCE.getMiniAppSdkVersion(), "&plugin_version=", HostAppInfoUtil.getInstance().getPluginVersion(), "&channel=", HostAppInfoUtil.getInstance().getChannel(), "&device_type=", Build.MODEL, "&device_brand=", Build.BRAND, "&os_version=", HostAppInfoUtil.getInstance().getOsVersion(), "&device_platform=", HostAppInfoUtil.getInstance().getDevicePlatform()), BdpFromSource.merge);
                            if (!TextUtils.isEmpty(bdpNetResponse.stringBody())) {
                                JSONArray jSONArray = new JSONArray(bdpNetResponse.stringBody());
                                if (jSONArray.length() > 0) {
                                    return jSONArray;
                                }
                            }
                            return null;
                        }
                    });
                } else {
                    map = Chain.create().map((ICnCall<Object, N>) new ICnCall<Object, JSONArray>() { // from class: X.0J1A
                        @Override // com.bytedance.bdp.appbase.chain.ICnCall
                        public final JSONArray call(Object obj, Flow flow) throws Event {
                            throw new Event("appId list is empty");
                        }
                    });
                }
                return Chain.Companion.create().asMulti().appendJoin(new ALambdaS948S0100000_11(map2, (Chain<Throwable>) 371)).appendJoin(new ALambdaS948S0100000_11(map.map(AFLambdaS423S0000000_10.get$arr$(4)), (Chain<Throwable>) 372)).combine(new ALambdaS948S0100000_11(this, 373));
            }
        }
        BdpLogger.d("_MG_MGDataManager", "fetchData appIds size is not ok!");
        return Chain.Companion.simple(null);
    }

    public final void initLaunchOptions(JSONArray jSONArray) {
        this.a.LIZ(jSONArray);
    }

    public final JSONObject getLaunchOption(String str) {
        JSONObject jSONObject = (JSONObject) ((ConcurrentHashMap) this.a.LIZ).get(str);
        if (jSONObject == null) {
            return new JSONObject();
        }
        return jSONObject;
    }

    public final void initReadContent(JSONObject jSONObject) {
        C0IVV c0ivv = this.a;
        if (jSONObject == null) {
            c0ivv.getClass();
        } else {
            c0ivv.LIZJ = jSONObject;
            c0ivv.LIZ(c0ivv.LIZJ.optJSONArray("targetList"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MGDataManager(C484670Iso appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = new C0IVV();
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 413));
        this.mConfigAppIdList = new ArrayList<>();
        this.mConfigAppIdModels = new ArrayList();
    }

    public final void setAppIds(List<String> appIdList) {
        Intrinsics.checkNotNullParameter(appIdList, "appIdList");
        synchronized (this.mConfigAppIdList) {
            this.mConfigAppIdList.clear();
            HashSet hashSet = new HashSet();
            int size = appIdList.size();
            for (int i = 0; i < size; i++) {
                String str = appIdList.get(i);
                if (!hashSet.contains(str)) {
                    this.mConfigAppIdList.add(str);
                    hashSet.add(str);
                }
            }
        }
    }
}
