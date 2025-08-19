package com.ss.android.ugc.aweme.setting.ab;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("can_be_searched_by_strangers_dialog_content")
/* loaded from: classes.dex */
public final class CanBeSearchedByStrangersDialogContent {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<String>() { // from class: com.ss.android.ugc.aweme.setting.ab.CanBeSearchedByStrangersDialogContent$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("can_be_searched_by_strangers_dialog_content", "关闭后，陌生人在抖音内无法搜到你的账号、视频、直播等，你关注的人和你的粉丝除外。你收到的互动可能变少。");
        }
    });
}
