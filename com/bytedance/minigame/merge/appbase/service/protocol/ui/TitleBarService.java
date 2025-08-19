package com.bytedance.minigame.merge.appbase.service.protocol.ui;

import android.graphics.Rect;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class TitleBarService extends ContextService<BdpAppContext> {
    public abstract Rect getMenuButtonBoundingClientRect();

    public abstract void setMenuButtonVisibility(boolean z);

    public abstract void setRestartMenuVisibility(boolean z);

    public abstract void setShareMenuVisibility(boolean z);

    public abstract void showMorePanel(ResultCallback resultCallback);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleBarService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
