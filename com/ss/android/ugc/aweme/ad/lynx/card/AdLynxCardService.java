package com.ss.android.ugc.aweme.ad.lynx.card;

import X.AbstractC1573420qwD;
import X.C1565950qkA;
import X.C1566260qkf;
import X.C1570200qr1;
import X.C1572610quu;
import X.C1572920qvP;
import X.C1572940qvR;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.ad.lynx.card.api.IAdLynxCardService;
import com.ss.android.ugc.aweme.ad.lynx.card.cnypendant.AdTigerCNYModule;
import com.ss.android.ugc.aweme.ad.lynx.card.fullscreen.AdFullScreenModule;
import com.ss.android.ugc.aweme.ad.lynx.card.mixcard.uimodel.AdMixCardModule;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.utils.router.web.LandPageInterceptorServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes26.dex */
public final class AdLynxCardService implements IAdLynxCardService {
    public static volatile AdLynxCardService LIZ;

    public static AdLynxCardService LIZJ() {
        if (LIZ == null) {
            synchronized (AdLynxCardService.class) {
                if (LIZ == null) {
                    LIZ = new AdLynxCardService();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0quu] */
    @Override // com.ss.android.ugc.aweme.ad.lynx.card.api.IAdLynxCardService
    public final C1572610quu LIZIZ() {
        return new AbstractC1573420qwD<C1566260qkf>() { // from class: X.0quu
            public QUIManager LJFF;
            public QUIModule LJI;

            @Override // X.AbstractC1573420qwD
            public final void LIZLLL() throws JSONException {
                QUIManager qUIManager;
                QUIModule qUIModule = this.LJI;
                if (qUIModule != null && (qUIManager = this.LJFF) != null) {
                    qUIManager.unbind(qUIModule.getClass());
                }
                this.LJI = null;
                this.LJFF = null;
            }

            @Override // X.AbstractC1573420qwD
            public final void LIZJ() {
                Fragment fragment;
                Context context;
                AdLynxContainerModel adLynxContainerModel;
                Integer numValueOf;
                QUIModule adFullScreenModule;
                QUIManager qUIManager;
                C1566260qkf c1566260qkf = (C1566260qkf) this.LJ;
                if (c1566260qkf != null && (fragment = this.LIZ) != null && (context = fragment.getContext()) != null && (adLynxContainerModel = c1566260qkf.i) != null && (numValueOf = Integer.valueOf(adLynxContainerModel.getLynxType())) != null) {
                    if (numValueOf.intValue() == 13) {
                        adFullScreenModule = new AdMixCardModule(c1566260qkf.b);
                    } else if (numValueOf.intValue() == 15) {
                        adFullScreenModule = new AdTigerCNYModule(c1566260qkf.b);
                    } else if (numValueOf.intValue() == 23) {
                        adFullScreenModule = new AdFullScreenModule(c1566260qkf.b);
                    } else {
                        return;
                    }
                    QUIManager qUIManager2 = new QUIManager();
                    this.LJFF = qUIManager2;
                    this.LJI = adFullScreenModule;
                    qUIManager2.setFragment(fragment);
                    QUIManager qUIManager3 = this.LJFF;
                    if (qUIManager3 != null) {
                        qUIManager3.init(adFullScreenModule, context, true);
                    }
                    QUIModule qUIModule = this.LJI;
                    if (qUIModule != null && (qUIManager = this.LJFF) != null) {
                        qUIManager.bind(qUIModule.getClass(), this.LJ);
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.ad.lynx.card.api.IAdLynxCardService
    public final boolean LIZ(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zLIZIZ = C1565950qkA.LIZIZ(context, aweme);
        LandPageInterceptorServiceImpl.LJFF().LJ(context);
        return zLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad.lynx.card.api.IAdLynxCardService
    public void onMonitorEvent(String tag, String label, String creativeId, String scene, String str, String str2, String str3, Integer num) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP(tag, label, creativeId, str3, str, str2, "card_lynx"));
        c1570200qr1LIZ.LIZLLL = num;
        c1570200qr1LIZ.LJI = scene;
        c1570200qr1LIZ.LIZIZ();
    }
}
