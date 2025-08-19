package com.bytedance.bdp.app.interactgame.biz.render;

import android.app.Activity;
import android.view.Surface;
import android.view.ViewGroup;
import android.view.Window;
import com.bytedance.bdp.app.interactgame.biz.ime.KeyboardDialog;
import com.bytedance.bdp.app.interactgame.biz.ui.container.InnerInteractAppView;
import com.bytedance.bdp.app.interactgame.core.InteractGameContext;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class InteractViewService extends ContextService<InteractGameContext> {
    public abstract void bindAppContainer(BdpAppContainer bdpAppContainer);

    public abstract void bindSurface(Surface surface);

    public abstract BdpAppContainer getAppContainer();

    public abstract ViewGroup getContainerView();

    public abstract Activity getCurrentActivity();

    public abstract ViewGroup getFloatContainerView();

    public abstract String getFloatSonicViewIdOrNull();

    public abstract Chain<String> getFloatSonicViewIdSafety();

    public abstract int getFloatViewHeight();

    public abstract int getFloatViewWidth();

    public abstract InteractGameView getGameView();

    public abstract InnerInteractAppView getInnerInteractAppView();

    public abstract KeyboardDialog getKeyboardDialog();

    public abstract int getKeyboardStyle();

    public abstract String getSonicViewIdOrNull();

    public abstract Chain<String> getSonicViewIdSafety();

    public abstract int getViewHeight();

    public abstract int getViewWidth();

    public abstract Window getWindow();

    public abstract boolean hasBoundContainer();

    public abstract boolean hasSubView();

    public abstract void initNativeViewLayout();

    public abstract void initVConsoleView();

    public abstract void preload();

    public abstract void setCastPreferredFPS(int i);

    public abstract void startViewLaunch();

    public abstract void unbindAppContainer(int i);

    public abstract boolean useFixSizeFloatView();

    public abstract boolean useFixSizeRootView();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractViewService(InteractGameContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
