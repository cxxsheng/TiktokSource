package com.tt.miniapp.component.nativeview.textarea;

import android.content.Context;
import android.view.View;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.option.ext.WebEventCallback;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class TextAreaComponent extends BaseAppComponent {
    public Textarea textAreaView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextAreaComponent(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onDestroy(WebEventCallback webEventCallback) {
        Textarea textarea = this.textAreaView;
        Intrinsics.checkNotNull(textarea);
        textarea.removeView();
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
        Textarea textarea = this.textAreaView;
        Intrinsics.checkNotNull(textarea);
        TextAreaModel textAreaModelData = new TextAreaModelBuilder(updateProperties.asJsonObj()).data();
        Intrinsics.checkNotNullExpressionValue(textAreaModelData, "TextAreaModelBuilder(upd…rties.asJsonObj()).data()");
        textarea.updateView(textAreaModelData);
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public View onCreateView(Context context, AbsoluteLayout container, ParamsProvider properties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Textarea textarea = new Textarea(getComponentId(), container, this);
        this.textAreaView = textarea;
        Intrinsics.checkNotNull(textarea);
        TextAreaModel textAreaModelData = new TextAreaModelBuilder(properties.asJsonObj()).data();
        Intrinsics.checkNotNullExpressionValue(textAreaModelData, "TextAreaModelBuilder(pro…rties.asJsonObj()).data()");
        textarea.addView(textAreaModelData);
        Textarea textarea2 = this.textAreaView;
        Intrinsics.checkNotNull(textarea2);
        return textarea2;
    }
}
