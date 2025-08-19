package com.bytedance.novel.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.novel.audio.notification.session.config.INovelAudioServiceConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("novel_audio_service_settings")
/* loaded from: classes13.dex */
public final class NovelAudioServiceSetting implements INovelAudioServiceConfig {
    public static final NovelAudioServiceSetting LIZ = new NovelAudioServiceSetting();

    @Group(isDefault = true, value = "default")
    public static final NovelAudioServiceConfig LIZIZ = new NovelAudioServiceConfig(true, false);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(144));

    @Override // com.bytedance.novel.audio.notification.session.config.INovelAudioServiceConfig
    public final boolean LIZ() {
        return ((NovelAudioServiceConfig) LIZJ.getValue()).LIZ();
    }

    @Override // com.bytedance.novel.audio.notification.session.config.INovelAudioServiceConfig
    public final boolean LIZIZ() {
        return ((NovelAudioServiceConfig) LIZJ.getValue()).LIZIZ();
    }
}
