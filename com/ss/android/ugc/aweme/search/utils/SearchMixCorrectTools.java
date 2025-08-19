package com.ss.android.ugc.aweme.search.utils;

import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes43.dex */
public final class SearchMixCorrectTools {
    public static final /* synthetic */ int LIZ = 0;

    public static final class OnOffsetChangedListener implements AppBarLayout.OnOffsetChangedListener {
        public final AppBarLayout a;
        public final Lazy b;
        public final Lazy c;
        public final Lazy d;

        public OnOffsetChangedListener(AppBarLayout appBarLayout) {
            Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
            this.a = appBarLayout;
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
            this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 199));
            this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 198));
            this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, CameraPositionSearchWaitTime.DEFAULT));
        }

        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            float height;
            float f;
            float fCoerceAtMost;
            Float fValueOf;
            if (((View) this.b.getValue()).getVisibility() != 0 && ((View) this.c.getValue()).getVisibility() != 0) {
                f = 0.0f;
                fCoerceAtMost = 0.0f;
                height = 0.0f;
            } else {
                height = ((View) this.b.getValue()).getHeight() - i;
                f = i;
                fCoerceAtMost = RangesKt___RangesKt.coerceAtMost((-i) - ((View) this.c.getValue()).getHeight(), 0);
            }
            if (f == ((View) this.c.getValue()).getTranslationY() && fCoerceAtMost == ((View) this.b.getValue()).getTranslationY()) {
                View view = (View) this.d.getValue();
                if (view != null) {
                    fValueOf = Float.valueOf(view.getTranslationY());
                } else {
                    fValueOf = null;
                }
                if (Intrinsics.areEqual(height, fValueOf)) {
                    return;
                }
            }
            ((View) this.c.getValue()).setTranslationY(f);
            ((View) this.b.getValue()).setTranslationY(fCoerceAtMost);
            View view2 = (View) this.d.getValue();
            if (view2 != null) {
                view2.setTranslationY(height);
            }
        }
    }
}
