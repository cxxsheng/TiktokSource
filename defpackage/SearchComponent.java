package defpackage;

import X.C0LMM;
import X.C0LOB;
import X.C1190360gyN;
import X.C1217750hgY;
import X.C1217830hgg;
import X.C1221050hls;
import X.C1221070hlu;
import X.C1IUN;
import X.C2401111IsM;
import X.C549550LaA;
import X.C549580LaD;
import X.C788130Up6;
import X.InterfaceC1057950dWo;
import X.InterfaceC549570LaC;
import X.InterfaceC551290Lcy;
import Y.ACListenerS63S0100000_26;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.detail.ultra.config.style.DefaultTopNavigationStyle;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.search.entrance.detailpage.FeedSearchBarConfig;
import com.ss.android.ugc.aweme.search.entrance.detailpage.VideoPhData;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class SearchComponent extends C0LOB implements InterfaceC551290Lcy {
    public C0LMM c;
    public final Lazy b = FeedDescExternalKt.LIZLLL(AFLambdaS324S0000000_26.get$arr$(3));
    public final Lazy d = FeedDescExternalKt.LIZLLL(new ALambdaS844S0100000_13(this, 2));
    public final ACListenerS63S0100000_26 e = new ACListenerS63S0100000_26(this, 0);
    public final SearchComponent$mSearchTouchListener$1 f = new View.OnTouchListener() { // from class: SearchComponent$mSearchTouchListener$1
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View v, MotionEvent motionEvent) {
            C0LMM c0lmm;
            VideoPhData videoPhDataLJFF;
            Intrinsics.checkNotNullParameter(v, "v");
            if (this.a.LJIJJLI() == null) {
                return false;
            }
            Aweme awemeLJIJJ = this.a.LJIILL().Iw().LJIJJ();
            SearchComponent searchComponent = this.a;
            searchComponent.getClass();
            if (v.getId() == R.id._28q_res_0x7f0abd86 && awemeLJIJJ != null && (c0lmm = searchComponent.c) != null && (videoPhDataLJFF = c0lmm.LJFF()) != null && !TextUtils.isEmpty(videoPhDataLJFF.getVideoPhWord())) {
                return false;
            }
            C1IUN c1iun = C1IUN.LIZJ;
            Aweme awemeLJIJJ2 = this.a.LJIILL().Iw().LJIJJ();
            String strLIZ = C549580LaD.LIZ(this.a.LJIILL());
            String eventType = this.a.LJIJJLI().getEventType();
            final SearchComponent searchComponent2 = this.a;
            return c1iun.N(motionEvent, v, awemeLJIJJ2, strLIZ, eventType, false, false, new Function5<Boolean, Boolean, Boolean, Boolean, Boolean, Unit>() { // from class: SearchComponent$mSearchTouchListener$1.1
                {
                    super(5);
                }

                @Override // kotlin.jvm.functions.Function5
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
                    Boolean bool6 = bool;
                    Boolean bool7 = bool2;
                    Boolean bool8 = bool3;
                    boolean zBooleanValue = bool4.booleanValue();
                    Intrinsics.checkNotNull(bool6);
                    boolean zBooleanValue2 = bool6.booleanValue();
                    Intrinsics.checkNotNull(bool7);
                    boolean zBooleanValue3 = bool7.booleanValue();
                    Intrinsics.checkNotNull(bool8);
                    boolean zBooleanValue4 = bool8.booleanValue();
                    C1221070hlu c1221070hlu = new C1221070hlu();
                    c1221070hlu.LIZ = zBooleanValue2;
                    c1221070hlu.LIZIZ = zBooleanValue3;
                    c1221070hlu.LIZJ = zBooleanValue4;
                    c1221070hlu.LJ = zBooleanValue;
                    searchComponent2.LJIL().LIZIZ(c1221070hlu);
                    return Unit.INSTANCE;
                }
            });
        }
    };

    @Override // X.InterfaceC551290Lcy
    public final void onDestroyView() {
    }

    @Override // X.InterfaceC551290Lcy
    public final void setUserVisibleHint(boolean z) {
    }

    public final FeedParam LJIJJLI() {
        return (FeedParam) this.d.getValue();
    }

    public final C1221050hls LJIL() {
        return (C1221050hls) this.b.getValue();
    }

    public final boolean LJJ() {
        return TextUtils.equals(LJIJJLI().getNearbyInnerPageSearchType(), "from_nearby_inner_page");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C0LMM c0lmm = this.c;
        if (c0lmm != null) {
            c0lmm.LJ();
        }
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C0LMM c0lmm = this.c;
        if (c0lmm != null) {
            c0lmm.onResume();
        }
    }

    @Override // X.InterfaceC551290Lcy
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C0LMM c0lmm = this.c;
        if (c0lmm != null) {
            c0lmm.LJ();
        }
        C0LMM searchBarViewHolder = SearchEntranceService.INSTANCE.getSearchBarViewHolder(LJIILL().getActivity());
        this.c = searchBarViewHolder;
        if (searchBarViewHolder != null) {
            searchBarViewHolder.onAttach();
        }
    }

    @Override // X.C0LOB
    public final void LJIILLIIL(Aweme aweme) {
        View view;
        View view2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        InterfaceC549570LaC interfaceC549570LaCLJIILL = LJIILL();
        final ALambdaS857S0100000_26 aLambdaS857S0100000_26 = new ALambdaS857S0100000_26(this, 1);
        Intrinsics.checkNotNullParameter(interfaceC549570LaCLJIILL, "<this>");
        Fragment fragment = interfaceC549570LaCLJIILL.getFragment();
        if (fragment != null && (view2 = fragment.getView()) != null) {
            TimonTransmit.android_view_View_post(view2, new Runnable(aLambdaS857S0100000_26) { // from class: X.0hlt
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS857S0100000_26, "function");
                    this.a = aLambdaS857S0100000_26;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
        ImageView imageView = LJIL().c;
        if ((imageView != null && imageView.getVisibility() == 0) || ((view = LJIL().d) != null && view.getVisibility() == 0)) {
            HashMap map = new HashMap();
            String eventType = LJIJJLI().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            String eventType2 = LJIJJLI().getEventType();
            if (C1217830hgg.LIZ(eventType2)) {
                if (TextUtils.equals(eventType2, "xtab_homepage_video")) {
                    eventType2 = "order_center_video";
                }
                map.put("enter_from_second", LJIJJLI().getPreviousPage());
                map.put("previous_page", eventType2);
                map.put("is_search_button", "0");
                eventType = "search_order_center_ecom_video_detail";
            }
            if (LJJ()) {
                eventType = C1217830hgg.LIZLLL(LJIJJLI());
                map.put("enter_from_second", C1217830hgg.LJ(LJIJJLI()));
            }
            FeedSearchBarConfig feedSearchBarConfig = C1217750hgY.LIZ;
            if (LJIL().a && feedSearchBarConfig != null && !C1217830hgg.LIZ(LJIJJLI().getEventType())) {
                map.put("search_entrance_style", "input");
                map.put("is_search_button", String.valueOf(feedSearchBarConfig.getSearchBtnShow()));
            }
            String from = LJIJJLI().getFrom();
            if (TextUtils.equals("from_homepage_hangout", from) || TextUtils.equals("from_slides_detail", from)) {
                String eventType3 = LJIJJLI().getEventType();
                if (TextUtils.equals(LJIJJLI().getFrom(), "from_slides_detail")) {
                    eventType3 = "graphic_detail";
                }
                map.put("previous_page", eventType3);
            }
            if (TextUtils.equals(LJIJJLI().getTabName(), "familiar_recommend_tab") || TextUtils.equals(LJIJJLI().getEnterFrom(), "familiar_recommend_tab_page")) {
                map.put("previous_page", LJIJJLI().getEventType());
            }
            if (C1217830hgg.LIZ(LJIJJLI().getEventType())) {
                map.put("search_entrance_style", "input");
                map.put("is_search_button", ProfileManager.VERSION);
            }
            map.put("life_trace_params", GsonUtil.toJson(C2401111IsM.LIZIZ.LIZLLL()));
            C1190360gyN.LIZIZ.onSearchEntranceShow(eventType, aweme, map);
        }
    }

    @Override // X.InterfaceC551290Lcy
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public final void LJIJJ(View container, DefaultTopNavigationStyle.SearchEntranceStyle style) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(style, "style");
        int i = C549550LaA.LIZ[style.ordinal()];
        if (i != 1) {
            if (i == 2) {
                LJIL().a = true;
            }
        } else {
            LJIL().a = false;
        }
        LJIL().LIZ(container);
        C0LMM c0lmm = this.c;
        if (c0lmm != null) {
            c0lmm.LIZIZ(container, LJIJJLI(), LJIL().a);
        }
        LJIL().f = this.e;
        View view = LJIL().d;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this.e);
        }
        TextView textView = LJIL().e;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this.e);
        }
        ImageView imageView = LJIL().c;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this.e);
        }
        if (ISearchService.Companion.LIZ(ISearchService.LIZ).LLZILL().enableSearchGsTouchPrefetchV2()) {
            View view2 = LJIL().d;
            if (view2 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, this.f);
            }
            TextView textView2 = LJIL().e;
            if (textView2 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView2, this.f);
            }
            ImageView imageView2 = LJIL().c;
            if (imageView2 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView2, this.f);
            }
        }
        C1221050hls c1221050hlsLJIL = LJIL();
        ALambdaS857S0100000_26 aLambdaS857S0100000_26 = new ALambdaS857S0100000_26(this, 0);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS857S0100000_26, 0);
        c1221050hlsLJIL.h = aLambdaS857S0100000_26;
        C1221050hls c1221050hlsLJIL2 = LJIL();
        ALambdaS844S0100000_13 aLambdaS844S0100000_13 = new ALambdaS844S0100000_13(this, 0);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS844S0100000_13, 0);
        c1221050hlsLJIL2.i = aLambdaS844S0100000_13;
        C1221050hls c1221050hlsLJIL3 = LJIL();
        ALambdaS844S0100000_13 aLambdaS844S0100000_132 = new ALambdaS844S0100000_13(this, 1);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS844S0100000_132, 0);
        c1221050hlsLJIL3.j = aLambdaS844S0100000_132;
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        C1221050hls c1221050hlsLJIL4 = LJIL();
        FragmentActivity activity = LJIILL().getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC1057950dWo.class, c1221050hlsLJIL4, activity);
    }

    public final void LJJI(String str, String str2, String str3) {
        Aweme awemeLJIJJ;
        String productId;
        String productId2;
        SimplePromotion promotion;
        SimplePromotion promotion2;
        if (!LJJ() && !C1217830hgg.LIZ(LJIJJLI().getEventType())) {
            return;
        }
        if (str3 == null || TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        String strLIZLLL = C1217830hgg.LIZLLL(LJIJJLI());
        String strLJ = C1217830hgg.LJ(LJIJJLI());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (C1217830hgg.LIZ(LJIJJLI().getEventType())) {
            eventMapBuilderNewBuilder.appendParam("page_name", "ecom_video_detail");
            String aid = null;
            if (LJIILL().Iw().LJIJJ() != null && (awemeLJIJJ = LJIILL().Iw().LJIJJ()) != null && awemeLJIJJ.getPromotion() != null) {
                Aweme awemeLJIJJ2 = LJIILL().Iw().LJIJJ();
                if (awemeLJIJJ2 != null && (promotion2 = awemeLJIJJ2.getPromotion()) != null) {
                    productId = promotion2.getProductId();
                } else {
                    productId = null;
                }
                eventMapBuilderNewBuilder.appendParam("product_id", productId);
                Aweme awemeLJIJJ3 = LJIILL().Iw().LJIJJ();
                if (awemeLJIJJ3 != null && (promotion = awemeLJIJJ3.getPromotion()) != null) {
                    productId2 = promotion.getProductId();
                } else {
                    productId2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("from_gid", productId2);
            }
            Aweme awemeLJIJJ4 = LJIILL().Iw().LJIJJ();
            if (awemeLJIJJ4 != null) {
                aid = awemeLJIJJ4.getAid();
            }
            eventMapBuilderNewBuilder.appendParam("enter_group_id", aid);
            strLJ = LJIJJLI().getPreviousPage();
            strLIZLLL = "search_order_center_ecom_video_detail";
        }
        eventMapBuilderNewBuilder.appendParam("words_source", "search_bar_outer");
        eventMapBuilderNewBuilder.appendParam("words_position", "0");
        eventMapBuilderNewBuilder.appendParam("words_content", str);
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("impr_id", str3);
        eventMapBuilderNewBuilder.appendParam("enter_from", strLIZLLL);
        eventMapBuilderNewBuilder.appendParam("enter_from_second", strLJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_click", eventMapBuilderNewBuilder.builder(), "SearchComponent", "SearchComponent", "mobTrendingWordsClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
