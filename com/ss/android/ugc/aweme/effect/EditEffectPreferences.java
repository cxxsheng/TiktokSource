package com.ss.android.ugc.aweme.effect;

import com.bytedance.cukaie.closet.annotation.Closet;
import com.bytedance.cukaie.closet.annotation.In;
import com.bytedance.cukaie.closet.annotation.Out;

@Closet("EditEffectConfig")
/* loaded from: classes49.dex */
public interface EditEffectPreferences {
    @Out("fallback_resource_version")
    int getResourceVersion(int i);

    @In("fallback_resource_version")
    void setResourceVersion(int i);
}
