package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("im_topk_people_default_count")
/* loaded from: classes13.dex */
public final class IMTopKPeopleDefaultCount {
    public static final IMTopKPeopleDefaultCount LIZ = new IMTopKPeopleDefaultCount();

    @Group(isDefault = true, value = "默认配置")
    public static final int LIZIZ = LivePhotoEditExperiments.DEFAULT;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(694));
}
