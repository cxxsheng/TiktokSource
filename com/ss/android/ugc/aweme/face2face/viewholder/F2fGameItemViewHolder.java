package com.ss.android.ugc.aweme.face2face.viewholder;

import X.C1361490lQO;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.face2face.ui.F2fGameItemView;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class F2fGameItemViewHolder extends RecyclerView.ViewHolder {
    public final F2fGameItemView a;
    public C1361490lQO b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2fGameItemViewHolder(F2fGameItemView gameitemView) {
        super(gameitemView);
        Intrinsics.checkNotNullParameter(gameitemView, "gameitemView");
        this.a = gameitemView;
        ViewExtensionFunctionsKt.onDebounceClick(500L, gameitemView, new ALambdaS913S0100000_29(this, 324));
    }
}
