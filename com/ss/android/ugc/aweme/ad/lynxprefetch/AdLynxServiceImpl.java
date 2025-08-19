package com.ss.android.ugc.aweme.ad.lynxprefetch;

import X.C146D;
import X.C14IO;
import X.C1567500qmf;
import X.C1567550qmk;
import X.C1572140qu9;
import X.C193I;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.ab.LynxBtnToLokiExp;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdLynxCardManager;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.service.IAdLynxService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes26.dex */
public final class AdLynxServiceImpl implements IAdLynxService {
    public static volatile AdLynxServiceImpl LIZ;

    public static AdLynxServiceImpl LJIIL() {
        if (LIZ == null) {
            synchronized (AdLynxServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdLynxServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IAdLynxService LJIIJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdLynxService.class, false);
        if (serviceFromMap != null) {
            return (IAdLynxService) serviceFromMap;
        }
        return LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdLynxService
    public final boolean LJFF(AwemeRawAd awemeRawAd) {
        return C1567550qmk.LIZIZ(awemeRawAd);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdLynxService
    public final boolean LIZIZ(AwemeRawAd awemeRawAd) {
        if (C1567500qmf.LIZ(awemeRawAd) != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdLynxService
    public final String LJIIIIZZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return (String) AdLynxPrefetchApi.LIZJ.get((Object) url);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdLynxService
    public final boolean LIZJ(AwemeRawAd awemeRawAd) {
        List<AdLynxContainerModel> adLynxContainerModel;
        if (awemeRawAd != null) {
            adLynxContainerModel = awemeRawAd.getAdLynxContainerModel();
        } else {
            adLynxContainerModel = null;
        }
        if (C1567550qmk.LIZ(adLynxContainerModel) != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdLynxService
    public final boolean LJ(AwemeRawAd awemeRawAd) {
        List<AdLynxContainerModel> adLynxContainerModel;
        if (!AdLynxCardManager.LJIILIIL(awemeRawAd)) {
            if (awemeRawAd != null) {
                adLynxContainerModel = awemeRawAd.getAdLynxContainerModel();
            } else {
                adLynxContainerModel = null;
            }
            if (AdLynxCardManager.LJII(adLynxContainerModel) == null) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdLynxService
    public final boolean LJI(AwemeRawAd awemeRawAd) {
        List<AdLynxContainerModel> adLynxContainerModel;
        if (awemeRawAd != null) {
            adLynxContainerModel = awemeRawAd.getAdLynxContainerModel();
        } else {
            adLynxContainerModel = null;
        }
        if (AdLynxCardManager.LJ(adLynxContainerModel) != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdLynxService
    public final boolean LJII(AwemeRawAd awemeRawAd) {
        List<AdLynxContainerModel> adLynxContainerModel;
        if (awemeRawAd != null) {
            adLynxContainerModel = awemeRawAd.getAdLynxContainerModel();
        } else {
            adLynxContainerModel = null;
        }
        AdLynxContainerModel adLynxContainerModelLIZLLL = AdLynxCardManager.LIZLLL(adLynxContainerModel);
        if (adLynxContainerModelLIZLLL != null && adLynxContainerModelLIZLLL.getSceneType() == 3) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdLynxService
    public final boolean LJIIIZ(AwemeRawAd awemeRawAd) {
        List<AdLynxContainerModel> adLynxContainerModel;
        if (awemeRawAd != null) {
            adLynxContainerModel = awemeRawAd.getAdLynxContainerModel();
        } else {
            adLynxContainerModel = null;
        }
        AdLynxContainerModel adLynxContainerModelLIZ = C1567550qmk.LIZ(adLynxContainerModel);
        if (adLynxContainerModelLIZ != null && adLynxContainerModelLIZ.getEggType() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdLynxService
    public final boolean LJIIJ(AwemeRawAd awemeRawAd) {
        List<AdLynxContainerModel> adLynxContainerModel;
        if (awemeRawAd != null) {
            adLynxContainerModel = awemeRawAd.getAdLynxContainerModel();
        } else {
            adLynxContainerModel = null;
        }
        if (AdLynxCardManager.LJII(adLynxContainerModel) != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdLynxService
    public final boolean LIZ(C146D provider) {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        Object next;
        String templateUrl;
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (!Intrinsics.areEqual(((C1572140qu9) LynxBtnToLokiExp.LIZIZ.getValue()).LIZIZ(), Boolean.TRUE) || !C193I.LJIIJJI(provider.getEventType()) || (aweme = provider.getAweme()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return false;
        }
        String lynxButtonUrl = awemeRawAdLIZIZ.getLynxButtonUrl();
        if (lynxButtonUrl == null || !StringUtilKt.isNotNullOrEmpty(lynxButtonUrl)) {
            List<AdLynxContainerModel> adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel();
            if (adLynxContainerModel == null) {
                return false;
            }
            Iterator<T> it = adLynxContainerModel.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((AdLynxContainerModel) next).getLynxType() == 100) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AdLynxContainerModel adLynxContainerModel2 = (AdLynxContainerModel) next;
            if (adLynxContainerModel2 == null || (templateUrl = adLynxContainerModel2.getTemplateUrl()) == null || !StringUtilKt.isNotNullOrEmpty(templateUrl)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdLynxService
    public final boolean LIZLLL(C146D provider) {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        String lynxButtonUrl;
        AwemeRawAd awemeRawAdLIZIZ2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Boolean boolLIZ = ((C1572140qu9) LynxBtnToLokiExp.LIZIZ.getValue()).LIZ();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolLIZ, bool) || C193I.LJIIJJI(provider.getEventType())) {
            return false;
        }
        Aweme aweme2 = provider.getAweme();
        if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && Intrinsics.areEqual(awemeRawAdLIZIZ2.getShouldMigrateNative(), bool)) {
            return false;
        }
        C14IO c14io = C14IO.LIZ;
        Aweme aweme3 = provider.getAweme();
        c14io.getClass();
        if (!C14IO.LIZ(aweme3) || AdFeedComponentEnum.NATIVE_NEW_BUTTON.shouldLoadFromDataProvider(provider) || (aweme = provider.getAweme()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (lynxButtonUrl = awemeRawAdLIZIZ.getLynxButtonUrl()) == null || !StringsKt__StringsJVMKt.startsWith$default(lynxButtonUrl, "aweme://lynxview", false, 2, null)) {
            return false;
        }
        return true;
    }
}
