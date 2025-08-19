package com.ss.android.ugc.tools.infosticker.view.internal.main1;

import X.C1354750lFW;
import X.InterfaceC1354200lEd;
import Y.AFunctionS462S0100000_29;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel;
import com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import io.reactivex.Single;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class InfoStickerCategoryListNewViewModel extends BaseInfoStickerListViewModel<InfoStickerEffect> {
    public final InterfaceC1354200lEd e;
    public final C1354750lFW f;
    public final Function1<InfoStickerEffect, Boolean> g;
    public ICukaieRawDataFixedIterator<InfoStickerEffect, CategoryEffectModel> h;

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel
    public final Single<List<InfoStickerEffect>> Yk1() {
        ICukaieRawDataFixedIterator<InfoStickerEffect, CategoryEffectModel> iCukaieRawDataFixedIteratorLIZIZ = this.e.LIZIZ(this.f);
        this.h = iCukaieRawDataFixedIteratorLIZIZ;
        Single<List<InfoStickerEffect>> next = iCukaieRawDataFixedIteratorLIZIZ.next();
        if (this.g != InfoStickerListNewViewModelKt.LIZ) {
            Single map = next.map(new AFunctionS462S0100000_29((Function1) new ALambdaS893S0100000_9(this, 1173), 32));
            Intrinsics.checkNotNull(map);
            return map;
        }
        return next;
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel
    public final Single<List<InfoStickerEffect>> Zk1() {
        Single<List<InfoStickerEffect>> next;
        ICukaieRawDataFixedIterator<InfoStickerEffect, CategoryEffectModel> iCukaieRawDataFixedIterator = this.h;
        if (iCukaieRawDataFixedIterator != null && (next = iCukaieRawDataFixedIterator.next()) != null) {
            if (this.g != InfoStickerListNewViewModelKt.LIZ) {
                Single map = next.map(new AFunctionS462S0100000_29((Function1) new ALambdaS893S0100000_9(this, 1174), 32));
                Intrinsics.checkNotNull(map);
                return map;
            }
            return next;
        }
        Single<List<InfoStickerEffect>> singleError = Single.error(new IllegalStateException("Illegal method invoke order, should request data before request more."));
        Intrinsics.checkNotNullExpressionValue(singleError, "error(...)");
        return singleError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfoStickerCategoryListNewViewModel(LifecycleOwner lifecycleOwner, InterfaceC1354200lEd repository, C1354750lFW listMeta, Function1<? super InfoStickerEffect, Boolean> dataFilter) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(listMeta, "listMeta");
        Intrinsics.checkNotNullParameter(dataFilter, "dataFilter");
        this.e = repository;
        this.f = listMeta;
        this.g = dataFilter;
    }
}
