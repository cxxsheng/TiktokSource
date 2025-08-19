package com.bytedance.ies.ui_for_d.view.customView;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.material.appbar.AppBarLayout;

/* loaded from: classes42.dex */
public class NaviNonDragBehavior extends AppBarLayout.Behavior {
    public NaviNonDragBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setDragCallback(new AppBarLayout.Behavior.DragCallback() { // from class: X.1B2y
            @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.BaseDragCallback
            public final boolean canDrag(AppBarLayout appBarLayout) {
                return false;
            }
        });
    }
}
