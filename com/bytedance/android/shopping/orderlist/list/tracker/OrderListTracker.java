package com.bytedance.android.shopping.orderlist.list.tracker;

import X.C0E26;
import X.C361670Dzu;
import X.C599240NVn;
import X.InterfaceC359500DwP;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.base.event.EventActionImpl;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.list.starter.OrderListParams;
import com.bytedance.android.shopping.orderlist.list.viewmodel.OrderListViewModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderListTracker implements InterfaceC359500DwP {
    public final OrderListViewModel LIZ;
    public final EventActionImpl LIZIZ;
    public boolean LIZJ;
    public Long LIZLLL;
    public final Map<String, Object> LJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ChangeTabType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ChangeTabType[] $VALUES;
        public static final ChangeTabType CLICK;
        public static final ChangeTabType SLIDE;
        public final String value;

        public static EnumEntries<ChangeTabType> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static ChangeTabType[] values() {
            return (ChangeTabType[]) $VALUES.clone();
        }

        static {
            ChangeTabType changeTabType = new ChangeTabType("SLIDE", 0, "slide");
            SLIDE = changeTabType;
            ChangeTabType changeTabType2 = new ChangeTabType("CLICK", 1, "click");
            CLICK = changeTabType2;
            ChangeTabType[] changeTabTypeArr = {changeTabType, changeTabType2};
            $VALUES = changeTabTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(changeTabTypeArr);
        }

        public static ChangeTabType valueOf(String str) {
            return (ChangeTabType) Enum.valueOf(ChangeTabType.class, str);
        }

        public ChangeTabType(String str, int i, String str2) {
            this.value = str2;
        }
    }

    @Override // X.InterfaceC359500DwP
    public final void LIZIZ() {
        LIZ("ecom_page_screenshot", MapsKt__MapsKt.emptyMap());
    }

    @Override // X.InterfaceC359500DwP
    public final Map<String, Object> LIZJ() {
        Map<String, Object> mutableMap = MapsKt__MapsKt.toMutableMap(this.LIZIZ.LIZLLL());
        mutableMap.putAll(LIZLLL());
        return mutableMap;
    }

    public final Map<String, Object> LIZLLL() {
        Integer numValueOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C361670Dzu c361670Dzu = this.LIZ.b;
        C0E26 c0e26 = c361670Dzu.LJFF;
        if (c0e26 != null) {
            numValueOf = Integer.valueOf(c0e26.LIZLLL);
        } else {
            OrderListParams orderListParams = c361670Dzu.LJ;
            if (orderListParams != null) {
                numValueOf = Integer.valueOf(orderListParams.getTabId());
            } else {
                numValueOf = null;
            }
        }
        linkedHashMap.put("tab_id", numValueOf);
        linkedHashMap.put("log_id", this.LIZ.b.LIZJ);
        return linkedHashMap;
    }

    public final void LJ(Map<String, IECJsEventSubscriber> selfRegisterJsSubscriber) {
        Intrinsics.checkNotNullParameter(selfRegisterJsSubscriber, "selfRegisterJsSubscriber");
        if (selfRegisterJsSubscriber.isEmpty()) {
            return;
        }
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("type", "BRIDGE_ERROR"), TuplesKt.to("desc", "jsb_unregister"), TuplesKt.to("detail", CollectionsKt___CollectionsKt.joinToString$default(selfRegisterJsSubscriber.keySet(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)));
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListTracker", new ALambdaS532S0200000_7((Map) mapMapOf, (Map<String, String>) this, (OrderListTracker) 170));
        LIZ("ies_ecommerce_fe_custom_log", mapMapOf);
    }

    public OrderListTracker(OrderListViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
        EventActionImpl eventActionImpl = new EventActionImpl();
        this.LIZIZ = eventActionImpl;
        eventActionImpl.LIZ(MapsKt__MapsKt.mapOf(TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI"), TuplesKt.to("page_name", "order_list_page"), TuplesKt.to("btm", "a1.b6871.c0.d0"), TuplesKt.to("EVENT_PAGE_TECHNOLOGY", "YATA_Android"), TuplesKt.to("spma", "a1.b6871.c0.d0"), TuplesKt.to("font_scale", ECAppInfoService.INSTANCE.getCurrentFontScale()), TuplesKt.to("gecko_channel_version", String.valueOf(C599240NVn.LIZ("ecommerce_order_list_component")))));
        this.LJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI"), TuplesKt.to("EVENT_PAGE_TECHNOLOGY", "YATA_Android"), TuplesKt.to("page", "order_list"), TuplesKt.to("received_count", 0), TuplesKt.to("is_failover", 0));
    }

    public final void LJFF(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJ.put(key, value);
    }

    @Override // X.InterfaceC359500DwP
    public final void LIZ(String name, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        EventActionImpl eventActionImpl = this.LIZIZ;
        PageFinder pageFinder = this.LIZ.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(LIZLLL());
        linkedHashMap.putAll(params);
        eventActionImpl.nk0(pageFinder, name, linkedHashMap);
    }
}
