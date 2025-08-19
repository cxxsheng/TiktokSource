package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("music_panel_mic_permission_tips")
/* loaded from: classes.dex */
public final class MusicPanelMicPermissionTips {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MusicPanelMicPermissionTips$permissionTips$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.property.MusicPanelMicPermissionTips$permissionTips$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("music_panel_mic_permission_tips", "未开启麦克风权限，无法录制声音");
            if (stringValue == null) {
                Lazy lazy = MusicPanelMicPermissionTips.LIZ;
                return "未开启麦克风权限，无法录制声音";
            }
            return stringValue;
        }
    });
}
