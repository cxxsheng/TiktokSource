package com.ss.android.ugc.aweme.sticker.view.internal.pager.pages;

import X.C414360G6l;
import X.C707800Rip;
import X.InterfaceC691960QyN;
import X.InterfaceC700130RRo;
import X.InterfaceC708930Rke;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.effectmanager.common.exception.StatusCodeException;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class FavoriteStickerListViewModel extends C707800Rip {
    @Override // X.C707800Rip, com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C707800Rip
    public final void handleLoadResult(LiveDataWrapper<CategoryEffectModel> wrapper) {
        List<Effect> effects;
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        LiveDataWrapper.STATUS status = wrapper.LIZIZ;
        if (status != null) {
            int i = C414360G6l.LIZ[status.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        CategoryEffectModel categoryEffectModel = wrapper.LIZ;
                        if (categoryEffectModel != null && (effects = categoryEffectModel.getEffects()) != null && !effects.isEmpty()) {
                            this.i.setValue(CommonUiState.NONE);
                            bl1(effects);
                            return;
                        } else {
                            this.i.setValue(CommonUiState.EMPTY);
                            getListDataInternal().setValue(CollectionsKt__CollectionsKt.emptyList());
                            return;
                        }
                    }
                    return;
                }
                Throwable th = wrapper.LIZLLL;
                if ((th instanceof StatusCodeException) && ((StatusCodeException) th).getStatusCode() == 8) {
                    this.i.setValue(CommonUiState.EMPTY);
                    return;
                } else {
                    this.i.setValue(CommonUiState.ERROR);
                    return;
                }
            }
            this.i.setValue(CommonUiState.LOADING);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavoriteStickerListViewModel(StickerCategoryFragment lifecycleOwner, InterfaceC700130RRo stickerDataManager, InterfaceC691960QyN clickController, InterfaceC708930Rke tagHandler) {
        super(lifecycleOwner, stickerDataManager, clickController, tagHandler, null, false, 48);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(clickController, "clickController");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
    }
}
