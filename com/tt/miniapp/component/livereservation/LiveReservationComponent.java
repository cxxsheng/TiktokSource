package com.tt.miniapp.component.livereservation;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.StatefulNativeComponent;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.option.ext.WebEventCallback;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LiveReservationComponent extends StatefulNativeComponent {
    public LiveReservationCardView cardView;

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveReservationComponent(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onDestroy(WebEventCallback webEventCallback) {
        super.onDestroy(webEventCallback);
        LiveReservationCardView liveReservationCardView = this.cardView;
        if (liveReservationCardView != null) {
            liveReservationCardView.onDestroy();
        }
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
        LiveReservationCardView liveReservationCardView = this.cardView;
        if (liveReservationCardView != null) {
            LiveReservationModel liveReservationModel = new LiveReservationModelBuilder(updateProperties.asJsonObj()).data;
            Intrinsics.checkNotNullExpressionValue(liveReservationModel, "LiveReservationModelBuil…perties.asJsonObj()).data");
            liveReservationCardView.updateView(liveReservationModel);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public View onCreateView(Context context, AbsoluteLayout container, ParamsProvider properties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(properties, "properties");
        LiveReservationCardView liveReservationCardView = new LiveReservationCardView(getMiniAppContext(), container, getWebViewId());
        this.cardView = liveReservationCardView;
        LiveReservationModel liveReservationModel = new LiveReservationModelBuilder(properties.asJsonObj()).data;
        Intrinsics.checkNotNullExpressionValue(liveReservationModel, "LiveReservationModelBuil…perties.asJsonObj()).data");
        return liveReservationCardView.addView(liveReservationModel);
    }
}
