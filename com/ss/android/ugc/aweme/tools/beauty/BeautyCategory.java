package com.ss.android.ugc.aweme.tools.beauty;

import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class BeautyCategory {
    public final BeautyCategoryExtra beautyCategoryExtra;
    public final List<ComposerBeauty> beautyList;
    public final EffectCategoryResponse categoryResponse;
    public boolean selected;

    public final BeautyCategoryExtra getBeautyCategoryExtra() {
        return this.beautyCategoryExtra;
    }

    public final List<ComposerBeauty> getBeautyList() {
        return this.beautyList;
    }

    public final EffectCategoryResponse getCategoryResponse() {
        return this.categoryResponse;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public int hashCode() {
        String id = this.categoryResponse.getId();
        if (id != null) {
            return id.hashCode();
        }
        return this.categoryResponse.hashCode();
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BeautyCategory) {
            return Intrinsics.areEqual(((BeautyCategory) obj).categoryResponse.getId(), this.categoryResponse.getId());
        }
        return false;
    }

    public BeautyCategory(EffectCategoryResponse categoryResponse, BeautyCategoryExtra beautyCategoryExtra, List<ComposerBeauty> beautyList, boolean z) {
        Intrinsics.checkNotNullParameter(categoryResponse, "categoryResponse");
        Intrinsics.checkNotNullParameter(beautyCategoryExtra, "beautyCategoryExtra");
        Intrinsics.checkNotNullParameter(beautyList, "beautyList");
        this.categoryResponse = categoryResponse;
        this.beautyCategoryExtra = beautyCategoryExtra;
        this.beautyList = beautyList;
        this.selected = z;
    }
}
