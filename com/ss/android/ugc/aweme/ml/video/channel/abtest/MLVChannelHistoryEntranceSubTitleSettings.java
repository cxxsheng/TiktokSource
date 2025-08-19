package com.ss.android.ugc.aweme.ml.video.channel.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("ml_channel_history_entrance_subtitle")
/* loaded from: classes.dex */
public final class MLVChannelHistoryEntranceSubTitleSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MLVChannelHistoryEntranceSubTitleSettings$subTitle$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.abtest.MLVChannelHistoryEntranceSubTitleSettings$subTitle$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("ml_channel_history_entrance_subtitle", "继续看未看完的长视频");
        }
    });
}
