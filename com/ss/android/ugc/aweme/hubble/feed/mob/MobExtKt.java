package com.ss.android.ugc.aweme.hubble.feed.mob;

import X.AbstractC2204171B8i;
import X.C0ME3;
import X.C1170670gSc;
import X.C1218010hgy;
import X.C1224800hrv;
import X.C1230240i0h;
import X.C1BBI;
import X.C1BBY;
import X.C1BFL;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.ies.sight.SightBuilder;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.c2page.api.IC2CardService;
import com.ss.android.ugc.aweme.c2page.api.IC2HubbleAlienCardService;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.CardConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hubble.feed.utils.C2MiddlePageRounterKt;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MobExtKt {
    public static final SightBuilder LIZLLL(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        SightBuilder sightBuilder = new SightBuilder();
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        sightBuilder.sightActivityState(fragmentActivityRequireActivity, false, 0L);
        sightBuilder.canDetect(new C1BFL() { // from class: X.1BDJ
            @Override // X.C1BFL
            public final C1BE4 LIZ(View ancestor) {
                Intrinsics.checkNotNullParameter(ancestor, "ancestor");
                if (ancestor instanceof RecyclerView) {
                    return new C1BE4(true, false, 6);
                }
                if (ancestor instanceof CoordinatorLayout) {
                    return new C1BE4(true, false, 6);
                }
                if (ancestor instanceof FragmentTabHost) {
                    return new C1BE4(true, false, 4);
                }
                if (ancestor instanceof ViewPager) {
                    return new C1BE4(true, false, 6);
                }
                if (ancestor instanceof SmartRefreshLayout) {
                    return new C1BE4(true, false, 6);
                }
                return new C1BE4(false, false, 6);
            }
        });
        sightBuilder.delay(50L);
        sightBuilder.sightAppState(0L, true, false);
        return sightBuilder;
    }

    public static final HashMap<String, String> LIZIZ(C2CardContext cardContext) {
        String enterSearchFrom;
        String shareUrl;
        Integer numValueOf;
        String previousPage;
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        HashMap<String, String> map = new HashMap<>();
        FragmentActivity activity = cardContext.c.getFragment().getActivity();
        SearchEnterParam searchEnterParamLIZJ = C1230240i0h.LIZJ(activity);
        String str = "deeplink";
        if (searchEnterParamLIZJ == null || (enterSearchFrom = searchEnterParamLIZJ.getEnterSearchFrom()) == null) {
            enterSearchFrom = "deeplink";
        }
        SearchEnterParam searchEnterParamLIZJ2 = C1230240i0h.LIZJ(activity);
        if (searchEnterParamLIZJ2 != null && (previousPage = searchEnterParamLIZJ2.getPreviousPage()) != null) {
            str = previousPage;
        }
        String str2 = C1224800hrv.LIZLLL;
        Integer numValueOf2 = Integer.valueOf(cardContext.LIZ());
        String strLIZJ = C2MiddlePageRounterKt.LIZJ(cardContext.j);
        String strLIZLLL = C1230240i0h.LIZLLL(cardContext.l);
        Aweme aweme = cardContext.l;
        if (aweme == null || (shareUrl = aweme.getShareUrl()) == null) {
            shareUrl = "";
        }
        C1218010hgy c1218010hgy = new C1218010hgy("search_middle_page", "first", str2, numValueOf2, strLIZJ, strLIZLLL, shareUrl, str, new C1170670gSc(LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(105))).toString());
        Object objLIZIZ = C1230240i0h.LIZIZ(cardContext.l);
        map.put("search_params", GsonProtectorUtils.toJson(new Gson(), c1218010hgy));
        map.put("enter_from", enterSearchFrom);
        String strLIZLLL2 = c1218010hgy.LIZLLL();
        if (strLIZLLL2 == null) {
            strLIZLLL2 = "";
        }
        map.put("token_type", strLIZLLL2);
        map.put("search_dual_params", String.valueOf(objLIZIZ));
        Aweme aweme2 = cardContext.l;
        if (aweme2 != null) {
            numValueOf = Integer.valueOf(aweme2.getPullType());
        } else {
            numValueOf = null;
        }
        map.put("pull_type", String.valueOf(numValueOf));
        String strLIZIZ = c1218010hgy.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        map.put("previous_page", strLIZIZ);
        String strLIZJ2 = c1218010hgy.LIZJ();
        if (strLIZJ2 == null) {
            strLIZJ2 = "";
        }
        map.put("search_session_id", strLIZJ2);
        String strLIZ = c1218010hgy.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        map.put("process_id", strLIZ);
        return map;
    }

    public static final C1BBI LIZJ(AbstractC2204171B8i abstractC2204171B8i, C0ME3 ctx) {
        Intrinsics.checkNotNullParameter(abstractC2204171B8i, "<this>");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Aweme aweme = abstractC2204171B8i.getAweme();
        CardConfig cardConfigLJ = abstractC2204171B8i.getCardContext().LJ();
        String str = abstractC2204171B8i.getCardContext().j;
        long jLongValue = abstractC2204171B8i.getCardContext().i.invoke().longValue();
        int iLIZ = abstractC2204171B8i.getCardContext().LIZ();
        int iLJI = abstractC2204171B8i.getCardContext().LJI();
        IC2HubbleAlienCardService.LIZ.getClass();
        C1BBY c1bbyI4 = IC2HubbleAlienCardService.Companion.LIZIZ.getValue().I4(ctx);
        IC2CardService.LIZ.getClass();
        return new C1BBI(aweme, cardConfigLJ, str, jLongValue, iLIZ, iLJI, c1bbyI4, IC2CardService.Companion.LIZ().LIZLLL(abstractC2204171B8i.getCardContext(), abstractC2204171B8i.getPageContext()));
    }

    public static final String LJ(Aweme aweme, String type) {
        String aid;
        Intrinsics.checkNotNullParameter(type, "type");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (StringExtKt.isNotNullOrEmpty(aid)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aid);
            sb.append('_');
            sb.append(type);
            return StringBuilderCache.release(sb);
        }
        int iIdentityHashCode = System.identityHashCode(aweme);
        if (iIdentityHashCode == 0) {
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(iIdentityHashCode);
        sb2.append('_');
        sb2.append(type);
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.app.event.EventMapBuilder LIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r6, X.C1BBI r7) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hubble.feed.mob.MobExtKt.LIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, X.1BBI):com.ss.android.ugc.aweme.app.event.EventMapBuilder");
    }
}
