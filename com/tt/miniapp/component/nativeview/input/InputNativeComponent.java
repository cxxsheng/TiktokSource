package com.tt.miniapp.component.nativeview.input;

import android.content.Context;
import android.view.View;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.option.ext.WebEventCallback;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class InputNativeComponent extends BaseAppComponent {
    public Input inputView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputNativeComponent(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onDestroy(WebEventCallback webEventCallback) {
        Input input = this.inputView;
        Intrinsics.checkNotNull(input);
        input.removeView();
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
        Input input = this.inputView;
        Intrinsics.checkNotNull(input);
        InputModel inputModel = new InputModelBuilder(updateProperties.asJsonObj()).data;
        Intrinsics.checkNotNullExpressionValue(inputModel, "InputModelBuilder(update…perties.asJsonObj()).data");
        input.updateView(inputModel, false);
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public View onCreateView(Context context, AbsoluteLayout container, ParamsProvider properties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Input input = new Input(getComponentId(), container, this);
        this.inputView = input;
        Intrinsics.checkNotNull(input);
        InputModel inputModel = new InputModelBuilder(properties.asJsonObj()).data;
        Intrinsics.checkNotNullExpressionValue(inputModel, "InputModelBuilder(properties.asJsonObj()).data");
        input.addView(inputModel);
        Input input2 = this.inputView;
        Intrinsics.checkNotNull(input2);
        return input2;
    }
}
