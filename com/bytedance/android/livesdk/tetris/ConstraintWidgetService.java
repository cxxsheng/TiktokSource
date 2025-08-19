package com.bytedance.android.livesdk.tetris;

import X.C1633906Le;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.core.tetris.layer.core.layout.IConstraintWidgetService;

/* loaded from: classes48.dex */
public class ConstraintWidgetService implements IConstraintWidgetService {
    @Override // com.bytedance.android.live.core.tetris.layer.core.layout.IConstraintWidgetService
    public C1633906Le getViewWidget(ConstraintLayout constraintLayout, View view) {
        ConstraintWidget viewWidget;
        if (constraintLayout != null && (viewWidget = constraintLayout.getViewWidget(view)) != null) {
            int i = viewWidget.LJJIJIIJIL;
            int i2 = viewWidget.LJJIIZ + i;
            int i3 = viewWidget.LJJIJIL;
            return new C1633906Le(i, i2, i3, viewWidget.LJJIIZI + i3);
        }
        return null;
    }
}
