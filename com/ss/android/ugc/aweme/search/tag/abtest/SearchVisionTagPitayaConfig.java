package com.ss.android.ugc.aweme.search.tag.abtest;

import X.C1223360hpb;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("visual_pause_tag_pitaya_config")
/* loaded from: classes20.dex */
public final class SearchVisionTagPitayaConfig {

    @Group(isDefault = true, value = "关闭")
    public static final C1223360hpb LIZ = new C1223360hpb(0, Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(825));
}
