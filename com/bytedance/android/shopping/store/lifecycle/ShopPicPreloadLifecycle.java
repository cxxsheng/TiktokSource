package com.bytedance.android.shopping.store.lifecycle;

import X.C0NWV;
import X.C0NXQ;
import X.C0NY9;
import X.C598100NRd;
import X.C598120NRf;
import X.InterfaceC599510NWo;
import android.content.Context;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECNAMallCardExtra;
import com.bytedance.android.ec.hybrid.list.entity.dto.ImagePreloadConfig;
import com.bytedance.android.ec.hybrid.list.util.CommonUtilKt;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.ec.store.preload.ShopImagePreloadConfig;
import com.bytedance.android.ec.store.product.OneFrameAsyncTask;
import com.bytedance.android.ec.store.setting.ECStoreSettings;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.preload.resource.PageType;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.hybrid.entity.ECStorePreloadInfoResponse;
import com.bytedance.android.shopping.store.lifecycle.ShopPicPreloadLifecycle;
import com.bytedance.android.shopping.store.repository.vo.TabEnum;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS143S1200000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ShopPicPreloadLifecycle implements InterfaceC599510NWo {
    public final Set<Integer> LIZ = Collections.synchronizedSet(new LinkedHashSet());
    public ShopImagePreloadConfig LIZIZ;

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
    public final void LJJIIZ(StoreTabConfig storeTabConfig) {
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
    public final void LJIJI(ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIL(C0NY9 item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIII(ECStorePreloadInfoResponse preloadInfo) {
        Intrinsics.checkNotNullParameter(preloadInfo, "preloadInfo");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJJI(ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
    }

    public static List LJJJJJ(String str) {
        Object objCreateFailure;
        try {
            objCreateFailure = (List) new Gson().fromJson(str, new TypeToken<List<? extends ImagePreloadConfig>>() { // from class: X.089R
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.lif.sho62", "jsoli", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (List) objCreateFailure;
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILIIL(Context context, ECStoreParam eCStoreParam) {
        C0NWV.LJIIIZ(context, eCStoreParam);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIZ(StoreTabConfig storeTabConfig, Map<String, Object> map) {
        C0NWV.LIZIZ(storeTabConfig, map);
    }

    public final void LJJJJJL(final String str, final ImagePreloadConfig imagePreloadConfig) {
        if (this.LIZ.contains(Integer.valueOf(str.hashCode()))) {
            return;
        }
        this.LIZ.add(Integer.valueOf(str.hashCode()));
        OneFrameAsyncTask.LIZ(new Runnable(this) { // from class: X.0NWS
            public CallbackRunnable _d_p;
            public final /* synthetic */ ShopPicPreloadLifecycle c;

            {
                this.c = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                String bizTag = imagePreloadConfig.getBizTag();
                if (bizTag == null) {
                    bizTag = "ec_shop";
                }
                String sceneTag = imagePreloadConfig.getSceneTag();
                if (sceneTag == null) {
                    this.c.getClass();
                    sceneTag = "ec_shop_home_product_card_more";
                }
                C0OL7 c0ol7 = new C0OL7(str2, new C1886380z4z(bizTag, sceneTag));
                c0ol7.LIZJ = new Pair<>(Integer.valueOf(ExtensionsKt.LIZ(150)), Integer.valueOf(ExtensionsKt.LIZ(150)));
                C0OL7.LIZLLL(c0ol7);
            }
        });
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJ(int i, ECHybridListAdapter listAdapter) {
        Integer loadMoreCount;
        ECHybridListItemVO dataByPosition;
        ECNAMallCardExtra eCNAMallCardExtraLIZJ;
        String preloadConfigs;
        List<ImagePreloadConfig> listLJJJJJ;
        Intrinsics.checkNotNullParameter(listAdapter, "listAdapter");
        ShopImagePreloadConfig shopImagePreloadConfig = this.LIZIZ;
        if (shopImagePreloadConfig != null && (loadMoreCount = shopImagePreloadConfig.getLoadMoreCount()) != null) {
            int i2 = i + 1;
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(loadMoreCount.intValue() + i2, listAdapter.getItemCount() - 1);
            if (i2 > iCoerceAtMost) {
                return;
            }
            while (true) {
                if (i2 < listAdapter.getItemCount() && (dataByPosition = listAdapter.b.getDataByPosition(i2)) != null && (eCNAMallCardExtraLIZJ = dataByPosition.LIZJ()) != null && (preloadConfigs = eCNAMallCardExtraLIZJ.getPreloadConfigs()) != null && (listLJJJJJ = LJJJJJ(preloadConfigs)) != null) {
                    for (ImagePreloadConfig imagePreloadConfig : listLJJJJJ) {
                        List<String> imageUrls = imagePreloadConfig.getImageUrls();
                        if (imageUrls != null) {
                            Iterator<T> it = imageUrls.iterator();
                            while (it.hasNext()) {
                                CommonUtilKt.postFrameCallbackCompat(new ALambdaS143S1200000_14(this, (String) it.next(), imagePreloadConfig, 20));
                            }
                        }
                    }
                }
                if (i2 != iCoerceAtMost) {
                    i2++;
                } else {
                    return;
                }
            }
        }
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
    public void onBizEvent(String str, Map<String, ? extends Object> map, JSONObject jSONObject) {
        C0NWV.onBizEvent(this, str, map, jSONObject);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIL(StoreTabConfig storeTabConfig, JSONObject filterParams, String str) {
        Intrinsics.checkNotNullParameter(filterParams, "filterParams");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJIL(ECStoreParam storeParam, C598100NRd tabData, CommerceBaseResponse response) {
        int i;
        Object next;
        ECHybridListDTO eCHybridListDTO;
        List<ECHybridListSectionDTO> sections;
        ShopImagePreloadConfig shopImagePreloadConfig;
        Integer firstScreenCount;
        int iIntValue;
        String preloadConfigs;
        List<ImagePreloadConfig> listLJJJJJ;
        List<String> imageUrls;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Intrinsics.checkNotNullParameter(tabData, "tabData");
        Intrinsics.checkNotNullParameter(response, "response");
        C0NWV.LJIIJ(storeParam, tabData, response);
        List<C598120NRf> list = tabData.LIZIZ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            do {
                i = 0;
                next = null;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            } while (((C598120NRf) next).LIZLLL != TabEnum.PRODUCT_TAB.getType());
            C598120NRf c598120NRf = (C598120NRf) next;
            if (c598120NRf == null || (eCHybridListDTO = c598120NRf.LJJIJIIJI) == null || (sections = eCHybridListDTO.getSections()) == null || sections.isEmpty() || (shopImagePreloadConfig = this.LIZIZ) == null || (firstScreenCount = shopImagePreloadConfig.getFirstScreenCount()) == null || (iIntValue = firstScreenCount.intValue()) <= 0) {
                return;
            }
            while (eCHybridListDTO != null) {
                List<ECHybridListSectionDTO> sections2 = eCHybridListDTO.getSections();
                if (sections2 == null) {
                    return;
                }
                Iterator<T> it2 = sections2.iterator();
                while (it2.hasNext()) {
                    ArrayList<ECHybridListItemDTO> items = ((ECHybridListSectionDTO) it2.next()).getItems();
                    if (items == null) {
                        return;
                    }
                    Iterator<ECHybridListItemDTO> it3 = items.iterator();
                    while (it3.hasNext()) {
                        ECHybridListItemDTO next2 = it3.next();
                        if (i >= iIntValue) {
                            return;
                        }
                        ECNAMallCardExtra extra = next2.getExtra();
                        if (extra != null && (preloadConfigs = extra.getPreloadConfigs()) != null && (listLJJJJJ = LJJJJJ(preloadConfigs)) != null) {
                            for (ImagePreloadConfig imagePreloadConfig : listLJJJJJ) {
                                if (imagePreloadConfig != null && (imageUrls = imagePreloadConfig.getImageUrls()) != null) {
                                    Iterator<T> it4 = imageUrls.iterator();
                                    while (it4.hasNext()) {
                                        LJJJJJL((String) it4.next(), imagePreloadConfig);
                                    }
                                }
                            }
                        }
                        i++;
                    }
                }
                if (i >= iIntValue) {
                    return;
                }
            }
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJIL(Context context, ECStoreParam storeParam, JSONObject jSONObject, PageType pageType) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C0NWV.LJI(storeParam, pageType);
        try {
            objCreateFailure = (ShopImagePreloadConfig) GsonHelper.get().fromJson((String) ECStoreSettings.LIZIZ.getValue(), ShopImagePreloadConfig.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.lif.sho62", "opaginend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        this.LIZIZ = (ShopImagePreloadConfig) objCreateFailure;
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJLIJ(ECStoreViewModel eCStoreViewModel, StoreTabConfig storeTabConfig, ECStoreParam eCStoreParam, JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        C0NWV.LJII(eCStoreViewModel, eCStoreParam);
    }
}
