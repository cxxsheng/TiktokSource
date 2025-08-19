package com.ss.android.ugc.gamora.recorder.sticker.sticker_core;

import X.C0G77;
import X.C407810Fs8;
import com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class StickerCategoryPostProcessor extends C407810Fs8 {
    public final C0G77 LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerCategoryPostProcessor(C0G77 configure) {
        super(configure);
        Intrinsics.checkNotNullParameter(configure, "configure");
        this.LIZJ = configure;
    }

    @Override // X.C407810Fs8, X.InterfaceC413960G4x
    public final void LIZIZ(List<EffectCategoryModel> origin) {
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(origin, "origin");
        List<EffectCategoryModel> list = this.LIZJ.LJJIIZI;
        if (list != null && !list.isEmpty()) {
            List<EffectCategoryModel> list2 = this.LIZJ.LJJIIZI;
            if (list2 != null) {
                origin.clear();
                Iterator it = ((LinkedHashMap) this.LIZIZ).entrySet().iterator();
                while (it.hasNext()) {
                    ICustomStickerCategory iCustomStickerCategory = (ICustomStickerCategory) ((Map.Entry) it.next()).getValue();
                    if (iCustomStickerCategory.LIZIZ() >= 0 && iCustomStickerCategory.LIZIZ() < origin.size() && (iLIZIZ = iCustomStickerCategory.LIZIZ()) >= 0) {
                        origin.add(iLIZIZ, iCustomStickerCategory.LIZJ());
                    } else {
                        origin.add(iCustomStickerCategory.LIZJ());
                    }
                }
                CollectionsKt__MutableCollectionsKt.removeAll((List) origin, (Function1) AFLambdaS362S0000000_9.get$arr$(624));
                origin.addAll(list2);
                return;
            }
            return;
        }
        super.LIZIZ(origin);
        CollectionsKt__MutableCollectionsKt.removeAll((List) origin, (Function1) AFLambdaS362S0000000_9.get$arr$(625));
    }
}
