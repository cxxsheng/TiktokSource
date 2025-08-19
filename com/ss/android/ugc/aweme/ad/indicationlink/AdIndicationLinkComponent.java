package com.ss.android.ugc.aweme.ad.indicationlink;

import X.C0G0D;
import X.C146D;
import X.C1554270qRK;
import X.C1567550qmk;
import X.C1572910qvO;
import X.C193O;
import X.C193P;
import X.C193T;
import X.C193Z;
import X.C194A;
import X.C19779812Kj;
import X.C19818112Zc;
import X.C21400218iD;
import X.C21401518iQ;
import X.C21403118ig;
import X.C21430818n9;
import X.C501040Je7;
import X.C951690alQ;
import X.InterfaceC1572150quA;
import X.InterfaceC215190193h;
import X.InterfaceC215195193m;
import X.InterfaceC944310aZW;
import Y.AObjectS181S0100000_44;
import Y.AObjectS95S0200000_44;
import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService;
import com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationLinkComponent;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.SendTrackServiceImpl;
import com.ss.android.ugc.aweme.feed.model.AppRawData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeUrl;
import com.ss.android.ugc.aweme.feed.model.BoxData;
import com.ss.android.ugc.aweme.feed.model.IndicatorData;
import com.ss.android.ugc.aweme.feed.model.NewButtonInfo;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS981S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes40.dex */
public final class AdIndicationLinkComponent extends BaseAdFeedComponent {
    public C193P A;
    public boolean B;
    public C21403118ig C;
    public C194A D;
    public C1572910qvO E;
    public boolean F;
    public final AObjectS181S0100000_44 G;
    public final AObjectS95S0200000_44 H;
    public final AObjectS181S0100000_44 I;

    /* renamed from: J, reason: collision with root package name */
    public final C193O f8507J;
    public final C21430818n9 K;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.INDICATION_LINK;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        QArchLiveData<Object> qArchLiveData;
        QArchLiveData<Object> qArchLiveData2;
        super.LJJJJL();
        C1572910qvO c1572910qvO = this.E;
        if (c1572910qvO != null && (qArchLiveData2 = c1572910qvO.n) != null) {
            qArchLiveData2.removeObserver(this.H);
        }
        C21403118ig c21403118ig = this.C;
        if (c21403118ig != null && (qArchLiveData = c21403118ig.a) != null) {
            qArchLiveData.removeObserver(this.I);
        }
    }

    public final void LJJLIIIJLLLLLLLZ() {
        Context context = this.a.getContext();
        C193P c193p = this.A;
        if (c193p != null) {
            c193p.setTranslationX(-UIUtils.dip2Px(context, 260.0f));
        }
        C193P c193p2 = this.A;
        if (c193p2 != null) {
            c193p2.setVisibility(4);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        C194A c194a;
        QArchLiveData<Object> qArchLiveData;
        IndicatorData indicatorData;
        AwemeUrl boxUrl;
        List<String> urlList;
        super.LJJJJJL();
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.a.getAweme());
        if (awemeRawAdLIZIZ != null && (indicatorData = awemeRawAdLIZIZ.getIndicatorData()) != null && (boxUrl = indicatorData.getBoxUrl()) != null && (urlList = boxUrl.getUrlList()) != null) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AdIndicationLinkComponent$requestData$1(urlList, this, null), 2, null);
        }
        Fragment fragment = this.a.getFragment();
        if (fragment != null && (c194a = this.D) != null && (qArchLiveData = c194a.c) != null) {
            qArchLiveData.observe(fragment, this.G);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        QArchLiveData<Object> qArchLiveData;
        AdIndicationStateContext stateContext;
        super.LJJJJLI();
        C193P c193p = this.A;
        if (c193p != null && (stateContext = c193p.getStateContext()) != null) {
            stateContext.LJIIIZ = null;
        }
        C194A c194a = this.D;
        if (c194a != null && (qArchLiveData = c194a.c) != null) {
            qArchLiveData.removeObserver(this.G);
        }
        C193P c193p2 = this.A;
        if (c193p2 != null) {
            AdIndicationStateContext adIndicationStateContext = c193p2.h;
            Collection<C193Z> collectionValues = adIndicationStateContext.LJJIJ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                ((C193Z) it.next()).LJFF();
            }
            adIndicationStateContext.LJ = "IdleState";
            adIndicationStateContext.LJIIJJI = false;
            c193p2.setAlpha(1.0f);
            ((SmartImageView) c193p2.LIZ(R.id.ook)).setImageDisplayListener(null);
            ((SmartImageView) c193p2.LIZ(R.id.v_q)).setImageDisplayListener(null);
            c193p2.setLinkState(1);
        }
        LJJLIIIJLLLLLLLZ();
        this.B = false;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        FragmentActivity activity;
        C21403118ig c21403118ig;
        C1572910qvO c1572910qvO;
        QArchLiveData<Object> qArchLiveData;
        QArchLiveData<Object> qArchLiveData2;
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        if (fragment == null || (activity = fragment.getActivity()) == null || this.a.getAweme() == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.z2);
        C194A c194a = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.a.getFragment(), null, true);
        if (viewModelProviderLIZ != null) {
            c21403118ig = (C21403118ig) viewModelProviderLIZ.get(C21403118ig.class);
        } else {
            c21403118ig = null;
        }
        this.C = c21403118ig;
        ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(this.a.getFragment(), null, true);
        if (viewModelProviderLIZ2 != null) {
            c1572910qvO = (C1572910qvO) viewModelProviderLIZ2.get(C1572910qvO.class);
        } else {
            c1572910qvO = null;
        }
        this.E = c1572910qvO;
        ViewModelProvider viewModelProviderLIZ3 = C951690alQ.LIZ(this.a.getFragment(), null, true);
        if (viewModelProviderLIZ3 != null) {
            c194a = (C194A) viewModelProviderLIZ3.get(C194A.class);
        }
        this.D = c194a;
        if (this.A == null) {
            Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.widget.FrameLayout");
            C193P c193p = new C193P(activity);
            this.A = c193p;
            viewGroup.addView(c193p);
        }
        C193P c193p2 = this.A;
        if (c193p2 != null) {
            c193p2.LIZIZ(this.a);
            c193p2.setIndicationLinkVM(this.C);
            c193p2.setClickCallback(this.f8507J);
            c193p2.setImageLoadCallback(this.K);
            LJJLIIIJLLLLLLLZ();
        }
        Fragment fragment2 = this.a.getFragment();
        if (fragment2 == null) {
            return;
        }
        C1572910qvO c1572910qvO2 = this.E;
        if (c1572910qvO2 != null && (qArchLiveData2 = c1572910qvO2.n) != null) {
            qArchLiveData2.observe(fragment2, this.H);
        }
        C21403118ig c21403118ig2 = this.C;
        if (c21403118ig2 != null && (qArchLiveData = c21403118ig2.a) != null) {
            qArchLiveData.observe(fragment2, this.I);
        }
    }

    public final void LJJLIIIJJIZ() {
        String strLIZIZ;
        long jLongValue;
        Context context = this.a.getContext();
        Aweme aweme = this.a.getAweme();
        if (aweme == null || AwemeRawAdExtensions.LIZIZ(aweme) == null) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        Intrinsics.checkNotNull(awemeRawAdLIZIZ);
        C1554270qRK c1554270qRK = new C1554270qRK();
        c1554270qRK.LJ(aweme);
        c1554270qRK.LIZ.LIZ.LJI = 2;
        c1554270qRK.LJIJ(awemeRawAdLIZIZ.getOpenUrl());
        c1554270qRK.LJIILLIIL(awemeRawAdLIZIZ.getMicroAppUrl());
        InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
        if (interfaceC1572150quALIZ != null) {
            strLIZIZ = interfaceC1572150quALIZ.LIZIZ(awemeRawAdLIZIZ.getOpenUrl());
        } else {
            strLIZIZ = null;
        }
        c1554270qRK.LJIIZILJ(strLIZIZ);
        c1554270qRK.LJJIFFI(awemeRawAdLIZIZ.getWebUrl());
        c1554270qRK.LJJI(awemeRawAdLIZIZ.getWebTitle());
        Long creativeId = awemeRawAdLIZIZ.getCreativeId();
        long jLongValue2 = 0;
        if (creativeId != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        c1554270qRK.LJI(jLongValue);
        c1554270qRK.LJIILL(awemeRawAdLIZIZ.getLogExtra());
        Long groupId = awemeRawAdLIZIZ.getGroupId();
        if (groupId != null) {
            jLongValue2 = groupId.longValue();
        }
        c1554270qRK.LJIILIIL(jLongValue2);
        AdRouterTaskFactoryServiceImpl.LJIILIIL().LIZ(c1554270qRK.LIZ, context).execute();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        C193P c193p = this.A;
        if (c193p != null) {
            c193p.LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJ(String str) {
        super.LJJJJJ(str);
        LJJLIIIJLLLLLLLZ();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJ(String str) {
        super.LJJJ(str);
        C193P c193p = this.A;
        if (c193p != null) {
            AdIndicationStateContext adIndicationStateContext = c193p.h;
            adIndicationStateContext.LJJIJ.get(adIndicationStateContext.LJ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.193O] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.18n9] */
    public AdIndicationLinkComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.G = new AObjectS181S0100000_44(this, 62);
        this.H = new AObjectS95S0200000_44(this, provider, 4);
        this.I = new AObjectS181S0100000_44(this, 61);
        this.f8507J = new InterfaceC215190193h() { // from class: X.193O
            @Override // X.InterfaceC215190193h
            public final void LIZIZ() {
                this.LIZ.LJJLIIIJL("picture");
                this.LIZ.LJJLIIIJJIZ();
            }

            @Override // X.InterfaceC215190193h
            public final void LIZJ() {
                this.LIZ.LJJLIIIJL(MiPushMessage.KEY_TITLE);
                this.LIZ.LJJLIIIJJIZ();
            }

            @Override // X.InterfaceC215190193h
            public final void LIZLLL() {
                this.LIZ.LJJLIIIJL("name");
                this.LIZ.LJJLIIIJJIZ();
            }

            @Override // X.InterfaceC215190193h
            public final void LJ() {
                this.LIZ.LJJLIIIJL("blank");
                this.LIZ.LJJLIIIJJIZ();
            }

            @Override // X.InterfaceC215190193h
            public final void LIZ() {
                AwemeRawAd awemeRawAdLIZIZ;
                IndicatorData indicatorData;
                NewButtonInfo conversionArea;
                AppRawData appData;
                this.LIZ.LJJLIIIJL("action");
                Aweme aweme = this.LIZ.a.getAweme();
                if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (indicatorData = awemeRawAdLIZIZ.getIndicatorData()) != null && (conversionArea = indicatorData.getConversionArea()) != null && (appData = conversionArea.getAppData()) != null) {
                    IAdAppDownloadService iAdAppDownloadServiceLJIIL = AppDownloadServiceDelegate.LJIIL();
                    if (iAdAppDownloadServiceLJIIL != null) {
                        InterfaceC19773912Ic downloadDepend = iAdAppDownloadServiceLJIIL.getDownloadDepend();
                        appData.getEventTag();
                        AdDownloadEventConfig adDownloadEventConfigLJIILIIL = downloadDepend.LJIILIIL(awemeRawAdLIZIZ);
                        iAdAppDownloadServiceLJIIL.getDownloadDepend().LJIIL(adDownloadEventConfigLJIILIIL, "indication_link");
                        ITTDownloader iTTDownloaderLJIIJ = iAdAppDownloadServiceLJIIL.LJIIJ();
                        String downloadUrl = appData.getDownloadUrl();
                        long jLJII = C0G0D.LJII(awemeRawAdLIZIZ.getCreativeId());
                        AdDownloadController adDownloadControllerLJIJ = AppDownloadServiceDelegate.LJIIL().getDownloadDepend().LJIJ(appData.getDownloadMode(), appData.getLogExtra());
                        Intrinsics.checkNotNullExpressionValue(adDownloadControllerLJIJ, "createDownloadController(...)");
                        iTTDownloaderLJIIJ.action(downloadUrl, jLJII, 2, adDownloadEventConfigLJIILIIL, adDownloadControllerLJIJ);
                        return;
                    }
                    return;
                }
                this.LIZ.LJJLIIIJJIZ();
            }

            @Override // X.InterfaceC215190193h
            public final void LJFF() {
                AwemeRawAd awemeRawAdLIZIZ;
                AwemeRawAd awemeRawAdLIZIZ2;
                AdIndicationLinkComponent adIndicationLinkComponent = this.LIZ;
                adIndicationLinkComponent.getClass();
                IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                Aweme aweme = adIndicationLinkComponent.a.getAweme();
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "click", null);
                c19818112ZcLJ.LIZLLL("instruction", "refer");
                c19818112ZcLJ.LJIIIZ();
                Aweme aweme2 = adIndicationLinkComponent.a.getAweme();
                if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                    ((SendTrackServiceImpl) C21400218iD.LJIIIIZZ()).LJ(awemeRawAdLIZIZ2.getClickTrackUrlList(), awemeRawAdLIZIZ2.getLogExtra(), C0G0D.LJII(awemeRawAdLIZIZ2.getCreativeId()));
                }
                this.LIZ.LJJLIIIJJIZ();
            }
        };
        this.K = new InterfaceC215195193m() { // from class: X.18n9
            @Override // X.InterfaceC215195193m
            public final void onComplete() {
            }

            @Override // X.InterfaceC215195193m
            public final void onFailed() {
                AwemeRawAd awemeRawAdLIZIZ;
                AdIndicationLinkComponent adIndicationLinkComponent = this.LIZ;
                if (!adIndicationLinkComponent.B) {
                    adIndicationLinkComponent.B = true;
                    IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                    Aweme aweme = adIndicationLinkComponent.a.getAweme();
                    if (aweme != null) {
                        awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    } else {
                        awemeRawAdLIZIZ = null;
                    }
                    C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow_fail", null);
                    c19818112ZcLJ.LIZLLL("instruction", "refer");
                    c19818112ZcLJ.LJIIIZ();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        boolean z = command.LIZ;
        if (!z) {
            if (this.F) {
                C193P c193p = this.A;
                if (c193p != null) {
                    c193p.setVisibility(0);
                }
                this.F = z;
                return;
            }
            return;
        }
        C193P c193p2 = this.A;
        if (c193p2 == null || c193p2.getVisibility() != 0) {
            return;
        }
        C193P c193p3 = this.A;
        if (c193p3 != null) {
            c193p3.setVisibility(8);
        }
        this.F = z;
    }

    public final void LJJLIIIJLJLI(String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow", null);
        c19818112ZcLJ.LIZLLL(str, "refer");
        c19818112ZcLJ.LJIIIZ();
    }

    public final void LJJLIIIJL(String clickType) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "click", null);
        c19818112ZcLJ.LIZLLL("button", "refer");
        c19818112ZcLJ.LIZJ(clickType, "click_type");
        c19818112ZcLJ.LJIIIZ();
        Aweme aweme2 = this.a.getAweme();
        if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            ((SendTrackServiceImpl) C21400218iD.LJIIIIZZ()).LJ(awemeRawAdLIZIZ2.getClickTrackUrlList(), awemeRawAdLIZIZ2.getLogExtra(), C0G0D.LJII(awemeRawAdLIZIZ2.getCreativeId()));
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJI(String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        IndicatorData indicatorData;
        Number numberValueOf;
        int showButtonSeconds;
        int i;
        BoxData indicatorStartBox;
        super.LJJJJI(str);
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (indicatorData = awemeRawAdLIZIZ.getIndicatorData()) != null && indicatorData.getIndicatorStartBox() != null) {
            IndicatorData indicatorData2 = awemeRawAdLIZIZ.getIndicatorData();
            if (indicatorData2 != null && (indicatorStartBox = indicatorData2.getIndicatorStartBox()) != null) {
                numberValueOf = Integer.valueOf(indicatorStartBox.getTimestampMS());
            } else {
                numberValueOf = 0L;
            }
            AdFeedPlayerVM adFeedPlayerVM = this.d;
            if (adFeedPlayerVM != null) {
                adFeedPlayerVM.Yk1(new C501040Je7(str, numberValueOf.longValue(), 0, new ALambdaS981S0100000_44(this, 10), null, 20), true);
            }
            if (C1567550qmk.LIZIZ(awemeRawAdLIZIZ)) {
                AdLynxContainerModel adLynxContainerModelLIZ = C1567550qmk.LIZ(awemeRawAdLIZIZ.getAdLynxContainerModel());
                if (adLynxContainerModelLIZ != null) {
                    showButtonSeconds = adLynxContainerModelLIZ.getShowButtonSeconds();
                } else {
                    showButtonSeconds = 0;
                }
                int iIntValue = numberValueOf.intValue() / 1000;
                if (iIntValue > showButtonSeconds) {
                    i = 3000;
                } else if (iIntValue == showButtonSeconds) {
                    i = ReportExperiment.REPORT_RANDOM_MAX;
                } else if (iIntValue == showButtonSeconds - 1) {
                    i = 5000;
                } else {
                    i = (showButtonSeconds - iIntValue) * 1000;
                }
                AdFeedPlayerVM adFeedPlayerVM2 = this.d;
                if (adFeedPlayerVM2 != null) {
                    adFeedPlayerVM2.Yk1(new C501040Je7(str, numberValueOf.longValue() + i, 0, new ALambdaS981S0100000_44(this, 11), null, 20), true);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        if (i == 1) {
            C193P c193p = this.A;
            if (c193p != null) {
                AdIndicationStateContext adIndicationStateContext = c193p.h;
                if (adIndicationStateContext.LJFF == null && !Intrinsics.areEqual(adIndicationStateContext.LJ, "IdleState") && !Intrinsics.areEqual(adIndicationStateContext.LJ, "ConversionAreaState") && !Intrinsics.areEqual(adIndicationStateContext.LJ, "FinishState")) {
                    C193T c193t = adIndicationStateContext.LJIIIZ;
                    if (c193t != null) {
                        c193t.LJI(true);
                    } else {
                        adIndicationStateContext.LJIIL.setVisibility(8);
                        adIndicationStateContext.LJIILIIL.setVisibility(8);
                        adIndicationStateContext.LJIJJLI.setPivotX(r1.getWidth() / 2);
                        adIndicationStateContext.LJIJJLI.setPivotY(r1.getHeight() / 2);
                        adIndicationStateContext.LJIJJLI.setScaleX(0.642f);
                        adIndicationStateContext.LJIJJLI.setScaleY(0.642f);
                        adIndicationStateContext.LJIJJLI.setAlpha(1.0f);
                        adIndicationStateContext.LJIJJLI.setTranslationX(AdIndicationStateContext.LIZIZ(-2.0f));
                        adIndicationStateContext.LJIJJ.setVisibility(8);
                        adIndicationStateContext.LJIJI.setClickable(true);
                        adIndicationStateContext.LJIJ.setVisibility(4);
                        adIndicationStateContext.LJIJJLI.setVisibility(0);
                        adIndicationStateContext.LJIIZILJ.setVisibility(4);
                        adIndicationStateContext.LJIILLIIL.setVisibility(4);
                        adIndicationStateContext.LJIILJJIL.setVisibility(4);
                        adIndicationStateContext.LJIILL.setClickable(false);
                        adIndicationStateContext.LJJI.setVisibility(0);
                        adIndicationStateContext.LJJIFFI.setVisibility(0);
                        adIndicationStateContext.LJJII.setVisibility(0);
                        adIndicationStateContext.LJJIIJ.setVisibility(0);
                        adIndicationStateContext.LJJI.setAlpha(0.34f);
                        adIndicationStateContext.LJJIFFI.setAlpha(0.9f);
                        adIndicationStateContext.LJJII.setAlpha(0.75f);
                        adIndicationStateContext.LJJIII.LIZJ();
                        PointF pointFLIZ = adIndicationStateContext.LIZ();
                        adIndicationStateContext.LIZ.setTranslationX(pointFLIZ.x);
                        adIndicationStateContext.LIZ.setTranslationY(pointFLIZ.y);
                    }
                    C193Z c193z = adIndicationStateContext.LJJIJ.get(adIndicationStateContext.LJ);
                    if (c193z != null) {
                        c193z.LJFF();
                    }
                    adIndicationStateContext.LJ = "ConversionAreaState";
                    C193Z c193z2 = adIndicationStateContext.LJJIJ.get("ConversionAreaState");
                    if (c193z2 != null) {
                        c193z2.LIZIZ();
                    }
                }
                c193p.LIZJ();
                return;
            }
            return;
        }
        C193P c193p2 = this.A;
        if (c193p2 == null) {
            return;
        }
        c193p2.LIZJ();
    }
}
