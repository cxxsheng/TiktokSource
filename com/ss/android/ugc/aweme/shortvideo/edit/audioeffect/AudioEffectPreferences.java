package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect;

import com.bytedance.cukaie.closet.annotation.Closet;
import com.bytedance.cukaie.closet.annotation.In;
import com.bytedance.cukaie.closet.annotation.Out;

@Closet("AudioEffect")
/* loaded from: classes49.dex */
public interface AudioEffectPreferences {
    @Out("resource_version")
    int getResourceVersion(int i);

    @In("resource_version")
    void setResourceVersion(int i);
}
