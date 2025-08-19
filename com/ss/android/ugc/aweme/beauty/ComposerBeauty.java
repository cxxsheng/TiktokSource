package com.ss.android.ugc.aweme.beauty;

import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryExtra;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ComposerBeauty {
    public boolean add2Nodes;
    public final ComposerBeautyExtraBeautify beautifyExtra;
    public final boolean categoryExclusive;
    public final BeautyCategoryExtra categoryExtra;
    public final String categoryId;
    public final List<ComposerBeauty> childList;
    public int defaultProgress;
    public int downloadStateInternal;
    public Function0<Integer> downloadStateLazy;
    public final Effect effect;
    public boolean enable;
    public final ComposerBeautyExtra extra;
    public final boolean isBeautyMode;
    public final boolean isCollectionType;
    public boolean isLocalItem;
    public int localIconResId;
    public final String parentId;
    public final String parentName;
    public final String parentResId;
    public int progressValue;
    public int secondProgressValue;
    public boolean selected;
    public boolean showDot;
    public boolean showRedDot;

    public final boolean getAdd2Nodes() {
        return this.add2Nodes;
    }

    public final ComposerBeautyExtraBeautify getBeautifyExtra() {
        return this.beautifyExtra;
    }

    public final boolean getCategoryExclusive() {
        return this.categoryExclusive;
    }

    public final BeautyCategoryExtra getCategoryExtra() {
        return this.categoryExtra;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final List<ComposerBeauty> getChildList() {
        return this.childList;
    }

    public final int getDefaultProgress() {
        return this.defaultProgress;
    }

    public final Function0<Integer> getDownloadStateLazy() {
        return this.downloadStateLazy;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final ComposerBeautyExtra getExtra() {
        return this.extra;
    }

    public final int getLocalIconResId() {
        return this.localIconResId;
    }

    public final String getParentId() {
        return this.parentId;
    }

    public final String getParentName() {
        return this.parentName;
    }

    public final String getParentResId() {
        return this.parentResId;
    }

    public final int getProgressValue() {
        return this.progressValue;
    }

    public final int getSecondProgressValue() {
        return this.secondProgressValue;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final boolean getShowDot() {
        return this.showDot;
    }

    public final boolean getShowRedDot() {
        return this.showRedDot;
    }

    public final boolean isBeautyMode() {
        return this.isBeautyMode;
    }

    public final boolean isCollectionType() {
        return this.isCollectionType;
    }

    public final boolean isLocalItem() {
        return this.isLocalItem;
    }

    public int hashCode() {
        return this.effect.getEffectId().hashCode();
    }

    public final int getDownloadState() {
        int iIntValue = 1;
        if (this.downloadStateInternal == 1) {
            Function0<Integer> function0 = this.downloadStateLazy;
            if (function0 != null) {
                iIntValue = function0.invoke().intValue();
            }
            this.downloadStateInternal = iIntValue;
            this.downloadStateLazy = null;
        }
        return this.downloadStateInternal;
    }

    public final boolean needFaceDetect() {
        for (Object obj : this.effect.getRequirements()) {
            if (Intrinsics.areEqual(obj, "faceDetect")) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final void setAdd2Nodes(boolean z) {
        this.add2Nodes = z;
    }

    public final void setDefaultProgress(int i) {
        this.defaultProgress = i;
    }

    public final void setDownloadStateLazy(Function0<Integer> function0) {
        this.downloadStateLazy = function0;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setLocalIconResId(int i) {
        this.localIconResId = i;
    }

    public final void setLocalItem(boolean z) {
        this.isLocalItem = z;
    }

    public final void setProgressValue(int i) {
        this.progressValue = i;
    }

    public final void setSecondProgressValue(int i) {
        this.secondProgressValue = i;
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    public final void setShowDot(boolean z) {
        this.showDot = z;
    }

    public final void setShowRedDot(boolean z) {
        this.showRedDot = z;
    }

    public final void setDownloadState(int i) {
        this.downloadStateLazy = null;
        this.downloadStateInternal = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComposerBeauty)) {
            return false;
        }
        boolean z = this.isBeautyMode;
        if (z) {
            ComposerBeauty composerBeauty = (ComposerBeauty) obj;
            if (z != composerBeauty.isBeautyMode) {
                return false;
            }
            return Intrinsics.areEqual(composerBeauty.categoryExtra.getCategoryId(), this.categoryExtra.getCategoryId());
        }
        ComposerBeauty composerBeauty2 = (ComposerBeauty) obj;
        if (Intrinsics.areEqual(composerBeauty2.effect.getEffectId(), this.effect.getEffectId()) && Intrinsics.areEqual(this.categoryId, composerBeauty2.categoryId) && Intrinsics.areEqual(this.parentId, composerBeauty2.parentId)) {
            return true;
        }
        return false;
    }

    public ComposerBeauty(Effect effect, ComposerBeautyExtra extra, ComposerBeautyExtraBeautify beautifyExtra, String categoryId, boolean z, boolean z2, String str, String str2, String str3, List<ComposerBeauty> list, boolean z3, boolean z4, boolean z5, int i, int i2, boolean z6, boolean z7, boolean z8, int i3, int i4, int i5, BeautyCategoryExtra categoryExtra, boolean z9) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(beautifyExtra, "beautifyExtra");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(categoryExtra, "categoryExtra");
        this.effect = effect;
        this.extra = extra;
        this.beautifyExtra = beautifyExtra;
        this.categoryId = categoryId;
        this.categoryExclusive = z;
        this.isCollectionType = z2;
        this.parentId = str;
        this.parentName = str2;
        this.parentResId = str3;
        this.childList = list;
        this.selected = z3;
        this.showRedDot = z4;
        this.showDot = z5;
        this.progressValue = i;
        this.secondProgressValue = i2;
        this.enable = z6;
        this.add2Nodes = z7;
        this.isLocalItem = z8;
        this.localIconResId = i3;
        this.defaultProgress = i4;
        this.downloadStateInternal = i5;
        this.categoryExtra = categoryExtra;
        this.isBeautyMode = z9;
    }
}
