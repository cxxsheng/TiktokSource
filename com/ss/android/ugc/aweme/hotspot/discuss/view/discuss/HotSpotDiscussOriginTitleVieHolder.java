package com.ss.android.ugc.aweme.hotspot.discuss.view.discuss;

import X.AbstractC1073720dwF;
import X.AbstractC1073770dwK;
import X.C1319970kLQ;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class HotSpotDiscussOriginTitleVieHolder extends AbstractC1073770dwK {
    public static final /* synthetic */ int b = 0;
    public final Lazy a;

    @Override // X.AbstractC1073720dwF
    public final void i2() {
    }

    @Override // X.AbstractC1073720dwF
    public final void onAttach() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotDiscussOriginTitleVieHolder(final View itemView) {
        new AbstractC1073720dwF(itemView) { // from class: X.0dwK
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
            }
        };
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 497));
    }

    @Override // X.AbstractC1073720dwF
    public final void h2(Comment comment) {
        Activity activity = ViewUtils.getActivity(this.itemView.getContext());
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        C1319970kLQ.LIZ(fragmentActivity, fragmentActivity, new ALambdaS908S0100000_24(this, 505));
    }
}
