package com.ss.android.ugc.aweme.comment.adapter;

import X.AbstractC1042930d8a;
import X.C1041590d6Q;
import X.C1043270d98;
import X.C1043750d9u;
import X.InterfaceC1041790d6k;
import X.InterfaceC1043310d9C;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;

/* loaded from: classes18.dex */
public abstract class BaseCommentAdapter<T> extends AbstractC1042930d8a<T> {
    public CommentRoot<?> A;
    public VideoCommentPageParam B;
    public final Lazy C = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 206));
    public final Lazy D = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 207));
    public InterfaceC1043310d9C E;
    public LifecycleOwner F;
    public C1043750d9u G;

    public abstract CommentAdapterMobs LLLLZIL();

    public abstract C1041590d6Q LLLLZLL();

    public InterfaceC1041790d6k LLLLZLLIL() {
        return null;
    }

    public abstract ICommentItem LLLZIIL(RecyclerView.ViewHolder viewHolder);

    public void LLLZL() {
    }

    public abstract boolean LLLZLL();

    public boolean LLLZLZ() {
        return false;
    }

    public abstract boolean LLLZZ(RecyclerView.ViewHolder viewHolder);

    public abstract boolean LLZ();

    public abstract void LLZIL(String str);

    public abstract void LLZILL(String str);

    public abstract void LLZLI(Comment comment);

    public abstract void LLZLL(boolean z);

    public abstract void LLZLLIL(String str);

    public abstract void LLZLLLL();

    public abstract void LLZZ(C1043750d9u c1043750d9u);

    public abstract void LLZZLLIL();

    public abstract void LLZZZIL(Fragment fragment);

    public abstract void LLZZZZ(C1043270d98 c1043270d98);

    public abstract void b(InterfaceC1043310d9C interfaceC1043310d9C);

    public abstract void c(String str);

    public abstract void e(User user);

    public CommentRoot<?> LLLZ() {
        return this.A;
    }

    public VideoCommentPageParam LLLZIL() {
        return this.B;
    }

    public final CommentAdapterMobs LLLLZLLLI() {
        return (CommentAdapterMobs) this.C.getValue();
    }

    public final C1041590d6Q LLLZI() {
        return (C1041590d6Q) this.D.getValue();
    }

    public void LLZZJLIL(CommentRoot<?> commentRoot) {
        this.A = commentRoot;
    }

    public void a(VideoCommentPageParam videoCommentPageParam) {
        this.B = videoCommentPageParam;
    }
}
