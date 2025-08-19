package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.poi;

import X.AbstractC1078480e3v;
import X.AnonymousClass0341;
import X.C1078470e3u;
import Y.ACListenerS50S0100000_13;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.familiar.friends_story.card.view.Story2FlowCardTagLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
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
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class Story2FeedCustomPoiModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "Story2FeedCustomPoiModule";
    }

    public Story2FeedCustomPoiModule() {
        super(R.id.y9c);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AbstractC1078480e3v() { // from class: X.0e3s
            public Story2FlowCardTagLayout n;

            @Override // X.AbstractC1078480e3v
            public final void U(C1078470e3u c1078470e3u) {
                super.U(c1078470e3u);
            }

            @Override // X.AbstractC1078480e3v
            public final void initView(View rootView) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Story2FlowCardTagLayout story2FlowCardTagLayout = (Story2FlowCardTagLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.jca);
                this.n = story2FlowCardTagLayout;
                try {
                    X(story2FlowCardTagLayout);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.fri2.car.q.p.sto20", "trumvtagvsty", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
                }
            }

            public static void X(Story2FlowCardTagLayout story2FlowCardTagLayout) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (story2FlowCardTagLayout == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(story2FlowCardTagLayout, R.id.zy6)) == null) {
                    return;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(story2FlowCardTagLayout, R.id.rw0);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    int iSp2px = UnitUtils.sp2px(2.0d);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(iSp2px, iSp2px, iSp2px, iSp2px);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.m_9);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams().height = UnitUtils.sp2px(18.0d);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams().width = UnitUtils.sp2px(18.0d);
                    ViewExtensionFunctionsKt.setMarginCompat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 0, 0, UnitUtils.sp2px(6.0d), 0);
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._2qr_res_0x7f0abaaf);
                if (textView != null) {
                    textView.getLayoutParams().height = UnitUtils.sp2px(18.0d);
                    textView.setTextSize(2, 12.0f);
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextSecondary));
                    ViewExtensionFunctionsKt.setMarginCompat(textView, 0, 0, UnitUtils.sp2px(2.0d), 0);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.j4j);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams().height = UnitUtils.sp2px(12.0d);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams().width = UnitUtils.sp2px(12.0d);
                    ViewExtensionFunctionsKt.setMarginCompat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, UnitUtils.sp2px(3.0d), 0, 0, 0);
                }
            }

            @Override // X.AbstractC1078480e3v
            public final void T(C1078470e3u c1078470e3u) throws JSONException {
                PoiExtJsonStruct poiExtJsonStruct;
                PoiItemExtStruct poiItemExtStruct;
                PoiItemAnchorInfo poiItemAnchorInfo;
                UrlStruct poiIconLightUrl;
                List<String> urlListImpl;
                int pageType;
                super.T(c1078470e3u);
                JSONObject jSONObject = new JSONObject();
                String requestId = null;
                try {
                    Aweme aweme = this.j;
                    if (aweme != null) {
                        requestId = aweme.getRequestId();
                    }
                    jSONObject.put("request_id", requestId);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.fri2.car.q.p.sto20", "bipoitagv", "org/json/JSONException", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                }
                Story2FlowCardTagLayout story2FlowCardTagLayout = this.n;
                if (story2FlowCardTagLayout != null) {
                    story2FlowCardTagLayout.setVisibility(0);
                }
                Story2FlowCardTagLayout story2FlowCardTagLayout2 = this.n;
                if (story2FlowCardTagLayout2 != null) {
                    FeedParam feedParam = this.g.h;
                    if (feedParam != null) {
                        pageType = feedParam.getPageType();
                    } else {
                        pageType = 0;
                    }
                    story2FlowCardTagLayout2.setPageType(pageType);
                }
                Aweme aweme2 = this.j;
                if (aweme2 != null) {
                    PoiStruct poiStruct = aweme2.getPoiStruct();
                    if (poiStruct != null && !TiktokSkinHelper.isNightMode() && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null && (poiIconLightUrl = poiItemAnchorInfo.getPoiIconLightUrl()) != null && StringExtKt.isNotNullOrEmpty(poiIconLightUrl.getUriImpl()) && (urlListImpl = poiIconLightUrl.getUrlListImpl()) != null && !urlListImpl.isEmpty()) {
                        poiStruct.iconOnEntry = C2227308hI.LIZJ(poiIconLightUrl.getUriImpl(), poiIconLightUrl.getUrlListImpl());
                    }
                    Story2FlowCardTagLayout story2FlowCardTagLayout3 = this.n;
                    if (story2FlowCardTagLayout3 != null) {
                        Aweme aweme3 = this.j;
                        Context context = this.d;
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                        story2FlowCardTagLayout3.LJ(aweme3, (Activity) context, this.h, jSONObject);
                    }
                    Aweme aweme4 = this.j;
                    if (aweme4 != null) {
                        C1CYZ.LIZIZ.LIZIZ(aweme4, this.h);
                    }
                    Story2FlowCardTagLayout story2FlowCardTagLayout4 = this.n;
                    if (story2FlowCardTagLayout4 != null) {
                        story2FlowCardTagLayout4.r = new ACListenerS50S0100000_13(this, 303);
                    }
                }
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d10e0, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
