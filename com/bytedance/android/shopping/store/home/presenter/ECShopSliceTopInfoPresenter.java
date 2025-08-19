package com.bytedance.android.shopping.store.home.presenter;

import X.C0DZ4;
import Y.AObjectS152S0100000_14;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.shopping.store.home.view.FollowGiftBubbleView;
import com.bytedance.android.shopping.store.slicecard.ShopSliceUniqueId;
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
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class ECShopSliceTopInfoPresenter extends ECShopBasePresenter {
    public ViewGroup r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7232t;
    public SlcTemplateViewInfo u;
    public Map<String, ? extends Object> v;
    public Map<String, Object> w;
    public final Map<String, Object> x;
    public Map<String, Object> y;
    public final Lazy z;

    public final FollowGiftBubbleView Q0() {
        return (FollowGiftBubbleView) this.f7232t.getValue();
    }

    public final void R0() {
        float fFloatValue;
        Float value = d0().y1.getValue();
        if (value != null) {
            fFloatValue = value.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        Q0().setAlpha(RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost((fFloatValue - 0.55f) / 0.14999998f, 1.0f), 0.0f));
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
        SlcTemplateViewInfo slcTemplateViewInfo = this.u;
        if (slcTemplateViewInfo != null) {
            slcTemplateViewInfo.bindData(mapMapOf, ShopSliceUniqueId.SHOP_PROFILE_CONCISE.getId());
        }
    }

    public ECShopSliceTopInfoPresenter(Fragment fragment) {
        super(fragment);
        this.f7232t = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 400));
        this.x = new LinkedHashMap();
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 401));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ViewGroup viewGroup;
        View view = getView();
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        this.r = viewGroup;
        d0().f7288m.LIZIZ(i0(), new AObjectS152S0100000_14(this, 55), false);
    }
}
