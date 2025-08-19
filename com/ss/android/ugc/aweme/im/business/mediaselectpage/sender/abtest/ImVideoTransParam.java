package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@SettingsKey("im_video_quality_parameter")
/* loaded from: classes40.dex */
public final class ImVideoTransParam {

    @Group(isDefault = true, value = "默认")
    public static final VideoCompileParamWrapper LIZ = new VideoCompileParamWrapper(new VideoCompileParam(new VideoParamLimit(30, Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W), 1080, 120, Float.valueOf(2.5f)), new VideoParamLimit(30, Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W), 1080, 120, Float.valueOf(6.0f))));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(667));

    public static VideoCompileParamWrapper LIZ() {
        return (VideoCompileParamWrapper) LIZIZ.getValue();
    }
}
