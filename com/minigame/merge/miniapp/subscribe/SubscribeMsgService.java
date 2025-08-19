package com.minigame.merge.miniapp.subscribe;

import X.C0HV1;
import X.C0J9U;
import X.C0JBW;
import X.C0JC0;
import X.C0JC2;
import X.C0JC3;
import X.C0JJ3;
import X.C0JTV;
import X.C477320Igx;
import X.C477550IhK;
import X.C484670Iso;
import X.C492180JBt;
import X.C492190JBu;
import X.C492210JBw;
import X.C492230JBy;
import X.C494620JLd;
import X.InterfaceC492130JBo;
import X.InterfaceC492220JBx;
import X.InterfaceC492240JBz;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.IJoinCall;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.entity.SubscribeMsgError;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeObj;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeParams;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeQueryModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeShowModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeShowObj;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeShowParams;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeUpdateModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeUpdateObj;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeUpdateParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.subscribe.SubscribeMsgService;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SubscribeMsgService extends ContextService<C484670Iso> {
    public String a;
    public ArrayMap<String, C0JC0> mAuthShowConfigMap;
    public AtomicBoolean mHasInitSubscription;
    public final Object mInitSubscriptionLock;
    public AtomicBoolean mInitingSubscription;
    public C492180JBt mSubscribeMsgCache;
    public C492210JBw mTotalLimit;
    public ArrayMap<String, C492190JBu> templateMsgInfoArrayMap;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public C492210JBw getTotalLimit() {
        return this.mTotalLimit;
    }

    public boolean checkMainSwitchSimple() {
        return this.mSubscribeMsgCache.LIZIZ().contains("switch_main");
    }

    public boolean isLocalMainSwitchOn() {
        return this.mSubscribeMsgCache.LIZIZ().getBoolean("switch_main", true);
    }

    public Set<String> getNoAskTemplates() {
        LIZ();
        return this.mSubscribeMsgCache.LIZIZ().getStringSet("no_ask_templates", new LinkedHashSet());
    }

    public boolean isMainSwitchOn() {
        LIZ();
        return this.mSubscribeMsgCache.LIZIZ().getBoolean("switch_main", true);
    }

    public boolean isUserUpdate() {
        if (!TextUtils.equals(this.a, this.mSubscribeMsgCache.LIZIZ().getString("user", ""))) {
            C492180JBt c492180JBt = this.mSubscribeMsgCache;
            c492180JBt.LIZIZ().edit().putString("user", this.a).apply();
            this.mSubscribeMsgCache.LJFF();
            return true;
        }
        return false;
    }

    public Set<C492230JBy> getNoAskSubscriptions() {
        Set<String> noAskTemplates = getNoAskTemplates();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (!noAskTemplates.isEmpty()) {
            for (String str : noAskTemplates) {
                C492230JBy c492230JBy = new C492230JBy(str);
                SharedPreferences sharedPreferencesLIZIZ = this.mSubscribeMsgCache.LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("title_");
                sb.append(str);
                String string = sharedPreferencesLIZIZ.getString(StringBuilderCache.release(sb), "");
                SharedPreferences sharedPreferencesLIZIZ2 = this.mSubscribeMsgCache.LIZIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("switch_");
                sb2.append(str);
                boolean z = sharedPreferencesLIZIZ2.getBoolean(StringBuilderCache.release(sb2), true);
                c492230JBy.LIZIZ = string;
                c492230JBy.LIZJ = z;
                linkedHashSet.add(c492230JBy);
            }
        }
        return linkedHashSet;
    }

    public final void LIZ() {
        synchronized (this) {
            if (this.mHasInitSubscription.get()) {
                return;
            }
            if (this.mInitingSubscription.get()) {
                return;
            }
            AppBrandLogger.d("SubscribeMsgService", "initSubscription");
            C0JJ3 hostClientUserInfo = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo();
            if (hostClientUserInfo != null && hostClientUserInfo.LJFF) {
                this.a = C0HV1.LIZIZ(hostClientUserInfo.LJI);
                this.mInitingSubscription.set(true);
                if (isUserUpdate()) {
                    querySubscriptionsOnline(null);
                    synchronized (this.mInitSubscriptionLock) {
                        try {
                            AppBrandLogger.d("SubscribeMsgService", "wait querySubscription online ......");
                            this.mInitSubscriptionLock.wait(2000L);
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.mi.me.m.sub.sub26", "insub4", "java/lang/InterruptedException", ProfileManager.VERSION);
                            AppBrandLogger.e("SubscribeMsgService", "", e);
                        }
                    }
                } else if (System.currentTimeMillis() - this.mSubscribeMsgCache.LIZIZ().getLong("subscription_last_update_time", 0L) > 7200 && NetUtil.isNetworkAvailable(getAppContext().a)) {
                    querySubscriptionsOnline(null);
                }
                return;
            }
            AppBrandLogger.d("SubscribeMsgService", "user not login");
            this.a = C0HV1.LIZIZ("AnonymousUser");
            this.mSubscribeMsgCache.LJFF();
            this.mHasInitSubscription.set(true);
            this.mInitingSubscription.set(false);
        }
    }

    public void recordMainSwitch(boolean z) {
        this.mSubscribeMsgCache.LIZLLL(z);
    }

    public C492190JBu getTemplateMsgInfo(String str) {
        return this.templateMsgInfoArrayMap.get(str);
    }

    public void notifyUserUpdate(String str) {
        this.mInitingSubscription.set(false);
        this.mHasInitSubscription.set(false);
    }

    public boolean isTemplateMsgNoAsk(String str) {
        LIZ();
        Set<String> stringSet = this.mSubscribeMsgCache.LIZIZ().getStringSet("no_ask_templates", new LinkedHashSet());
        if (stringSet == null) {
            return false;
        }
        return stringSet.contains(str);
    }

    public boolean isTemplateMsgSwitchOn(String str) {
        LIZ();
        SharedPreferences sharedPreferencesLIZIZ = this.mSubscribeMsgCache.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switch_");
        sb.append(str);
        return sharedPreferencesLIZIZ.getBoolean(StringBuilderCache.release(sb), true);
    }

    public void querySubscriptionsOnline(final InterfaceC492130JBo interfaceC492130JBo) {
        new C477320Igx(getAppContext()).requestSubscribeQuery().map((ICnCall<NetResult<SubscribeQueryModel>, N>) new ICnCall<NetResult<SubscribeQueryModel>, Object>() { // from class: X.0JBp
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v23, types: [java.util.Set] */
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(NetResult<SubscribeQueryModel> netResult, Flow flow) {
                long jLongValue;
                boolean z;
                NetResult<SubscribeQueryModel> netResult2 = netResult;
                SubscribeQueryModel subscribeQueryModel = netResult2.data;
                if (subscribeQueryModel != null) {
                    Long l = subscribeQueryModel.data.mainswitch;
                    if (l != null) {
                        jLongValue = l.longValue();
                        if (jLongValue == 1) {
                            this.LIZIZ.mHasInitSubscription.set(true);
                            this.LIZIZ.mInitingSubscription.set(false);
                            this.LIZIZ.mSubscribeMsgCache.LIZIZ().edit().putLong("subscription_last_update_time", System.currentTimeMillis()).apply();
                            InterfaceC492130JBo interfaceC492130JBo2 = interfaceC492130JBo;
                            if (interfaceC492130JBo2 != null) {
                                interfaceC492130JBo2.LIZ((int) jLongValue, null);
                            }
                            synchronized (this.LIZIZ.mInitSubscriptionLock) {
                                this.LIZIZ.mInitSubscriptionLock.notifyAll();
                            }
                            return null;
                        }
                    } else {
                        jLongValue = 0;
                    }
                    C492180JBt c492180JBt = this.LIZIZ.mSubscribeMsgCache;
                    if (jLongValue == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c492180JBt.LIZLLL(z);
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    ArrayList arrayList = new ArrayList();
                    List<SubscribeQueryModel.DataModel.SwitchesModel> list = netResult2.data.data.switches;
                    if (list != null && list.size() > 0) {
                        for (int i = 0; i < netResult2.data.data.switches.size(); i++) {
                            SubscribeQueryModel.DataModel.SwitchesModel switchesModel = netResult2.data.data.switches.get(i);
                            String str = switchesModel.tplid;
                            C492230JBy c492230JBy = new C492230JBy(str, switchesModel.title, switchesModel.accept.booleanValue());
                            if (!TextUtils.isEmpty(str)) {
                                arrayList.add(c492230JBy);
                                linkedHashSet.add(str);
                                C492180JBt c492180JBt2 = this.LIZIZ.mSubscribeMsgCache;
                                boolean z2 = c492230JBy.LIZJ;
                                SharedPreferences.Editor editorEdit = c492180JBt2.LIZIZ().edit();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("switch_");
                                sb.append(str);
                                editorEdit.putBoolean(StringBuilderCache.release(sb), z2).apply();
                                C492180JBt c492180JBt3 = this.LIZIZ.mSubscribeMsgCache;
                                String str2 = c492230JBy.LIZIZ;
                                SharedPreferences.Editor editorEdit2 = c492180JBt3.LIZIZ().edit();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("title_");
                                sb2.append(str);
                                editorEdit2.putString(StringBuilderCache.release(sb2), str2).apply();
                            }
                        }
                    }
                    SharedPreferences sharedPreferencesLIZIZ = this.LIZIZ.mSubscribeMsgCache.LIZIZ();
                    ?? stringSet = sharedPreferencesLIZIZ.getStringSet("no_ask_templates", null);
                    if (stringSet != 0) {
                        stringSet.addAll(linkedHashSet);
                        linkedHashSet = stringSet;
                    }
                    sharedPreferencesLIZIZ.edit().putStringSet("no_ask_templates", linkedHashSet).apply();
                    this.LIZIZ.mSubscribeMsgCache.LIZIZ().edit().putLong("subscription_last_update_time", System.currentTimeMillis()).apply();
                    this.LIZIZ.mHasInitSubscription.set(true);
                    this.LIZIZ.mInitingSubscription.set(false);
                    InterfaceC492130JBo interfaceC492130JBo3 = interfaceC492130JBo;
                    if (interfaceC492130JBo3 != null) {
                        interfaceC492130JBo3.LIZ((int) jLongValue, arrayList);
                    }
                    synchronized (this.LIZIZ.mInitSubscriptionLock) {
                        this.LIZIZ.mInitSubscriptionLock.notifyAll();
                    }
                    return null;
                }
                this.LIZIZ.mHasInitSubscription.set(true);
                this.LIZIZ.mInitingSubscription.set(false);
                InterfaceC492130JBo interfaceC492130JBo4 = interfaceC492130JBo;
                if (interfaceC492130JBo4 != null) {
                    interfaceC492130JBo4.LIZIZ(SubscribeMsgError.SERVER_ERROR, "service error");
                }
                synchronized (this.LIZIZ.mInitSubscriptionLock) {
                    this.LIZIZ.mInitSubscriptionLock.notifyAll();
                }
                return null;
            }
        }).start(null);
    }

    public SubscribeMsgService(C484670Iso c484670Iso) {
        super(c484670Iso);
        this.mAuthShowConfigMap = new ArrayMap<>();
        this.templateMsgInfoArrayMap = new ArrayMap<>();
        this.mHasInitSubscription = new AtomicBoolean(false);
        this.mInitingSubscription = new AtomicBoolean(false);
        this.mInitSubscriptionLock = new Object();
        this.mSubscribeMsgCache = new C492180JBt(c484670Iso.e.getAppId());
    }

    public boolean getIsTemplateIdRequestedToday(String str) {
        C492180JBt c492180JBt = this.mSubscribeMsgCache;
        String str2 = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo().LJI;
        c492180JBt.getClass();
        boolean zEquals = false;
        zEquals = false;
        zEquals = false;
        try {
            SharedPreferences sharedPreferencesLIZIZ = c492180JBt.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subscribe_template_id_last_request_time_");
            sb.append(str2);
            String string = sharedPreferencesLIZIZ.getString(StringBuilderCache.release(sb), "");
            if (!TextUtils.isEmpty(string)) {
                String strOptString = new JSONObject(string).optString(str, "");
                if (!TextUtils.isEmpty(strOptString)) {
                    zEquals = new SimpleDateFormat("yyyy-MM-dd").format(new Date()).equals(strOptString);
                    return zEquals;
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.sub.dat.SubscribeMsgCache", "getIsTemplateIdRequestedToday", "org/json/JSONException", ProfileManager.VERSION);
            Object[] objArr = new Object[1];
            objArr[zEquals ? 1 : 0] = e;
            BdpLogger.e("SubscribeMsgCache", objArr);
        }
        return zEquals;
    }

    public void recordTemplateIdRequestTime(String str) throws JSONException {
        C492180JBt c492180JBt = this.mSubscribeMsgCache;
        String str2 = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo().LJI;
        c492180JBt.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            SharedPreferences sharedPreferencesLIZIZ = c492180JBt.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subscribe_template_id_last_request_time_");
            sb.append(str2);
            String string = sharedPreferencesLIZIZ.getString(StringBuilderCache.release(sb), "");
            if (!TextUtils.isEmpty(string)) {
                jSONObject = new JSONObject(string);
            }
            jSONObject.put(str, new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
            SharedPreferences.Editor editorEdit = c492180JBt.LIZIZ().edit();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("subscribe_template_id_last_request_time_");
            sb2.append(str2);
            editorEdit.putString(StringBuilderCache.release(sb2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.sub.dat.SubscribeMsgCache", "recordTemplateIdRequestTime", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("SubscribeMsgCache", e);
        }
    }

    public C0JC0 getAuthShowConfig(int i, int i2) {
        return this.mSubscribeMsgCache.LIZ(i, i2);
    }

    public String getTypeKey(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(i2);
        return StringBuilderCache.release(sb);
    }

    public void reportSubscriptions(final List<C0JBW> list, final InterfaceC492240JBz interfaceC492240JBz) {
        if (list == null) {
            if (interfaceC492240JBz != null) {
                interfaceC492240JBz.onInternalError("subscribe auth list empty");
            }
        } else {
            Chain<Object> chainCreate = Chain.create();
            chainCreate.runOnIO();
            chainCreate.map((ICnCall<Object, N>) new ICnCall<Object, SubscribeParams>() { // from class: X.0Ih7
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final SubscribeParams call(Object obj, Flow flow) throws JSONException {
                    ArrayList arrayList = new ArrayList();
                    for (C0JBW c0jbw : list) {
                        SubscribeObj.SubscriptionsObj subscriptionsObj = new SubscribeObj.SubscriptionsObj();
                        subscriptionsObj.action = Long.valueOf(c0jbw.LIZIZ);
                        subscriptionsObj.tplid = c0jbw.LIZ;
                        arrayList.add(subscriptionsObj);
                    }
                    JSONObject jSONObjectLIZ = new C477550IhK("{}").LIZ();
                    try {
                        jSONObjectLIZ.put("mp_name", this.LIZIZ.getAppContext().e.getAppName());
                        jSONObjectLIZ.put("mp_version", this.LIZIZ.getAppContext().e.getVersionCode());
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.sub.SubscribeMsgService$4", "cal", "org/json/JSONException", ProfileManager.VERSION);
                        AppBrandLogger.eWithThrowable("SubscribeMsgService", "", e);
                    }
                    return new SubscribeParams(new SubscribeObj(arrayList, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ)));
                }
            }).join((IJoinCall<N, N>) new IJoinCall() { // from class: X.0Ih6
                @Override // com.bytedance.bdp.appbase.chain.IJoinCall
                public final Chain call(Object obj, Flow flow) {
                    SubscribeMsgService subscribeMsgService = this.LIZ;
                    subscribeMsgService.getClass();
                    return new C477320Igx(subscribeMsgService.getAppContext()).requestSubscribe((SubscribeParams) obj);
                }
            }).map(new ICnCall<NetResult<SubscribeModel>, Object>() { // from class: X.0JBr
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Object call(NetResult<SubscribeModel> netResult, Flow flow) {
                    String str;
                    boolean z;
                    NetResult<SubscribeModel> netResult2 = netResult;
                    SubscribeModel subscribeModel = netResult2.data;
                    if (subscribeModel != null) {
                        JSONObject jSONObject = subscribeModel.data;
                        ArrayMap<String, String> arrayMap = new ArrayMap<>();
                        for (C0JBW c0jbw : list) {
                            String str2 = c0jbw.LIZ;
                            int iOptInt = jSONObject.optInt(str2);
                            if (iOptInt != 1) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(arrayMap, str2, "fail");
                            }
                            AppBrandLogger.i("SubscribeMsgService", "subscribe template fail templateId:", str2, "result:", Integer.valueOf(iOptInt));
                            int i = c0jbw.LIZIZ;
                            if (i == 2 || i == 3) {
                                C492190JBu templateMsgInfo = this.LIZJ.getTemplateMsgInfo(str2);
                                if (templateMsgInfo != null) {
                                    str = templateMsgInfo.LIZIZ;
                                } else {
                                    str = "";
                                }
                                C492180JBt c492180JBt = this.LIZJ.mSubscribeMsgCache;
                                if (c0jbw.LIZIZ == 2) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c492180JBt.LJ(str2, str, z);
                            }
                        }
                        InterfaceC492240JBz interfaceC492240JBz2 = interfaceC492240JBz;
                        if (interfaceC492240JBz2 != null) {
                            interfaceC492240JBz2.onSuccess(arrayMap);
                            return null;
                        }
                        return null;
                    }
                    ErrorInfo errorInfo = netResult2.errInfo;
                    int i2 = errorInfo.errCode;
                    if (i2 == DefLocalErrorCode.netNotAvailableError.code) {
                        InterfaceC492240JBz interfaceC492240JBz3 = interfaceC492240JBz;
                        if (interfaceC492240JBz3 != null) {
                            interfaceC492240JBz3.LIZJ("network error");
                            return null;
                        }
                        return null;
                    }
                    if (errorInfo.isServerErrCode) {
                        SubscribeMsgError subscribeMsgErrorLIZ = C494780JLt.LIZ(i2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("report subscribe fail, err_no = ");
                        sb.append(netResult2.errInfo.errCode);
                        sb.append(" err_tip = ");
                        sb.append(netResult2.errInfo.msg);
                        BdpLogger.i("SubscribeMsgService", StringBuilderCache.release(sb));
                        InterfaceC492240JBz interfaceC492240JBz4 = interfaceC492240JBz;
                        if (interfaceC492240JBz4 == null) {
                            return null;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(netResult2.errInfo.errCode);
                        sb2.append("==");
                        sb2.append(netResult2.errInfo.msg);
                        interfaceC492240JBz4.LIZIZ(subscribeMsgErrorLIZ, StringBuilderCache.release(sb2));
                        return null;
                    }
                    InterfaceC492240JBz interfaceC492240JBz5 = interfaceC492240JBz;
                    if (interfaceC492240JBz5 == null) {
                        return null;
                    }
                    interfaceC492240JBz5.LIZIZ(SubscribeMsgError.SERVER_ERROR, "service error");
                    return null;
                }
            }).start(null);
        }
    }

    public void queryAuthShowInfoOnline(final JSONArray jSONArray, final InterfaceC492220JBx interfaceC492220JBx, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(jSONArray.optString(i));
        }
        new C477320Igx(getAppContext()).requestSubscribeShow(new SubscribeShowParams(new SubscribeShowObj(arrayList))).map((ICnCall<NetResult<SubscribeShowModel>, N>) new ICnCall<NetResult<SubscribeShowModel>, Object>() { // from class: X.0JBs
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(NetResult<SubscribeShowModel> netResult, Flow flow) throws JSONException {
                JSONObject jSONObject;
                boolean zBooleanValue;
                int i2;
                int i3;
                String str;
                NetResult<SubscribeShowModel> netResult2 = netResult;
                SubscribeShowModel subscribeShowModel = netResult2.data;
                String strOptString = "";
                if (subscribeShowModel != null) {
                    SubscribeShowModel.DataModel.TotallimitModel totallimitModel = subscribeShowModel.data.totallimit;
                    if (totallimitModel != null) {
                        jSONObject = totallimitModel._rawJson_;
                    } else {
                        jSONObject = null;
                    }
                    C492210JBw c492210JBw = new C492210JBw(jSONObject);
                    C0JC0 c0jc0 = new C0JC0();
                    SubscribeShowModel.DataModel dataModel = netResult2.data.data;
                    c0jc0.LIZ = dataModel.title;
                    c0jc0.LIZIZ = dataModel.subtitle;
                    Boolean bool = dataModel.showalways;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    c0jc0.LIZJ = zBooleanValue;
                    JSONObject jSONObject2 = netResult2.data.data.tpldata;
                    ArrayMap<String, C492190JBu> arrayMap = new ArrayMap<>();
                    if (jSONObject2 != null) {
                        i2 = 1;
                        i3 = 1;
                        for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                            String strOptString2 = jSONArray.optString(i4);
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(strOptString2);
                            if (jSONObjectOptJSONObject != null) {
                                C492190JBu c492190JBu = new C492190JBu(strOptString2, jSONObjectOptJSONObject);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(arrayMap, strOptString2, c492190JBu);
                                if (i4 == 0) {
                                    i2 = c492190JBu.LJ;
                                    i3 = c492190JBu.LJFF;
                                }
                            }
                        }
                    } else {
                        i2 = 1;
                        i3 = 1;
                    }
                    SharedPreferences.Editor editorEdit = this.LIZJ.mSubscribeMsgCache.LIZIZ().edit();
                    if (i2 == 2) {
                        str = "auth_config_game_update";
                    } else if (i3 == 2) {
                        str = "auth_config_persistent";
                    } else {
                        str = "auth_config_once";
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.put(MiPushMessage.KEY_TITLE, c0jc0.LIZ);
                        jSONObject3.put("sub_title", c0jc0.LIZIZ);
                        jSONObject3.put("show_always", c0jc0.LIZJ);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.sub.dat.sub19", "tjsonob", "org/json/JSONException", ProfileManager.VERSION);
                        AppBrandLogger.e("SubscribeAuthShowConfig", "", e);
                    }
                    editorEdit.putString(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3)).apply();
                    this.LIZJ.mSubscribeMsgCache.LIZIZ().edit().putString(C492180JBt.LIZJ("total_limit"), c492210JBw.toString()).apply();
                    for (C492190JBu c492190JBu2 : arrayMap.values()) {
                        C492180JBt c492180JBt = this.LIZJ.mSubscribeMsgCache;
                        if (c492190JBu2 == null) {
                            c492180JBt.getClass();
                        } else {
                            c492180JBt.LIZIZ().edit().putString(C492180JBt.LIZJ(c492190JBu2.LIZ), c492190JBu2.toString()).apply();
                        }
                    }
                    InterfaceC492220JBx interfaceC492220JBx2 = interfaceC492220JBx;
                    if (interfaceC492220JBx2 != null) {
                        interfaceC492220JBx2.LIZLLL(c0jc0, c492210JBw, arrayMap);
                        return null;
                    }
                    return null;
                }
                ErrorInfo errorInfo = netResult2.errInfo;
                int i5 = errorInfo.errCode;
                if (i5 == DefLocalErrorCode.netNotAvailableError.code) {
                    InterfaceC492220JBx interfaceC492220JBx3 = interfaceC492220JBx;
                    if (interfaceC492220JBx3 != null) {
                        interfaceC492220JBx3.LIZJ("network error");
                        return null;
                    }
                    return null;
                }
                if (errorInfo.isServerErrCode) {
                    SubscribeMsgError subscribeMsgErrorLIZ = C494780JLt.LIZ(i5);
                    JSONObject jSONObject4 = netResult2.origin;
                    if (jSONObject4 != null) {
                        strOptString = jSONObject4.optString("err_tips");
                    }
                    InterfaceC492220JBx interfaceC492220JBx4 = interfaceC492220JBx;
                    if (interfaceC492220JBx4 == null) {
                        return null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(netResult2.errInfo.errCode);
                    sb.append("==");
                    sb.append(strOptString);
                    interfaceC492220JBx4.LIZIZ(subscribeMsgErrorLIZ, StringBuilderCache.release(sb));
                    return null;
                }
                InterfaceC492220JBx interfaceC492220JBx5 = interfaceC492220JBx;
                if (interfaceC492220JBx5 == null) {
                    return null;
                }
                interfaceC492220JBx5.LIZIZ(SubscribeMsgError.SERVER_ERROR, "service error");
                return null;
            }
        }).start();
    }

    public void updateSubscriptions(final boolean z, final List<C492230JBy> list, final C0JC2 c0jc2) {
        if (list == null) {
            return;
        }
        Chain<Object> chainCreate = Chain.create();
        chainCreate.postOnIO();
        chainCreate.map((ICnCall<Object, N>) new ICnCall<Object, SubscribeUpdateParams>() { // from class: X.0Ih8
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final SubscribeUpdateParams call(Object obj, Flow flow) {
                ArrayList arrayList = new ArrayList();
                for (C492230JBy c492230JBy : list) {
                    arrayList.add(new SubscribeUpdateObj.SwitchesObj(c492230JBy.LIZ, c492230JBy.LIZJ));
                }
                return new SubscribeUpdateParams(new SubscribeUpdateObj(z, arrayList));
            }
        }).join((IJoinCall<N, N>) new IJoinCall<SubscribeUpdateParams, NetResult<SubscribeUpdateModel>>() { // from class: X.0Ih5
            @Override // com.bytedance.bdp.appbase.chain.IJoinCall
            public final Chain<NetResult<SubscribeUpdateModel>> call(SubscribeUpdateParams subscribeUpdateParams, Flow flow) {
                return new C477320Igx(this.LIZ.getAppContext()).requestSubscribeUpdate(subscribeUpdateParams);
            }
        }).map(new ICnCall<NetResult<SubscribeUpdateModel>, Object>() { // from class: X.0JBq
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(NetResult<SubscribeUpdateModel> netResult, Flow flow) {
                NetResult<SubscribeUpdateModel> netResult2 = netResult;
                SubscribeUpdateModel subscribeUpdateModel = netResult2.data;
                if (subscribeUpdateModel != null) {
                    this.LIZJ.mSubscribeMsgCache.LIZLLL(subscribeUpdateModel.data.mainswitch);
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < netResult2.data.data.switches.size(); i++) {
                        SubscribeUpdateModel.DataModel.SwitchesModel switchesModel = netResult2.data.data.switches.get(i);
                        C492230JBy c492230JBy = new C492230JBy(switchesModel.tplid, switchesModel.title, switchesModel.accept.booleanValue());
                        this.LIZJ.mSubscribeMsgCache.LJ(switchesModel.tplid, switchesModel.title, switchesModel.accept.booleanValue());
                        arrayList.add(c492230JBy);
                    }
                    C0JC2 c0jc22 = c0jc2;
                    if (c0jc22 != null) {
                        c0jc22.LIZ(arrayList, netResult2.data.data.mainswitch);
                        return null;
                    }
                    return null;
                }
                ErrorInfo errorInfo = netResult2.errInfo;
                int i2 = errorInfo.errCode;
                if (i2 == DefLocalErrorCode.netNotAvailableError.code) {
                    C0JC2 c0jc23 = c0jc2;
                    if (c0jc23 != null) {
                        c0jc23.LIZJ("network error");
                        return null;
                    }
                    return null;
                }
                if (errorInfo.isServerErrCode) {
                    SubscribeMsgError subscribeMsgErrorLIZ = C494780JLt.LIZ(i2);
                    if (subscribeMsgErrorLIZ == SubscribeMsgError.LOGIN_DENY) {
                        this.LIZJ.mSubscribeMsgCache.LIZLLL(z);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateSubscriptions error ,errCode = ");
                    sb.append(netResult2.errInfo.errCode);
                    sb.append(" errMsg = ");
                    sb.append(netResult2.errInfo.msg);
                    AppBrandLogger.i("SubscribeMsgService", StringBuilderCache.release(sb));
                    C0JC2 c0jc24 = c0jc2;
                    if (c0jc24 == null) {
                        return null;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(netResult2.errInfo.errCode);
                    sb2.append("==");
                    sb2.append(netResult2.errInfo.msg);
                    c0jc24.LIZIZ(subscribeMsgErrorLIZ, StringBuilderCache.release(sb2));
                    return null;
                }
                C0JC2 c0jc25 = c0jc2;
                if (c0jc25 == null) {
                    return null;
                }
                c0jc25.LIZIZ(SubscribeMsgError.SERVER_ERROR, "service error");
                return null;
            }
        }).start();
    }

    public synchronized void initAuthShowInfo(JSONArray jSONArray, final InterfaceC492220JBx interfaceC492220JBx, final C0JC3 c0jc3) {
        int i = 1;
        if (C0J9U.LIZ()) {
            C0JTV.LIZJ("SubscribeMsgService", "should not call on main thread");
        }
        String string = this.mSubscribeMsgCache.LIZIZ().getString(C492180JBt.LIZJ("total_limit"), "");
        if (!TextUtils.isEmpty(string) && !TextUtils.equals("{}", string)) {
            C492210JBw c492210JBw = new C492210JBw(new C477550IhK(string).LIZ());
            this.mTotalLimit = c492210JBw;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cached totalLimit = ");
            sb.append(c492210JBw.toString());
            AppBrandLogger.d("SubscribeMsgService", StringBuilderCache.release(sb));
        }
        int i2 = 0;
        boolean z = false;
        C0JC0 c0jc0LIZ = null;
        while (i2 < jSONArray.length()) {
            String strOptString = jSONArray.optString(i2);
            String string2 = this.mSubscribeMsgCache.LIZIZ().getString(C492180JBt.LIZJ(strOptString), "");
            if (TextUtils.isEmpty(string2)) {
                Object[] objArr = new Object[i];
                objArr[0] = "sync query templateInfo";
                AppBrandLogger.d("SubscribeMsgService", objArr);
                queryAuthShowInfoOnline(jSONArray, new InterfaceC492220JBx() { // from class: X.0JBv
                    @Override // X.InterfaceC492220JBx
                    public void LIZJ(String str) throws JSONException {
                        InterfaceC492220JBx interfaceC492220JBx2 = interfaceC492220JBx;
                        if (interfaceC492220JBx2 != null) {
                            interfaceC492220JBx2.LIZJ(str);
                        }
                        C0JC3 c0jc32 = c0jc3;
                        if (c0jc32 != null) {
                            ((C494620JLd) c0jc32).LIZ();
                        }
                    }

                    @Override // X.InterfaceC492220JBx
                    public void onInternalError(String str) throws JSONException {
                        InterfaceC492220JBx interfaceC492220JBx2 = interfaceC492220JBx;
                        if (interfaceC492220JBx2 != null) {
                            interfaceC492220JBx2.onInternalError(str);
                        }
                        C0JC3 c0jc32 = c0jc3;
                        if (c0jc32 != null) {
                            ((C494620JLd) c0jc32).LIZ();
                        }
                    }

                    @Override // X.InterfaceC492220JBx
                    public void LIZIZ(SubscribeMsgError subscribeMsgError, String str) throws JSONException {
                        InterfaceC492220JBx interfaceC492220JBx2 = interfaceC492220JBx;
                        if (interfaceC492220JBx2 != null) {
                            interfaceC492220JBx2.LIZIZ(subscribeMsgError, str);
                        }
                        C0JC3 c0jc32 = c0jc3;
                        if (c0jc32 != null) {
                            ((C494620JLd) c0jc32).LIZ();
                        }
                    }

                    @Override // X.InterfaceC492220JBx
                    public final void LIZLLL(C0JC0 c0jc0, C492210JBw c492210JBw2, ArrayMap<String, C492190JBu> arrayMap) throws JSONException {
                        this.LIZJ.mTotalLimit = c492210JBw2;
                        while (true) {
                            if (!arrayMap.values().iterator().hasNext()) {
                                break;
                            }
                            C492190JBu next = arrayMap.values().iterator().next();
                            if (next != null) {
                                int i3 = next.LJ;
                                int i4 = next.LJFF;
                                SubscribeMsgService subscribeMsgService = this.LIZJ;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(subscribeMsgService.mAuthShowConfigMap, subscribeMsgService.getTypeKey(i3, i4), c0jc0);
                                break;
                            }
                        }
                        SubscribeMsgService subscribeMsgService2 = this.LIZJ;
                        ArrayMap<String, C492190JBu> arrayMap2 = subscribeMsgService2.templateMsgInfoArrayMap;
                        if (arrayMap2 == null) {
                            subscribeMsgService2.templateMsgInfoArrayMap = arrayMap;
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_putAll((ArrayMap) arrayMap2, (ArrayMap) arrayMap);
                        }
                        InterfaceC492220JBx interfaceC492220JBx2 = interfaceC492220JBx;
                        if (interfaceC492220JBx2 != null) {
                            SubscribeMsgService subscribeMsgService3 = this.LIZJ;
                            interfaceC492220JBx2.LIZLLL(c0jc0, subscribeMsgService3.mTotalLimit, subscribeMsgService3.templateMsgInfoArrayMap);
                        }
                        C0JC3 c0jc32 = c0jc3;
                        if (c0jc32 != null) {
                            ((C494620JLd) c0jc32).LIZ();
                        }
                    }
                }, false);
                return;
            }
            C492190JBu c492190JBu = new C492190JBu(strOptString, new C477550IhK(string2).LIZ());
            if (i2 == 0) {
                int i3 = c492190JBu.LJ;
                int i4 = c492190JBu.LJFF;
                c0jc0LIZ = this.mSubscribeMsgCache.LIZ(i3, i4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.mAuthShowConfigMap, getTypeKey(i3, i4), c0jc0LIZ);
                Object[] objArr2 = new Object[i];
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("type = ");
                sb2.append(i3);
                sb2.append(" timesType = ");
                sb2.append(i4);
                sb2.append(" cached auth show config =  ");
                sb2.append(c0jc0LIZ.toString());
                objArr2[0] = StringBuilderCache.release(sb2);
                AppBrandLogger.d("SubscribeMsgService", objArr2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.templateMsgInfoArrayMap, strOptString, c492190JBu);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cached templateMsgInfo = ");
            sb3.append(c492190JBu.toString());
            AppBrandLogger.d("SubscribeMsgService", StringBuilderCache.release(sb3));
            if (Math.abs(System.currentTimeMillis() - c492190JBu.LJI) > 7200000) {
                z = true;
            }
            i2++;
            i = 1;
        }
        Object[] objArr3 = new Object[i];
        objArr3[0] = "query templateInfo from local cache";
        AppBrandLogger.d("SubscribeMsgService", objArr3);
        if (interfaceC492220JBx != null) {
            interfaceC492220JBx.LIZLLL(c0jc0LIZ, this.mTotalLimit, this.templateMsgInfoArrayMap);
        }
        if (c0jc3 != null) {
            ((C494620JLd) c0jc3).LIZ();
        }
        if (z) {
            AppBrandLogger.d("SubscribeMsgService", "async update templateInfo");
            queryAuthShowInfoOnline(jSONArray, null, true);
        }
    }
}
