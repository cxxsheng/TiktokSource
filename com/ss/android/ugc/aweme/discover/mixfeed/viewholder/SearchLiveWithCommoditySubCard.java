package com.ss.android.ugc.aweme.discover.mixfeed.viewholder;

import X.AbstractC1023460cdB;
import X.C0Y11;
import X.C0YC1;
import X.C0YDB;
import X.C1972707hK;
import X.C562600LvD;
import X.C869560Xx9;
import X.C876050YIe;
import X.C878160YQh;
import X.C905010ZVo;
import X.InterfaceC872300Y3t;
import X.InterfaceC873680Y9b;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.DetailFeedService;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.live.SearchLiveCommodityBottomBar;
import com.ss.android.ugc.aweme.discover.utils.SearchReRankModelBuildUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.viewholder.SearchBaseLiveViewHolder;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class SearchLiveWithCommoditySubCard extends SearchBaseLiveViewHolder implements InterfaceC873680Y9b {
    public static final float u;
    public static final float v;
    public static final float w;
    public static final float x;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9452m;
    public final Lazy n;
    public final C0YC1 o;
    public final Lazy p;
    public final Lazy q;
    public final SearchLiveCommodityBottomBar r;
    public SearchMixFeed s;

    /* renamed from: t, reason: collision with root package name */
    public AbstractC1023460cdB<?, ?> f9453t;

    public void C2(boolean z) {
        throw null;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return this.itemView;
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        onDestroy();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        LJLJLLL(0L);
    }

    public final View A2() {
        Object value = this.n.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    static {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        u = UIUtils.dip2Px(applicationContext, 4.0f);
        v = UIUtils.dip2Px(applicationContext, 16.0f);
        x = UIUtils.dip2Px(applicationContext, 8.0f);
        w = UIUtils.dip2Px(applicationContext, 20.0f);
        UIUtils.dip2Px(applicationContext, 20.0f);
        UIUtils.dip2Px(applicationContext, 52.0f);
    }

    @Override // X.C0YAG, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v2) {
        String groupId;
        Long lValueOf;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Room roomLIZ;
        Intrinsics.checkNotNullParameter(v2, "v");
        super.onViewAttachedToWindow(v2);
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(itemMobParamLJJJIL);
        searchResultShowMobEvent.LJJLIIIJL(C1972707hK.LIZ.LJFF(itemMobParamLJJJIL.LJIILJJIL));
        searchResultShowMobEvent.LJJLIIIJ(itemMobParamLJJJIL.LJIILJJIL);
        searchResultShowMobEvent.LJJLL(itemMobParamLJJJIL.LJIIL);
        searchResultShowMobEvent.LJJZ(itemMobParamLJJJIL.LJFF);
        Aweme aweme = this.k;
        String creativeIdStr = null;
        if (aweme != null) {
            groupId = aweme.getGroupId();
        } else {
            groupId = null;
        }
        searchResultShowMobEvent.LJLLILLLL(groupId);
        Aweme aweme2 = this.k;
        if (aweme2 != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme2)) != null) {
            lValueOf = Long.valueOf(roomLIZ.getId());
        } else {
            lValueOf = null;
        }
        searchResultShowMobEvent.LJJLIIIJJIZ(String.valueOf(lValueOf));
        SearchMixFeed searchMixFeed = this.s;
        if (searchMixFeed == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            searchMixFeed = null;
        }
        searchResultShowMobEvent.LJJLIIJ(Integer.valueOf(searchMixFeed.parentRank));
        searchResultShowMobEvent.LJJIJIIJI("general_search");
        SearchLiveCommodityBottomBar searchLiveCommodityBottomBar = this.r;
        SearchMixFeed searchMixFeed2 = this.s;
        if (searchMixFeed2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            searchMixFeed2 = null;
        }
        searchLiveCommodityBottomBar.getClass();
        searchResultShowMobEvent.LJJI("search_label_name", SearchLiveCommodityBottomBar.LIZ(searchMixFeed2));
        Intrinsics.checkNotNull(searchResultShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
        searchResultShowMobEvent.LJJI("ec_card_status", ProfileManager.VERSION);
        searchResultShowMobEvent.appendExtraParams(itemMobParamLJJJIL.LJJJIL);
        SearchResultShowMobEvent searchResultShowMobEvent2 = searchResultShowMobEvent;
        Aweme aweme3 = this.k;
        if (aweme3 != null && aweme3.isAd()) {
            Aweme aweme4 = this.k;
            if (aweme4 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4)) != null && awemeRawAdLIZIZ.isSearchFirstLocalLiveAd()) {
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.k);
                Intrinsics.checkNotNull(searchResultShowMobEvent2);
                AdEventUtil adEventUtil = AdEventUtil.INSTANCE;
                Aweme aweme5 = this.k;
                if (aweme5 != null) {
                    awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme5);
                } else {
                    awemeRawAdLIZIZ2 = null;
                }
                C876050YIe.LIZIZ(awemeRawAdLIZIZ3, searchResultShowMobEvent2, adEventUtil.getAdEventTokenType(awemeRawAdLIZIZ2, "live_ing_ad_local"));
                searchResultShowMobEvent2.LJLLJ("aweme_live");
                searchResultShowMobEvent2.LJLLI("0");
                Aweme aweme6 = this.k;
                if (aweme6 != null) {
                    creativeIdStr = aweme6.getGroupId();
                }
                searchResultShowMobEvent2.LJLLILLLL(creativeIdStr);
            } else {
                AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(this.k);
                Intrinsics.checkNotNull(searchResultShowMobEvent2);
                C876050YIe.LIZIZ(awemeRawAdLIZIZ4, searchResultShowMobEvent2, "person_ad");
                searchResultShowMobEvent2.LJLLJ("live_ad");
                searchResultShowMobEvent2.LJLLI(ProfileManager.VERSION);
                AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(this.k);
                if (awemeRawAdLIZIZ5 != null) {
                    creativeIdStr = awemeRawAdLIZIZ5.getCreativeIdStr();
                }
                searchResultShowMobEvent2.LJLLILLLL(creativeIdStr);
            }
        } else {
            searchResultShowMobEvent2.LJLLJ("live");
        }
        searchResultShowMobEvent2.post();
    }

    public final void z2(SearchCommodityAwemeExtra searchCommodityAwemeExtra) {
        boolean z;
        String creativeIdStr;
        String logExtra;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        SearchData searchAdData;
        AwemeRawAd awemeRawAdLIZIZ2;
        HashSet<String> hashSet;
        int searchPosition;
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        C878160YQh.LIZ.LIZ(itemMobParamLJJJIL);
        Aweme aweme2 = this.k;
        MultiColumnViewModel multiColumnViewModel = (MultiColumnViewModel) this.q.getValue();
        AbstractC1023460cdB<?, ?> abstractC1023460cdB = this.f9453t;
        String aid = null;
        if (abstractC1023460cdB == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listModel");
            abstractC1023460cdB = null;
        }
        AbstractC1023460cdB<?, ?> abstractC1023460cdBLIZ = SearchReRankModelBuildUtils.LIZ(aweme2, null, multiColumnViewModel, abstractC1023460cdB);
        C562600LvD.LIZ = abstractC1023460cdBLIZ;
        boolean z2 = abstractC1023460cdBLIZ instanceof SearchInnerReRankModel;
        if (z2) {
            MultiColumnViewModel multiColumnViewModel2 = (MultiColumnViewModel) this.q.getValue();
            if (multiColumnViewModel2 != null) {
                hashSet = multiColumnViewModel2.d;
            } else {
                hashSet = null;
            }
            String strInvoke = itemMobParamLJJJIL.LJIL.invoke(this.k);
            if (strInvoke.length() == 0) {
                Aweme aweme3 = this.k;
                if (aweme3 != null) {
                    aid = aweme3.getAid();
                }
                strInvoke = String.valueOf(aid);
            }
            SearchInnerReRankModel searchInnerReRankModel = (SearchInnerReRankModel) abstractC1023460cdBLIZ;
            Aweme aweme4 = this.k;
            if (aweme4 != null) {
                searchPosition = aweme4.getSearchPosition();
            } else {
                searchPosition = -1;
            }
            searchInnerReRankModel.LJLIL(strInvoke, hashSet, searchPosition);
        }
        Bundle bundle = new Bundle();
        Aweme aweme5 = this.k;
        Intrinsics.checkNotNull(aweme5);
        bundle.putString("id", aweme5.getAid());
        bundle.putString("refer", "general_search");
        bundle.putString("video_from", "from_search_mix");
        bundle.putString("search_keyword", itemMobParamLJJJIL.LJFF);
        bundle.putString("live_enter_method", "live_cell");
        bundle.putInt("page_type", 9);
        Aweme aweme6 = this.k;
        Intrinsics.checkNotNull(aweme6);
        bundle.putInt("profile_enterprise_type", aweme6.getEnterpriseType());
        bundle.putString("search_type", itemMobParamLJJJIL.LIZLLL);
        C905010ZVo.LIZ(bundle, this.k);
        C0YDB.LIZ(bundle, w2().getLiveCore().getPaidLiveStatus());
        if (searchCommodityAwemeExtra != null) {
            bundle.putString("product_id", searchCommodityAwemeExtra.getProductId());
            bundle.putString("from_click_live_commodity", ProfileManager.VERSION);
        }
        SearchAdDataUtils.handleLiveAdParamsForCommoditySubCard(bundle, this.k);
        Aweme aweme7 = this.k;
        if (aweme7 != null && aweme7.isAd()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            JSONObject jSONObjectLJ = C876050YIe.LJ(itemMobParamLJJJIL, AwemeRawAdExtensions.LIZIZ(this.k));
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.k);
            if (awemeRawAdLIZIZ3 != null) {
                creativeIdStr = awemeRawAdLIZIZ3.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            JSONObject jSONObjectPut = jSONObjectLJ.put("list_item_id", creativeIdStr);
            try {
                jSONObjectPut.put("pipeline_version", ProfileManager.VERSION);
                jSONObjectPut.put("enter_from", itemMobParamLJJJIL.LJII);
                Result.m1866constructorimpl(jSONObjectPut.put("search_keyword", itemMobParamLJJJIL.LJFF));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.vie.sea125", "endet", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            Aweme aweme8 = this.k;
            if (aweme8 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme8)) != null && awemeRawAdLIZIZ2.isSearchFirstLocalLiveAd()) {
                jSONObjectPut.put("search_keyword", itemMobParamLJJJIL.LJFF);
            }
            bundle.putString("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut));
            Intrinsics.checkNotNull(jSONObjectPut);
            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(this.k);
            if (awemeRawAdLIZIZ4 != null) {
                logExtra = awemeRawAdLIZIZ4.getLogExtra();
            } else {
                logExtra = null;
            }
            bundle.putString("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C876050YIe.LJFF("live_cell", logExtra, jSONObjectPut)));
            bundle.putString("enter_from_merge", "ad_link_search");
            if (!z2 || ((aweme = this.k) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (searchAdData = awemeRawAdLIZIZ.getSearchAdData()) != null && searchAdData.getDisableSearchInnerRerank() == 1)) {
                bundle.putBoolean("search_inner_rerank", false);
            } else {
                bundle.putBoolean("search_inner_rerank", true);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                Result.m1866constructorimpl(jSONObject.put("search_result_id", "aweme_id"));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.d.mix.vie.sea125", "endet", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            bundle.putString("search_track_map", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } else {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("search_id", itemMobParamLJJJIL.LJIIL);
            jSONObject2.put("search_result_id", itemMobParamLJJJIL.LJIL.invoke(this.k));
            jSONObject2.put("list_item_id", itemMobParamLJJJIL.LJJIFFI.invoke(this.k));
            bundle.putString("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        }
        DetailFeedService detailFeedServiceLIZ = DetailFeedServiceImpl.LIZ();
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Object value = this.f9452m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        detailFeedServiceLIZ.launchActivityUseScaleAnimForLive((Activity) context, bundle, (View) value);
    }

    public final void D2(int i, int i2, View view) {
        float f;
        Intrinsics.checkNotNullParameter(view, "view");
        int[] iArr = new int[2];
        if (i == 0) {
            f = 1.3333334f;
        } else {
            f = (i2 * 1.0f) / i;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            int i3 = SearchUiQualityUpgradeHelper.LIZ;
            int iLIZIZ = (int) (SearchUiQualityUpgradeHelper.LIZIZ(UIUtils.getScreenWidth(getContext())) - (v * 2));
            iArr[0] = iLIZIZ;
            if (i > i2) {
                float f2 = iLIZIZ;
                iArr[1] = Math.max((int) (f * f2), (int) (f2 * 0.5625f));
            } else {
                float f3 = iLIZIZ;
                iArr[1] = Math.min((int) (f * f3), (int) (f3 * 1.3333334f));
            }
            layoutParams.width = iArr[0];
            layoutParams.height = iArr[1];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x027e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void x2(com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed r16, com.ss.android.ugc.aweme.search.mob.ItemMobParam r17, X.AbstractC1023460cdB<?, ?> r18) {
        /*
            Method dump skipped, instructions count: 693
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchLiveWithCommoditySubCard.x2(com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed, com.ss.android.ugc.aweme.search.mob.ItemMobParam, X.0cdB):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLiveWithCommoditySubCard(View itemView, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var) {
        super(itemView, interfaceC872300Y3t, c0y11, a0Var);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 402));
        this.f9452m = lazy;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 401));
        this.o = new C0YC1(itemView);
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 411));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 410));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.eje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.r = new SearchLiveCommodityBottomBar((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, itemView);
        View liveContainer = A2();
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        View liveVideo = (View) value;
        int i = (int) u;
        Intrinsics.checkNotNullParameter(liveContainer, "liveContainer");
        Intrinsics.checkNotNullParameter(liveVideo, "liveVideo");
        C869560Xx9 c869560Xx9 = new C869560Xx9(i);
        liveVideo.setOutlineProvider(c869560Xx9);
        liveVideo.setClipToOutline(true);
        liveContainer.setOutlineProvider(c869560Xx9);
        liveContainer.setClipToOutline(true);
    }
}
