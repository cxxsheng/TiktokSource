package com.ss.android.ugc.aweme.hubble.dynamic.doublelist;

import android.view.View;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class ILynxHubbleDoubleList<T extends View> extends LynxUI<T> {
    @LynxUIMethod
    public abstract void appear(Callback callback);

    @LynxUIMethod
    public abstract void disappear(Callback callback);

    @LynxUIMethod
    public abstract void refresh(ReadableMap readableMap, Callback callback);

    @LynxUIMethod
    public abstract void scrollEnable(ReadableMap readableMap, Callback callback);

    @LynxUIMethod
    public abstract void scrollToTop(Callback callback);

    @LynxProp(name = "common-request-params")
    public abstract void setCommonRequestParams(Dynamic dynamic);

    @LynxProp(name = "common-track-params")
    public abstract void setCommonTrackParams(Dynamic dynamic);

    @LynxProp(name = "preload-load-more-config")
    public abstract void setPreloadLoadMoreConfig(Dynamic dynamic);

    @LynxProp(name = "sticky-top")
    public abstract void setStickyTop(int i);

    @LynxProp(name = "support-pull-refresh")
    public abstract void setSupportPullRefresh(boolean z);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILynxHubbleDoubleList(LynxContext lynxContext) {
        super(lynxContext);
        Intrinsics.checkNotNullParameter(lynxContext, "lynxContext");
    }
}
