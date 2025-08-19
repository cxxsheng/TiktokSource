package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("tools_ai_creation_new_album_bottom_hint")
/* loaded from: classes.dex */
public final class AICreationNewAlbumBottomHint {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AICreationNewAlbumBottomHint$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.property.AICreationNewAlbumBottomHint$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("tools_ai_creation_new_album_bottom_hint", "为实现图片处理效果，图片将上传至云端处理，处理完成后云端不会储存");
        }
    });

    public static String LIZ() {
        return (String) LIZ.getValue();
    }
}
