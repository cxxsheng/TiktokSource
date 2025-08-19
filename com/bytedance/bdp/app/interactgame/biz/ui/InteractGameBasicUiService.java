package com.bytedance.bdp.app.interactgame.biz.ui;

import android.view.ViewGroup;
import com.bytedance.bdp.app.interactgame.biz.render.InteractViewService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractGameBasicUiService extends BasicUiService {
    @Override // com.bytedance.bdp.appbase.ui.contextservice.BasicUiService
    public ViewGroup getContainerView() {
        return ((InteractViewService) getAppContext().getService(InteractViewService.class)).getContainerView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractGameBasicUiService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
