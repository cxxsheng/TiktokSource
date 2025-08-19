package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@SettingsKey("ugc_lora_livephoto_image_duration")
/* loaded from: classes2.dex */
public final class UGCLoraLivePhotoImageDuration {
    public static final UGCLoraLivePhotoImageDuration INSTANCE = new UGCLoraLivePhotoImageDuration();

    @Group("耗时ms")
    public static final UGCLoraLivePhotoDuration DEFAULT = new UGCLoraLivePhotoDuration(1500, 500);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(555));

    public final UGCLoraLivePhotoDuration getDEFAULT() {
        return DEFAULT;
    }

    public final UGCLoraLivePhotoDuration getConfig() {
        return (UGCLoraLivePhotoDuration) config$delegate.getValue();
    }
}
