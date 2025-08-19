package com.ss.android.ugc.aweme.sticker.view.internal.viewmodels;

import X.C0G6E;
import X.C414600G7j;
import X.C701110RVi;
import X.C707800Rip;
import X.C709000Rkl;
import X.InterfaceC691960QyN;
import X.InterfaceC700130RRo;
import X.InterfaceC708930Rke;
import X.InterfaceC708950Rkg;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class SharedPoolStickerListViewModel extends C707800Rip {
    @Override // X.C707800Rip, com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C707800Rip, com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel
    public final List<Effect> Yk1(C709000Rkl<Effect> request, int i) {
        List<Effect> effects;
        Intrinsics.checkNotNullParameter(request, "request");
        int i2 = request.LIZIZ;
        int i3 = request.LIZJ;
        C0G6E c0g6eLJIIIZ = getStickerDataManager().LJJIJIIJIL().LJIIIZ();
        List<EffectCategoryModel> listLIZIZ = C414600G7j.LIZIZ(c0g6eLJIIIZ);
        if (i3 > 0 && listLIZIZ.size() > i3) {
            String key = listLIZIZ.get(i3).getKey();
            if (key == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            CategoryEffectModel categoryEffectModelLIZ = C414600G7j.LIZ(c0g6eLJIIIZ, key);
            if (categoryEffectModelLIZ != null && (effects = categoryEffectModelLIZ.getEffects()) != null && !effects.isEmpty()) {
                if (i == 1) {
                    return CollectionsKt__CollectionsJVMKt.listOf(C701110RVi.LIZIZ(getStickerDataManager(), effects, i2));
                }
                return C701110RVi.LIZLLL(getStickerDataManager(), effects, i2, i);
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedPoolStickerListViewModel(StickerCategoryFragment lifecycleOwner, InterfaceC700130RRo stickerDataManager, InterfaceC691960QyN clickController, InterfaceC708930Rke tagHandler, InterfaceC708950Rkg stickerStatesStore) {
        super(lifecycleOwner, stickerDataManager, clickController, tagHandler, stickerStatesStore, false, 32);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(clickController, "clickController");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        Intrinsics.checkNotNullParameter(stickerStatesStore, "stickerStatesStore");
    }
}
