package com.ss.android.ugc.aweme.visionsearch.ui.view.behavior;

import X.C04H7;
import X.C0HK7;
import X.C2271861DpN;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class RelatedBottomSheetBehavior extends CommentBottomSheetBehavior<View> {
    public int z;

    public RelatedBottomSheetBehavior() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelatedBottomSheetBehavior(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    @Override // com.ss.android.ugc.aweme.visionsearch.ui.view.behavior.CommentBottomSheetBehavior
    public final boolean shouldHide(View child, float f) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (this.i) {
            return true;
        }
        if (this.z <= 0) {
            Context context = C04H7.LIZ;
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.z = C2271861DpN.LIZ(context);
        }
        Math.abs(C0HK7.LIZ(C04H7.LIZ) - (child.getTop() + (f * 0.1f)));
        return true;
    }
}
