package com.ss.android.ugc.aweme.im.abtest;

import X.C14PE;
import X.C1918770zvE;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("im_audio_to_text_config")
/* loaded from: classes37.dex */
public final class IMASRSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final C14PE LIZ = new C14PE("douyin_im_input_stream", "wss://speech.bytedance.com", "/api/v1/sauc", "sauc_input_common", true, CollectionsKt__CollectionsKt.mutableListOf(new C1918770zvE("普通话", "zh-CN"), new C1918770zvE("粤语", "yue"), new C1918770zvE("川渝方言", "sichuan"), new C1918770zvE("英语", "en-US")), 3, 0.5f);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(339));

    public static C14PE LIZ() {
        return (C14PE) LIZIZ.getValue();
    }
}
