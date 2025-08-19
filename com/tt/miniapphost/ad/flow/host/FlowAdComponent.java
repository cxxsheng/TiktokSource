package com.tt.miniapphost.ad.flow.host;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.tt.miniapp.ad.service.AdEventService;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.StatefulNativeComponent;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapphost.ad.flow.ui.FlowAdContainer;
import com.tt.miniapphost.ad.flow.util.EventHelper;
import com.tt.option.ext.WebEventCallback;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class FlowAdComponent extends StatefulNativeComponent {
    public static final Companion Companion = new Companion();
    public FlowAdContainer mFlowAdContainer;

    public static final class Companion {
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowAdComponent(MiniAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onDestroy(WebEventCallback webEventCallback) {
        super.onDestroy(webEventCallback);
        BdpLogger.d("FlowAdComponent", "onDestroy");
        FlowAdContainer flowAdContainer = this.mFlowAdContainer;
        if (flowAdContainer != null) {
            flowAdContainer.onDestroy();
        }
        this.mFlowAdContainer = null;
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPagePause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPagePause(owner);
        BdpLogger.d("FlowAdComponent", "onPagePause");
        FlowAdContainer flowAdContainer = this.mFlowAdContainer;
        if (flowAdContainer != null) {
            flowAdContainer.onPause();
        }
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPageResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPageResume(owner);
        BdpLogger.d("FlowAdComponent", "onPageResume");
        FlowAdContainer flowAdContainer = this.mFlowAdContainer;
        if (flowAdContainer != null) {
            flowAdContainer.onResume();
        }
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
        BdpLogger.d("FlowAdComponent", "onUpdateView");
        FlowAdContainer flowAdContainer = this.mFlowAdContainer;
        if (flowAdContainer != null) {
            flowAdContainer.onUpdateView(updateProperties, webEventCallback);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        EventHelper.INSTANCE.callbackFailure(webEventCallback, 1003, 10402, "internal error", 91, "F");
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public View onCreateView(Context context, AbsoluteLayout container, ParamsProvider properties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(properties, "properties");
        BdpManager.getInst().getService(AdEventService.class);
        BdpLogger.d("FlowAdComponent", "onCreateView");
        String strOptString = properties.optString("flowAdId", String.valueOf(getComponentId()));
        if (strOptString == null) {
            strOptString = String.valueOf(getComponentId());
        }
        String str = "";
        String strOptString2 = properties.optString("scrollContainerType", "");
        if (strOptString2 != null) {
            str = strOptString2;
        }
        FlowAdContainer flowAdContainer = new FlowAdContainer(getMiniAppContext(), container, this, strOptString);
        flowAdContainer.setScrollContainerType(str);
        this.mFlowAdContainer = flowAdContainer;
        FlowAdContainer flowAdContainer2 = this.mFlowAdContainer;
        Intrinsics.checkNotNull(flowAdContainer2);
        flowAdContainer2.onCreateView(properties, webEventCallback);
        FlowAdContainer flowAdContainer3 = this.mFlowAdContainer;
        Intrinsics.checkNotNull(flowAdContainer3);
        return flowAdContainer3;
    }
}
