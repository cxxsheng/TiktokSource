package com.ss.android.ugc.aweme.social.camera.exp;

import X.C1921050zyu;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("social_camera_record_tab_name_config")
/* loaded from: classes33.dex */
public final class SocialCameraRecordTabNameSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final C1921050zyu LIZ = new C1921050zyu("照片", "视频", "文字", "直播");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(673));
}
