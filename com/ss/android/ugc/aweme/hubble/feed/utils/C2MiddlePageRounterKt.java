package com.ss.android.ugc.aweme.hubble.feed.utils;

import X.C1170670gSc;
import X.C1217990hgw;
import X.C1218000hgx;
import X.C1218010hgy;
import X.C1224800hrv;
import X.C1230210i0e;
import X.C1230240i0h;
import X.C1B0H;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class C2MiddlePageRounterKt {
    public static final String LIZJ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "static_photo")) {
            return "aweme_image";
        }
        if (Intrinsics.areEqual(type, "static_video") || !Intrinsics.areEqual(type, "static_live")) {
            return "aweme_video";
        }
        return "aweme_live";
    }

    public static final String LIZ(C2CardContext context) {
        String aid;
        Intrinsics.checkNotNullParameter(context, "context");
        Map<String, Integer> map = C1230210i0e.a;
        Aweme aweme = context.l;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        int iIntValue = ((Number) ((LinkedHashMap) map).getOrDefault(aid, 0)).intValue();
        if (iIntValue <= 1) {
            iIntValue = C1224800hrv.LJI;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1224800hrv.LIZLLL);
        sb.append('_');
        sb.append(iIntValue);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("pb_");
        sb2.append(strRelease);
        sb2.append('_');
        sb2.append(context.LJFF());
        return StringBuilderCache.release(sb2);
    }

    public static final C1B0H LIZIZ(C2CardContext context) {
        String aid;
        String previousPage;
        String shareUrl;
        String aid2;
        String extra;
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = LIZ(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://aweme/detail/");
        Aweme aweme = context.l;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
        c1b0h.LIZIZ("react_session_id", strLIZ);
        c1b0h.LIZIZ("page_type", "search_middle_page");
        c1b0h.LIZIZ("refer", "search_middle_page");
        c1b0h.LIZIZ("video_from", "from_feeds_operate_optimized");
        SearchEnterParam searchEnterParamLIZJ = C1230240i0h.LIZJ(context.c.getFragment().getActivity());
        if (searchEnterParamLIZJ == null || (previousPage = searchEnterParamLIZJ.getPreviousPage()) == null) {
            previousPage = "deeplink";
        }
        String str = C1224800hrv.LIZLLL;
        Integer numValueOf = Integer.valueOf(context.LIZ());
        String strLIZJ = LIZJ(context.j);
        String strLIZLLL = C1230240i0h.LIZLLL(context.l);
        Aweme aweme2 = context.l;
        String str2 = "";
        if (aweme2 == null || (shareUrl = aweme2.getShareUrl()) == null) {
            shareUrl = "";
        }
        C1218000hgx c1218000hgx = new C1218000hgx(new C1218010hgy("search_middle_page", "first", str, numValueOf, strLIZJ, strLIZLLL, shareUrl, previousPage, new C1170670gSc(LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(407))).toString()));
        Aweme aweme3 = context.l;
        if (aweme3 == null || (aid2 = aweme3.getAid()) == null) {
            aid2 = "";
        }
        Aweme aweme4 = context.l;
        if (aweme4 != null && (extra = aweme4.getExtra()) != null) {
            str2 = extra;
        }
        c1b0h.LIZIZ("feed_param_extra", GsonProtectorUtils.toJson(new Gson(), new C1217990hgw(strLIZ, aid2, 0, "search_middle_page", str2, c1218000hgx)));
        c1b0h.LIZIZ("feed_param_log_extra", GsonProtectorUtils.toJson(new Gson(), c1218000hgx));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("reactId: ");
        sb2.append(strLIZ);
        C1230240i0h.LJ(StringBuilderCache.release(sb2));
        Intrinsics.checkNotNull(c1b0h);
        return c1b0h;
    }
}
