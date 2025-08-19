package com.bytedance.android.shopping.store.home.presenter;

import X.C0HIZ;
import X.C0NRZ;
import X.C0NV6;
import X.C598120NRf;
import X.C603390Neo;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.store.common.headlive.StoreV3LiveRoomVO;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import com.bytedance.android.shopping.store.repository.vo.TabEnum;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS84S1300000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopTabKitCompatPresenter$reportTabShowEvent$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ECShopTabKitCompatPresenter a;
    public final /* synthetic */ C603390Neo b;

    public ECShopTabKitCompatPresenter$reportTabShowEvent$1(ECShopTabKitCompatPresenter eCShopTabKitCompatPresenter, C603390Neo c603390Neo) {
        this.a = eCShopTabKitCompatPresenter;
        this.b = c603390Neo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C598120NRf c598120NRf;
        boolean z;
        Map<String, ? extends Object> mapEmptyMap;
        String roomId;
        Integer liveType;
        ArrayList<String> arrayList;
        C598120NRf c598120NRf2;
        C598120NRf c598120NRfVl1 = this.a.d0().vl1(this.b.LJIILIIL());
        if (c598120NRfVl1 == null || (c598120NRf = this.a.d0().W) == null) {
            return;
        }
        if (Intrinsics.areEqual(c598120NRf, c598120NRfVl1) || ((c598120NRf2 = c598120NRf.LIZ) != null && Intrinsics.areEqual(c598120NRf2, c598120NRfVl1))) {
            z = true;
        } else {
            z = false;
        }
        if (c598120NRfVl1.LIZLLL == TabEnum.CUSTOM_SERVICE_TAB.getType()) {
            if (!z) {
                ECShopTabKitCompatPresenter context = this.a;
                ALambdaS845S0100000_14 aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(context, 404);
                Intrinsics.checkNotNullParameter(context, "context");
                WeakHashMap<Object, ArrayList<String>> weakHashMap = C0HIZ.LIZ;
                if (weakHashMap.containsKey(context)) {
                    ArrayList<String> arrayList2 = weakHashMap.get(context);
                    Intrinsics.checkNotNull(arrayList2);
                    arrayList = arrayList2;
                } else {
                    arrayList = new ArrayList<>();
                    weakHashMap.put(context, arrayList);
                }
                if (!arrayList.contains("show_consultation")) {
                    aLambdaS845S0100000_14.invoke();
                    arrayList.add("show_consultation");
                }
            } else {
                return;
            }
        } else if (z) {
            return;
        }
        ECShopTabKitCompatPresenter eCShopTabKitCompatPresenter = this.a;
        eCShopTabKitCompatPresenter.getClass();
        Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
        ECTaskManager eCTaskManagerLIZ = C0NRZ.LIZ();
        String string = null;
        ALambdaS84S1300000_14 aLambdaS84S1300000_14 = new ALambdaS84S1300000_14(eCShopTabKitCompatPresenter, (ECShopTabKitCompatPresenter) "commodity_source_tab_show", (String) c598120NRfVl1, (C598120NRf) null, (Map<String, String>) 10);
        eCTaskManagerLIZ.getClass();
        ECTaskManager.LIZIZ(aLambdaS84S1300000_14);
        if (c598120NRfVl1.LJII()) {
            ECShopTabKitCompatPresenter eCShopTabKitCompatPresenter2 = this.a;
            String strLIZ = c598120NRfVl1.LIZ(eCShopTabKitCompatPresenter2.getView());
            if (eCShopTabKitCompatPresenter2.d0().Cl1() && C0NV6.LIZ) {
                StoreV3LiveRoomVO value = eCShopTabKitCompatPresenter2.d0().s.getValue();
                if (value != null && (liveType = value.getLiveType()) != null) {
                    string = liveType.toString();
                }
                mapEmptyMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("live_type", string));
            } else {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            StoreV3LiveRoomVO value2 = eCShopTabKitCompatPresenter2.d0().s.getValue();
            if (value2 == null || (roomId = value2.getRoomId()) == null) {
                roomId = "";
            }
            ECStoreViewModel eCStoreViewModelD0 = eCShopTabKitCompatPresenter2.d0();
            PageFinder pageFinderVia = PageFinder.via(eCShopTabKitCompatPresenter2.getView());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            eCStoreViewModelD0.doAnyEventActionWithBtm(strLIZ, pageFinderVia, "livesdk_live_show", mapEmptyMap, TuplesKt.to("enter_from_merge", "store_page"), TuplesKt.to("enter_method", "shop_live_tab"), TuplesKt.to("room_id", roomId), TuplesKt.to("pass_through_log_data", eCShopTabKitCompatPresenter2.d0().pl1()));
        }
    }
}
