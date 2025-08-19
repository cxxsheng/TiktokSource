package com.ss.android.ugc.aweme.discover.commodity.holder.optimize;

import X.C0X68;
import X.C0Y11;
import X.C0Y3F;
import X.C0Y9R;
import X.C0YJL;
import X.C0YJS;
import X.C0YNF;
import X.C0YT3;
import X.C1182090gl2;
import X.C1222910hos;
import X.C873350Y7u;
import X.C875440YFv;
import X.C882280YcZ;
import X.C896760Yzv;
import X.C901840ZJj;
import X.InterfaceC871950Y2k;
import X.InterfaceC872040Y2t;
import X.InterfaceC872300Y3t;
import X.InterfaceC872480Y4l;
import X.InterfaceC877010YLw;
import X.InterfaceC879880YWx;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.alading.video.SearchVideoItemDelegate;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchLiveCommodityViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.LabelAnimation;
import com.ss.android.ugc.aweme.discover.model.LabelBusinessInfo;
import com.ss.android.ugc.aweme.discover.model.MainPictureRegion;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchShopWindowControlInfo;
import com.ss.android.ugc.aweme.discover.model.TagLabel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.api.IPitayaCommodityCard;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS434S0000000_21;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class BaseSearchLiveCommodityViewHolder extends BaseSearchCommodityLiveViewHolder implements InterfaceC877010YLw, InterfaceC879880YWx, InterfaceC872480Y4l, IPitayaCommodityCard {
    public final ViewGroup A;
    public final DuxTextView B;
    public final C0YJL C;
    public SearchResultParam D;
    public List<String> E;
    public final Lazy F;
    public boolean G;
    public final C901840ZJj H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public long f9375J;
    public final C896760Yzv K;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> n;
    public final InterfaceC872300Y3t o;
    public final C0Y11 p;
    public final String q;
    public final SearchVideoItemDelegate r;
    public final SearchVideoDataProvider s;

    /* renamed from: t, reason: collision with root package name */
    public final C873350Y7u f9376t;
    public InterfaceC871950Y2k u;
    public SearchAggregateCommodity v;
    public final Lazy w;
    public final SmartImageView x;
    public Pair<Integer, Integer> y;
    public final TextView z;

    public BaseSearchLiveCommodityViewHolder() {
        throw null;
    }

    public String F2() {
        return null;
    }

    public String H2() {
        return null;
    }

    @Override // X.InterfaceC879880YWx
    public final boolean x1(SearchAggregateCommodity searchAggregateCommodity) {
        return false;
    }

    public C0YJL D2() {
        return this.C;
    }

    @Override // X.InterfaceC872480Y4l
    public final InterfaceC871950Y2k LJJJJL() {
        return this.u;
    }

    @Override // X.InterfaceC872480Y4l
    public final C873350Y7u e() {
        return this.f9376t;
    }

    @Override // X.InterfaceC872480Y4l
    public final SearchVideoDataProvider getDataProvider() {
        return this.s;
    }

    @Override // X.InterfaceC877010YLw
    public final View getItemView() {
        return this.itemView;
    }

    public final SearchVideoView C2() {
        Object value = this.I.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SearchVideoView) value;
    }

    public final void L2() {
        for (View view : (List) this.F.getValue()) {
            if (!Intrinsics.areEqual(view.getTag(), "find_similar_label")) {
                view.setVisibility(0);
            }
        }
    }

    @Override // X.C0YAG, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public final ScrollStateObserver m2() {
        String outPlayType;
        SearchShopWindowControlInfo controlInfo;
        SearchAggregateCommodity searchAggregateCommodity = this.v;
        if (searchAggregateCommodity != null && searchAggregateCommodity.getAweme() != null) {
            SearchAggregateCommodity searchAggregateCommodity2 = this.v;
            if (searchAggregateCommodity2 != null && (controlInfo = searchAggregateCommodity2.getControlInfo()) != null) {
                outPlayType = controlInfo.getOutPlayType();
            } else {
                outPlayType = null;
            }
            if (Intrinsics.areEqual(outPlayType, "replay")) {
                return null;
            }
        }
        return this.h;
    }

    public final void G2() {
        Commodity commodity;
        MainPictureRegion mainPictureRegion;
        List<TagLabel> mainPictureLabels;
        LabelBusinessInfo labelBusinessInfo;
        SearchAggregateCommodity searchAggregateCommodity = this.v;
        if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null && (mainPictureRegion = commodity.getMainPictureRegion()) != null && (mainPictureLabels = mainPictureRegion.getMainPictureLabels()) != null) {
            int i = 0;
            for (View view : (List) this.F.getValue()) {
                int i2 = i + 1;
                if (i < mainPictureLabels.size() && (labelBusinessInfo = mainPictureLabels.get(i).getLabelBusinessInfo()) != null && labelBusinessInfo.getNotDisplayedDuringPlay()) {
                    view.setVisibility(8);
                }
                i = i2;
            }
        }
    }

    public final void I2() {
        C901840ZJj c901840ZJj;
        Map<String, ? extends Object> mapLIZ;
        String gid;
        Commodity commodity;
        SearchAggregateCommodity searchAggregateCommodity = this.v;
        if (searchAggregateCommodity != null && (c901840ZJj = this.H) != null) {
            Long lValueOf = Long.valueOf(searchAggregateCommodity.getDocId());
            SearchAggregateCommodity searchAggregateCommodity2 = this.v;
            Integer numValueOf = null;
            if (searchAggregateCommodity2 != null) {
                mapLIZ = C882280YcZ.LIZ(searchAggregateCommodity2);
            } else {
                mapLIZ = null;
            }
            int position = getPosition();
            String str = D2().LJJJIL().LJJJJJ;
            SearchAggregateCommodity searchAggregateCommodity3 = this.v;
            if (searchAggregateCommodity3 != null) {
                numValueOf = Integer.valueOf(searchAggregateCommodity3.getDocType());
            }
            SearchAggregateCommodity searchAggregateCommodity4 = this.v;
            if (searchAggregateCommodity4 == null || (commodity = searchAggregateCommodity4.getCommodity()) == null || (gid = commodity.getGid()) == null) {
                gid = "";
            }
            c901840ZJj.fl1(lValueOf, mapLIZ, position, str, "click_commodity", "click_optimize_live", numValueOf, gid, null);
        }
    }

    @Override // X.InterfaceC877010YLw
    public final void LJJIL() {
        C0YJL c0yjlD2 = D2();
        C901840ZJj c901840ZJj = this.H;
        Integer numValueOf = null;
        Long lValueOf = null;
        if (c901840ZJj != null) {
            SearchAggregateCommodity searchAggregateCommodity = this.v;
            if (searchAggregateCommodity != null) {
                lValueOf = Long.valueOf(searchAggregateCommodity.getDocId());
            }
            numValueOf = Integer.valueOf(c901840ZJj.dl1(String.valueOf(lValueOf)));
        }
        c0yjlD2.n = numValueOf;
        D2().LJIIJ();
        C1222910hos c1222910hosLIZIZ = C1182090gl2.LIZIZ();
        if (c1222910hosLIZIZ != null) {
            c1222910hosLIZIZ.LIZIZ(this.v, LJJJIL().LJIIZILJ);
        }
        C901840ZJj c901840ZJj2 = this.H;
        if (c901840ZJj2 != null) {
            c901840ZJj2.Yk1(this.v, D2().LIZLLL());
        }
    }

    @Override // X.InterfaceC872480Y4l
    public final void LJJLL(InterfaceC871950Y2k interfaceC871950Y2k) {
        this.u = interfaceC871950Y2k;
    }

    /* renamed from: com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchLiveCommodityViewHolder$showSimilarProductEntrance$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<BaseSearchResultMobEvent<?>, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, BaseSearchLiveCommodityViewHolder.class, "initComodityMobEvent", "initComodityMobEvent(Lcom/ss/android/ugc/aweme/search/mob/BaseSearchResultMobEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(BaseSearchResultMobEvent<?> baseSearchResultMobEvent) {
            invoke2(baseSearchResultMobEvent);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(BaseSearchResultMobEvent<?> p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            BaseSearchLiveCommodityViewHolder baseSearchLiveCommodityViewHolder = (BaseSearchLiveCommodityViewHolder) this.receiver;
            baseSearchLiveCommodityViewHolder.getClass();
            baseSearchLiveCommodityViewHolder.D2().LJIIIZ(p0);
        }
    }

    @Override // X.InterfaceC879880YWx
    public final void I0(Long l) {
        this.K.LIZIZ(null);
    }

    @Override // X.InterfaceC877010YLw
    public final void LLIILII(SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        this.D = searchResultParam;
    }

    @Override // X.C0YAG, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        InterfaceC872040Y2t core = C2().getCore();
        if (core != null) {
            SearchMediaCenter.LIZ.LJIILJJIL(core);
        }
    }

    @Override // X.C0YAG, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        InterfaceC872040Y2t core = C2().getCore();
        if (core != null) {
            SearchMediaCenter.LIZ.LJIJ(core);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, X.InterfaceC869950Xxm
    public void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        String enterFrom = C0YNF.LIZLLL(getContext());
        param.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        param.LJII = enterFrom;
        param.LJIIIIZZ = "live_cell";
        param.LJIL(AFLambdaS362S0000000_9.get$arr$(91));
        super.LJJII(param);
        C0YJL c0yjlD2 = D2();
        c0yjlD2.getClass();
        c0yjlD2.c = param;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.api.IPitayaCommodityCard
    public final void showSimilarProductEntrance(JSONObject jSONObject) {
        Commodity commodity;
        MainPictureRegion mainPictureRegion;
        LabelAnimation labelAnimation;
        SearchAggregateCommodity searchAggregateCommodity = this.v;
        if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null && (mainPictureRegion = commodity.getMainPictureRegion()) != null && (labelAnimation = mainPictureRegion.getLabelAnimation()) != null) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4f__res_0x7f0ac5a7);
            C0X68 c0x68 = C0X68.LIZ;
            List list = (List) this.F.getValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
            SearchAggregateCommodity searchAggregateCommodity2 = this.v;
            c0x68.getClass();
            C0X68.LJI(labelAnimation, viewGroup, list, anonymousClass1, jSONObject, searchAggregateCommodity2);
        }
    }

    public final JSONObject x2(SearchAggregateCommodity searchAggregateCommodity) throws JSONException {
        String groupId;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        String str = LJJJIL().LJIIL;
        Aweme aweme = searchAggregateCommodity.getAweme();
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            groupId = "";
        }
        JSONObject jSONObjectLIZ = C0YJS.LIZ(null, str, null, groupId, null, null, null, null, null, null, 2037);
        try {
            if (StringUtilsKt.isNonNullOrEmpty(F2())) {
                jSONObjectLIZ.put("search_method_type", F2());
            }
            if (StringUtilsKt.isNonNullOrEmpty(H2())) {
                jSONObjectLIZ.putOpt("in_shop", H2());
                return jSONObjectLIZ;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.bas188", "con6seap", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObjectLIZ;
    }

    public final String A2(int i, boolean z) {
        String str;
        if (z) {
            str = "c2666.d079737";
        } else {
            str = "c6098.d97146";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_i");
        sb.append(i + 1);
        return StringBuilderCache.release(sb);
    }

    public final void J2(String str, boolean z) {
        if (z) {
            this.f9375J = SystemClock.uptimeMillis();
            K2(str, null);
        } else {
            if (this.f9375J == 0) {
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis() - this.f9375J;
            if (jUptimeMillis < 0) {
                return;
            }
            this.f9375J = 0L;
            K2(str, String.valueOf(jUptimeMillis));
        }
    }

    public final String z2(int i, SearchAggregateCommodity searchAggregateCommodity) throws JSONException {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        String strA2 = A2(i, !Intrinsics.areEqual(searchAggregateCommodity.getLevel(), "nature_result"));
        PageFinder pageFinderVia = PageFinder.via(this.itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("bst_group_type", "live");
        JSONObject jSONObjectX2 = x2(searchAggregateCommodity);
        bcmParams.put("search_params", jSONObjectX2);
        SearchBcmService searchBcmServiceLIZJ = SearchBcmServiceDelegate.LIZJ();
        if (searchBcmServiceLIZJ != null) {
            searchBcmServiceLIZJ.appendStandardBcmParams(bcmParams, jSONObjectX2);
        }
        return btmSDK.createJumpSourceBtmToken(strA2, pageFinderVia, bcmParams);
    }

    private final void K2(String str, String str2) {
        Aweme aweme;
        Aweme aweme2;
        String groupId = null;
        if (str2 == null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", C0YNF.LIZLLL(getContext()));
            eventMapBuilderNewBuilder.appendParam("search_id", LJJJIL().LJIIL);
            SearchAggregateCommodity searchAggregateCommodity = this.v;
            if (searchAggregateCommodity != null && (aweme2 = searchAggregateCommodity.getAweme()) != null) {
                groupId = aweme2.getGroupId();
            }
            eventMapBuilderNewBuilder.appendParam("search_result_id", groupId);
            eventMapBuilderNewBuilder.appendParam("video_id", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("explain_replay_video_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchLiveCommodityViewHolder", "com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchLiveCommodityViewHolder", "sendMobEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", C0YNF.LIZLLL(getContext()));
        eventMapBuilderNewBuilder2.appendParam("search_id", LJJJIL().LJIIL);
        SearchAggregateCommodity searchAggregateCommodity2 = this.v;
        if (searchAggregateCommodity2 != null && (aweme = searchAggregateCommodity2.getAweme()) != null) {
            groupId = aweme.getGroupId();
        }
        eventMapBuilderNewBuilder2.appendParam("search_result_id", groupId);
        eventMapBuilderNewBuilder2.appendParam("video_id", str);
        eventMapBuilderNewBuilder2.appendParam("video_play_time", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("explain_replay_video_play_time", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchLiveCommodityViewHolder", "com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchLiveCommodityViewHolder", "sendMobEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJLZ(java.lang.String r26, int r27, final com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r28) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1158
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchLiveCommodityViewHolder.LJLZ(java.lang.String, int, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity):void");
    }

    public BaseSearchLiveCommodityViewHolder(View itemView, Function2 function2, InterfaceC872300Y3t provider, C0Y11 playVideoObserver, a0 a0Var, Fragment fragment, Boolean bool, String str) {
        SearchVideoItemDelegate searchVideoItemDelegate;
        SearchVideoDataProvider dataProvider;
        C873350Y7u c873350Y7uE;
        boolean zBooleanValue;
        SearchPlayerCore searchPlayerCore;
        new C875440YFv(playVideoObserver);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        super(itemView, provider, playVideoObserver, a0Var, bool);
        this.n = function2;
        this.o = provider;
        this.p = playVideoObserver;
        this.q = str;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            searchVideoItemDelegate = new SearchVideoItemDelegate((SearchVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4aw_res_0x7f0ac4cc), (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd_), provider, a0Var, playVideoObserver, itemView, AFLambdaS434S0000000_21.get$arr$(2));
        } else {
            searchVideoItemDelegate = null;
        }
        this.r = searchVideoItemDelegate;
        if (searchVideoItemDelegate != null) {
            dataProvider = searchVideoItemDelegate.getDataProvider();
        } else {
            dataProvider = null;
        }
        this.s = dataProvider;
        if (searchVideoItemDelegate != null) {
            c873350Y7uE = searchVideoItemDelegate.e();
        } else {
            c873350Y7uE = null;
        }
        this.f9376t = c873350Y7uE;
        this.u = searchVideoItemDelegate != null ? searchVideoItemDelegate.f : null;
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 402));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.x = smartImageView;
        this.y = new Pair<>(0, 0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4jm_res_0x7f0ac62d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.z = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v1e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.A = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pa__res_0x7f0a6644);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.B = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.C = new C0YJL(context);
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(260));
        this.H = C0YT3.LIZ(fragment, Boolean.FALSE);
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 241));
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.K = new C896760Yzv(itemView, fragment, !zBooleanValue);
        w2().getLiveCore();
        AFLambdaS319S0000000_21.get$arr$(196);
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0YH9
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                SearchMediaCenter.LIZ.LJIILJJIL(this.a.w2().getLiveCore());
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                SearchMediaCenter.LIZ.LJIJ(this.a.w2().getLiveCore());
            }
        });
        w2().getDataProvider().l = new C0Y9R() { // from class: X.0YH8
            @Override // X.C0Y9R
            public final void LJJJJZI(Aweme aweme) {
            }

            @Override // X.C0Y9R
            public final void LJJJLIIL() {
            }

            @Override // X.C0Y9R
            public final void LJJJJLL(boolean z) {
                this.LIZ.x.setVisibility(0);
                this.LIZ.L2();
            }

            @Override // X.C0Y9R
            public final void LJJJJZ(boolean z) {
                this.LIZ.x.setVisibility(8);
                this.LIZ.G2();
            }
        };
        smartImageView.setPlaceholderImage(R.color.__res_0x7f060040);
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0YJ6
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                InterfaceC872040Y2t core = this.a.C2().getCore();
                if (core != null) {
                    SearchMediaCenter.LIZ.LJIILJJIL(core);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                InterfaceC872040Y2t core = this.a.C2().getCore();
                if (core != null) {
                    SearchMediaCenter.LIZ.LJIJ(core);
                }
            }
        });
        C0Y3F c0y3f = new C0Y3F() { // from class: X.0YH7
            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJIIIIZZ() {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJIIIZ() {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJJLI() {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJJLIIIJLJLI() {
            }

            @Override // X.InterfaceC873680Y9b
            public final View LJJLIIIJLLLLLLLZ() {
                return null;
            }

            @Override // X.C0Y3F
            public final void LJJLJLI(int i) {
            }

            @Override // X.InterfaceC873680Y9b
            public final void LLIFFJFJJ() {
            }

            @Override // X.InterfaceC873680Y9b
            public final String M1() {
                return "defaultString";
            }

            @Override // X.C0Y3F
            public final boolean S3() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final OnUIPlayListener getWrapperedListener() {
                return null;
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBufferedPercent(String str2, long j, int i) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBufferedTimeMs(String str2, long j) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBuffering(String str2, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str2, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str2, z, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBuffering(boolean z) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onCompleteLoaded(String str2, boolean z) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onDecoderBuffering(String str2, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str2, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str2, z, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onDecoderBuffering(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str2, ManualResolution manualResolution, int i) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str2, manualResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str2, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str2, barrageMaskData);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str2, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str2) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str2, int i) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompletedFirstTime(String str2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str2, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onPlayFailed(MediaError mediaError) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayFailed(String str2, MediaError mediaError) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str2, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str2, mediaError, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPause(String str2) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPrepare(String str2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str2) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str2);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(float f) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(String str2, long j, long j2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str2, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str2, j, j2, z);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayRelease(String str2) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str2) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str2, JSONObject jSONObject) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str2, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreRenderSessionMissed(String str2) {
            }

            @Override // X.C0Y3F, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreparePlay(String str2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreparePlay(String str2, PlayerEvent playerEvent) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onRenderFirstFrameFromResume(String str2) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderReady(PlayerEvent playerEvent) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str2, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRetryOnError(MediaError mediaError) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRetryOnError(String str2, MediaError mediaError) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str2, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str2, mediaError, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onSeekEnd(String str2, boolean z) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onSeekStart(String str2, int i, float f) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str2, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str2, f);
            }

            @Override // X.C0Y3F, X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
            }

            @Override // X.C0Y3F, X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
            }

            @Override // X.C0Y3F, X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.C0Y3F, X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onVideoBitrateChanged(String str2, IResolution iResolution, int i) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onVideoSizeChanged(String str2, int i, int i2) {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void releaseMedia() {
            }

            @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPausePlay(String str2) {
                this.a.x.setVisibility(0);
                this.a.L2();
                this.a.J2(str2, false);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str2) {
                int iIntValue;
                SearchVideoDataProvider searchVideoDataProvider;
                C0YWY c0ywy;
                C0YWY c0ywy2;
                IPlayerManager iPlayerManager;
                SearchShopWindowControlInfo controlInfo;
                String replayVideoPlayStartTime;
                Integer intOrNull;
                SearchAggregateCommodity searchAggregateCommodity = this.a.v;
                int duration = 0;
                if (searchAggregateCommodity != null && (controlInfo = searchAggregateCommodity.getControlInfo()) != null && (replayVideoPlayStartTime = controlInfo.getReplayVideoPlayStartTime()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(replayVideoPlayStartTime)) != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = 0;
                }
                SearchVideoDataProvider searchVideoDataProvider2 = this.a.s;
                if (searchVideoDataProvider2 != null && (iPlayerManager = searchVideoDataProvider2.r) != null) {
                    duration = (int) iPlayerManager.getDuration();
                }
                SearchVideoDataProvider searchVideoDataProvider3 = this.a.s;
                if (searchVideoDataProvider3 != null && (c0ywy2 = searchVideoDataProvider3.g) != null) {
                    c0ywy2.LJII();
                }
                BaseSearchLiveCommodityViewHolder baseSearchLiveCommodityViewHolder = this.a;
                if (duration != 0 && (searchVideoDataProvider = baseSearchLiveCommodityViewHolder.s) != null && (c0ywy = searchVideoDataProvider.g) != null) {
                    c0ywy.LJIIL(((iIntValue * 1000) * 100) / duration);
                }
                this.a.G2();
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(String str2, PlayerFirstFrameEvent playerFirstFrameEvent) {
                this.a.J2(str2, true);
            }

            @Override // X.C0Y3F, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public void onPlayerInternalEvent(String str2, int i, JSONObject jSONObject) {
                C0Y3H.onPlayerInternalEvent(this, str2, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str2, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2, jSONObject, playerEvent);
                this.a.L2();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }
        };
        SearchVideoDataProvider dataProvider2 = C2().getDataProvider();
        if (dataProvider2 != null) {
            dataProvider2.LIZ(c0y3f);
        }
        smartImageView.setPlaceholderImage(R.color.__res_0x7f060040);
        InterfaceC872040Y2t core = C2().getCore();
        if ((core instanceof SearchPlayerCore) && (searchPlayerCore = (SearchPlayerCore) core) != null) {
            searchPlayerCore.setUseFitType(true);
        }
        C2().setMCoverView(smartImageView);
    }
}
