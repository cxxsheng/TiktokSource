package com.bytedance.android.window.shop.home.tab.presenter;

import X.C608730NnQ;
import X.C608760NnT;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowProductSharePresenter extends ECWindowVideoCardPresenter {
    public final Lazy g;

    public final Map<String, String> LLJZ() {
        String string;
        C608760NnT c608760NnT;
        List<? extends WindowV2ProductItemVO> list;
        WindowV2ProductItemVO windowV2ProductItemVO;
        C608730NnQ c608730NnQ = this.e;
        String str = null;
        if ((c608730NnQ instanceof C608760NnT) && (c608760NnT = (C608760NnT) c608730NnQ) != null && (list = c608760NnT.q) != null && (windowV2ProductItemVO = (WindowV2ProductItemVO) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            str = windowV2ProductItemVO.a;
        }
        Pair[] pairArr = new Pair[17];
        pairArr[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
        pairArr[1] = TuplesKt.to("entrance_location", LLJJL().i.getEntranceLocation());
        pairArr[2] = TuplesKt.to("author_id", LLJJL().i.getAuthorId());
        pairArr[3] = TuplesKt.to("sec_author_id", LLJJL().i.getSecAuthorId());
        pairArr[4] = TuplesKt.to("enter_from", LLJJL().i.getEnterFrom());
        pairArr[5] = TuplesKt.to("entrance_location", LLJJL().i.getEntranceLocation());
        pairArr[6] = TuplesKt.to("store_source_page", LLJJL().i.getStoreSourcePage());
        pairArr[7] = TuplesKt.to("store_source_method", LLJJL().i.getStoreSourceMethod());
        pairArr[8] = TuplesKt.to("store_group_type", LLJJL().i.getStoreGroupType());
        pairArr[9] = TuplesKt.to("store_type", "window");
        pairArr[10] = TuplesKt.to("product_id", str);
        Integer followStatus = LLJJL().i.getFollowStatus();
        if (followStatus == null || (string = followStatus.toString()) == null) {
            string = "";
        }
        pairArr[11] = TuplesKt.to("follow_status", string);
        pairArr[12] = TuplesKt.to("card_type", LLJLILLLLZIIL());
        pairArr[13] = TuplesKt.to("ecom_entrance_form", "video_tab");
        pairArr[14] = TuplesKt.to("tab_name_second", "video_tab_101");
        pairArr[15] = TuplesKt.to("product_form", "double_product");
        pairArr[16] = TuplesKt.to("bst_group_type", "product");
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowProductSharePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 724));
    }
}
