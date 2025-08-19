package com.ss.android.ugc.aweme.ad.search;

import X.C05FA;
import X.C0XNL;
import X.C0YUL;
import X.C0YUT;
import X.C1554350qRS;
import X.C21400218iD;
import X.C875460YFx;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.search.AdTextProgressButton;
import com.ss.android.ugc.aweme.ad.search.SearchAdItemView;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS150S1200000_21;
import kotlin.jvm.internal.ALambdaS197S1100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAdItemView extends C05FA implements View.OnClickListener {
    public Map<Integer, View> c;
    public final View d;
    public boolean e;
    public boolean f;
    public C0YUL g;
    public int h;

    @Override // X.C05FA, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        LJI();
        LIZJ();
    }

    @Override // X.C05F7
    public View getTitleView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id._0ve_res_0x7f0aaed5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C05FA, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJI();
        this.f = false;
    }

    public final void LIZIZ() {
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 16.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 2.0f);
        setPadding(iDip2Px, 0, iDip2Px, 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) LIZ(R.id.gdf).getLayoutParams();
        if (marginLayoutParams != null) {
            marginLayoutParams.setMargins(0, 0, 0, iDip2Px2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id.gdf), marginLayoutParams);
    }

    public final void LJI() {
        AwemeRawAd awemeRawAd = getAwemeRawAd();
        if (awemeRawAd != null && this.e) {
            this.e = false;
            this.g = null;
            AppDownloadServiceDelegate.LJIIL().LJIIJ().unbind(awemeRawAd.getDownloadUrl(), hashCode());
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0YUL] */
    public final void LIZJ() {
        AwemeRawAd awemeRawAd = getAwemeRawAd();
        if (awemeRawAd != null && !this.e) {
            this.e = true;
            if (this.g == null) {
                this.g = new DownloadStatusChangeListener() { // from class: X.0YUL
                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onIdle() {
                        SearchAdItemView searchAdItemView = this.a;
                        searchAdItemView.h = 0;
                        ((AdTextProgressButton) searchAdItemView.LIZ(R.id.u2c)).onIdle();
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadFailed(DownloadShortInfo shortInfo) throws Resources.NotFoundException {
                        Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                        SearchAdItemView searchAdItemView = this.a;
                        searchAdItemView.h = 4;
                        ((AdTextProgressButton) searchAdItemView.LIZ(R.id.u2c)).onDownloadFailed(shortInfo);
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadFinished(DownloadShortInfo shortInfo) throws Resources.NotFoundException {
                        Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                        SearchAdItemView searchAdItemView = this.a;
                        searchAdItemView.h = 5;
                        ((AdTextProgressButton) searchAdItemView.LIZ(R.id.u2c)).onDownloadFinished(shortInfo);
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onInstalled(DownloadShortInfo shortInfo) throws Resources.NotFoundException {
                        Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                        SearchAdItemView searchAdItemView = this.a;
                        searchAdItemView.h = 6;
                        ((AdTextProgressButton) searchAdItemView.LIZ(R.id.u2c)).onInstalled(shortInfo);
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadActive(DownloadShortInfo shortInfo, int i) {
                        Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                        SearchAdItemView searchAdItemView = this.a;
                        searchAdItemView.h = 2;
                        ((AdTextProgressButton) searchAdItemView.LIZ(R.id.u2c)).onDownloadActive(shortInfo, i);
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadPaused(DownloadShortInfo shortInfo, int i) throws Resources.NotFoundException {
                        Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                        SearchAdItemView searchAdItemView = this.a;
                        searchAdItemView.h = 3;
                        ((AdTextProgressButton) searchAdItemView.LIZ(R.id.u2c)).onDownloadPaused(shortInfo, i);
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
                        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                        SearchAdItemView searchAdItemView = this.a;
                        searchAdItemView.h = 1;
                        ((AdTextProgressButton) searchAdItemView.LIZ(R.id.u2c)).onDownloadStart(downloadModel, downloadController);
                    }
                };
            }
            ITTDownloader iTTDownloaderLJIIJ = AppDownloadServiceDelegate.LJIIL().LJIIJ();
            Context context = getContext();
            int iHashCode = hashCode();
            C0YUL c0yul = this.g;
            AdDownloadModel adDownloadModelCreateDownloadModel = AppDownloadServiceDelegate.LJIIL().getDownloadDepend().createDownloadModel(getContext(), awemeRawAd);
            if (adDownloadModelCreateDownloadModel != null) {
                adDownloadModelCreateDownloadModel.setSdkMonitorScene("ad_search_download_item");
            } else {
                adDownloadModelCreateDownloadModel = null;
            }
            iTTDownloaderLJIIJ.bind(context, iHashCode, c0yul, adDownloadModelCreateDownloadModel);
        }
    }

    @Override // X.C05FA, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        String string;
        String string2;
        super.onAttachedToWindow();
        AwemeRawAd awemeRawAd = getAwemeRawAd();
        if (awemeRawAd == null) {
            return;
        }
        LIZJ();
        if (!this.f && getVisibility() == 0) {
            ISearchAdDataService iSearchAdDataServiceLJI = SearchAdDataService.LJI();
            Long creativeId = awemeRawAd.getCreativeId();
            if (creativeId != null) {
                string = creativeId.toString();
            } else {
                string = null;
            }
            iSearchAdDataServiceLJI.LJFF(System.currentTimeMillis(), string);
            Long creativeId2 = awemeRawAd.getCreativeId();
            if (creativeId2 == null || (string2 = creativeId2.toString()) == null) {
                string2 = "";
            }
            C0YUT.LIZIZ("show", string2, "card", awemeRawAd.getLogExtra());
            C875460YFx.LIZJ(awemeRawAd);
        }
        this.f = true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZLLL(this, view);
        } else {
            OperateMonitor.onClick(view, SearchAdItemView.class.getName());
            LIZLLL(this, view);
        }
    }

    public final View LIZ(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C05FA, X.C05F7, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.sea.sea438", "com_ss_android_ugc_aweme_ad_search_SearchAdItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAdItemView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new LinkedHashMap();
        setOrientation(1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d20d3, this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        LIZIZ();
    }

    public static void LIZLLL(SearchAdItemView searchAdItemView, View view) {
        String simpleName;
        if (view == null) {
            searchAdItemView.getClass();
        } else {
            AwemeRawAd awemeRawAd = searchAdItemView.getAwemeRawAd();
            if (awemeRawAd != null) {
                int id = view.getId();
                if (id == R.id.a00) {
                    Context context = searchAdItemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    searchAdItemView.LJFF(context, awemeRawAd, "card_photo");
                } else if (id == R.id.a02) {
                    Context context2 = searchAdItemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    searchAdItemView.LJFF(context2, awemeRawAd, "card_name");
                } else if (id != R.id.a0z && id != R.id.vey) {
                    if (id == R.id.gdf) {
                        Context context3 = searchAdItemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        searchAdItemView.LJFF(context3, awemeRawAd, "card");
                    } else if (id == R.id.u2c) {
                        Context context4 = searchAdItemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        searchAdItemView.LJ(context4, awemeRawAd, true, "card_download_button");
                    }
                } else {
                    Context context5 = searchAdItemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    searchAdItemView.LJFF(context5, awemeRawAd, "card_title");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(searchAdItemView.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.sea.sea438", "com_ss_android_ugc_aweme_ad_search_SearchAdItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJFF(Context context, AwemeRawAd awemeRawAd, String str) {
        String string;
        LJ(context, awemeRawAd, false, str);
        Long creativeId = awemeRawAd.getCreativeId();
        if (creativeId == null || (string = creativeId.toString()) == null) {
            string = "";
        }
        C0YUT.LIZ(string, str, awemeRawAd.getLogExtra());
        C875460YFx.LIZ(awemeRawAd);
    }

    public final void LJ(Context context, AwemeRawAd awemeRawAd, boolean z, String str) {
        if (z) {
            IAdRouterTaskFactoryService iAdRouterTaskFactoryServiceLIZLLL = C21400218iD.LIZLLL();
            Aweme aweme = new Aweme();
            AwemeRawAdExtensions.LJIJI(aweme, awemeRawAd);
            aweme.setAd(true);
            C21400218iD.LIZJ();
            ((AdRouterTaskFactoryServiceImpl) iAdRouterTaskFactoryServiceLIZLLL).LJIILL(context, C1554350qRS.LIZ.LIZ(aweme, str, "result_ad"), new ALambdaS197S1100000_21(awemeRawAd, str, 0), new ALambdaS150S1200000_21(this, awemeRawAd, str, 0)).execute();
            return;
        }
        IAdRouterTaskFactoryService iAdRouterTaskFactoryServiceLIZLLL2 = C21400218iD.LIZLLL();
        Aweme aweme2 = new Aweme();
        AwemeRawAdExtensions.LJIJI(aweme2, awemeRawAd);
        aweme2.setAd(true);
        C21400218iD.LIZJ();
        ((AdRouterTaskFactoryServiceImpl) iAdRouterTaskFactoryServiceLIZLLL2).LJIIJJI(C1554350qRS.LIZ.LIZ(aweme2, str, "result_ad"), context).execute();
    }
}
