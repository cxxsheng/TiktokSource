package com.ss.android.ugc.aweme.search.mob;

import X.C0ZDV;
import X.C1162760gFr;
import X.C1171120gTL;
import X.C1IUN;
import X.C877210YMq;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class SearchMobEvent extends BaseSearchMobEvent<SearchMobEvent> {
    public static final /* synthetic */ int LJJIFFI = 0;

    static {
        new C1171120gTL();
    }

    public final FirstSearchMobEvent LJLLI() {
        LJIJ();
        FirstSearchMobEvent firstSearchMobEvent = new FirstSearchMobEvent();
        firstSearchMobEvent.appendExtraParams(this.LJIILIIL);
        return firstSearchMobEvent;
    }

    public final void LJLJLJ() {
        Long lValueOf;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            iSearchBusinessServiceLIZIZ.LJJJJL();
            lValueOf = Long.valueOf(C1162760gFr.LIZ.LJ());
        } else {
            lValueOf = null;
        }
        LJJI("anti_queryinput_time", String.valueOf(lValueOf));
    }

    public final void LJLJLLL() {
        String strValueOf;
        SearchEnterParam searchEnterParamLLIIIILZ = C1IUN.LIZJ.LLIIIILZ();
        if (searchEnterParamLLIIIILZ != null) {
            LJJLIIIJJI(searchEnterParamLLIIIILZ.getSpuId());
            LJJJLL(searchEnterParamLLIIIILZ.getEnterFromSecond());
            LJJLIIIIJ(searchEnterParamLLIIIILZ.getHomepageMallSearchStyle());
            if (searchEnterParamLLIIIILZ.getHomepageMallSearchButton() == null) {
                strValueOf = null;
            } else {
                strValueOf = String.valueOf(searchEnterParamLLIIIILZ.getHomepageMallSearchButton());
            }
            LJJLI(strValueOf);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMobEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final void LJLLILLLL(String searchModel) {
        Intrinsics.checkNotNullParameter(searchModel, "searchModel");
        LJJI("search_model", searchModel);
    }

    public final void LJLLJ(boolean z) {
        LJJI("is_from_phone_num", String.valueOf(z ? 1 : 0));
    }

    public final void LJLL(C0ZDV c0zdv) {
        JSONObject lynxExtra;
        SearchResultParam searchResultParam = c0zdv.LJJI;
        if (searchResultParam != null && (lynxExtra = searchResultParam.getLynxExtra()) != null) {
            String strOptString = lynxExtra.optString("enter_from_second", "");
            if (StringUtilsKt.isNonNullOrEmpty(strOptString)) {
                LJJJLL(strOptString);
            }
        }
    }

    public final void LJLJL(String str) {
        if (str != null && str.length() != 0) {
            try {
                LJIL((Map) JsonParseUtils.LIZJ(str, Map.class), false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mob.sea374", "atra5p", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
