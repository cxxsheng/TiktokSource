package com.bytedance.android.livesdk.livecommerce.promotionlist.utils.instant;

import X.C0OP6;
import X.C0OQY;
import X.C0OQZ;
import X.C1GO1;
import X.C2344481GjD;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.UpdateLocalViewArgument;
import com.bytedance.android.ec.common.api.UpdateLocalViewType;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import com.bytedance.android.ec.model.promotion.ECUIPromotionClientData;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.PromotionLinearLayoutManager;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.PromotionRecyclerView;
import com.bytedance.android.livesdk.livecommerce.promotionlist.adapter.LivePromotionListPageAdapter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.bytedance.android.shopping.ligo.container.event.AddCartExtraData;
import com.bytedance.android.shopping.ligo.container.event.AddCartProductInfoData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class InstantAddOnFloorManager {
    public final LivePromotionListViewModel LIZ;
    public final PromotionLinearLayoutManager LIZIZ;
    public final LivePromotionListPageAdapter LIZJ;
    public final Function2<Integer, Integer, Unit> LIZLLL;
    public final Function1<List<UpdateLocalViewArgument>, Unit> LJ;
    public C0OQY LJFF;

    public final void LIZIZ(C2344481GjD event) throws JSONException {
        String productId;
        Map<String, C1GO1> map;
        Set setKeySet;
        Map<String, C1GO1> map2;
        Map<String, C1GO1> map3;
        String strLIZ;
        ECUIPromotionClientData clientData;
        Map<String, C1GO1> map4;
        AddCartProductInfoData productInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        List<C0OP6> listJl1 = this.LIZ.jl1();
        AddCartExtraData addCartExtraData = event.LIZ.LIZLLL;
        boolean z = true;
        int i = 0;
        if (addCartExtraData == null || (productInfo = addCartExtraData.getProductInfo()) == null || (productId = productInfo.getProductId()) == null || productId.length() <= 0) {
            productId = null;
        }
        C1GO1 c1go1 = event.LIZ;
        boolean z2 = c1go1.LIZJ;
        String str = c1go1.LIZIZ;
        int iHashCode = str.hashCode();
        if (iHashCode != -838846263) {
            if (iHashCode != 3482191) {
                if (iHashCode != 104086553 || !str.equals("mount") || productId == null) {
                    return;
                }
                if (z2) {
                    int i2 = 0;
                    for (C0OP6 c0op6 : this.LIZ.jl1()) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C0OP6 c0op62 = c0op6;
                        if (c0op62.getClientData().getBottomDynamicRegion() != null) {
                            c0op62.getClientData().setBottomDynamicRegion(null);
                            this.LJ.invoke(CollectionsKt__CollectionsJVMKt.listOf(new UpdateLocalViewArgument(i2, UpdateLocalViewType.UPDATE_ALL)));
                        }
                        i2 = i3;
                    }
                    C0OQY c0oqy = this.LJFF;
                    if (c0oqy != null && (map4 = c0oqy.LIZJ) != null) {
                        ((LinkedHashMap) map4).clear();
                    }
                    this.LIZ.f6849Y.LIZJ(null);
                }
                for (C0OP6 c0op63 : listJl1) {
                    if (Intrinsics.areEqual(c0op63.getProductId(), productId)) {
                        if (c0op63 != null) {
                            int iFindFirstVisibleItemPosition = this.LIZIZ.findFirstVisibleItemPosition();
                            int iFindLastVisibleItemPosition = this.LIZIZ.findLastVisibleItemPosition();
                            Iterator it = ((ArrayList) listJl1).iterator();
                            int i4 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    if (Intrinsics.areEqual(((C0OP6) it.next()).getProductId(), productId)) {
                                        break;
                                    } else {
                                        i4++;
                                    }
                                } else {
                                    i4 = -1;
                                    break;
                                }
                            }
                            Integer numValueOf = Integer.valueOf(i4);
                            if (numValueOf.intValue() >= 0) {
                                int iIntValue = numValueOf.intValue() + (this.LIZJ.d ? 1 : 0);
                                if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                                    int i5 = iFindFirstVisibleItemPosition;
                                    while (true) {
                                        C0OP6 c0op64 = (C0OP6) CollectionsKt___CollectionsKt.getOrNull(listJl1, i5 - (this.LIZJ.d ? 1 : 0));
                                        if (c0op64 != null && Intrinsics.areEqual(c0op64.getProductId(), productId)) {
                                            iIntValue = i5 - (this.LIZJ.d ? 1 : 0);
                                        }
                                        if (i5 == iFindLastVisibleItemPosition) {
                                            break;
                                        } else {
                                            i5++;
                                        }
                                    }
                                }
                                if (iFindFirstVisibleItemPosition > iIntValue || iIntValue >= iFindLastVisibleItemPosition) {
                                    z = false;
                                }
                                if (z) {
                                    ECLogService.INSTANCE.tag("InstantAddOn").i("show add on floor card, within visual range, index = " + iIntValue);
                                    this.LIZLLL.invoke(Integer.valueOf(iIntValue), 0);
                                } else {
                                    ECLogService.INSTANCE.tag("InstantAddOn").i("show add on floor card, without visual range, index = " + iIntValue);
                                }
                                C0OP6 c0op65 = (C0OP6) CollectionsKt___CollectionsKt.getOrNull(this.LIZ.jl1(), iIntValue);
                                if (c0op65 != null && (clientData = c0op65.getClientData()) != null) {
                                    clientData.setBottomDynamicRegion(event.LIZ.LIZ);
                                }
                                C0OP6 c0op66 = (C0OP6) CollectionsKt___CollectionsKt.getOrNull(this.LIZ.jl1(), iIntValue);
                                if (c0op66 == null || (strLIZ = C0OQZ.LIZ(c0op66)) == null) {
                                    strLIZ = "";
                                }
                                this.LJ.invoke(CollectionsKt__CollectionsJVMKt.listOf(new UpdateLocalViewArgument(iIntValue, UpdateLocalViewType.UPDATE_ALL)));
                                if (this.LJFF == null) {
                                    C0OQY c0oqy2 = new C0OQY(new ALambdaS882S0100000_51(this, 105), new ALambdaS935S0100000_51(this, 94));
                                    LivePromotionListViewModel livePromotionListViewModel = this.LIZ;
                                    livePromotionListViewModel.getClass();
                                    LivePromotionListRepository livePromotionListRepository = livePromotionListViewModel.p;
                                    livePromotionListRepository.getClass();
                                    ((ArrayList) livePromotionListRepository.LJIILLIIL).add(c0oqy2);
                                    this.LJFF = c0oqy2;
                                }
                                LIZ(strLIZ, event.LIZ);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (str.equals("quit")) {
                if (z2) {
                    for (C0OP6 c0op67 : this.LIZ.jl1()) {
                        int i6 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C0OP6 c0op68 = c0op67;
                        if (c0op68.getClientData().getBottomDynamicRegion() != null) {
                            c0op68.getClientData().setBottomDynamicRegion(null);
                            this.LJ.invoke(CollectionsKt__CollectionsJVMKt.listOf(new UpdateLocalViewArgument(i, UpdateLocalViewType.UPDATE_ALL)));
                        }
                        i = i6;
                    }
                    this.LIZ.f6849Y.LIZJ(null);
                    C0OQY c0oqy3 = this.LJFF;
                    if (c0oqy3 != null && (map3 = c0oqy3.LIZJ) != null) {
                        ((LinkedHashMap) map3).clear();
                        return;
                    }
                    return;
                }
                if (productId != null) {
                    for (C0OP6 c0op69 : this.LIZ.jl1()) {
                        int i7 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C0OP6 c0op610 = c0op69;
                        if (Intrinsics.areEqual(productId, c0op610.getProductId()) && c0op610.getClientData().getBottomDynamicRegion() != null) {
                            c0op610.getClientData().setBottomDynamicRegion(null);
                            this.LJ.invoke(CollectionsKt__CollectionsJVMKt.listOf(new UpdateLocalViewArgument(i, UpdateLocalViewType.UPDATE_ALL)));
                            String strLIZ2 = C0OQZ.LIZ(c0op610);
                            C0OQY c0oqy4 = this.LJFF;
                            if (c0oqy4 != null && (map2 = c0oqy4.LIZJ) != null) {
                                map2.remove(strLIZ2);
                            }
                            this.LIZ.f6849Y.LIZJ(productId);
                        }
                        i = i7;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (str.equals("update")) {
            for (C0OP6 c0op611 : this.LIZ.jl1()) {
                int i8 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C0OP6 c0op612 = c0op611;
                if (c0op612.getClientData().getBottomDynamicRegion() != null) {
                    c0op612.getClientData().setBottomDynamicRegion(event.LIZ.LIZ);
                    this.LJ.invoke(CollectionsKt__CollectionsJVMKt.listOf(new UpdateLocalViewArgument(i, UpdateLocalViewType.UPDATE_ALL)));
                }
                i = i8;
            }
            C0OQY c0oqy5 = this.LJFF;
            if (c0oqy5 != null && (map = c0oqy5.LIZJ) != null && (setKeySet = ((LinkedHashMap) map).keySet()) != null) {
                Iterator it2 = setKeySet.iterator();
                while (it2.hasNext()) {
                    LIZ((String) it2.next(), event.LIZ);
                }
            }
        }
    }

    public final void LIZ(String str, C1GO1 c1go1) throws JSONException {
        Map<String, C1GO1> map;
        String regionName = c1go1.LIZ.getRegionName();
        int regionType = c1go1.LIZ.getRegionType();
        String templateUrl = c1go1.LIZ.getTemplateUrl();
        int dynamicType = c1go1.LIZ.getDynamicType();
        JSONObject jSONObject = StringExtensionsKt.toJSONObject(c1go1.LIZ.getRegionParams());
        jSONObject.put("is_update", true);
        C1GO1 c1go12 = new C1GO1(new DynamicRegion(regionName, dynamicType, templateUrl, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), regionType), c1go1.LIZIZ, c1go1.LIZJ, c1go1.LIZLLL);
        C0OQY c0oqy = this.LJFF;
        if (c0oqy != null && (map = c0oqy.LIZJ) != null) {
            map.put(str, c1go12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InstantAddOnFloorManager(LivePromotionListViewModel viewModel, PromotionRecyclerView recyclerView, PromotionLinearLayoutManager layoutManager, LivePromotionListPageAdapter adapter, Function2<? super Integer, ? super Integer, Unit> scrollToPositionWithOffset, Function1<? super List<UpdateLocalViewArgument>, Unit> onAdapterDataItemChange) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(scrollToPositionWithOffset, "scrollToPositionWithOffset");
        Intrinsics.checkNotNullParameter(onAdapterDataItemChange, "onAdapterDataItemChange");
        this.LIZ = viewModel;
        this.LIZIZ = layoutManager;
        this.LIZJ = adapter;
        this.LIZLLL = scrollToPositionWithOffset;
        this.LJ = onAdapterDataItemChange;
    }
}
