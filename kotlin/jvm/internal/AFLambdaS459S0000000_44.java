package kotlin.jvm.internal;

import X.C146D;
import X.C18YD;
import X.C194M;
import X.InterfaceC1673490tXc;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.RealtimeSplashRequestPreloadOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.RealtimeSplashRequestOptHelper;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.lynxprefetch.AdLynxServiceImpl;
import com.ss.android.ugc.aweme.commercialize.ab.MixCardToLokiExp;
import com.ss.android.ugc.aweme.commercialize.ab.V1CardFormToLokiExp;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.AdCNYPendantMigratorController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.AdFullScreenCardMigratorController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.AdMixCardMigratorController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.LokiV1CardController;
import com.ss.android.ugc.aweme.commercialize.lynx.SearchLynxButtonClickComponent;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.service.IAdLynxService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AFLambdaS459S0000000_44 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(7);
    public final int $t;

    public static AFLambdaS459S0000000_44 get$arr$(int i) {
        AFLambdaS459S0000000_44 aFLambdaS459S0000000_44 = (AFLambdaS459S0000000_44) arr$.get(i);
        if (aFLambdaS459S0000000_44 != null) {
            return aFLambdaS459S0000000_44;
        }
        arr$.compareAndSet(i, null, new AFLambdaS459S0000000_44(i));
        return (AFLambdaS459S0000000_44) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS459S0000000_44(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS459S0000000_44 aFLambdaS459S0000000_44, Object obj, Object obj2) {
        C146D provider = (C146D) obj;
        InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        if (AdLynxServiceImpl.LJIIJJI().LIZLLL(provider)) {
            return new C194M(provider, lokiProvider);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS459S0000000_44 aFLambdaS459S0000000_44, Object obj, Object obj2) {
        final C146D provider = (C146D) obj;
        final InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        if (AdLynxServiceImpl.LJIIJJI().LIZ(provider)) {
            return new AbsLynxBtnMigratorController(provider, lokiProvider) { // from class: X.194L
                public final SearchLynxButtonClickComponent V0;

                @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
                public final void LJJJJL() {
                    super.LJJJJL();
                    this.L = 0L;
                }

                @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
                public final void LJJIJLIJ() {
                    super.LJJIJLIJ();
                    this.V0.getClass();
                    this.L = 0L;
                }

                @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController
                public final boolean LJLIIL() {
                    boolean z;
                    String strLJJZZI = LJJZZI();
                    if (strLJJZZI != null && strLJJZZI.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    return !z;
                }

                @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController
                public final String LJJLL() {
                    List<AdLynxContainerModel> adLynxContainerModel;
                    AwemeRawAd awemeRawAdLJJZ = LJJZ();
                    if (awemeRawAdLJJZ != null && (adLynxContainerModel = awemeRawAdLJJZ.getAdLynxContainerModel()) != null) {
                        for (AdLynxContainerModel adLynxContainerModel2 : adLynxContainerModel) {
                            if (adLynxContainerModel2.getLynxType() == 100) {
                                return adLynxContainerModel2.getLynxRawData();
                            }
                        }
                    }
                    return super.LJJLL();
                }

                @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController
                public final String LJJZZI() {
                    List<AdLynxContainerModel> adLynxContainerModel;
                    AwemeRawAd awemeRawAdLJJZ = LJJZ();
                    if (awemeRawAdLJJZ != null && (adLynxContainerModel = awemeRawAdLJJZ.getAdLynxContainerModel()) != null) {
                        for (AdLynxContainerModel adLynxContainerModel2 : adLynxContainerModel) {
                            if (adLynxContainerModel2.getLynxType() == 100) {
                                return adLynxContainerModel2.getTemplateUrl();
                            }
                        }
                    }
                    return super.LJJZZI();
                }

                @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController
                public final void LJJZZIII(C1566690qlM buttonClickEvent) {
                    Intrinsics.checkNotNullParameter(buttonClickEvent, "buttonClickEvent");
                    this.V0.LJJJZ(buttonClickEvent);
                }

                @Override // com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController
                public final void LJLIL(C194X animationParams) {
                    Intrinsics.checkNotNullParameter(animationParams, "animationParams");
                    if (!this.P) {
                        super.LJLIL(animationParams);
                    }
                }

                @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
                public final void LJJJJJ(String str) {
                    long j;
                    C194K c194k;
                    String strLJJLL;
                    C191Z c191zLIZIZ;
                    ILokiBus iLokiBusLIZ;
                    C1674810tZk c1674810tZkZk1;
                    if (this.z.LIZ(this.a.LIZLLL())) {
                        AdFeedPlayerVM adFeedPlayerVM = this.d;
                        if (adFeedPlayerVM != null && (c1674810tZkZk1 = adFeedPlayerVM.Zk1(str)) != null) {
                            j = c1674810tZkZk1.LIZJ;
                        } else {
                            j = 0;
                        }
                        this.L = j;
                        C194K c194k2 = this.z;
                        if (c194k2 != null && c194k2.LJIIIIZZ() && (c194k = this.z) != null && c194k.LJIIIIZZ() && (strLJJLL = LJJLL()) != null && (c191zLIZIZ = this.x.LIZIZ()) != null && (iLokiBusLIZ = c191zLIZIZ.LIZ()) != null) {
                            iLokiBusLIZ.LIZ("feedButtonDataUpdate", "loki_migrator_lynx_btn", new JSONObject(strLJJLL));
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(provider, lokiProvider);
                    Intrinsics.checkNotNullParameter(provider, "provider");
                    Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
                    this.V0 = new SearchLynxButtonClickComponent(provider);
                }
            };
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS459S0000000_44 aFLambdaS459S0000000_44, Object obj, Object obj2) {
        C18YD splashAd = (C18YD) obj;
        Intrinsics.checkNotNullParameter(splashAd, "splashAd");
        Map<String, C18YD> map = RealtimeSplashRequestOptHelper.LIZ;
        if (RealtimeSplashRequestPreloadOpt.LIZ(1, "env")) {
            RealtimeSplashRequestOptHelper.LIZ(1, "env", AFLambdaS342S0000000_44.get$arr$(65));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS459S0000000_44 aFLambdaS459S0000000_44, Object obj, Object obj2) {
        Integer numValueOf;
        C146D provider = (C146D) obj;
        InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        if (!V1CardFormToLokiExp.LIZIZ()) {
            return null;
        }
        CardStruct cardStructLJIJJ = CommonAdDataBaseUtils.LJIJJ(provider.getAweme());
        if (cardStructLJIJJ != null) {
            numValueOf = Integer.valueOf(cardStructLJIJJ.getCardType());
        } else {
            numValueOf = null;
        }
        if (!V1CardFormToLokiExp.LIZ(numValueOf)) {
            return null;
        }
        return new LokiV1CardController(provider, lokiProvider);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS459S0000000_44 aFLambdaS459S0000000_44, Object obj, Object obj2) {
        AwemeRawAd awemeRawAdLIZIZ;
        C146D provider = (C146D) obj;
        InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        if (!MixCardToLokiExp.LIZ().LIZJ()) {
            return null;
        }
        IAdLynxService iAdLynxServiceLJIIJJI = AdLynxServiceImpl.LJIIJJI();
        Aweme aweme = provider.getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (!iAdLynxServiceLJIIJJI.LJFF(awemeRawAdLIZIZ)) {
            return null;
        }
        return new AdMixCardMigratorController(provider, lokiProvider);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS459S0000000_44 aFLambdaS459S0000000_44, Object obj, Object obj2) {
        AwemeRawAd awemeRawAdLIZIZ;
        C146D provider = (C146D) obj;
        InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        if (!MixCardToLokiExp.LIZ().LIZIZ()) {
            return null;
        }
        IAdLynxService iAdLynxServiceLJIIJJI = AdLynxServiceImpl.LJIIJJI();
        Aweme aweme = provider.getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (!iAdLynxServiceLJIIJJI.LJII(awemeRawAdLIZIZ)) {
            return null;
        }
        return new AdFullScreenCardMigratorController(provider, lokiProvider);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS459S0000000_44 aFLambdaS459S0000000_44, Object obj, Object obj2) {
        AwemeRawAd awemeRawAdLIZIZ;
        C146D provider = (C146D) obj;
        InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        if (!MixCardToLokiExp.LIZ().LIZ()) {
            return null;
        }
        IAdLynxService iAdLynxServiceLJIIJJI = AdLynxServiceImpl.LJIIJJI();
        Aweme aweme = provider.getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (!iAdLynxServiceLJIIJJI.LJ(awemeRawAdLIZIZ)) {
            return null;
        }
        return new AdCNYPendantMigratorController(provider, lokiProvider);
    }
}
