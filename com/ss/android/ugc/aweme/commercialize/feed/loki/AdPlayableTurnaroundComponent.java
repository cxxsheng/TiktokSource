package com.ss.android.ugc.aweme.commercialize.feed.loki;

import X.AbstractC21394618hJ;
import X.C146D;
import X.C1554140qR7;
import X.C1554520qRj;
import X.C1554600qRr;
import X.C1555220qSr;
import X.C1568270qnu;
import X.C19818112Zc;
import X.C21394918hM;
import X.C415601cl;
import X.C951690alQ;
import X.InterfaceC944310aZW;
import X.RunnableC1569300qpZ;
import Y.AObjectS168S0100000_31;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedAdPreloadData;
import com.ss.android.ugc.aweme.feed.model.TransitionEggInfo;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdPlayableTurnaroundComponent extends AbstractC21394618hJ {
    public boolean G;
    public JSONObject H;
    public C1568270qnu I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f9148J;
    public boolean K;
    public final AObjectS168S0100000_31 L;
    public final Handler M;
    public final RunnableC1569300qpZ N;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.LOKI_EGG;
    }

    @Override // X.AbstractC21394618hJ
    public final void LJJLJ() {
        super.LJJLJ();
        C1568270qnu c1568270qnu = this.I;
        if (c1568270qnu != null) {
            c1568270qnu.a.removeObserver(this.L);
        }
    }

    @Override // X.AbstractC21394618hJ
    public final void LJJLIIIJLJLI() {
        super.LJJLIIIJLJLI();
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        C1568270qnu c1568270qnu = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c1568270qnu = (C1568270qnu) viewModelProviderLIZ.get(C1568270qnu.class);
        }
        this.I = c1568270qnu;
        if (c1568270qnu != null) {
            c1568270qnu.a.observe(fragment, this.L, false);
        }
    }

    @Override // X.AbstractC21394618hJ
    public final void LJJLIL() throws JSONException {
        Map<String, Object> mapLIZJ;
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        this.G = true;
        JSONObject jSONObject = this.H;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("ad_extra_data")) != null) {
            mapLIZJ = C415601cl.LIZJ(jSONObjectOptJSONObject);
        } else {
            mapLIZJ = null;
        }
        JSONObject jSONObject2 = this.H;
        String str = "box_egg";
        if (jSONObject2 != null && (strOptString = jSONObject2.optString("show_refer", "box_egg")) != null) {
            str = strOptString;
        }
        LJJZ("othershow", str, mapLIZJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0125  */
    @Override // X.AbstractC21394618hJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C21396218hZ LJJLIIIJJIZ() {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.AdPlayableTurnaroundComponent.LJJLIIIJJIZ():X.18hZ");
    }

    @Override // X.AbstractC21394618hJ, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        if (this.f9148J) {
            this.M.postDelayed(this.N, 4000L);
        }
    }

    @Override // X.AbstractC21394618hJ, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        if (this.G) {
            LJJLL(0);
        }
        QmiHandler.removeCallbacks2(this.M, this.N);
        LJJLJLI(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0qpZ] */
    public AdPlayableTurnaroundComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.f9148J = true;
        this.L = new AObjectS168S0100000_31(this, 39);
        this.M = provider.LJIIIIZZ(0, null);
        this.N = new Runnable() { // from class: X.0qpZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                QArchLiveData<Object> qArchLiveData;
                C21395318hQ c21395318hQ = this.a.A;
                if (c21395318hQ != null && (qArchLiveData = c21395318hQ.b) != null) {
                    qArchLiveData.setValue(null);
                }
            }
        };
    }

    @Override // X.AbstractC21394618hJ
    public final void LJJLIIJ(C21394918hM result) throws JSONException {
        Map<String, Object> mapLIZJ;
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LIZ == 0) {
            JSONObject jSONObject = this.H;
            if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("ad_extra_data")) != null) {
                mapLIZJ = C415601cl.LIZJ(jSONObjectOptJSONObject);
            } else {
                mapLIZJ = null;
            }
            JSONObject jSONObject2 = this.H;
            String str = "box_egg";
            if (jSONObject2 != null && (strOptString = jSONObject2.optString("show_refer", "box_egg")) != null) {
                str = strOptString;
            }
            LJJZ("othershow_fail", str, mapLIZJ);
        }
    }

    public final void LJJLL(int i) {
        Map<String, Object> mapLIZJ;
        Context context;
        String openUrl;
        Activity activity;
        boolean z;
        int startFrame;
        AwemeRawAd awemeRawAdLIZIZ;
        FeedAdPreloadData feedAdPreloadData;
        TransitionEggInfo transitionEggInfo;
        int startFrame2;
        String aid;
        JSONObject jSONObject;
        AwemeRawAd awemeRawAdLIZIZ2;
        FeedAdPreloadData feedAdPreloadData2;
        TransitionEggInfo transitionEggInfo2;
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject2 = this.H;
        String string = null;
        if (jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("ad_extra_data")) != null) {
            mapLIZJ = C415601cl.LIZJ(jSONObjectOptJSONObject);
        } else {
            mapLIZJ = null;
        }
        JSONObject jSONObject3 = this.H;
        String str = "box";
        if (jSONObject3 != null && (strOptString = jSONObject3.optString("refer", "box")) != null) {
            str = strOptString;
        }
        LJJZ("click", str, mapLIZJ);
        FeedRawAdLogServiceImpl.LJLLI().LJJIZ(this.a.getAweme(), "draw_ad", str, mapLIZJ);
        View rootView = this.a.getRootView();
        if (rootView != null && (context = rootView.getContext()) != null) {
            Aweme aweme = this.a.getAweme();
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.a.getAweme());
            if (awemeRawAdLIZIZ3 != null) {
                openUrl = awemeRawAdLIZIZ3.getOpenUrl();
            } else {
                openUrl = null;
            }
            Context context2 = this.a.getContext();
            if (context2 instanceof Activity) {
                activity = (Activity) context2;
            } else {
                activity = null;
            }
            if (openUrl != null && openUrl.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                if (this.K) {
                    string = openUrl;
                } else {
                    Uri uri = Uri.parse(openUrl);
                    if (i == 1) {
                        Aweme aweme2 = this.a.getAweme();
                        if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (feedAdPreloadData2 = awemeRawAdLIZIZ2.getFeedAdPreloadData()) != null && (transitionEggInfo2 = feedAdPreloadData2.getTransitionEggInfo()) != null) {
                            startFrame2 = transitionEggInfo2.getStartFrame();
                        } else {
                            startFrame2 = 82;
                        }
                        Aweme aweme3 = this.a.getAweme();
                        if (aweme3 == null || (aid = aweme3.getAid()) == null) {
                            aid = "";
                        }
                        if (Intrinsics.areEqual("challenge", uri.getHost())) {
                            string = uri.buildUpon().appendQueryParameter("feed_turnarounds_path", "/lokibox/playable/image/").appendQueryParameter("feed_turnarounds", ProfileManager.VERSION).appendQueryParameter("feed_turnarounds_frame", String.valueOf(startFrame2)).appendQueryParameter("aweme_id", aid).toString();
                        } else {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("feed_turnarounds", 1);
                            jSONObject4.put("feed_turnarounds_frame", startFrame2);
                            jSONObject4.put("feed_turnarounds_view_id", R.id._27_res_0x7f0a04e2);
                            jSONObject4.put("feed_turnarounds_path", "/lokibox/playable/image/");
                            jSONObject4.put("aweme_id", aid);
                            String queryParameter = uri.getQueryParameter("ad_ui_control_params");
                            if (queryParameter != null && queryParameter.length() != 0) {
                                jSONObject = new JSONObject(queryParameter);
                            } else {
                                jSONObject = new JSONObject();
                            }
                            jSONObject.put("feed_turnarounds_params", jSONObject4);
                            Intrinsics.checkNotNull(uri);
                            string = SchemaUtilsKt.removeQueryParameterSafely(uri, "ad_ui_control_params").buildUpon().appendQueryParameter("ad_ui_control_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).toString();
                        }
                    } else {
                        string = openUrl;
                    }
                    Intrinsics.checkNotNull(string);
                }
            }
            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ4 != null) {
                awemeRawAdLIZIZ4.setPageFrom("homepage_hot");
            }
            IAdRouterTaskFactoryService iAdRouterTaskFactoryService = C1555220qSr.LIZ;
            C1554520qRj c1554520qRjLJIIIIZZ = iAdRouterTaskFactoryService.LJIIIIZZ(aweme, "draw_ad");
            if (string != null) {
                C1554600qRr c1554600qRr = c1554520qRjLJIIIIZZ.LIZJ;
                c1554600qRr.getClass();
                c1554600qRr.LIZ = string;
            }
            if (this.f9148J && i == 1 && !this.K) {
                View view = this.C;
                if (view == null) {
                    return;
                }
                Intrinsics.checkNotNull(view);
                ViewCompat.setTransitionName(view, "feed_turnarounds");
                c1554520qRjLJIIIIZZ.LIZIZ.LJIIL = 1;
                C1554140qR7 c1554140qR7 = c1554520qRjLJIIIIZZ.LJIIJJI;
                c1554140qR7.LIZ = 1;
                c1554140qR7.LIZIZ = 1;
                Aweme aweme4 = this.a.getAweme();
                if (aweme4 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4)) != null && (feedAdPreloadData = awemeRawAdLIZIZ.getFeedAdPreloadData()) != null && (transitionEggInfo = feedAdPreloadData.getTransitionEggInfo()) != null) {
                    startFrame = transitionEggInfo.getStartFrame();
                } else {
                    startFrame = 30;
                }
                c1554140qR7.LIZJ = startFrame;
                C1554140qR7 c1554140qR72 = c1554520qRjLJIIIIZZ.LJIIJJI;
                c1554140qR72.LIZLLL = "/lokibox/playable/image/";
                if (activity != null) {
                    View view2 = this.C;
                    Intrinsics.checkNotNull(view2);
                    c1554140qR72.LJ = ActivityOptionsCompat.makeSceneTransitionAnimation(activity, view2, "feed_turnarounds").toBundle();
                }
            }
            iAdRouterTaskFactoryService.LJ(c1554520qRjLJIIIIZZ, context).execute();
            this.G = false;
        }
    }

    public final void LJJZ(String str, String str2, Map map) {
        AwemeRawAd awemeRawAdLIZIZ;
        String string;
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            Long groupId = awemeRawAdLIZIZ.getGroupId();
            if (groupId == null || (string = groupId.toString()) == null) {
                string = "";
            }
            C19818112Zc c19818112ZcLIZJ = iAdLogServiceLJI.LIZJ("draw_ad", str, creativeIdStr, logExtra, string, null, Boolean.TRUE, null);
            c19818112ZcLIZJ.LIZLLL(str2, "refer");
            c19818112ZcLIZJ.LIZ(map);
            c19818112ZcLIZJ.LJIIIZ();
        }
    }
}
