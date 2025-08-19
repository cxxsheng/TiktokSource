package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.commercialize;

import X.C0Y11;
import X.C1074360dxH;
import X.C863750Xnm;
import X.C867050Xt6;
import X.C867170XtI;
import X.C867310XtW;
import X.C867320XtX;
import X.C867530Xts;
import X.C867540Xtt;
import X.C867670Xu6;
import X.C870250XyG;
import X.C886210Yiu;
import X.C901003Xh;
import X.InterfaceC862670Xm2;
import X.InterfaceC866220Xrl;
import X.InterfaceC866970Xsy;
import X.InterfaceC867510Xtq;
import X.InterfaceC868510XvS;
import X.InterfaceC872300Y3t;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.SearchAlbumParams;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchStaggerRecommendQuickExp;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.StaggerVideoBottomBlock;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.commercialize.SearchStaggerAdAlbumViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.recommend.StaggerRecommendWordsBlock;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.widget.StaggerVideoItemActionHelper;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.h;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public final class SearchStaggerAdAlbumViewHolder extends C867050Xt6 implements InterfaceC862670Xm2 {
    public static final C867310XtW x1 = new InterfaceC866970Xsy() { // from class: X.0XtW
        @Override // X.InterfaceC866970Xsy
        @JvmStatic
        public final RecyclerView.ViewHolder LIZ(View view, Fragment fragment, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, C1074360dxH c1074360dxH, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, String eventType) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            return new SearchStaggerAdAlbumViewHolder(view, fragment, searchRecomWordModel, c1074360dxH, interfaceC872300Y3t, c0y11, a0Var, eventType);
        }
    };
    public C867530Xts b1;
    public C867540Xtt g1;
    public InterfaceC868510XvS p1;
    public final C867670Xu6 u1;
    public final Lazy v1;

    @Override // X.C867050Xt6, X.C867130XtE, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final boolean p2() {
        return false;
    }

    @Override // X.InterfaceC862670Xm2
    public final String b() {
        this.u1.getClass();
        return "ad";
    }

    @Override // X.InterfaceC862670Xm2
    public final String getTokenType() {
        return this.u1.LJ();
    }

    @Override // X.C867050Xt6, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder, X.InterfaceC867500Xtp
    public final void h1() {
        K2("image");
    }

    @Override // X.C867050Xt6, X.C867130XtE, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final StaggerVideoBottomBlock o2() {
        return new C867170XtI(this.i);
    }

    @Override // X.C867050Xt6, X.C867130XtE
    public final void D2() {
        C867670Xu6 c867670Xu6 = this.u1;
        c867670Xu6.getClass();
        SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(c867670Xu6.LJJJIL());
        c867670Xu6.LIZIZ(searchResultShowMobEvent);
        SearchAdDataUtils.INSTANCE.appendAdParam(searchResultShowMobEvent, c867670Xu6.a);
        searchResultShowMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.AbsSearchStaggerViewHolder, X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        param.LJIL(AFLambdaS378S0000000_20.get$arr$(87));
        super.LJJII(param);
        C867670Xu6 c867670Xu6 = this.u1;
        c867670Xu6.getClass();
        c867670Xu6.c = param;
    }

    @Subscribe
    public final void logResultClick(C870250XyG event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.u1.LIZLLL(event.LIZ).post();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final void s2(ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        viewStub.setLayoutResource(R.layout.__res_0x7f0d3177);
        this.b1 = new C867530Xts(C863750Xnm.LIZ(viewStub));
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final void r2(ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        viewStub.setLayoutResource(R.layout.__res_0x7f0d30ab);
        C863750Xnm.LIZ(viewStub).setPadding((int) C901003Xh.LIZ(8.0f), (int) C901003Xh.LIZ(8.0f), (int) C901003Xh.LIZ(8.0f), 0);
    }

    public final void K2(String str) {
        SearchAlbumParams searchAlbumParams;
        SearchAlbumParams searchAlbumParams2;
        if (h.LIZ()) {
            if (CommonAdDataBaseUtils.LJJLIIIIJ(this.z)) {
                SearchAdDataUtils.INSTANCE.openAdUrl(getContext(), this.z, "", "");
            } else {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.z);
                if (awemeRawAdLIZIZ != null && (searchAlbumParams2 = awemeRawAdLIZIZ.searchAlbumParams) != null && searchAlbumParams2.getSearchAlbumDoubleColumnClickStyle() == 0) {
                    StaggerVideoItemActionHelper staggerVideoItemActionHelper = this.E;
                    if (staggerVideoItemActionHelper != null) {
                        staggerVideoItemActionHelper.LIZJ();
                    }
                } else {
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.z);
                    if (awemeRawAdLIZIZ2 != null && (searchAlbumParams = awemeRawAdLIZIZ2.searchAlbumParams) != null && searchAlbumParams.getSearchAlbumLandingStyle() == 0) {
                        SearchAdDataUtils.INSTANCE.openAdUrl(getContext(), this.z, str, "");
                    } else {
                        StaggerVideoItemActionHelper staggerVideoItemActionHelper2 = this.E;
                        if (staggerVideoItemActionHelper2 != null) {
                            staggerVideoItemActionHelper2.LJIIJ(this.L0, true);
                        }
                        SearchAdDataUtils.INSTANCE.logAd(this.z, "open_url_h5", str, false, 0L, null, true);
                    }
                }
            }
            SearchAdDataUtils.INSTANCE.logAd(this.z, "click", str, false, 0L, null, true);
            this.u1.LIZLLL("click_info").post();
        }
    }

    @Override // X.C867050Xt6, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final void j2(Aweme aweme, InterfaceC868510XvS interfaceC868510XvS, SearchResultParam searchResultParam, int i) {
        QLiveData<Boolean> qLiveData;
        super.j2(aweme, interfaceC868510XvS, searchResultParam, i);
        Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
        MultiColumnViewModel multiColumnViewModelLIZIZ = C886210Yiu.LIZIZ(getContext());
        if (multiColumnViewModelLIZIZ != null) {
            multiColumnViewModelLIZIZ.fl1();
        }
        this.p1 = interfaceC868510XvS;
        if (aweme != null) {
            this.u1.LIZ(aweme, LJJJIL(), i);
            InterfaceC867510Xtq interfaceC867510Xtq = (InterfaceC867510Xtq) this.v1.getValue();
            if (interfaceC867510Xtq != null) {
                interfaceC867510Xtq.LIZ(this.i, null, aweme, null, MixMultiColumnExperiment.LIZJ, new ALambdaS852S0100000_21(this, 483));
            }
            C867530Xts c867530Xts = this.b1;
            if (c867530Xts != null) {
                c867530Xts.LIZ(aweme);
            }
            C867540Xtt c867540Xtt = this.g1;
            if (c867540Xtt != null) {
                c867540Xtt.LIZ(aweme);
            }
        }
        StaggerVideoBottomBlock staggerVideoBottomBlock = this.D;
        if (staggerVideoBottomBlock != null) {
            staggerVideoBottomBlock.LJIIIIZZ.setMaxLines(1);
        }
        if (MixMultiColumnExperiment.LIZJ) {
            int iLIZ = (int) C901003Xh.LIZ(4.0f);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a_9_res_0x7f0a0cbd);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, iLIZ, 0, iLIZ);
            }
        }
        if (SearchStaggerRecommendQuickExp.LIZ()) {
            C867320XtX c867320XtX = this.P;
            if (c867320XtX != null && (qLiveData = c867320XtX.b) != null) {
                qLiveData.postValue(Boolean.TRUE);
                return;
            }
            return;
        }
        StaggerRecommendWordsBlock staggerRecommendWordsBlock = this.C;
        if (staggerRecommendWordsBlock == null) {
            return;
        }
        staggerRecommendWordsBlock.LJ(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchStaggerAdAlbumViewHolder(final View itemView, Fragment fragment, SearchRecomWordModel searchRecomWordModel, C1074360dxH c1074360dxH, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, String eventType) {
        super(itemView, fragment, searchRecomWordModel, c1074360dxH, interfaceC872300Y3t, c0y11, a0Var, eventType);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.u1 = new C867670Xu6(itemView);
        this.v1 = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS319S0000000_21.get$arr$(280));
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Xt1
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                EventBusWrapper.unregister(this.a);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                EventBusWrapper.register(this.a);
                SearchAdDataUtils.INSTANCE.logAd(this.a.z, "show", "", false, 0L, null, true);
            }
        });
        StaggerVideoBottomBlock staggerVideoBottomBlock = this.D;
        if (staggerVideoBottomBlock != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(staggerVideoBottomBlock.LJIIIIZZ, new ACListenerS40S0100000_2(this, 1869));
        }
        StaggerVideoBottomBlock staggerVideoBottomBlock2 = this.D;
        if (staggerVideoBottomBlock2 != null) {
            staggerVideoBottomBlock2.LJIJ = new ALambdaS905S0100000_21(this, 73);
        }
        StaggerVideoBottomBlock staggerVideoBottomBlock3 = this.D;
        if (staggerVideoBottomBlock3 != null) {
            staggerVideoBottomBlock3.LJFF = new InterfaceC866220Xrl() { // from class: X.0Xu0
                @Override // X.InterfaceC866220Xrl
                public final void LIZ(View view, Aweme aweme) {
                    InterfaceC867630Xu2 interfaceC867630Xu2;
                    InterfaceC867630Xu2 interfaceC867630Xu22;
                    Intrinsics.checkNotNullParameter(view, "view");
                    User author = null;
                    if (view.getId() == R.id.a8z) {
                        this.LIZ.u1.LIZLLL("click_photo").post();
                        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZ.z);
                        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isRealAuthor()) {
                            SearchStaggerAdAlbumViewHolder searchStaggerAdAlbumViewHolder = this.LIZ;
                            InterfaceC868510XvS interfaceC868510XvS = searchStaggerAdAlbumViewHolder.p1;
                            if ((interfaceC868510XvS instanceof InterfaceC867630Xu2) && (interfaceC867630Xu22 = (InterfaceC867630Xu2) interfaceC868510XvS) != null) {
                                View view2 = itemView;
                                Aweme aweme2 = searchStaggerAdAlbumViewHolder.z;
                                if (aweme2 != null) {
                                    author = aweme2.getAuthor();
                                }
                                C867640Xu3 c867640Xu3 = new C867640Xu3();
                                SearchStaggerAdAlbumViewHolder searchStaggerAdAlbumViewHolder2 = this.LIZ;
                                c867640Xu3.LIZ = UGCMonitor.TYPE_PHOTO;
                                c867640Xu3.LIZIZ = GsonUtil.toJson(searchStaggerAdAlbumViewHolder2.u1.LIZJ());
                                c867640Xu3.LIZJ = true;
                                interfaceC867630Xu22.LIZ(view2, aweme2, author, c867640Xu3);
                            }
                            if (CommonAdDataBaseUtils.LJJLIIIIJ(this.LIZ.z)) {
                                SearchAdDataUtils.INSTANCE.logAd(this.LIZ.z, "click", UGCMonitor.TYPE_PHOTO, false, 0L, null, true);
                                return;
                            } else {
                                SearchAdDataUtils.INSTANCE.logAd(this.LIZ.z, "otherclick", UGCMonitor.TYPE_PHOTO, false, 0L, null, true);
                                return;
                            }
                        }
                        SearchAdDataUtils searchAdDataUtils = SearchAdDataUtils.INSTANCE;
                        searchAdDataUtils.openAdUrl(this.LIZ.getContext(), aweme, UGCMonitor.TYPE_PHOTO, "");
                        searchAdDataUtils.logAd(this.LIZ.z, "click", UGCMonitor.TYPE_PHOTO, false, 0L, null, true);
                        return;
                    }
                    this.LIZ.u1.LIZLLL("click_name").post();
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.LIZ.z);
                    if (awemeRawAdLIZIZ2 != null && awemeRawAdLIZIZ2.isRealAuthor()) {
                        SearchStaggerAdAlbumViewHolder searchStaggerAdAlbumViewHolder3 = this.LIZ;
                        InterfaceC868510XvS interfaceC868510XvS2 = searchStaggerAdAlbumViewHolder3.p1;
                        if ((interfaceC868510XvS2 instanceof InterfaceC867630Xu2) && (interfaceC867630Xu2 = (InterfaceC867630Xu2) interfaceC868510XvS2) != null) {
                            View view3 = itemView;
                            Aweme aweme3 = searchStaggerAdAlbumViewHolder3.z;
                            if (aweme3 != null) {
                                author = aweme3.getAuthor();
                            }
                            C867650Xu4 c867650Xu4 = new C867650Xu4();
                            c867650Xu4.LIZ = "name";
                            interfaceC867630Xu2.LJ(view3, aweme3, author, c867650Xu4);
                        }
                        if (CommonAdDataBaseUtils.LJJLIIIIJ(this.LIZ.z)) {
                            SearchAdDataUtils.INSTANCE.logAd(this.LIZ.z, "click", "name", false, 0L, null, true);
                            return;
                        } else {
                            SearchAdDataUtils.INSTANCE.logAd(this.LIZ.z, "otherclick", "name", false, 0L, null, true);
                            return;
                        }
                    }
                    SearchAdDataUtils searchAdDataUtils2 = SearchAdDataUtils.INSTANCE;
                    searchAdDataUtils2.openAdUrl(this.LIZ.getContext(), aweme, "name", "");
                    searchAdDataUtils2.logAd(this.LIZ.z, "click", "name", false, 0L, null, true);
                }
            };
        }
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.c4d);
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d2ecd);
            C863750Xnm.LIZ(viewStub);
        }
        ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.w1b);
        if (viewStub2 != null) {
            viewStub2.setLayoutResource(R.layout.__res_0x7f0d3178);
            View viewLIZ = C863750Xnm.LIZ(viewStub2);
            this.g1 = new C867540Xtt(viewLIZ);
            viewLIZ.setVisibility(0);
        }
        C867530Xts c867530Xts = this.b1;
        if (c867530Xts != null) {
            c867530Xts.LJ = true;
            c867530Xts.LIZ.setVisibility(8);
        }
        StaggerVideoBottomBlock staggerVideoBottomBlock4 = this.D;
        if (staggerVideoBottomBlock4 != null) {
            staggerVideoBottomBlock4.LJIIIIZZ.setMaxLines(1);
        }
    }
}
