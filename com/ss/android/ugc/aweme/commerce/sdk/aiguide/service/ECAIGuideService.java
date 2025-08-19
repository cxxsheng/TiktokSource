package com.ss.android.ugc.aweme.commerce.sdk.aiguide.service;

import com.bytedance.ies.abmock.ABManager;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.commerce.sdk.aiguide.lynxui.markdown.ECAIMarkdownLynxShadowNode;
import com.ss.android.ugc.aweme.commerce.sdk.aiguide.lynxui.markdown.ECAIMarkdownLynxUI;
import com.ss.android.ugc.aweme.commerce.service.aiguide.IECAIGuideService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECAIGuideService implements IECAIGuideService {
    public static ECAIGuideService LIZ() {
        return new ECAIGuideService();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.aiguide.IECAIGuideService
    public final List<Object> getBehaviors() {
        ArrayList arrayList = new ArrayList();
        if (ABManager.getInstance().getIntValue(true, "ec_ai_guide_markdown_lynx_ui_register", 31744, 1) == 1) {
            arrayList.add(new Behavior() { // from class: X.0zQH
                @Override // com.lynx.tasm.behavior.Behavior
                public final ShadowNode createShadowNode() {
                    return new ECAIMarkdownLynxShadowNode();
                }

                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new ECAIMarkdownLynxUI(context);
                }
            });
        }
        return arrayList;
    }
}
