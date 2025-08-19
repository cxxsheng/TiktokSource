package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_image_compress_check_setting")
/* loaded from: classes29.dex */
public final class ImImageSendCheckSetting {

    @Group(isDefault = true)
    public static final ImageCompressConfig LIZ = new ImageCompressConfig(false, false, 1024, 0.8f, 30);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(564));
}
