package com.bytedance.android.window.shop.home.tab;

import X.C0DTW;
import X.C337620D5h;
import X.C437601gJ;
import X.C604970NhM;
import X.C608240Nmd;
import X.C608470Nn0;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.window.base.common.datachannel.ECWindowProductForm;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.CategoryTabStruct;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class WindowTabEventReporter {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class HotSaleProductClickArea {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HotSaleProductClickArea[] $VALUES;
        public static final HotSaleProductClickArea BUY;
        public static final HotSaleProductClickArea OTHER;
        public static final HotSaleProductClickArea WATCH_PLAY_BACK;
        public final int position;

        public static EnumEntries<HotSaleProductClickArea> getEntries() {
            return $ENTRIES;
        }

        public final int getPosition() {
            return this.position;
        }

        public static HotSaleProductClickArea[] values() {
            return (HotSaleProductClickArea[]) $VALUES.clone();
        }

        static {
            HotSaleProductClickArea hotSaleProductClickArea = new HotSaleProductClickArea("WATCH_PLAY_BACK", 0, 101);
            WATCH_PLAY_BACK = hotSaleProductClickArea;
            HotSaleProductClickArea hotSaleProductClickArea2 = new HotSaleProductClickArea("BUY", 1, 102);
            BUY = hotSaleProductClickArea2;
            HotSaleProductClickArea hotSaleProductClickArea3 = new HotSaleProductClickArea("OTHER", 2, 103);
            OTHER = hotSaleProductClickArea3;
            HotSaleProductClickArea[] hotSaleProductClickAreaArr = {hotSaleProductClickArea, hotSaleProductClickArea2, hotSaleProductClickArea3};
            $VALUES = hotSaleProductClickAreaArr;
            $ENTRIES = EnumEntriesKt.enumEntries(hotSaleProductClickAreaArr);
        }

        public static HotSaleProductClickArea valueOf(String str) {
            return (HotSaleProductClickArea) Enum.valueOf(HotSaleProductClickArea.class, str);
        }

        public HotSaleProductClickArea(String str, int i, int i2) {
            this.position = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EventType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EventType[] $VALUES;
        public static final EventType CLICK;
        public static final EventType SHOW;

        public static EnumEntries<EventType> getEntries() {
            return $ENTRIES;
        }

        public static EventType[] values() {
            return (EventType[]) $VALUES.clone();
        }

        static {
            EventType eventType = new EventType("SHOW", 0);
            SHOW = eventType;
            EventType eventType2 = new EventType("CLICK", 1);
            CLICK = eventType2;
            EventType[] eventTypeArr = {eventType, eventType2};
            $VALUES = eventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventTypeArr);
        }

        public static EventType valueOf(String str) {
            return (EventType) Enum.valueOf(EventType.class, str);
        }

        public EventType(String str, int i) {
        }
    }

    public static Map LIZIZ(ECWindowParam eCWindowParam) {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI"), TuplesKt.to("author_id", eCWindowParam.getAuthorId()), TuplesKt.to("entrance_location", eCWindowParam.getEntranceLocation()), TuplesKt.to("page_name", "store_page"), TuplesKt.to("store_type", "window"), TuplesKt.to("follow_status", String.valueOf(eCWindowParam.getFollowStatus())));
    }

    public static Map LIZJ(ECWindowParam eCWindowParam, String str, Integer num) {
        String string;
        String name;
        String str2;
        Integer type;
        Map mapLIZIZ = LIZIZ(eCWindowParam);
        Pair pair = TuplesKt.to("tab_id", str);
        mapLIZIZ.put(pair.getFirst(), pair.getSecond());
        ConcurrentHashMap<String, CategoryTabStruct> concurrentHashMap = C437601gJ.LIZ;
        CategoryTabStruct categoryTabStruct = concurrentHashMap.get(str);
        String string2 = null;
        if (categoryTabStruct != null && (type = categoryTabStruct.getType()) != null) {
            string = type.toString();
        } else {
            string = null;
        }
        Pair pair2 = TuplesKt.to("tab_type", string);
        mapLIZIZ.put(pair2.getFirst(), pair2.getSecond());
        CategoryTabStruct categoryTabStruct2 = concurrentHashMap.get(str);
        if (categoryTabStruct2 != null) {
            name = categoryTabStruct2.getName();
        } else {
            name = null;
        }
        Pair pair3 = TuplesKt.to("tab_name", C337620D5h.LJIIIZ(name));
        mapLIZIZ.put(pair3.getFirst(), pair3.getSecond());
        Integer followStatus = eCWindowParam.getFollowStatus();
        if (followStatus != null && followStatus.intValue() == 0) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        Pair pair4 = TuplesKt.to("follow_status", str2);
        mapLIZIZ.put(pair4.getFirst(), pair4.getSecond());
        if (num != null) {
            string2 = num.toString();
        }
        Pair pair5 = TuplesKt.to("show_order", string2);
        mapLIZIZ.put(pair5.getFirst(), pair5.getSecond());
        return mapLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZLLL(View view, ECWindowViewModel reporter, ECWindowParam shopParam, String orderType) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        Intrinsics.checkNotNullParameter(shopParam, "shopParam");
        Intrinsics.checkNotNullParameter(orderType, "orderType");
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map mapLIZIZ = LIZIZ(shopParam);
        Pair pair = TuplesKt.to("order_type", orderType);
        mapLIZIZ.put(pair.getFirst(), pair.getSecond());
        reporter.doAnyEventActionWithBtm("c68164.d66157", pageFinderVia, "click_ecommerce_store_sort", mapLIZIZ, new Pair[0]);
    }

    public static void LJFF(ECWindowViewModel eCWindowViewModel, ECWindowParam eCWindowParam, Integer num, String str) {
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI"), TuplesKt.to("store_type", "window"), TuplesKt.to("author_id", eCWindowParam.getAuthorId()), TuplesKt.to("entrance_location", eCWindowParam.getEntranceLocation()), TuplesKt.to("store_source_page", eCWindowParam.getStoreSourcePage()), TuplesKt.to("store_source_method", eCWindowParam.getStoreSourceMethod()), TuplesKt.to("store_group_type", eCWindowParam.getStoreGroupType()));
        if (num != null) {
            mapMutableMapOf.put("product_cnt", String.valueOf(num.intValue()));
        }
        eCWindowViewModel.doEventAction(str, mapMutableMapOf, new Pair[0]);
    }

    public static void LJI(View view, ECWindowViewModel reporter, ECWindowParam shopParam, String categoryId, Integer num) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        Intrinsics.checkNotNullParameter(shopParam, "shopParam");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        reporter.doAnyEventActionWithBtm("a1.b7635.c68164.d260725", pageFinderVia, "commodity_source_tab_show", LIZJ(shopParam, categoryId, num), new Pair[0]);
    }

    public static Map LIZ(WindowV2ProductItemVO item, ECWindowParam shopParam, ECWindowProductForm productForm, FragmentActivity activity, String entranceFormSecond) throws JSONException {
        String string;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        String strLIZ;
        Pair pair;
        Pair pair2;
        List<ECRitTag> list;
        ECRitTag eCRitTag;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(shopParam, "shopParam");
        Intrinsics.checkNotNullParameter(productForm, "productForm");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(entranceFormSecond, "entranceFormSecond");
        Pair[] pairArr = new Pair[28];
        pairArr[0] = TuplesKt.to("bst_group_type", "product");
        pairArr[1] = TuplesKt.to("entrance_location", shopParam.getEntranceLocation());
        pairArr[2] = TuplesKt.to("source_page", "store_page");
        pairArr[3] = TuplesKt.to("store_type", "window");
        pairArr[4] = TuplesKt.to("ecom_entrance_form", "live_top");
        pairArr[5] = TuplesKt.to("tab_name_second", entranceFormSecond);
        pairArr[6] = TuplesKt.to("ecom_group_type", "product");
        pairArr[7] = TuplesKt.to("product_id", item.a);
        String str = item.b;
        String trackTag = null;
        if (str == null || str.length() <= 0) {
            str = item.a;
        }
        pairArr[8] = TuplesKt.to("commodity_id", str);
        Long l = item.c;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        pairArr[9] = TuplesKt.to("commodity_type", string);
        ECUrlModel brandTag = shopParam.getBrandTag();
        String str2 = ProfileManager.VERSION;
        if (brandTag == null) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[10] = TuplesKt.to("brand_verified", obj);
        pairArr[11] = TuplesKt.to("search_params", shopParam.getSearchParams());
        pairArr[12] = TuplesKt.to("pre_product_id", shopParam.getPreProductId());
        pairArr[13] = TuplesKt.to("pre_room_id", shopParam.getPreRoomId());
        pairArr[14] = TuplesKt.to("pre_group_id", shopParam.getPreGroupId());
        Map<String, ? extends List<ECRitTag>> map = item.s;
        if (map != null && (list = map.get("ecom_shop_product_before")) != null && (eCRitTag = (ECRitTag) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            trackTag = eCRitTag.getTrackTag();
        }
        if (trackTag == null) {
            trackTag = "";
        }
        pairArr[15] = TuplesKt.to("label_name", trackTag);
        if (item.LIZLLL() == null) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        pairArr[16] = TuplesKt.to("is_product_info", obj2);
        if (!C337620D5h.LIZJ(item.i)) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        pairArr[17] = TuplesKt.to("is_price_info", obj3);
        if (item.LIZIZ() == null) {
            obj4 = "0";
        } else {
            obj4 = ProfileManager.VERSION;
        }
        pairArr[18] = TuplesKt.to("is_recommend_info", obj4);
        C604970NhM c604970NhM = item.v;
        if (c604970NhM == null) {
            strLIZ = "";
        } else {
            strLIZ = c604970NhM.LIZ();
        }
        pairArr[19] = TuplesKt.to("content_form", strLIZ);
        pairArr[20] = TuplesKt.to("content_source", "shop");
        pairArr[21] = TuplesKt.to("product_form", productForm.getDes());
        JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(JsonDslUtilKt.objto("source_method", "live_top"), JsonDslUtilKt.objto("product_form", productForm.getDes()));
        C608470Nn0.LIZIZ(activity, jSONObjectJsonObj);
        pairArr[22] = TuplesKt.to("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c3406.d8964_i");
        sb.append(item.C.LIZ(C608240Nmd.LJJIII));
        pairArr[23] = C0DTW.LIZ(StringBuilderCache.release(sb), false);
        if (!Intrinsics.areEqual(item.C.LIZ(C608240Nmd.LJJII), Boolean.TRUE)) {
            str2 = "0";
        }
        pairArr[24] = TuplesKt.to("is_live_explain", str2);
        pairArr[25] = TuplesKt.to("product_orders", String.valueOf(C337620D5h.LJI((Integer) item.C.LIZ(C608240Nmd.LJJIFFI))));
        if (shopParam.isEcShare()) {
            pair = TuplesKt.to("share_content", shopParam.getShareContent());
        } else {
            pair = TuplesKt.to("", "");
        }
        pairArr[26] = pair;
        if (shopParam.isEcShare()) {
            pair2 = TuplesKt.to("share_object", shopParam.getShareObject());
        } else {
            pair2 = TuplesKt.to("", "");
        }
        pairArr[27] = pair2;
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(android.view.View r4, com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel r5, com.bytedance.android.window.shop.home.ECWindowParam r6, java.lang.String r7, java.lang.Integer r8, com.bytedance.android.window.shop.widget.ClickSeparatedTabSelectListener.ActionType r9) {
        /*
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "reporter"
            r2 = r5
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "shopParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "categoryId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.Map r6 = LIZJ(r6, r7, r8)
            if (r9 == 0) goto L53
            int[] r1 = X.C608250Nme.LIZIZ
            int r0 = r9.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L50
            r0 = 2
            if (r1 != r0) goto L53
            java.lang.String r1 = "click"
        L2b:
            java.lang.String r0 = "click_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            java.lang.Object r1 = r0.getFirst()
            java.lang.Object r0 = r0.getSecond()
            r6.put(r1, r0)
            java.lang.String r3 = "a1.b7635.c68164.d260725"
            com.bytedance.android.btm.api.model.PageFinder r4 = com.bytedance.android.btm.api.model.PageFinder.via(r4)
            java.lang.String r0 = "via(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            java.lang.String r5 = "commodity_source_tab_click"
            r0 = 0
            kotlin.Pair[] r7 = new kotlin.Pair[r0]
            r2.doAnyEventActionWithBtm(r3, r4, r5, r6, r7)
            return
        L50:
            java.lang.String r1 = "slide"
            goto L2b
        L53:
            java.lang.String r1 = "default"
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.home.tab.WindowTabEventReporter.LJ(android.view.View, com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel, com.bytedance.android.window.shop.home.ECWindowParam, java.lang.String, java.lang.Integer, com.bytedance.android.window.shop.widget.ClickSeparatedTabSelectListener$ActionType):void");
    }
}
