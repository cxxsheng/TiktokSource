package com.ss.android.ugc.aweme.setting.item.edit;

import X.C738060SqX;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.feature.settings.CameraSettingsPage;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage;
import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class EditStickerTextColorItem implements ISettingsItem<Integer, Integer> {
    public final ISettingsStorage LIZ;
    public final Lazy LIZIZ;

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final ISettingsStorage getStorage() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final CameraSettingsKey key() {
        return CameraSettingsKey.TextStickerColor;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final CameraSettingsPage page() {
        return CameraSettingsPage.EDIT;
    }

    public EditStickerTextColorItem(ISettingsStorage storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.LIZ = storage;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(156));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final Integer getValue(Integer num) {
        Log.INSTANCE.d("EditStickerTextColorItem", "getValue: ");
        return Integer.valueOf(((C738060SqX) this.LIZIZ.getValue()).LIZ.getInt("last_selected_font_color_edit", -1));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem
    public final void saveValue(Integer num, Integer num2) {
        int iIntValue = num.intValue();
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveValue: ");
        sb.append(iIntValue);
        log.d("EditStickerTextColorItem", StringBuilderCache.release(sb));
        ((C738060SqX) this.LIZIZ.getValue()).LIZ.storeInt("last_selected_font_color_edit", iIntValue);
    }
}
