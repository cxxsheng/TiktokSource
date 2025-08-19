package com.tt.miniapp.component.awemeuser;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.Event;
import com.tt.miniapp.component.awemeuser.AwemeUserCardEvents;
import com.tt.miniapp.component.awemeuser.AwemeUserCardView;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.StatefulNativeComponent;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.option.ext.WebEventCallback;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class AwemeUserComponent extends StatefulNativeComponent {
    public static final Companion Companion = new Companion();
    public AwemeUserCardView cardView;

    public static final class Companion {
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeUserComponent(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onDestroy(WebEventCallback webEventCallback) {
        super.onDestroy(webEventCallback);
        AwemeUserCardView awemeUserCardView = this.cardView;
        if (awemeUserCardView != null) {
            awemeUserCardView.onDestroy();
        }
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPageResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPageResume(owner);
        AwemeUserCardView awemeUserCardView = this.cardView;
        if (awemeUserCardView != null) {
            awemeUserCardView.onPageResume();
        }
    }

    public final void changeFollowState(boolean z, String str) {
        AwemeUserCardView awemeUserCardView = this.cardView;
        if (awemeUserCardView != null) {
            awemeUserCardView.onFollowStateChangeSilently(z, str);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
        AwemeUserCardView awemeUserCardView = this.cardView;
        if (awemeUserCardView != null) {
            AwemeUserModel awemeUserModel = new AwemeUserModelBuilder(updateProperties.asJsonObj()).data;
            Intrinsics.checkNotNullExpressionValue(awemeUserModel, "AwemeUserModelBuilder(up…perties.asJsonObj()).data");
            awemeUserCardView.updateView(awemeUserModel);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public View onCreateView(Context context, AbsoluteLayout container, ParamsProvider properties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(properties, "properties");
        final AwemeUserModel awemeUserModel = new AwemeUserModelBuilder(properties.asJsonObj()).data;
        MiniAppContext miniAppContext = getMiniAppContext();
        int webViewId = getWebViewId();
        String str = awemeUserModel.uid;
        Intrinsics.checkNotNullExpressionValue(str, "modelData.uid");
        String str2 = awemeUserModel.secUid;
        Intrinsics.checkNotNullExpressionValue(str2, "modelData.secUid");
        AwemeUserCardView awemeUserCardView = new AwemeUserCardView(miniAppContext, container, webViewId, str, str2, awemeUserModel.openId, awemeUserModel.expand, awemeUserModel.awemeId, new AwemeUserCardView.CardEventSubscriber() { // from class: com.tt.miniapp.component.awemeuser.AwemeUserComponent$onCreateView$cardView$1
            @Override // com.tt.miniapp.component.awemeuser.AwemeUserCardView.CardEventSubscriber
            public void onEvent(Event event) throws JSONException {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof AwemeUserCardEvents.OnErrorEvent) {
                    JSONObject json = event.toJson(new JSONObject());
                    json.put("componentId", awemeUserModel.componentId);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "event.toJson(JSONObject(…             }.toString()");
                    BdpLogger.e("AwemeUserComponent", event.getName(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    this.this$0.publishEventToJscAndWebView(event.getName(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
            }
        });
        this.cardView = awemeUserCardView;
        return awemeUserCardView.addView(awemeUserModel);
    }
}
