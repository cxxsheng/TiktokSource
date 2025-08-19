package com.ss.android.ugc.aweme.image.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("fresco_auto_sr")
/* loaded from: classes32.dex */
public final class ABFrescoAutoSr {

    @Group(isDefault = true, value = "")
    public static final FrescoAutoSrConfig LIZ = new FrescoAutoSrConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(LivePhotoEditExperiments.DEFAULT));
}
