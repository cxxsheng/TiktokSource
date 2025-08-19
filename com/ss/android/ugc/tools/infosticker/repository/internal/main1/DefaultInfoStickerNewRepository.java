package com.ss.android.ugc.tools.infosticker.repository.internal.main1;

import X.AbstractC1354770lFY;
import X.C02JU;
import X.C1354630lFK;
import X.C1354750lFW;
import X.C1354760lFX;
import X.C1354780lFZ;
import X.C1357280lJb;
import X.C1357570lK4;
import X.C1357980lKj;
import X.C1368740lc5;
import X.InterfaceC1354200lEd;
import X.InterfaceC1354250lEi;
import X.InterfaceC1357220lJV;
import X.InterfaceC1357340lJh;
import X.InterfaceC413580G3l;
import X.InterfaceC413950G4w;
import Y.ACallableS124S0200000_29;
import Y.AConsumerS116S0100000_29;
import Y.AOSubscribeS370S0200000_29;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.tools.infosticker.view.internal.IInfoStickerRequestEventViewModel$InfoStickerRequestEventType;
import com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator;
import com.ss.android.ugc.tools.repository.internal.fetcher.EffectPlatformNewPanelFetcher;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DefaultInfoStickerNewRepository implements InterfaceC1354200lEd {
    public final InterfaceC413950G4w LIZ;
    public final InterfaceC413580G3l<EffectCategoryModel> LIZIZ;
    public final InterfaceC1354250lEi<InfoStickerEffect> LIZJ;
    public final InterfaceC1357340lJh LIZLLL;
    public final InterfaceC1357220lJV LJ;
    public final ConcurrentHashMap<String, EffectCategoryModel> LJFF;
    public Function2<? super IInfoStickerRequestEventViewModel$InfoStickerRequestEventType, ? super C02JU, Unit> LJI;

    @Override // X.InterfaceC1354200lEd
    public final Observable<List<AbstractC1354770lFY>> LIZLLL() {
        return this.LIZ.request();
    }

    @Override // X.InterfaceC1354200lEd
    public final ICukaieRawDataFixedIterator<InfoStickerEffect, CategoryEffectModel> LIZIZ(C1354750lFW listMeta) {
        Intrinsics.checkNotNullParameter(listMeta, "listMeta");
        return this.LIZJ.LIZ(listMeta);
    }

    @Override // X.InterfaceC1354200lEd
    public final EffectCategoryModel LJ(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        return this.LJFF.get(effectId);
    }

    @Override // X.InterfaceC1354200lEd
    public final Observable<C1368740lc5<EffectCategoryModel, InfoStickerEffect>> LIZ(C1354760lFX listMeta) {
        Intrinsics.checkNotNullParameter(listMeta, "listMeta");
        Function2<? super IInfoStickerRequestEventViewModel$InfoStickerRequestEventType, ? super C02JU, Unit> function2 = this.LJI;
        if (function2 != null) {
            function2.invoke(IInfoStickerRequestEventViewModel$InfoStickerRequestEventType.START_REQUEST, null);
        }
        Observable<C1368740lc5<EffectCategoryModel, InfoStickerEffect>> observableDoOnNext = this.LIZIZ.LIZ(listMeta).doOnNext(new AConsumerS116S0100000_29((Function1) new ALambdaS502S0200000_29(this, listMeta, 184), 155));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }

    @Override // X.InterfaceC1354200lEd
    public final Observable<C1354630lFK> LIZJ(InfoStickerEffect sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Observable<C1354630lFK> observableSwitchIfEmpty = Observable.create(new AOSubscribeS370S0200000_29(this, sticker, 6)).subscribeOn(Schedulers.io()).switchIfEmpty(Observable.defer(new ACallableS124S0200000_29(this, sticker, 4)));
        Intrinsics.checkNotNullExpressionValue(observableSwitchIfEmpty, "switchIfEmpty(...)");
        return observableSwitchIfEmpty;
    }

    public DefaultInfoStickerNewRepository(InterfaceC413950G4w listMetaFetcher, EffectPlatformNewPanelFetcher panelFetcher, C1354780lFZ listIterableSource, C1357280lJb stateFetcher, C1357570lK4 downloader, C1357980lKj fileService) {
        Intrinsics.checkNotNullParameter(listMetaFetcher, "listMetaFetcher");
        Intrinsics.checkNotNullParameter(panelFetcher, "panelFetcher");
        Intrinsics.checkNotNullParameter(listIterableSource, "listIterableSource");
        Intrinsics.checkNotNullParameter(stateFetcher, "stateFetcher");
        Intrinsics.checkNotNullParameter(downloader, "downloader");
        Intrinsics.checkNotNullParameter(fileService, "fileService");
        this.LIZ = listMetaFetcher;
        this.LIZIZ = panelFetcher;
        this.LIZJ = listIterableSource;
        this.LIZLLL = downloader;
        this.LJ = fileService;
        this.LJFF = new ConcurrentHashMap<>();
    }
}
