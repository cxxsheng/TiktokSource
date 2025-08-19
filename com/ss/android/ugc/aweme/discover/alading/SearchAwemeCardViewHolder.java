package com.ss.android.ugc.aweme.discover.alading;

import X.AbstractC873540Y8n;
import X.C0Y8Z;
import X.C0YER;
import X.C0YSV;
import X.C0YXW;
import X.C0Z5S;
import X.C1176270gbe;
import X.C1184410gom;
import X.C1EAQ;
import X.C21629419e5;
import X.C562600LvD;
import X.C862750XmA;
import X.C873440Y8d;
import X.C878160YQh;
import X.C885400Yhb;
import X.InterfaceC549410LZw;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdData;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.utils.SearchRouter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public class SearchAwemeCardViewHolder extends AbstractC873540Y8n implements InterfaceC549410LZw {
    public List<? extends Aweme> d;
    public SearchAdData e;
    public final C0Y8Z f;

    @Override // X.InterfaceC1220630hlC
    public void LJII() {
    }

    public String LJIILL() {
        return "";
    }

    public String LJIILLIIL() {
        return "";
    }

    public String LJIIZILJ() {
        return "stardom";
    }

    public boolean LJIJJ() {
        return this instanceof SearchAwemeCardForSpot;
    }

    public int getRank() {
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAwemeCardViewHolder(C885400Yhb viewHolder) {
        super(viewHolder);
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Context context = viewHolder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.f = new C0Y8Z(context, LJIJJ(), this);
        viewHolder.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Y8c
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                EventBusWrapper.register(this.a);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                EventBusWrapper.unregister(this.a);
            }
        });
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        if (ViewCompat.isAttachedToWindow(this.a.itemView)) {
            if (C873440Y8d.LIZ) {
                ActivityUtil activityUtilActivity = AhaUtil.Companion.activity();
                Context context = this.a.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Activity activityByContext = activityUtilActivity.getActivityByContext(context);
                if ((activityByContext == null || activityByContext.hashCode() != event.LJIJJ) && event.LJIJJ != -1) {
                    return;
                }
            }
            if (event.LIZ == 21) {
                C878160YQh.LIZ.LIZ(null);
                Object obj = event.LIZIZ;
                if (!(obj instanceof Aweme) || (aweme = (Aweme) obj) == null || TextUtils.equals(C0Y8Z.h, aweme.getAid())) {
                    return;
                }
                List<? extends Aweme> list = this.d;
                Intrinsics.checkNotNull(list);
                Iterator<? extends Aweme> it = list.iterator();
                int i = 0;
                while (it.hasNext()) {
                    if (TextUtils.equals(it.next().getAid(), aweme.getAid())) {
                        if (i != -1) {
                            RecyclerView.LayoutManager layoutManager = this.a.b.getLayoutManager();
                            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, 0);
                            return;
                        }
                        return;
                    }
                    i++;
                }
            }
        }
    }

    public SearchResultShowMobEvent LJIJI(Aweme aweme, Integer num) {
        String aid;
        View itemView = this.a.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(C1184410gom.LIZ(itemView));
        searchResultShowMobEventLIZJ.LJZ(LJIIZILJ());
        searchResultShowMobEventLIZJ.LJLLJ(LJIILL());
        searchResultShowMobEventLIZJ.LJLI(LJIILLIIL());
        String desc = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        searchResultShowMobEventLIZJ.LJLLILLLL(aid);
        searchResultShowMobEventLIZJ.LJLJL(num);
        if (aweme != null) {
            desc = aweme.getDesc();
        }
        searchResultShowMobEventLIZJ.LJLJLJ(desc);
        searchResultShowMobEventLIZJ.LJLLI(ProfileManager.VERSION);
        searchResultShowMobEventLIZJ.LJJLIIJ(Integer.valueOf(getRank()));
        return searchResultShowMobEventLIZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r4, com.ss.android.ugc.aweme.commercialize.model.SearchAdData r5, com.ss.android.ugc.aweme.search.mob.ItemMobParam r6) {
        /*
            r3 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "itemMobParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r2 = r3.d
            r1 = 0
            if (r2 == 0) goto L6f
            X.0Y8Z r0 = r3.f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r0.getClass()
            boolean r0 = X.C0Y8Z.LLLLJI(r2, r4)
            if (r0 != 0) goto L6f
            X.0Y8Z r0 = r3.f
            r3.LJIIJJI(r4, r0, r6, r1)
        L22:
            r3.d = r4
            r3.e = r5
            X.0Y8Z r2 = r3.f
            r2.getClass()
            java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r2.f
            boolean r0 = X.C0Y8Z.LLLLJI(r0, r4)
            r2.f = r4
            if (r0 == 0) goto L58
            r2.notifyDataSetChanged()
        L38:
            X.0Y8Z r1 = r3.f
            com.ss.android.ugc.aweme.commercialize.model.SearchAdData r0 = r3.e
            r1.g = r0
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r2 = r3.c
            kotlin.jvm.internal.ALambdaS905S0100000_21 r1 = new kotlin.jvm.internal.ALambdaS905S0100000_21
            r0 = 26
            r1.<init>(r3, r0)
            r2.getClass()
            r2.LJIL = r1
            java.lang.String r1 = r3.LJIILL()
            java.lang.String r0 = "listResultType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.LJJ = r1
            return
        L58:
            int r0 = r2.d
            if (r0 < 0) goto L38
            X.0Y8f r0 = new X.0Y8f
            r0.<init>(r1)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
            int r1 = r2.d
            android.view.View r0 = r2.e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r2.LLLLIL(r1, r0)
            goto L38
        L6f:
            X.0Y8Z r0 = r3.f
            r3.LJIIJ(r4, r0, r6)
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.alading.SearchAwemeCardViewHolder.LJIILJJIL(java.util.List, com.ss.android.ugc.aweme.commercialize.model.SearchAdData, com.ss.android.ugc.aweme.search.mob.ItemMobParam):void");
    }

    public SearchResultClickMobEvent LJIJ(Aweme aweme, Integer num, String aladdinButtonType) {
        String aid;
        Intrinsics.checkNotNullParameter(aladdinButtonType, "aladdinButtonType");
        View itemView = this.a.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(C1184410gom.LIZ(itemView));
        searchResultClickMobEventLIZIZ.LJZ(LJIIZILJ());
        searchResultClickMobEventLIZIZ.LJLLJ(LJIILL());
        searchResultClickMobEventLIZIZ.LJLI(LJIILLIIL());
        String desc = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        searchResultClickMobEventLIZIZ.LJLLILLLL(aid);
        searchResultClickMobEventLIZIZ.LJLJL(num);
        if (aweme != null) {
            desc = aweme.getDesc();
        }
        searchResultClickMobEventLIZIZ.LJLJLJ(desc);
        searchResultClickMobEventLIZIZ.LJLLI(ProfileManager.VERSION);
        searchResultClickMobEventLIZIZ.LJJLIIJ(Integer.valueOf(getRank()));
        searchResultClickMobEventLIZIZ.LJJI("aladdin_button_type", aladdinButtonType);
        return searchResultClickMobEventLIZIZ;
    }

    @Override // X.InterfaceC549410LZw
    public final void LIZ(int i, View view, Aweme aweme, List<? extends Aweme> awemeList) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        LJIJI(aweme, Integer.valueOf(i)).post();
    }

    public void LIZJ(int i, View view, Aweme aweme, List<? extends Aweme> awemeList) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        C0Z5S c0z5s = new C0Z5S();
        String str = null;
        c0z5s.LJJLIIIJ(null, awemeList);
        C562600LvD.LIZ = c0z5s;
        C1176270gbe.LIZLLL();
        Bundle bundle = new Bundle();
        bundle.putString("id", aweme.getAid());
        bundle.putInt("profile_enterprise_type", aweme.getEnterpriseType());
        bundle.putString("video_from", "from_no_request");
        bundle.putString("enter_from", "general_search");
        bundle.putInt("page_type", 9);
        C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
        Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
        SearchRouter searchRouter = SearchRouter.LIZ;
        Context context = this.a.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C0YXW c0yxwLIZIZ = SearchRouter.LIZIZ(searchRouter, context);
        c0yxwLIZIZ.LIZIZ(bundle);
        c0yxwLIZIZ.LIZLLL.withBundleAnimation(c1eaqLIZ.toBundle());
        c0yxwLIZIZ.LIZ();
        VideoPreLoadHelper.LIZ(aweme);
        C0YER.LIZ(view, aweme.getAuthorUid());
        LJIJ(aweme, Integer.valueOf(i), "click_video").post();
        if (this.e != null) {
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            Context context2 = this.a.itemView.getContext();
            SearchAdData searchAdData = this.e;
            if (searchAdData != null) {
                lValueOf = Long.valueOf(searchAdData.getCreativeId());
            } else {
                lValueOf = null;
            }
            String strValueOf = String.valueOf(lValueOf);
            SearchAdData searchAdData2 = this.e;
            if (searchAdData2 != null) {
                str = searchAdData2.logExtra;
            }
            iFeedRawAdLogServiceLJLLI.LJLJJL(context2, strValueOf, str, String.valueOf(i + 1));
        }
        C0YSV.LJFF(getRank(), 0L, view, aweme, "general_search", this.c.LJFF, LJIILLIIL(), aweme.getAid(), "", "", "", "", LJIILL());
        C878160YQh.LIZ.LIZ(this.c);
    }
}
