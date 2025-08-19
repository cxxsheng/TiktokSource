package com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor;

import X.C03L9;
import X.C1037980d0b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFloatFoldViewHelper {
    @JvmStatic
    public static final void LIZ(RecyclerView recyclerView, FragmentActivity activity, Fragment fragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (recyclerView == null) {
            return;
        }
        C1037980d0b.LIZIZ(activity).v.observe(activity, new C03L9(new ALambdaS247S0300000_24(recyclerView, activity, fragment, 21)));
    }
}
