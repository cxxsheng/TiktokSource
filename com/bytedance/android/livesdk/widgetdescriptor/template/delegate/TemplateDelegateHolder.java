package com.bytedance.android.livesdk.widgetdescriptor.template.delegate;

import X.C066U;
import X.C068G;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.template.delegate.BaseTemplateDelegate;
import com.bytedance.android.live.core.tetris.template.delegate.ITemplateDelagateHolder;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class TemplateDelegateHolder implements ITemplateDelagateHolder {
    public LayerContext LIZ;
    public ViewModelProvider LIZIZ;
    public final C066U LIZJ = new C068G() { // from class: X.066U
        @Override // X.C068G
        public final <T extends ViewModel> T getViewModel(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            ViewModelProvider viewModelProvider = this.a.LIZIZ;
            if (viewModelProvider == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModelProvider");
                viewModelProvider = null;
            }
            return (T) viewModelProvider.get(modelClass);
        }
    };
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 507));

    @Override // com.bytedance.android.live.core.tetris.template.delegate.ITemplateDelagateHolder
    public final List<BaseTemplateDelegate<? extends LayerContext>> getAllDelagete() {
        return CollectionsKt___CollectionsKt.toList(((Map) this.LIZLLL.getValue()).values());
    }

    @Override // com.bytedance.android.live.core.tetris.template.delegate.ITemplateDelagateHolder
    public final BaseTemplateDelegate<? extends LayerContext> getDeleagte(Class<? extends BaseTemplateDelegate<? extends LayerContext>> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (BaseTemplateDelegate) ((Map) this.LIZLLL.getValue()).get(clazz);
    }
}
