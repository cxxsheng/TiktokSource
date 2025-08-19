package com.ss.android.ugc.aweme.im.share.settings;

import X.C0UTG;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("im_share_contact_list_request_config")
/* loaded from: classes13.dex */
public final class IMShareContactListRequestConfig {

    @Group(isDefault = true, value = "线上")
    public static final C0UTG LIZ = new C0UTG(Boolean.FALSE, 0L);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(OpenOptimizeTakePhotoMaxW.OPTION_W));
}
