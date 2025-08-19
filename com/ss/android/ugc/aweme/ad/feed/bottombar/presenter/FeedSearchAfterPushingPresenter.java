package com.ss.android.ugc.aweme.ad.feed.bottombar.presenter;

import X.C08OV;
import X.C1025120cfr;
import X.C11IJ;
import X.C1229440hzP;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C19818112Zc;
import X.C19MC;
import X.C19MF;
import X.C2248551Css;
import X.C929260aBF;
import X.C951350aks;
import X.C951700alR;
import X.InterfaceC21427718me;
import Y.AObjectS181S0100000_44;
import Y.AUListenerS209S0200000_2;
import android.animation.ValueAnimator;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.atm.api.AtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.bottombar.presenter.FeedSearchAfterPushingPresenter;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class FeedSearchAfterPushingPresenter extends C19MC {
    public static final int u;
    public C951700alR e;
    public C951350aks f;
    public C1673740tY1 g;
    public final AObjectS181S0100000_44 h;
    public final AObjectS181S0100000_44 i;
    public final AObjectS181S0100000_44 j;
    public final AObjectS181S0100000_44 k;
    public final AObjectS181S0100000_44 l;

    /* renamed from: m, reason: collision with root package name */
    public final TransmitHandler f8474m;
    public String n;
    public List<Word> o;
    public String p;
    public boolean q;
    public boolean r;
    public QModel s;

    /* renamed from: t, reason: collision with root package name */
    public long f8475t;

    @Override // X.C19MC
    public final void LIZLLL() {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS875S0100000_44(this, 92));
    }

    @Override // X.C19MC
    public final void LIZIZ() {
        C1673830tYA<Object> c1673830tYA;
        this.a.LJIIJ(R.id.ij3).LJIIL();
        C951350aks c951350aks = this.f;
        if (c951350aks != null && (c1673830tYA = c951350aks.a) != null) {
            c1673830tYA.postValue(null);
        }
    }

    static {
        int iRoundToInt;
        if (C2248551Css.LIZIZ.LJIILJJIL()) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = 0;
        }
        u = iRoundToInt;
    }

    public final String LJFF() {
        VideoItemParams videoItemParams;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        QModel qModel = this.s;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            if (awemeRawAdLIZIZ.getAdSourceType() == 1) {
                C951700alR c951700alR = this.e;
                if (c951700alR != null && c951700alR.f == 3) {
                    return "ad_related_search_anchor_v2";
                }
                return "ad_related_search_anchor";
            }
            if (awemeRawAdLIZIZ.isDoubleStock()) {
                return "ad_related_search_anchor_v3";
            }
            return "ad_related_search_anchor_dou_plus";
        }
        return "ad_related_search_anchor_dou_plus";
    }

    public final void LJIIJJI() {
        VideoItemParams videoItemParams;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        if (this.q) {
            return;
        }
        QModel qModel = this.s;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getSearchAfterPushingEnable() == 1 && awemeRawAdLIZIZ.getSearchAfterPushingAnim() == 1) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.ij3);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() != 0) {
                return;
            }
            this.q = true;
            TimonTransmit.android_view_View_post(this.c, new Runnable() { // from class: X.05L8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FeedSearchAfterPushingPresenter feedSearchAfterPushingPresenter = this;
                    View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    feedSearchAfterPushingPresenter.getClass();
                    if (view != null) {
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getHeight(), (int) UIUtils.dip2Px(feedSearchAfterPushingPresenter.c.getContext(), 40.0f));
                        valueAnimatorOfInt.setDuration(250L);
                        valueAnimatorOfInt.setInterpolator(new InterpolatorC836940Wld(0.0f, 0.0f, 0.2f, 1.0f));
                        valueAnimatorOfInt.addUpdateListener(new AUListenerS209S0200000_2(view, feedSearchAfterPushingPresenter, 5));
                        valueAnimatorOfInt.start();
                    }
                }
            });
        }
    }

    public final void LJII() {
        VideoItemParams videoItemParams;
        Aweme aweme;
        String string;
        if (this.a.LJIIJ(R.id.ij3).LJIIZILJ() && !this.r) {
            QModel qModel = this.s;
            if (!(qModel instanceof VideoItemParams) || (videoItemParams = (VideoItemParams) qModel) == null || (aweme = videoItemParams.getAweme()) == null) {
                return;
            }
            List<Word> list = this.o;
            if (list == null || (string = Integer.valueOf(list.size()).toString()) == null) {
                string = "0";
            }
            LJIIIZ("trending_words_show");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_show", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("words_num", string), TuplesKt.to("words_source", LJFF()), TuplesKt.to("search_position", videoItemParams.getEventType()), TuplesKt.to("enter_group_id", aweme.getGroupId())), "com.ss.android.ugc.aweme.ad.feed.bottombar.presenter.FeedSearchAfterPushingPresenter", "com.ss.android.ugc.aweme.ad.feed.bottombar.presenter.FeedSearchAfterPushingPresenter", "mobShow", "()V", "0");
            LJI("othershow");
            this.r = true;
        }
    }

    public final void LJIIJ() {
        AwemeRawAd awemeRawAdLIZIZ;
        VideoItemParams videoItemParams;
        Aweme aweme;
        QModel qModel = this.s;
        Integer numValueOf = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                numValueOf = Integer.valueOf(awemeRawAdLIZIZ.getSearchAfterPushingAnim());
            }
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                this.a.LJIIJ(R.id.ij3).LJJIJLIJ(0);
                return;
            }
            if (numValueOf.intValue() == 1) {
                if (awemeRawAdLIZIZ.isHardAd() && !awemeRawAdLIZIZ.isDoubleStock()) {
                    if (this.q) {
                        return;
                    }
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.ij3);
                    TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new Runnable() { // from class: X.037t
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                            layoutParams.height = 0;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                        }
                    });
                    this.a.LJIIJ(R.id.ij3).LJJIJLIJ(0);
                    C951700alR c951700alR = this.e;
                    if (c951700alR == null) {
                        return;
                    }
                    if (c951700alR.f != 3 && c951700alR.f != 10001) {
                        return;
                    }
                    LJIIJJI();
                    return;
                }
                this.a.LJIIJ(R.id.ij3).LJJIJLIJ(0);
                LJII();
                return;
            }
        }
        this.a.LJIIJ(R.id.ij3).LJIIL();
    }

    @Override // X.C19MC
    public final void LJ(QModel qModel) {
        C1025120cfr c1025120cfr;
        C1673830tYA<C929260aBF> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<C929260aBF> c1673830tYA3;
        this.s = qModel;
        VideoItemParams videoItemParams = this.d.getVideoItemParams();
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            this.g = C08OV.LIZ(c1025120cfr, 6);
            C951700alR c951700alR = (C951700alR) ViewModelProviders.of(c1025120cfr).get(C951700alR.class);
            this.e = c951700alR;
            if (c951700alR != null) {
                c951700alR.b.observe(c1025120cfr, this.h);
                c951700alR.e.observe(c1025120cfr, this.i);
            }
            FragmentActivity activity = c1025120cfr.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.f = (C951350aks) ViewModelProviders.of(activity).get(C951350aks.class);
            C1673740tY1 c1673740tY1 = this.g;
            if (c1673740tY1 != null && (c1673830tYA3 = c1673740tY1.j) != null) {
                c1673830tYA3.observe(c1025120cfr, this.j, false);
            }
            C1673740tY1 c1673740tY12 = this.g;
            if (c1673740tY12 != null && (c1673830tYA2 = c1673740tY12.d) != null) {
                c1673830tYA2.observe(c1025120cfr, this.k, false);
            }
            C1673740tY1 c1673740tY13 = this.g;
            if (c1673740tY13 != null && (c1673830tYA = c1673740tY13.j) != null) {
                c1673830tYA.observe(c1025120cfr, this.l, false);
            }
        }
    }

    public final void LJI(String str) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        long jCurrentTimeMillis;
        String str2;
        QModel qModel = this.s;
        if (!(qModel instanceof VideoItemParams) || (videoItemParams = (VideoItemParams) qModel) == null || (aweme = videoItemParams.getAweme()) == null) {
            return;
        }
        if (Intrinsics.areEqual(str, "otherclick")) {
            C11IJ c11ij = new C11IJ();
            c11ij.LIZ = "draw_ad";
            c11ij.LIZIZ = "otherclick_atm";
            c11ij.LIZJ = "button_bar";
            c11ij.LIZLLL.put("atm_value_const", "is_encoded|Const|String|atm_value_const");
            c11ij.LIZLLL.put("atm_value_runtime", "is_encoded|Runtime-V|Int|0");
            c11ij.LIZLLL.put("atm_value_static", "is_encoded|Static-V|String|aweme_id");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("tag", c11ij.LIZ);
            linkedHashMap.put("label", c11ij.LIZIZ);
            linkedHashMap.put("refer", c11ij.LIZJ);
            linkedHashMap.put("ad_extra_data", c11ij.LIZLLL);
            AtmSDK.INSTANCE.sendOfflineEvent(linkedHashMap, true);
            jCurrentTimeMillis = -1;
            if (this.f8475t != -1) {
                jCurrentTimeMillis = System.currentTimeMillis() - this.f8475t;
            }
        } else {
            jCurrentTimeMillis = -1;
        }
        if (Intrinsics.areEqual(str, "othershow")) {
            this.f8475t = System.currentTimeMillis();
        }
        Integer numValueOf = null;
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), str, null);
        c19818112ZcLJ.LIZLLL("button_bar", "refer");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getAdSourceType() == 1) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c19818112ZcLJ.LIZJ(str2, "aweme_dou_plus");
        c19818112ZcLJ.LIZJ(this.n, "keyword");
        C951700alR c951700alR = this.e;
        if (c951700alR != null) {
            numValueOf = Integer.valueOf(c951700alR.f);
        }
        c19818112ZcLJ.LIZJ(numValueOf, Scene.SCENE_SERVICE);
        c19818112ZcLJ.LIZJ(Long.valueOf(jCurrentTimeMillis), "show_click_duration");
        c19818112ZcLJ.LJIIIZ();
    }

    public final void LJIIIZ(String str) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        Long creativeId;
        QModel qModel = this.s;
        String string = null;
        if (!(qModel instanceof VideoItemParams) || (videoItemParams = (VideoItemParams) qModel) == null || (aweme = videoItemParams.getAweme()) == null) {
            return;
        }
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("words_source", LJFF());
        pairArr[1] = TuplesKt.to("words_content", this.n);
        pairArr[2] = TuplesKt.to("group_id", this.p);
        pairArr[3] = TuplesKt.to("search_position", videoItemParams.getEventType());
        pairArr[4] = TuplesKt.to("enter_group_id", aweme.getGroupId());
        C951700alR c951700alR = this.e;
        if (c951700alR != null) {
            string = Integer.valueOf(c951700alR.f).toString();
        }
        pairArr[5] = TuplesKt.to(Scene.SCENE_SERVICE, string);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
            mapMutableMapOf.put("ad_creative_id", String.valueOf(creativeId.longValue()));
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 != null) {
            mapMutableMapOf.put("words_show_time", String.valueOf(awemeRawAdLIZIZ2.getSearchWordsSugSeconds()));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.ad.feed.bottombar.presenter.FeedSearchAfterPushingPresenter", "com.ss.android.ugc.aweme.ad.feed.bottombar.presenter.FeedSearchAfterPushingPresenter", "sendLog", "(Ljava/lang/String;)V", "0");
    }

    public final void LJIIIIZZ(View view) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Long creativeId;
        Long creativeId2;
        String logExtra;
        Object objValueOf;
        Object objValueOf2;
        QModel qModel = this.s;
        String logExtra2 = null;
        if (!(qModel instanceof VideoItemParams) || (videoItemParams = (VideoItemParams) qModel) == null || (aweme = videoItemParams.getAweme()) == null) {
            return;
        }
        AtmSDK atmSDK = AtmSDK.INSTANCE;
        HashMap map = new HashMap();
        map.put("atm_value_static", new ALambdaS860S0100000_29(aweme, 98));
        atmSDK.injectStaticVariables(map);
        InterfaceC21427718me dataStore = atmSDK.getDataStore("trending_words_click");
        Object objValueOf3 = GeckoXAdapter.INVALID_BUCKET_ID;
        if (dataStore != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                objValueOf2 = Integer.valueOf(awemeRawAdLIZIZ.getSearchWordsSugSeconds());
            } else {
                objValueOf2 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            dataStore.LIZJ(objValueOf2, "atm_value_runtime");
            dataStore.LIZJ(this.n, "ad_creative_id");
        }
        InterfaceC21427718me dataStore2 = atmSDK.getDataStore("otherclick");
        if (dataStore2 != null) {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                objValueOf = Integer.valueOf(awemeRawAdLIZIZ2.getSearchWordsSugSeconds());
            } else {
                objValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            dataStore2.LIZLLL(objValueOf, "atm_value_runtime");
            dataStore2.LIZLLL(this.n, "ad_creative_id");
            dataStore2.LIZLLL(aweme.getAid(), "keyword");
        }
        InterfaceC21427718me dataStore3 = atmSDK.getDataStore("otherclick_atm");
        if (dataStore3 != null) {
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ3 != null) {
                creativeId2 = awemeRawAdLIZIZ3.getCreativeId();
            } else {
                creativeId2 = null;
            }
            dataStore3.LIZJ(String.valueOf(creativeId2), "creative_id");
            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ4 != null) {
                logExtra = awemeRawAdLIZIZ4.getLogExtra();
            } else {
                logExtra = null;
            }
            dataStore3.LIZJ(logExtra, "log_extra");
            AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ5 != null) {
                objValueOf3 = Integer.valueOf(awemeRawAdLIZIZ5.getSearchWordsSugSeconds());
            }
            dataStore3.LIZLLL(objValueOf3, "atm_value_runtime");
        }
        InterfaceC21427718me dataStore4 = atmSDK.getDataStore("trending_words_click_copy");
        if (dataStore4 != null) {
            AwemeRawAd awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ6 != null) {
                creativeId = awemeRawAdLIZIZ6.getCreativeId();
            } else {
                creativeId = null;
            }
            dataStore4.LIZJ(String.valueOf(creativeId), "creative_id");
            AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ7 != null) {
                logExtra2 = awemeRawAdLIZIZ7.getLogExtra();
            }
            dataStore4.LIZJ(logExtra2, "log_extra");
        }
        LJIIIZ("trending_words_click");
        LJI("otherclick");
        C1229440hzP.LIZIZ("related_search", videoItemParams.getEventType());
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("aweme").authority("search").appendQueryParameter("keyword", this.n).appendQueryParameter("search_from", LJFF()).appendQueryParameter("enter_from", videoItemParams.getEventType()).appendQueryParameter("search_style", LiveAudienceAvatarConfig.DEFAULT).appendQueryParameter("tab_status", ProfileManager.VERSION);
        AwemeRawAd awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ8 == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("from_customer_id", String.valueOf(awemeRawAdLIZIZ8.getCustomerId())), TuplesKt.to("from_video_id", awemeRawAdLIZIZ8.getVideoId()), TuplesKt.to("from_cid", awemeRawAdLIZIZ8.getCreativeIdStr()))));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        }
        String string = builderAppendQueryParameter.appendQueryParameter("client_engine_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.b.context(), string);
        smartRouteBuildRoute.withParam("group_id", aweme.getGroupId());
        smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
        smartRouteBuildRoute.withParam("show_loading_when_load_plugin", 1);
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedSearchAfterPushingPresenter(AsyncQuery query, QContext qContext, View view, C19MF provider) {
        super(query, qContext, view, provider);
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.h = new AObjectS181S0100000_44(this, 13);
        this.i = new AObjectS181S0100000_44(this, 9);
        this.j = new AObjectS181S0100000_44(this, 11);
        this.k = new AObjectS181S0100000_44(this, 12);
        this.l = new AObjectS181S0100000_44(this, 10);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedSearchAfterPushingPresenter_<init>_handler");
        this.f8474m = transmitHandler;
        this.f8475t = -1L;
    }
}
