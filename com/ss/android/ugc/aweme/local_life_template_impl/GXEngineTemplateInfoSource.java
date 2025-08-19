package com.ss.android.ugc.aweme.local_life_template_impl;

import com.alibaba.gaiax.data.cache.GXTemplateInfoSource;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineTemplateInfoSource;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXEngineTemplateInfoSource implements IGXEngineTemplateInfoSource {
    public static volatile GXEngineTemplateInfoSource LIZ;

    public static GXEngineTemplateInfoSource LIZIZ() {
        if (LIZ == null) {
            synchronized (GXEngineTemplateInfoSource.class) {
                if (LIZ == null) {
                    LIZ = new GXEngineTemplateInfoSource();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.local_life_template_api.IGXEngineTemplateInfoSource
    public final void LIZ(String templateId) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        GXTemplateInfoSource.Companion.getInstance().clearByTemplateId("live_life_templates", templateId);
    }
}
