package com.ss.android.ugc.aweme.local_life_template_impl;

import android.content.Context;
import android.view.View;
import com.alibaba.gaiax.GXTemplateEngine;
import com.alibaba.gaiax.api.IGXTemplateEngine;
import com.alibaba.gaiax.model.GXTemplateData;
import com.alibaba.gaiax.template.GXMeasureSize;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineTemplateEngine;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXEngineTemplateEngine implements IGXEngineTemplateEngine {
    public static volatile GXEngineTemplateEngine LIZ;

    public static GXEngineTemplateEngine LIZ() {
        if (LIZ == null) {
            synchronized (GXEngineTemplateEngine.class) {
                if (LIZ == null) {
                    LIZ = new GXEngineTemplateEngine();
                }
            }
        }
        return LIZ;
    }

    @Override // com.alibaba.gaiax.api.IGXTemplateEngine
    public final void destroyView(View view) {
        GXTemplateEngine.Companion.getInstance().destroyView(view);
    }

    @Override // com.alibaba.gaiax.api.IGXTemplateEngine
    public final IGXTemplateEngine init(Context context) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(context, "context");
        GXTemplateEngine companion = GXTemplateEngine.Companion.getInstance();
        companion.init(context);
        return companion;
    }

    @Override // com.alibaba.gaiax.api.IGXTemplateEngine
    public final void onAppear(View targetView) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        GXTemplateEngine.Companion.getInstance().onAppear(targetView);
    }

    @Override // com.alibaba.gaiax.api.IGXTemplateEngine
    public final void onDisappear(View targetView) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        GXTemplateEngine.Companion.getInstance().onDisappear(targetView);
    }

    @Override // com.alibaba.gaiax.api.IGXTemplateEngine
    public final View getGXViewById(View view, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return GXTemplateEngine.Companion.getInstance().getGXViewById(view, id);
    }

    @Override // com.alibaba.gaiax.api.IGXTemplateEngine
    public final View createView(GXTemplateItem gxTemplateItem, GXMeasureSize gxMeasureSize) {
        Intrinsics.checkNotNullParameter(gxTemplateItem, "gxTemplateItem");
        Intrinsics.checkNotNullParameter(gxMeasureSize, "gxMeasureSize");
        return GXTemplateEngine.Companion.getInstance().createView(gxTemplateItem, gxMeasureSize);
    }

    @Override // com.alibaba.gaiax.api.IGXTemplateEngine
    public final void bindData(View view, GXTemplateData gxTemplateData, GXMeasureSize gXMeasureSize, boolean z, Function0<Unit> function0) throws Exception {
        Intrinsics.checkNotNullParameter(gxTemplateData, "gxTemplateData");
        GXTemplateEngine.Companion.getInstance().bindData(view, gxTemplateData, gXMeasureSize, z, function0);
    }
}
