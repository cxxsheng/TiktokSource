package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("aweme_share_copy_channel_sort")
/* loaded from: classes37.dex */
public final class ShareCopySortSettings {

    @Group(isDefault = true)
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("copy", "weixin", "weixin_moments", "qq", "qzone", "weibo");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(250));
}
