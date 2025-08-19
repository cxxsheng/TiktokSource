package com.ss.android.ugc.aweme.setting.ab;

import X.C821060W2r;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("system_auth_settings_explain_text")
/* loaded from: classes13.dex */
public final class SystemAuthSettingExplainTextSettings {

    @Group
    public static final C821060W2r LIZ = new C821060W2r("开启后，可以帮助你和通讯录中的朋友在抖音找到彼此。", "关闭后，将无法为你推荐通讯录好友。", "关闭后，将无法上传本地相册/存储中的照片或视频进行发布，也无法下载作品到你的本地相册/存储。", "关闭后，将无法为你推荐位置相关的服务。", "关闭后，将无法使用抖音拍摄作品。", "关闭后，将无法使用抖音拍摄作品。");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(887));

    public static C821060W2r LIZ() {
        return (C821060W2r) LIZIZ.getValue();
    }
}
