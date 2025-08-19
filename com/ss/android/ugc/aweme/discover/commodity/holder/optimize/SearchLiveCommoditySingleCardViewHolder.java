package com.ss.android.ugc.aweme.discover.commodity.holder.optimize;

import X.C0Y11;
import X.C0YC1;
import X.C0YFR;
import X.C0YJL;
import X.C0YK6;
import X.C0YMG;
import X.C0YN2;
import X.C0YNF;
import X.C10838045p;
import X.C2226908hE;
import X.C2227308hI;
import X.C834990WiU;
import X.C860380XiL;
import X.C876470YJu;
import X.C877210YMq;
import X.C878160YQh;
import X.C938603ev;
import X.InterfaceC872300Y3t;
import X.InterfaceC872890Y6a;
import X.InterfaceC877010YLw;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.GlobalContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.mob.ISearchCommodityMobHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCore;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveView;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.Coupon;
import com.ss.android.ugc.aweme.discover.model.Position;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchCommodityTagInfo;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchTextShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.viewholder.SearchBaseLiveViewHolder;
import com.ss.android.ugc.aweme.widget.SearchCouponContainer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchLiveCommoditySingleCardViewHolder extends SearchBaseLiveViewHolder implements InterfaceC872890Y6a, InterfaceC877010YLw {
    public static final /* synthetic */ int u = 0;

    /* renamed from: m, reason: collision with root package name */
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> f9383m;
    public final SmartCircleImageView n;
    public final DmtTextView o;
    public final ViewGroup p;
    public final C0YC1 q;
    public final C0YJL r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9384t;

    @Override // X.InterfaceC877010YLw
    public final void LLIILII(SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
    }

    @Override // X.InterfaceC877010YLw
    public final View getItemView() {
        return null;
    }

    @Override // X.InterfaceC877010YLw
    public final void LJJIL() {
        this.r.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        String enterFrom = C0YNF.LIZLLL(getContext());
        param.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        param.LJII = enterFrom;
        param.LJIIIIZZ = "live_cell";
        param.LJIL(AFLambdaS362S0000000_9.get$arr$(92));
        super.LJJII(param);
        C0YJL c0yjl = this.r;
        c0yjl.getClass();
        c0yjl.c = param;
    }

    public final void x2(SearchAggregateCommodity searchAggregateCommodity, boolean z) {
        C878160YQh c878160YQhLIZ;
        searchAggregateCommodity.setButtonType("click_optimize_live");
        ISearchCommodityMobHelper.DefaultImpls.mobClick$default(this.r, "click_info", null, null, 6, null);
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null && (c878160YQhLIZ = iSearchBusinessServiceLIZIZ.LIZ()) != null) {
            c878160YQhLIZ.LIZ(LJJJIL());
        }
        Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2 = this.f9383m;
        if (function2 != null) {
            searchAggregateCommodity.setShouldShowSkuPanel(z);
            function2.invoke(searchAggregateCommodity, this);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0YJv] */
    @Override // X.InterfaceC877010YLw
    public final void LJLZ(String str, int i, SearchAggregateCommodity searchAggregateCommodity) {
        Room roomLIZ;
        SearchLiveCore liveCore;
        String name;
        List<Position> nameHighlightPositions;
        SpannableString spannableString;
        ProductRecommendInfo singleCardRecommendInfo;
        boolean z;
        RelativeLayout.LayoutParams layoutParams;
        int id;
        String image;
        List<Coupon> singleCardRights;
        User author;
        RelativeLayout.LayoutParams layoutParams2;
        ProductRecommendInfo singleCardRecommendInfo2;
        List<SearchCommodityTagInfo> singleCardTagInfos;
        SearchLiveCore liveCore2;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        String str2 = "ec_result";
        ((CommodityContentRecommendListener) this.s.getValue()).LJIIL(searchAggregateCommodity, null);
        Aweme aweme = searchAggregateCommodity.getAweme();
        if (aweme != null) {
            u2(aweme);
        }
        Aweme aweme2 = searchAggregateCommodity.getAweme();
        if (aweme2 != null) {
            roomLIZ = AwemeUtilsKt.LIZ(aweme2);
        } else {
            roomLIZ = null;
        }
        SearchLiveView searchLiveViewW2 = w2();
        int screenWidth = UIUtils.getScreenWidth(GlobalContext.getContext());
        if (C860380XiL.LIZ()) {
            screenWidth = C860380XiL.LIZJ();
        }
        float fLIZ = C0YFR.LIZ(roomLIZ);
        if (fLIZ < 1.0f) {
            if (searchLiveViewW2 != null && (liveCore2 = searchLiveViewW2.getLiveCore()) != null) {
                liveCore2.setFitType(1);
            }
        } else if (searchLiveViewW2 != null && (liveCore = searchLiveViewW2.getLiveCore()) != null) {
            liveCore.setFitType(0);
        }
        float fDip2Px = screenWidth - UIUtils.dip2Px(GlobalContext.getContext(), 32.0f);
        float f = fLIZ * fDip2Px;
        if (searchLiveViewW2 != null) {
            ViewGroup.LayoutParams layoutParams3 = searchLiveViewW2.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.height = (int) f;
                layoutParams3.width = (int) fDip2Px;
            } else {
                layoutParams3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchLiveViewW2, layoutParams3);
        }
        final C876470YJu c876470YJu = (C876470YJu) this.f9384t.getValue();
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        c876470YJu.getClass();
        c876470YJu.LJIIIIZZ = itemMobParamLJJJIL;
        Commodity commodity = searchAggregateCommodity.getCommodity();
        if (commodity != null) {
            name = commodity.getName();
        } else {
            name = null;
        }
        Commodity commodity2 = searchAggregateCommodity.getCommodity();
        if (commodity2 != null) {
            nameHighlightPositions = commodity2.getNameHighlightPositions();
        } else {
            nameHighlightPositions = null;
        }
        ?? r6 = new Object() { // from class: X.0YJv
            public final List<Object> LIZ(String text, Position charIndexRang, Position codePointIndexRange) {
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(charIndexRang, "charIndexRang");
                Intrinsics.checkNotNullParameter(codePointIndexRange, "codePointIndexRange");
                ItemMobParam itemMobParam = c876470YJu.LJIIIIZZ;
                if (itemMobParam != null) {
                    SearchTextShowMobEvent searchTextShowMobEvent = new SearchTextShowMobEvent();
                    searchTextShowMobEvent.LJJLL(itemMobParam.LJIIL);
                    searchTextShowMobEvent.LJJZ(itemMobParam.LJFF);
                    searchTextShowMobEvent.LJJIJIIJI(itemMobParam.LJII);
                    searchTextShowMobEvent.LJLI(itemMobParam.LJIL.invoke(null));
                    searchTextShowMobEvent.LJJI("token_type", "ec_scroll");
                    searchTextShowMobEvent.LJJI("begin_index", String.valueOf(codePointIndexRange.getBegin()));
                    searchTextShowMobEvent.LJJI("end_index", String.valueOf(codePointIndexRange.getEnd()));
                    searchTextShowMobEvent.LJJI("text_type", "product_title");
                    searchTextShowMobEvent.post();
                }
                return CollectionsKt__CollectionsJVMKt.listOf(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c876470YJu.LIZ.getContext(), R.color.__res_0x7f060156)));
            }
        };
        if (name == null) {
            spannableString = null;
        } else {
            spannableString = new SpannableString(name);
            if (nameHighlightPositions != null) {
                for (Position position : nameHighlightPositions) {
                    String string = spannableString.toString();
                    try {
                        int iOffsetByCodePoints = string.offsetByCodePoints(0, position.getBegin());
                        int iOffsetByCodePoints2 = string.offsetByCodePoints(0, position.getEnd());
                        Position position2 = new Position();
                        position2.setBegin(iOffsetByCodePoints);
                        position2.setEnd(iOffsetByCodePoints2);
                        List<Object> listLIZ = r6.LIZ(string, position2, position);
                        if (listLIZ != null) {
                            Iterator<T> it = listLIZ.iterator();
                            while (it.hasNext()) {
                                spannableString.setSpan(it.next(), iOffsetByCodePoints, iOffsetByCodePoints2, 33);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.h.hig4", "hig1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
        c876470YJu.LIZIZ.setText(spannableString);
        Commodity commodity3 = searchAggregateCommodity.getCommodity();
        if (commodity3 != null && (singleCardTagInfos = commodity3.getSingleCardTagInfos()) != null && !singleCardTagInfos.isEmpty()) {
            float fLIZ2 = 0 - C938603ev.LIZ(24);
            if (fLIZ2 <= 0.0f) {
                fLIZ2 = C0YN2.LJI(c876470YJu.LIZIZ).LIZ;
            }
            ArrayList arrayList = new ArrayList();
            for (SearchCommodityTagInfo searchCommodityTagInfo : singleCardTagInfos) {
                UrlModel urlModel = new UrlModel();
                urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(searchCommodityTagInfo.getIcon()));
                arrayList.add(urlModel);
            }
            C834990WiU.LIZ(arrayList, spannableString, fLIZ2, c876470YJu.LIZIZ);
        }
        C0YMG c0ymg = c876470YJu.LJII;
        Commodity commodity4 = searchAggregateCommodity.getCommodity();
        if (commodity4 != null) {
            singleCardRecommendInfo = commodity4.getSingleCardRecommendInfo();
        } else {
            singleCardRecommendInfo = null;
        }
        c0ymg.LIZ(singleCardRecommendInfo, itemMobParamLJJJIL, 2);
        C0YMG c0ymg2 = c876470YJu.LJII;
        Commodity commodity5 = searchAggregateCommodity.getCommodity();
        if (commodity5 != null && (singleCardRecommendInfo2 = commodity5.getSingleCardRecommendInfo()) != null) {
            Iterator it2 = ((ArrayList) c0ymg2.LIZJ).iterator();
            while (it2.hasNext()) {
                if (((C0YK6) it2.next()).LIZ(singleCardRecommendInfo2)) {
                    z = true;
                    break;
                }
            }
        } else {
            c0ymg2.getClass();
        }
        z = false;
        if (z) {
            c876470YJu.LIZIZ.setMaxLines(1);
            ViewGroup.LayoutParams layoutParams4 = c876470YJu.LJ.getLayoutParams();
            if ((layoutParams4 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams4) != null) {
                layoutParams2.removeRule(8);
                layoutParams2.addRule(3, c876470YJu.LJII.LIZ.getId());
            }
        } else {
            c876470YJu.LIZIZ.setMaxLines(2);
            ViewGroup.LayoutParams layoutParams5 = c876470YJu.LJ.getLayoutParams();
            if ((layoutParams5 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams5) != null) {
                layoutParams.removeRule(3);
                SmartImageView smartImageView = c876470YJu.LIZJ;
                if (smartImageView != null) {
                    id = smartImageView.getId();
                } else {
                    id = 0;
                }
                layoutParams.addRule(8, id);
            }
        }
        Commodity commodity6 = searchAggregateCommodity.getCommodity();
        if (commodity6 != null) {
            image = commodity6.getImage();
        } else {
            image = null;
        }
        if (c876470YJu.LIZJ != null && image != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(image, CollectionsKt__CollectionsJVMKt.listOf(image)));
            lightenImageRequestBuilderLoad.resize(c876470YJu.LIZJ.getWidth(), c876470YJu.LIZJ.getHeight());
            lightenImageRequestBuilderLoad.into(c876470YJu.LIZJ);
            lightenImageRequestBuilderLoad.display();
        }
        SmartImageView smartImageView2 = c876470YJu.LIZJ;
        if (smartImageView2 != null) {
            smartImageView2.setVisibility(0);
        }
        c876470YJu.LJFF.LIZ(searchAggregateCommodity, itemMobParamLJJJIL);
        SearchCouponContainer searchCouponContainer = c876470YJu.LIZLLL;
        Commodity commodity7 = searchAggregateCommodity.getCommodity();
        if (commodity7 != null) {
            singleCardRights = commodity7.getSingleCardRights();
        } else {
            singleCardRights = null;
        }
        searchCouponContainer.setCoupons(singleCardRights);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS16S0200000_2(this, searchAggregateCommodity, 416));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(w2().getLiveCore(), new ACListenerS16S0200000_2(this, searchAggregateCommodity, 417));
        Aweme aweme3 = searchAggregateCommodity.getAweme();
        if (aweme3 != null) {
            this.q.LIZ(aweme3);
        }
        Aweme aweme4 = searchAggregateCommodity.getAweme();
        if (aweme4 != null && (author = aweme4.getAuthor()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(author.getAvatarThumb()));
            lightenImageRequestBuilderLoad2.callerId("SearchLiveCommoditySing");
            lightenImageRequestBuilderLoad2.into(this.n);
            lightenImageRequestBuilderLoad2.display();
            this.o.setText(author.getNickname());
        }
        C0YJL c0yjl = this.r;
        if (!Intrinsics.areEqual(searchAggregateCommodity.getLevel(), "nature_result")) {
            str2 = "ec_recommend";
        }
        c0yjl.LLJJJ(searchAggregateCommodity, i, str2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLiveCommoditySingleCardViewHolder(View itemView, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, Function2 function2) {
        super(itemView, interfaceC872300Y3t, c0y11, a0Var);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f9383m = function2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.user_avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.n = (SmartCircleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.user_name);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.o = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.p = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.q = new C0YC1(itemView);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.r = new C0YJL(context);
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 248));
        this.f9384t = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(itemView, this, 30));
        itemView.setOutlineProvider(new C10838045p((int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 4.0f)));
        itemView.setClipToOutline(true);
    }
}
