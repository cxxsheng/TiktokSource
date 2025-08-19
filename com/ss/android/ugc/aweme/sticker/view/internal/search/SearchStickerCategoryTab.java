package com.ss.android.ugc.aweme.sticker.view.internal.search;

import X.C400660Fgb;
import X.C406080FpL;
import X.InterfaceC413460G2z;
import android.content.Context;
import com.bytedance.ies.ckresource_combined_impl.model.CategoryInfo;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SearchStickerCategoryTab implements ICustomStickerCategory {
    public final EffectCategoryModel LIZ;
    public final C400660Fgb LIZIZ;

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory
    public final int LIZIZ() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory
    public final InterfaceC413460G2z LJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory
    public final void getFilters() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory
    public final EffectCategoryModel LIZJ() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.api.ICustomStickerCategory
    public final GenericEffectCategoryModel LIZLLL() {
        return this.LIZIZ;
    }

    public SearchStickerCategoryTab(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = C406080FpL.LIZ(AFLambdaS362S0000000_9.get$arr$(434));
        this.LIZIZ = new C400660Fgb(new CategoryInfo(1L, "Search", null, null, null));
    }
}
