package com.ss.android.ugc.aweme.refactor.view;

import X.C1391150mCE;
import android.view.View;
import com.ss.android.ugc.aweme.top.view.impl.CKBeautyListViewHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class RefactoredCKBeautyListItemViewHolder extends CKBeautyListViewHolder {
    public final Lazy k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefactoredCKBeautyListItemViewHolder(View view, C1391150mCE config) {
        super(view, config);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 634));
    }
}
