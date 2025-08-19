package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey(preciseExperiment = true, value = "awe_video_cover_text_sticker_business_key")
/* loaded from: classes11.dex */
public final class NewCoverTextTemplatePreloadExperiment {
    public static final NewCoverTextTemplatePreloadExperiment INSTANCE = new NewCoverTextTemplatePreloadExperiment();

    @Group(isDefault = true, value = "线上对照")
    public static final String DEFAULT = "";
    public static final Lazy businessKey$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(357));

    public final String getBusinessKey() {
        return (String) businessKey$delegate.getValue();
    }
}
