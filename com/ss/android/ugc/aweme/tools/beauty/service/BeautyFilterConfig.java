package com.ss.android.ugc.aweme.tools.beauty.service;

import X.C1392980mFB;
import X.C1394110mH0;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryGender;
import com.ss.android.ugc.aweme.tools.beauty.data.NoneComposer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class BeautyFilterConfig {
    public static final C1394110mH0 Companion = new Object() { // from class: X.0mH0
    };
    public final int abGroup;
    public boolean autoApplyBeauty;
    public boolean beautyDownloadToThread;
    public boolean beautyEffectOptimize;
    public boolean beautyMainSwitchConfig;
    public boolean beautyMobAddConfig;
    public int beautyOptimizeEffectChange;
    public boolean beautySwitchStatus;
    public C1392980mFB dataConfig;
    public BeautyCategoryGender defaultGender;
    public String extraJson;
    public Function1<? super ComposerBeautyExtraBeautify, Unit> getChildrenInitBeautyValueVBlock;
    public final boolean hasTitle;
    public boolean isConvertKey;
    public int itemShape;
    public NoneComposer noneItem;
    public boolean primaryBeautyPanelEnable;
    public final String sequenceKey;
    public boolean uLike2ComposerTagValueConvert;
    public Function1<? super Function0<Unit>, Boolean> updateComposerNodesInterceptor;
    public boolean useResetAll;

    @Deprecated(message = "use BeautyListViewConfig isCircle")
    public static /* synthetic */ void getItemShape$annotations() {
    }

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.abGroup), this.sequenceKey, Boolean.valueOf(this.hasTitle)};
    }

    @Deprecated(message = "use reset all almost")
    public static /* synthetic */ void getUseResetAll$annotations() {
    }

    public final BeautyFilterConfig copy(int i, String sequenceKey, boolean z) {
        Intrinsics.checkNotNullParameter(sequenceKey, "sequenceKey");
        return new BeautyFilterConfig(i, sequenceKey, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BeautyFilterConfig) {
            return CheckNpe.checkEqual(((BeautyFilterConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BeautyFilterConfig:%s,%s,%s", getObjects());
    }

    public final int getAbGroup() {
        return this.abGroup;
    }

    public final boolean getAutoApplyBeauty() {
        return this.autoApplyBeauty;
    }

    public final boolean getBeautyDownloadToThread() {
        return this.beautyDownloadToThread;
    }

    public final boolean getBeautyEffectOptimize() {
        return this.beautyEffectOptimize;
    }

    public final boolean getBeautyMainSwitchConfig() {
        return this.beautyMainSwitchConfig;
    }

    public final boolean getBeautyMobAddConfig() {
        return this.beautyMobAddConfig;
    }

    public final int getBeautyOptimizeEffectChange() {
        return this.beautyOptimizeEffectChange;
    }

    public final boolean getBeautySwitchStatus() {
        return this.beautySwitchStatus;
    }

    public final C1392980mFB getDataConfig() {
        return this.dataConfig;
    }

    public final BeautyCategoryGender getDefaultGender() {
        return this.defaultGender;
    }

    public final String getExtraJson() {
        return this.extraJson;
    }

    public final Function1<ComposerBeautyExtraBeautify, Unit> getGetChildrenInitBeautyValueVBlock() {
        return this.getChildrenInitBeautyValueVBlock;
    }

    public final boolean getHasTitle() {
        return this.hasTitle;
    }

    public final int getItemShape() {
        return this.itemShape;
    }

    public final NoneComposer getNoneItem() {
        return this.noneItem;
    }

    public final boolean getPrimaryBeautyPanelEnable() {
        return this.primaryBeautyPanelEnable;
    }

    public final String getSequenceKey() {
        return this.sequenceKey;
    }

    public final boolean getULike2ComposerTagValueConvert() {
        return this.uLike2ComposerTagValueConvert;
    }

    public final Function1<Function0<Unit>, Boolean> getUpdateComposerNodesInterceptor() {
        return this.updateComposerNodesInterceptor;
    }

    public final boolean getUseResetAll() {
        return this.useResetAll;
    }

    public final boolean isConvertKey() {
        return this.isConvertKey;
    }

    public final void setAutoApplyBeauty(boolean z) {
        this.autoApplyBeauty = z;
    }

    public final void setBeautyDownloadToThread(boolean z) {
        this.beautyDownloadToThread = z;
    }

    public final void setBeautyEffectOptimize(boolean z) {
        this.beautyEffectOptimize = z;
    }

    public final void setBeautyMainSwitchConfig(boolean z) {
        this.beautyMainSwitchConfig = z;
    }

    public final void setBeautyMobAddConfig(boolean z) {
        this.beautyMobAddConfig = z;
    }

    public final void setBeautyOptimizeEffectChange(int i) {
        this.beautyOptimizeEffectChange = i;
    }

    public final void setBeautySwitchStatus(boolean z) {
        this.beautySwitchStatus = z;
    }

    public final void setConvertKey(boolean z) {
        this.isConvertKey = z;
    }

    public final void setGetChildrenInitBeautyValueVBlock(Function1<? super ComposerBeautyExtraBeautify, Unit> function1) {
        this.getChildrenInitBeautyValueVBlock = function1;
    }

    public final void setItemShape(int i) {
        this.itemShape = i;
    }

    public final void setNoneItem(NoneComposer noneComposer) {
        this.noneItem = noneComposer;
    }

    public final void setPrimaryBeautyPanelEnable(boolean z) {
        this.primaryBeautyPanelEnable = z;
    }

    public final void setULike2ComposerTagValueConvert(boolean z) {
        this.uLike2ComposerTagValueConvert = z;
    }

    public final void setUpdateComposerNodesInterceptor(Function1<? super Function0<Unit>, Boolean> function1) {
        this.updateComposerNodesInterceptor = function1;
    }

    public final void setUseResetAll(boolean z) {
        this.useResetAll = z;
    }

    public final void setDataConfig(C1392980mFB c1392980mFB) {
        Intrinsics.checkNotNullParameter(c1392980mFB, "<set-?>");
        this.dataConfig = c1392980mFB;
    }

    public final void setDefaultGender(BeautyCategoryGender beautyCategoryGender) {
        Intrinsics.checkNotNullParameter(beautyCategoryGender, "<set-?>");
        this.defaultGender = beautyCategoryGender;
    }

    public final void setExtraJson(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extraJson = str;
    }

    public BeautyFilterConfig(int i, String sequenceKey, boolean z) {
        Intrinsics.checkNotNullParameter(sequenceKey, "sequenceKey");
        this.abGroup = i;
        this.sequenceKey = sequenceKey;
        this.hasTitle = z;
        this.useResetAll = true;
        this.extraJson = "beautify";
        this.defaultGender = BeautyCategoryGender.FEMALE;
        this.dataConfig = new C1392980mFB();
        this.beautySwitchStatus = true;
    }
}
