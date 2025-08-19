package com.ss.android.ugc.aweme.search.common.base;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class ECSearchBaseModule extends QUIModule {
    public View a;

    public abstract View LJIIZILJ(ViewGroup viewGroup);

    public final View LJIJ() {
        View view = this.a;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    public ECSearchBaseModule(int i) {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.a == null) {
            View viewLJIIZILJ = LJIIZILJ(viewGroup);
            Intrinsics.checkNotNullParameter(viewLJIIZILJ, "<set-?>");
            this.a = viewLJIIZILJ;
        }
        return LJIJ();
    }
}
