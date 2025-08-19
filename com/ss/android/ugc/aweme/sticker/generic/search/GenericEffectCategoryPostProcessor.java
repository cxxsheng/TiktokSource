package com.ss.android.ugc.aweme.sticker.generic.search;

import X.InterfaceC413960G4x;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class GenericEffectCategoryPostProcessor implements InterfaceC413960G4x {
    public final LinkedHashMap<String, ICustomStickerCategory> LIZ;
    public final Map<String, ICustomStickerCategory> LIZIZ;

    @Override // X.InterfaceC413960G4x
    public final void LIZIZ(List<EffectCategoryModel> origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
    }

    @Override // X.InterfaceC413960G4x
    public final Map<String, ICustomStickerCategory> LIZLLL() {
        return this.LIZIZ;
    }

    public GenericEffectCategoryPostProcessor() {
        LinkedHashMap<String, ICustomStickerCategory> linkedHashMap = new LinkedHashMap<>();
        this.LIZ = linkedHashMap;
        this.LIZIZ = linkedHashMap;
    }

    @Override // X.InterfaceC413960G4x
    public final void LIZ() {
        Collection<ICustomStickerCategory> collectionValues = this.LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((ICustomStickerCategory) it.next()).LIZ();
        }
    }

    @Override // X.InterfaceC413960G4x
    public void addCustomStickerCategory(ICustomStickerCategory category) {
        Long id;
        String string;
        Intrinsics.checkNotNullParameter(category, "category");
        GenericEffectCategoryModel genericEffectCategoryModelLIZLLL = category.LIZLLL();
        if (genericEffectCategoryModelLIZLLL != null && (id = genericEffectCategoryModelLIZLLL.getId()) != null && (string = id.toString()) != null && string.length() != 0) {
            this.LIZ.put(string, category);
        }
    }

    @Override // X.InterfaceC413960G4x
    public final void LIZJ(List<GenericEffectCategoryModel> origin) {
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(origin, "origin");
        Iterator it = ((LinkedHashMap) this.LIZIZ).entrySet().iterator();
        while (it.hasNext()) {
            ICustomStickerCategory iCustomStickerCategory = (ICustomStickerCategory) ((Map.Entry) it.next()).getValue();
            if (iCustomStickerCategory.LIZIZ() >= 0 && iCustomStickerCategory.LIZIZ() < origin.size() && (iLIZIZ = iCustomStickerCategory.LIZIZ()) >= 0) {
                GenericEffectCategoryModel genericEffectCategoryModelLIZLLL = iCustomStickerCategory.LIZLLL();
                if (genericEffectCategoryModelLIZLLL != null) {
                    origin.add(iLIZIZ, genericEffectCategoryModelLIZLLL);
                }
            } else {
                GenericEffectCategoryModel genericEffectCategoryModelLIZLLL2 = iCustomStickerCategory.LIZLLL();
                if (genericEffectCategoryModelLIZLLL2 != null) {
                    origin.add(genericEffectCategoryModelLIZLLL2);
                }
            }
        }
    }
}
