package com.ss.android.ugc.aweme.sticker.repository.api;

import X.C0G6E;
import X.C0G6P;
import X.C0G7E;
import X.C0G7Z;
import X.C0GDR;
import X.C0RO1;
import X.C0RWK;
import X.C413880G4p;
import X.C8164030t;
import X.InterfaceC413960G4x;
import X.InterfaceC431740Gpd;
import X.InterfaceC431780Gph;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest;
import com.ss.android.ugc.aweme.sticker.repository.params.StickerPanelInfoFetcherRequest;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes2.dex */
public interface IStickerRepository {
    C0RO1 LIZ();

    InterfaceC413960G4x LIZIZ();

    C0G7Z LIZJ();

    void LIZLLL(C413880G4p c413880G4p);

    void LJFF(GenericTemplateFetcherRequest genericTemplateFetcherRequest);

    void LJII(C0G6P c0g6p);

    C0GDR LJIIIIZZ();

    C0G6E LJIIIZ();

    C0RWK LJIIJ();

    void LJIIJJI(StickerPanelInfoFetcherRequest stickerPanelInfoFetcherRequest, Observable<PanelInfoModel> observable);

    void LJIIL(PanelInfoModel panelInfoModel);

    InterfaceC431780Gph LJIILIIL();

    C0G7E LJIJ();

    IStickerDownloader LJIJI();

    void LJIL(String str, Map<String, String> map);

    void LJJ(C8164030t c8164030t);

    IGenericTemplateResourceDownloader LJJII();

    void LJJIII(TemplateRequestModel templateRequestModel);

    InterfaceC431740Gpd LJJIIJZLJL();

    void invalidate();

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void fetchPanelInfo$default(IStickerRepository iStickerRepository, StickerPanelInfoFetcherRequest stickerPanelInfoFetcherRequest, Observable observable, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    observable = null;
                }
                iStickerRepository.LJIIJJI(stickerPanelInfoFetcherRequest, observable);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchPanelInfo");
        }
    }
}
