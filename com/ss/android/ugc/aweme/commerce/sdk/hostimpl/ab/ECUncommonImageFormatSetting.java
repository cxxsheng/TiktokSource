package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

@SettingsKey("ec_comment_uncommon_image_formats")
/* loaded from: classes4.dex */
public final class ECUncommonImageFormatSetting {

    @Group(isDefault = true, value = "默认")
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf(LiveAudienceAvatarConfig.V1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(390));

    @JvmStatic
    public static final boolean LIZ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return ((List) LIZIZ.getValue()).contains(str);
    }
}
