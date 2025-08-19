package com.ss.android.ugc.aweme.search.mob;

import X.C1162760gFr;
import X.C147700ae;
import X.C877210YMq;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.sdk.service.live.ECLiveDeviceInfoImpl;
import com.ss.android.ugc.aweme.commerce.service.live.IECLiveDeviceInfoService;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class BaseSearchMobEvent<T extends BaseSearchMobEvent<T>> extends BaseMobEvent<T> {
    @Override // X.AbstractC20793016Ib
    public void LJIIJ() {
        IECLiveDeviceInfoService iECLiveDeviceInfoServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECLiveDeviceInfoService.class, false);
        if (serviceFromMap != null) {
            iECLiveDeviceInfoServiceLIZ = (IECLiveDeviceInfoService) serviceFromMap;
        } else {
            iECLiveDeviceInfoServiceLIZ = ECLiveDeviceInfoImpl.LIZ();
        }
        LIZLLL("ecom_fold_type", String.valueOf(iECLiveDeviceInfoServiceLIZ.getFoldType()));
        LIZLLL("ecom_fold_status", String.valueOf(iECLiveDeviceInfoServiceLIZ.getFoldStatus()));
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIJI() {
        if (C147700ae.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("send event, ");
            sb.append(this.LIZ);
            sb.append(", params: ");
            sb.append(this.LJIILIIL);
            CachalotALog.LJ("BaseSearchMobEvent", StringBuilderCache.release(sb));
        }
    }

    public final void LJJJJJ() {
        Long lLIZLLL;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            iSearchBusinessServiceLIZIZ.LJJJJL();
            lLIZLLL = C1162760gFr.LIZ.LIZLLL();
        } else {
            lLIZLLL = null;
        }
        LJJI("anti_result_click_press_duration", String.valueOf(lLIZLLL));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJJJJL() {
        Long lLIZ;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            iSearchBusinessServiceLIZIZ.LJJJJL();
            lLIZ = C1162760gFr.LIZ.LIZ();
        } else {
            lLIZ = null;
        }
        LJJI("anti_result_click_time_diff", String.valueOf(lLIZ));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJJJL() {
        Integer numLJI;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            iSearchBusinessServiceLIZIZ.LJJJJL();
            numLJI = C1162760gFr.LIZ.LJI();
        } else {
            numLJI = null;
        }
        LJJI("anti_result_click_viewport_x", String.valueOf(numLJI));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJJJLI() {
        Integer numLJII;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            iSearchBusinessServiceLIZIZ.LJJJJL();
            numLJII = C1162760gFr.LIZ.LJII();
        } else {
            numLJII = null;
        }
        LJJI("anti_result_click_viewport_y", String.valueOf(numLJII));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJJJLL() {
        Long lLJFF;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            iSearchBusinessServiceLIZIZ.LJJJJL();
            lLJFF = C1162760gFr.LIZ.LJFF();
        } else {
            lLJFF = null;
        }
        LJJI("anti_result_scroll_duration", String.valueOf(lLJFF));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSearchMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    public final void LJJJJI(String str) {
        LJJI("action_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJJJIZL(String str) {
        LJJI("anchor_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJJJZ(String str) {
        LJJI("clue_is_biz_account", String.valueOf(str));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJJJZI(String str) {
        LJJI("comment_panel_is_opened", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJJLIIL(long j) {
        LJJI("duration", String.valueOf(j));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJJLL(String str) {
        LJJI("enter_from_second", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJJLZIJ(String str) {
        LJJI("enter_method", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJJZ(String str) {
        LJJI("enter_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJL(String str) {
        LJJI("history_sug", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJLI(String str) {
        LJJI("is_search_button", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJLIIIIJ(String str) {
        LJJI("search_entrance_style", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJLIIIJ(String str) {
        LJJI("impr_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJLIIIJILLIZJL(String str) {
        LJJI("is_paidlive", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJLIIIJJI(String str) {
        LJJI("spu_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJLIIIJJIZ(String str) {
        LJJI("live_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJLIIIJL(String str) {
        LJJI("log_pb", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJLIIIJLJLI(Integer num) {
        LJJI("order", String.valueOf(num));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJLIIIJLLLLLLLZ(String str) {
        LJJI("poi_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJLIIJ(Integer num) {
        LJJI("rank", String.valueOf(num));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJLIL(String str) {
        LJJI("sale_style", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJLJ(String str) {
        LJJI("sale_text_content", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJLJLI(String str) {
        LJJI("sale_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJLL(String str) {
        LJJI("search_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJZ(String str) {
        LJJI("search_keyword", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJZZI(String str) {
        LJJI("search_page", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJJZZIII(String str) {
        LJJI("search_params", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJLI(String str) {
        LJJI("search_result_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public T LJLIIIL(String str) {
        LJJI("search_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
        return this;
    }

    public final void LJLIIL(String str) {
        LJJI("value", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJLIL(String str) {
        LJJI("ad_extra_data", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJLILLLLZI(String str) {
        LJJI("log_extra", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJLJI(String str) {
        LJJI("src_gid", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJLJJI(String str) {
        LJJI("last_scene", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJLJJL(String str) {
        LJJI("trending_words_from", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJLJJLL(String str) {
        LJJI("watch_paidlive_status", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJL(Map map) {
        if (map != null) {
            LJJI("search_params", GsonUtil.toJson(map));
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }
}
