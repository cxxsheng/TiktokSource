package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player;

import X.C1071570dsm;
import X.C144200a5;
import X.C144700aA;
import X.C1660490tCe;
import X.C1665120tK7;
import X.C21629519e6;
import X.InterfaceC1662920tGZ;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.utils.ResIdPreloadUIModule;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import defpackage.VisionSearchFlowDetailBlackSceneExp;
import defpackage.VisionSearchSlidesDetailPositionExp;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PhotosPlayerUIModule extends ResIdPreloadUIModule {
    public final C1071570dsm b;

    @Override // com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d27e7;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.utils.ResIdPreloadUIModule
    public final String LJIJ() {
        return "flow_page_normal_nita_view_v1";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PhotosPlayerUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        boolean z;
        InterfaceC1662920tGZ interfaceC1662920tGZ;
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        Aweme aweme = this.b.LIZ.LIZIZ;
        if (C21629519e6.LJJJJZI(aweme) || (!C1660490tCe.LJII(aweme) && C144700aA.LIZ)) {
            z = true;
        } else {
            z = false;
        }
        qGroupPresenter.add(new HorizonPhotosPlayPresenter(z));
        SlidesDetailParams slidesDetailParams = this.b.LIZ.LIZ;
        IPlayerManager iPlayerManagerLJJLIIIJ = C1665120tK7.LIZ.LJJLIIIJ(slidesDetailParams.getPlayerKey());
        String playerKey = slidesDetailParams.getPlayerKey();
        if (playerKey != null && playerKey.length() != 0) {
            interfaceC1662920tGZ = C1665120tK7.LJIIIIZZ.get(playerKey);
        } else {
            interfaceC1662920tGZ = null;
        }
        if (iPlayerManagerLJJLIIIJ != null && interfaceC1662920tGZ != null) {
            qGroupPresenter.add(new MusicPlaySharedPresenter(iPlayerManagerLJJLIIIJ, interfaceC1662920tGZ));
        } else {
            qGroupPresenter.add(new MusicPlayNormalPresenter());
        }
        qGroupPresenter.add(new PlayerMobPresenter());
        qGroupPresenter.add(new LongPressPresenter());
        if (VisionSearchSlidesDetailPositionExp.LIZ() > 0) {
            List<String> list = VisionSearchFlowDetailBlackSceneExp.LIZ;
            if (!CollectionsKt___CollectionsKt.contains((List) VisionSearchFlowDetailBlackSceneExp.LIZIZ.getValue(), this.b.LIZ.LIZ.getEventType())) {
                qGroupPresenter.add(new PhotosVisualSearchPresenter());
            }
        }
        if (C144200a5.LIZ) {
            qGroupPresenter.add(new PhotoIndexViewPresenter());
        }
        return qGroupPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotosPlayerUIModule(C1071570dsm cardConfig) {
        super(R.id.ta9, 2);
        Intrinsics.checkNotNullParameter(cardConfig, "cardConfig");
        this.b = cardConfig;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        Context context = view.getContext();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j6u);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            Intrinsics.checkNotNull(context);
            int iLJIJJLI = LargeFontStyleHelper.Attr.LJIJJLI(context);
            ViewUtilsKt.LJIIJJI(iLJIJJLI, iLJIJJLI, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }
}
