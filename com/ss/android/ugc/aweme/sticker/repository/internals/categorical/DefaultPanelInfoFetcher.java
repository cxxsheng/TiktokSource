package com.ss.android.ugc.aweme.sticker.repository.internals.categorical;

import X.C0GDR;
import Y.AOSubscribeS361S0200000_9;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.ss.android.ugc.aweme.sticker.model.PropInfoData;
import com.ss.android.ugc.aweme.sticker.repository.params.StickerPanelInfoFetcherRequest;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DefaultPanelInfoFetcher extends AbstractFetcher<Unit, PanelInfoModel, StickerPanelInfoFetcherRequest, PanelInfoModel> {
    public final String LIZ;
    public final C0GDR LIZIZ;
    public final PropInfoData LIZJ;

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertKeyActual(Object req) {
        Intrinsics.checkNotNullParameter(req, "req");
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable<PanelInfoModel> requestActual(StickerPanelInfoFetcherRequest stickerPanelInfoFetcherRequest) {
        StickerPanelInfoFetcherRequest req = stickerPanelInfoFetcherRequest;
        Intrinsics.checkNotNullParameter(req, "req");
        Observable<PanelInfoModel> observableCreate = Observable.create(new AOSubscribeS361S0200000_9(this, req, 2));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertValActual(Object req, Object resp) {
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(resp, "resp");
        return resp;
    }

    public DefaultPanelInfoFetcher(String panel, C0GDR effectPlatform, PropInfoData propInfoData) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        this.LIZ = panel;
        this.LIZIZ = effectPlatform;
        this.LIZJ = propInfoData;
    }
}
