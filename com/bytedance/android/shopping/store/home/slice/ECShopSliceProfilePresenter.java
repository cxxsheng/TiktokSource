package com.bytedance.android.shopping.store.home.slice;

import X.C0DZ4;
import X.C0NXQ;
import X.C337620D5h;
import X.C600620NaL;
import Y.AObjectS152S0100000_14;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.view.ECAutoScrollHorizontalScrollView;
import com.bytedance.android.ec.store.view.ECScrollTagListView;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.shopping.store.home.entity.ShopTags;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.home.view.ECShopMarqueeTextView;
import com.bytedance.android.shopping.store.slicecard.ShopSliceUniqueId;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopSliceProfilePresenter extends ECShopBasePresenter {
    public SlcTemplateViewInfo r;
    public ECScrollTagListView s;

    /* renamed from: t, reason: collision with root package name */
    public ECShopMarqueeTextView f7243t;
    public View u;
    public Map<String, ? extends Object> v;
    public Map<String, Object> w;
    public final Map<String, Object> x;
    public Map<String, Object> y;
    public final Lazy z;

    public final void Q0() {
        ShopTags shopTags;
        ECAutoScrollHorizontalScrollView eCAutoScrollHorizontalScrollView;
        C600620NaL c600620NaL;
        ECStoreViewModel eCStoreViewModelD0 = d0();
        C0NXQ value = eCStoreViewModelD0.f7288m.getValue();
        if (value != null && (c600620NaL = value.LIZIZ) != null) {
            shopTags = c600620NaL.LJIJ;
        } else {
            shopTags = null;
        }
        if (shopTags != null && !Intrinsics.areEqual(eCStoreViewModelD0.Bl1(), Boolean.TRUE) && Intrinsics.areEqual(d0().o.getValue(), Boolean.TRUE) && C337620D5h.LIZLLL(0.0f, d0().y1.getValue()) <= 0.0f && C337620D5h.LIZLLL(1.0f, d0().C1.getValue()) >= 1.0f) {
            ECScrollTagListView eCScrollTagListView = this.s;
            if (eCScrollTagListView != null) {
                eCScrollTagListView.LIZ();
                return;
            }
            return;
        }
        ECScrollTagListView eCScrollTagListView2 = this.s;
        if (eCScrollTagListView2 == null || eCScrollTagListView2.getVisibility() != 0 || (eCAutoScrollHorizontalScrollView = eCScrollTagListView2.d) == null) {
            return;
        }
        eCAutoScrollHorizontalScrollView.a.forceFinished(true);
    }

    public final void M0() {
        Object obj;
        Map<String, Object> mapLJIILIIL;
        if (this.v == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.x);
        linkedHashMap.putAll(d0().tl1().LIZ());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Map<String, ? extends Object> mapEmptyMap = this.v;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap2.putAll(mapEmptyMap);
        linkedHashMap2.put("slice_item_actions", this.w);
        linkedHashMap2.put("slice_item_states", linkedHashMap);
        linkedHashMap2.put("slice_item_extra", this.y);
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("data", linkedHashMap2));
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("ECShopInfoTotalAreaSlicePresenter");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindData, sliceItemStates: ");
        sb.append(this.x);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("ECShopInfoTotalAreaSlicePresenter");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bindData, dataCtx sliceItemStates: ");
        Object obj2 = mapMapOf.get("data");
        if (obj2 != null && (mapLJIILIIL = C0DZ4.LJIILIIL(obj2)) != null) {
            obj = mapLJIILIIL.get("slice_item_states");
        } else {
            obj = null;
        }
        sb2.append(obj);
        eCLoggerTag2.d(StringBuilderCache.release(sb2));
        SlcTemplateViewInfo slcTemplateViewInfo = this.r;
        if (slcTemplateViewInfo != null) {
            slcTemplateViewInfo.bindData(mapMapOf, ShopSliceUniqueId.SHOP_PROFILE.getId());
        }
    }

    public ECShopSliceProfilePresenter(Fragment fragment) {
        super(fragment);
        this.x = new LinkedHashMap();
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 434));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        d0().f7288m.LIZIZ(i0(), new AObjectS152S0100000_14(this, 207), false);
        d0().f7284J.LIZIZ(i0(), new AObjectS152S0100000_14(this, 208), false);
        d0().C1.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 209), false);
        d0().y1.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 210), false);
        d0().o.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 211), false);
    }
}
