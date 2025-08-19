package com.ss.android.ugc.aweme.commercialize.anchor;

import X.C01Z8;
import X.C108Y;
import Y.AContinuationS320S0200000_42;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lancet.CommerceException;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public abstract class BaseAnchorListManager implements IAnchorListManager {
    public final AnchorListApi LIZ;
    public final Keva LIZIZ;
    public final Gson LIZJ;
    public volatile boolean LIZLLL;
    public List<AnchorPublishStruct> LJ;

    public abstract List<AnchorPublishStruct> LJIIL(List<AnchorPublishStruct> list);

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final List<AnchorPublishStruct> LIZIZ() {
        return LJIIIZ();
    }

    public static String LJIIJJI() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            return "";
        }
        return curUserId;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final List<AnchorPublishStruct> getAnchorList() {
        return LJIIL(LJIIIZ());
    }

    public static boolean LJIIIIZZ() {
        try {
            Boolean enableAnchorCache = C01Z8.LIZIZ.LIZ.getEnableAnchorCache();
            Intrinsics.checkNotNull(enableAnchorCache);
            return enableAnchorCache.booleanValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.an.bas18", "enacaset", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public BaseAnchorListManager() {
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(AnchorListApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.LIZ = (AnchorListApi) objCreate;
        Keva repo = Keva.getRepo("anchor_data_keva");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZIZ = repo;
        this.LIZJ = new Gson();
        this.LJ = new ArrayList();
    }

    public final synchronized List<AnchorPublishStruct> LJIIIZ() {
        if (LJIIIIZZ() && this.LJ.isEmpty() && !this.LIZLLL) {
            List<AnchorPublishStruct> listLJIIJ = LJIIJ();
            if (listLJIIJ == null) {
                listLJIIJ = new ArrayList<>();
            }
            this.LJ = listLJIIJ;
        }
        return this.LJ;
    }

    public final List<AnchorPublishStruct> LJIIJ() {
        try {
            String string = this.LIZIZ.getString("anchor_list_key", null);
            if (!TextUtils.isEmpty(string)) {
                ArrayList arrayList = new ArrayList();
                Object objFromJson = this.LIZJ.fromJson(string, new TypeToken<List<AnchorPublishStruct>>() { // from class: X.0wAs
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                arrayList.addAll((Collection) objFromJson);
                return CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.filterNotNull(arrayList));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.an.bas18", "glocd", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AnchorListManager getLocalData Exception: ");
            sb.append(e);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            CrashlyticsWrapper.logException(new CommerceException(e));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return null;
    }

    public final void LJIILJJIL() {
        try {
            this.LIZIZ.storeString("anchor_list_key", this.LIZJ.toJson(LJIIIZ(), new TypeToken<List<AnchorPublishStruct>>() { // from class: X.0wAt
            }.getType()));
            this.LIZIZ.storeBoolean("anchor_local_success", true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.an.bas18", "sadtloc", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AnchorListManager saveData Exception: ");
            sb.append(e);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            CrashlyticsWrapper.logException(new CommerceException(e));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final void LIZLLL(final Function1<? super Boolean, Unit> function1) {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: com.ss.android.ugc.aweme.commercialize.anchor.BaseAnchorListManager$refreshInitAnchors$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.LJIILIIL(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.commercialize.anchor.BaseAnchorListManager$refreshInitAnchors$1.1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                }, function1);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final void LJI(BDNetworkTagContextProviderAdapter provider) throws JSONException {
        Intrinsics.checkNotNullParameter(provider, "provider");
        LJIILIIL(provider, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final List<AnchorPublishStruct> LJ(ExtensionMisc extensionMisc) {
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        List<AnchorPublishStruct> anchorList = getAnchorList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : anchorList) {
            AnchorPublishStruct anchorPublishStruct = (AnchorPublishStruct) obj;
            ServiceManager.get();
            Set setCom_ss_android_ugc_aweme_commercialize_anchor_AnchorListPanelFilter = MonsterSingleTon.com_ss_android_ugc_aweme_commercialize_anchor_AnchorListPanelFilter(false);
            Intrinsics.checkExpressionValueIsNotNull(setCom_ss_android_ugc_aweme_commercialize_anchor_AnchorListPanelFilter, "ServiceManager.get().getServices(T::class.java)");
            if (!(setCom_ss_android_ugc_aweme_commercialize_anchor_AnchorListPanelFilter instanceof Collection) || !setCom_ss_android_ugc_aweme_commercialize_anchor_AnchorListPanelFilter.isEmpty()) {
                Iterator it = setCom_ss_android_ugc_aweme_commercialize_anchor_AnchorListPanelFilter.iterator();
                while (it.hasNext()) {
                    if (!((AnchorListPanelFilter) it.next()).LIZ(anchorPublishStruct, extensionMisc)) {
                        break;
                    }
                }
            }
            arrayList.add(obj);
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public final void LJIILL(List<AnchorPublishStruct> anchorList) {
        Object next;
        Intrinsics.checkNotNullParameter(anchorList, "anchorList");
        try {
            boolean z = false;
            if (!(anchorList instanceof Collection) || !anchorList.isEmpty()) {
                Iterator<T> it = anchorList.iterator();
                while (it.hasNext() && ((AnchorPublishStruct) it.next()).getType() != AnchorBusinessType.POI.getTYPE()) {
                }
            }
            this.LIZIZ.storeBoolean("poi_entry_hide", true);
            Iterator<T> it2 = anchorList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (((AnchorPublishStruct) next).getType() == AnchorBusinessType.POI.getTYPE()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AnchorPublishStruct anchorPublishStruct = (AnchorPublishStruct) next;
            if (anchorPublishStruct != null) {
                if (new JSONObject(anchorPublishStruct.LIZLLL()).optInt("poi_entry_hide", 0) != 1) {
                    z = true;
                }
                this.LIZIZ.storeBoolean("poi_entry_hide", z);
                anchorList.remove(anchorPublishStruct);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.an.bas18", "sapoivis1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("AnchorListManager saveData Exception: " + e);
            CrashlyticsWrapper.logException(new CommerceException(e));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJIILIIL(BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter, Function1 function1) throws JSONException {
        IAnchorLogger iAnchorLoggerLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAnchorLogger.class, false);
        if (serviceFromMap != null) {
            iAnchorLoggerLIZLLL = (IAnchorLogger) serviceFromMap;
        } else {
            iAnchorLoggerLIZLLL = AnchorLogger.LIZLLL();
        }
        if (iAnchorLoggerLIZLLL != null) {
            iAnchorLoggerLIZLLL.LIZIZ();
        }
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(bDNetworkTagContextProviderAdapter).second;
        AnchorListApi anchorListApi = this.LIZ;
        Intrinsics.checkNotNull(str);
        ArrayList arrayList = new ArrayList();
        int type = AnchorBusinessType.MICRO_APP.getTYPE();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("talent_promote_test", 1);
        arrayList.add(new C108Y(type, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
        String json = GsonUtil.toJson(arrayList);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        anchorListApi.getAnchorList(str, json).continueWith(new AContinuationS320S0200000_42(this, function1, 0), Task.UI_THREAD_EXECUTOR);
    }
}
