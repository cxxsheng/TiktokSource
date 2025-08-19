package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.poi;

import X.AbstractC1078480e3v;
import X.AnonymousClass0341;
import X.C1078470e3u;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.SimpleShopSeedingModel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class Story2FeedPoiModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "Story2FeedPoiModule";
    }

    public Story2FeedPoiModule() {
        super(R.id.y9c);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AbstractC1078480e3v() { // from class: X.0e3r
            public FollowFeedTagLayout2 n;
            public TextView o;
            public View p;
            public TextView q;
            public View r;
            public TextView s;

            @Override // X.AbstractC1078480e3v
            public final void U(C1078470e3u c1078470e3u) {
                super.U(c1078470e3u);
            }

            @Override // X.AbstractC1078480e3v
            public final void initView(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                this.n = (FollowFeedTagLayout2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.jca);
                this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._2_x_res_0x7f0abe05);
                this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.pry);
                this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x9__res_0x7f0a9e2e);
                this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x9_);
                this.s = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._2_v_res_0x7f0abe03);
            }

            @Override // X.AbstractC1078480e3v
            public final void T(C1078470e3u c1078470e3u) throws JSONException {
                AwemeStatus status;
                Aweme aweme;
                PoiExtJsonStruct poiExtJsonStruct;
                PoiItemExtStruct poiItemExtStruct;
                PoiItemAnchorInfo poiItemAnchorInfo;
                UrlStruct poiIconLightUrl;
                List<String> urlListImpl;
                int pageType;
                String requestId;
                super.T(c1078470e3u);
                JSONObject jSONObject = new JSONObject();
                SimpleShopSeedingModel simpleShopSeedingModelLJIIIIZZ = null;
                try {
                    Aweme aweme2 = this.j;
                    if (aweme2 != null) {
                        requestId = aweme2.getRequestId();
                    } else {
                        requestId = null;
                    }
                    jSONObject.put("request_id", requestId);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.fri2.car.q.p.sto56", "bipoitagv", "org/json/JSONException", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                }
                FollowFeedTagLayout2 followFeedTagLayout2 = this.n;
                if (followFeedTagLayout2 != null) {
                    followFeedTagLayout2.setVisibility(0);
                }
                FollowFeedTagLayout2 followFeedTagLayout22 = this.n;
                if (followFeedTagLayout22 != null) {
                    FeedParam feedParam = this.g.h;
                    if (feedParam != null) {
                        pageType = feedParam.getPageType();
                    } else {
                        pageType = 0;
                    }
                    followFeedTagLayout22.setPageType(pageType);
                }
                Aweme aweme3 = this.j;
                boolean z = true;
                if (aweme3 != null) {
                    PoiStruct poiStruct = aweme3.getPoiStruct();
                    if (poiStruct != null && !TiktokSkinHelper.isNightMode() && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null && (poiIconLightUrl = poiItemAnchorInfo.getPoiIconLightUrl()) != null && StringExtKt.isNotNullOrEmpty(poiIconLightUrl.getUriImpl()) && (urlListImpl = poiIconLightUrl.getUrlListImpl()) != null && !urlListImpl.isEmpty()) {
                        poiStruct.iconOnEntry = C2227308hI.LIZJ(poiIconLightUrl.getUriImpl(), poiIconLightUrl.getUrlListImpl());
                    }
                    FollowFeedTagLayout2 followFeedTagLayout23 = this.n;
                    if (followFeedTagLayout23 != null) {
                        Aweme aweme4 = this.j;
                        Context context = this.d;
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                        followFeedTagLayout23.LJ(aweme4, (Activity) context, this.h, jSONObject);
                    }
                }
                Aweme aweme5 = this.j;
                if (aweme5 == null || (status = aweme5.getStatus()) == null || !status.isWithGoods() || (aweme = this.j) == null || aweme.getPromotion() == null) {
                    z = false;
                }
                Aweme aweme6 = this.j;
                if (aweme6 != null) {
                    simpleShopSeedingModelLJIIIIZZ = AwemeUtilKt.LJIIIIZZ(aweme6);
                }
                if (z) {
                    TextView textView = this.o;
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    View view = this.p;
                    if (view != null) {
                        view.setVisibility(8);
                        return;
                    }
                    return;
                }
                if (simpleShopSeedingModelLJIIIIZZ != null && !TextUtils.isEmpty(simpleShopSeedingModelLJIIIIZZ.getTitle())) {
                    TextView textView2 = this.o;
                    if (textView2 != null) {
                        textView2.setVisibility(8);
                    }
                    View view2 = this.p;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    TextView textView3 = this.s;
                    if (textView3 != null) {
                        textView3.setText(simpleShopSeedingModelLJIIIIZZ.getTitle());
                    }
                    if (!TextUtils.isEmpty(simpleShopSeedingModelLJIIIIZZ.getSeedTag())) {
                        TextView textView4 = this.q;
                        if (textView4 != null) {
                            textView4.setVisibility(0);
                        }
                        View view3 = this.r;
                        if (view3 != null) {
                            view3.setVisibility(0);
                        }
                        TextView textView5 = this.q;
                        if (textView5 == null) {
                            return;
                        }
                        textView5.setText(simpleShopSeedingModelLJIIIIZZ.getSeedTag());
                        return;
                    }
                    TextView textView6 = this.q;
                    if (textView6 != null) {
                        textView6.setVisibility(8);
                    }
                    View view4 = this.r;
                    if (view4 == null) {
                        return;
                    }
                    view4.setVisibility(8);
                    return;
                }
                TextView textView7 = this.o;
                if (textView7 != null) {
                    textView7.setVisibility(8);
                }
                View view5 = this.p;
                if (view5 == null) {
                    return;
                }
                view5.setVisibility(8);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (!(qModel instanceof C1078470e3u)) {
            return 8;
        }
        C1078470e3u c1078470e3u = (C1078470e3u) qModel;
        if (AnonymousClass0341.LIZIZ(c1078470e3u.b)) {
            return AnonymousClass0341.LIZ(c1078470e3u.b, "poi_module");
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d10e7, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
