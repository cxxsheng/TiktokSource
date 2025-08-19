package com.bytedance.android.shopping.store.lifecycle;

import X.C0NRZ;
import X.C0NWV;
import X.C0NXQ;
import X.C0NY9;
import X.C337620D5h;
import X.C598100NRd;
import X.C598120NRf;
import X.InterfaceC599510NWo;
import android.content.Context;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.store.setting.ECStoreSettings;
import com.bytedance.android.ec.store.setting.SettingKeys;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import com.bytedance.android.ec.store.utils.taskmanager.TaskPriority;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.entity.ECStoreDynamicTabDTO;
import com.bytedance.android.shopping.store.home.preload.resource.PageType;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.hybrid.entity.ECStorePreloadInfoResponse;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class StoreLynxResourcePreloadLifecycle implements InterfaceC599510NWo {
    public final long LIZ;

    @Override // X.InterfaceC599510NWo
    public final void LIZIZ(int i, int i2) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LIZJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJFF(C598120NRf c598120NRf, long j) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJI(Throwable th, CommerceBaseResponse commerceBaseResponse) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJII() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILJJIL(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILL() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILLIIL(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIZILJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIJJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJI() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIFFI(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJII() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIJ(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIJZLJL() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIZI(int i, int i2) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJIIJIL() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJL(StoreTabConfig storeTabConfig, int i, int i2, Integer num, Integer num2, String str, String str2, String str3) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIL() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJI(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJJIZL(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void onPause() {
    }

    public StoreLynxResourcePreloadLifecycle(long j) {
        this.LIZ = j;
    }

    @Override // X.InterfaceC599510NWo
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJ(StoreTabConfig tabConfig) {
        Intrinsics.checkNotNullParameter(tabConfig, "tabConfig");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIIZ(Context preContext) {
        Intrinsics.checkNotNullParameter(preContext, "preContext");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIJJI(ECShopHeadInfoBlock response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIJ(ECStorePreloadInfoResponse preloadInfo) {
        Intrinsics.checkNotNullParameter(preloadInfo, "preloadInfo");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIL(C0NY9 item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJJI(ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIJI(ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
        ECTaskManager eCTaskManagerLIZ = C0NRZ.LIZ();
        ALambdaS539S0200000_14 aLambdaS539S0200000_14 = new ALambdaS539S0200000_14(this, storeParam, 107);
        eCTaskManagerLIZ.getClass();
        ECTaskManager.LIZIZ(aLambdaS539S0200000_14);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIII(ECStorePreloadInfoResponse preloadInfo) {
        Intrinsics.checkNotNullParameter(preloadInfo, "preloadInfo");
        Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
        ECTaskManager eCTaskManagerLIZ = C0NRZ.LIZ();
        ALambdaS845S0100000_14 aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(preloadInfo, 462);
        eCTaskManagerLIZ.getClass();
        ECTaskManager.LIZIZ(aLambdaS845S0100000_14);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIZ(StoreTabConfig storeTabConfig) {
        Integer numValueOf;
        Object objCreateFailure;
        Integer containerType;
        String bundleUrl;
        Object objCreateFailure2;
        List<String> matchValue;
        String bundleUrl2;
        Object obj = null;
        if (storeTabConfig != null) {
            numValueOf = Integer.valueOf(storeTabConfig.getTabType());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && (containerType = storeTabConfig.getContainerType()) != null && containerType.intValue() == 2) {
            ECStoreDynamicTabDTO dynamicTabVO = storeTabConfig.getDynamicTabVO();
            if (dynamicTabVO != null) {
                bundleUrl = dynamicTabVO.getBundleUrl();
            } else {
                bundleUrl = null;
            }
            if (AnchorV3ParamKt.isNotNullOrEmpty(bundleUrl)) {
                ECLiveHybridUtil eCLiveHybridUtil = ECLiveHybridUtil.INSTANCE;
                ECStoreDynamicTabDTO dynamicTabVO2 = storeTabConfig.getDynamicTabVO();
                if (dynamicTabVO2 != null) {
                    bundleUrl2 = dynamicTabVO2.getBundleUrl();
                } else {
                    bundleUrl2 = null;
                }
                eCLiveHybridUtil.getClass();
                ECLiveHybridUtil.LJFF(bundleUrl2, true);
            } else {
                String strValueOf = String.valueOf(storeTabConfig.getTabType());
                try {
                    objCreateFailure2 = (ResPreloadConfig) GsonHelper.get().fromJson(ECStoreSettings.LIZJ(), ResPreloadConfig.class);
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.lif.sto11", "preur", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                ResPreloadConfig resPreloadConfig = (ResPreloadConfig) objCreateFailure2;
                if (resPreloadConfig != null && (matchValue = resPreloadConfig.getMatchValue(strValueOf)) != null) {
                    for (String str : matchValue) {
                        ECLiveHybridUtil.INSTANCE.getClass();
                        ECLiveHybridUtil.LJFF(str, true);
                    }
                }
            }
        }
        try {
            objCreateFailure = C337620D5h.LJIJI(SettingKeys.getECOM_SHOP_INFO_AREA_LYNX_RES());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.sto.lif.sto11", "ofetdytabd", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("bundle_url");
        if (AnchorV3ParamKt.isNotNullOrEmpty(strOptString)) {
            ECLiveHybridUtil.INSTANCE.getClass();
            ECLiveHybridUtil.LJFF(strOptString, true);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILIIL(Context context, ECStoreParam eCStoreParam) {
        C0NWV.LJIIIZ(context, eCStoreParam);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIZ(StoreTabConfig storeTabConfig, Map<String, Object> map) {
        C0NWV.LIZIZ(storeTabConfig, map);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJ(int i, ECHybridListAdapter listAdapter) {
        Intrinsics.checkNotNullParameter(listAdapter, "listAdapter");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIJJLI(ECStoreViewModel eCStoreViewModel, ECStoreParam eCStoreParam, int i) {
        C0NWV.LJFF(eCStoreViewModel, eCStoreParam);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJIIJI(ECStoreParam eCStoreParam, C0NXQ c0nxq, CommerceBaseResponse commerceBaseResponse) {
        C0NWV.LIZLLL(eCStoreParam, c0nxq, commerceBaseResponse);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJIL(ECStoreParam eCStoreParam, C598100NRd c598100NRd, CommerceBaseResponse commerceBaseResponse) {
        C0NWV.LJIIJ(eCStoreParam, c598100NRd, commerceBaseResponse);
    }

    @Override // X.InterfaceC599510NWo
    public void onBizEvent(String str, Map<String, ? extends Object> map, JSONObject jSONObject) {
        C0NWV.onBizEvent(this, str, map, jSONObject);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIL(StoreTabConfig storeTabConfig, JSONObject filterParams, String str) {
        Intrinsics.checkNotNullParameter(filterParams, "filterParams");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJIL(Context context, ECStoreParam eCStoreParam, JSONObject jSONObject, PageType pageType) {
        C0NWV.LJI(eCStoreParam, pageType);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJLIJ(ECStoreViewModel viewModel, StoreTabConfig storeTabConfig, ECStoreParam storeParam, JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        C0NWV.LJII(viewModel, storeParam);
        Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
        C0NRZ.LIZ().LIZ(this.LIZ, TaskPriority.AFTER_FIRST_SCREEN_IDLE, AFLambdaS311S0000000_14.get$arr$(415));
    }
}
