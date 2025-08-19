package com.ss.android.ugc.aweme.comment.ui.commentlist;

import X.C1037980d0b;
import X.C1043750d9u;
import X.C508480Jq7;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class AbstractCommentPanel {
    public final FragmentActivity a;
    public final C1043750d9u b;
    public final Lazy c;
    public CommentRoot<?> d;
    public VideoCommentPageParam e;

    public void LIZ(CommentRoot<?> commentRoot) {
        this.d = commentRoot;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractCommentPanel(FragmentActivity activity, Fragment fragment) {
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        if (fragment != 0) {
            Intrinsics.checkNotNull(fragment);
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
            activity = fragment;
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        c1043750d9uLIZIZ.a.observe(activity, new C508480Jq7(new ALambdaS908S0100000_24(this, 250)));
        c1043750d9uLIZIZ.b.observe(activity, new C508480Jq7(new ALambdaS908S0100000_24(this, 251)));
        this.b = c1043750d9uLIZIZ;
        this.c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS855S0100000_24(this, 362));
    }
}
