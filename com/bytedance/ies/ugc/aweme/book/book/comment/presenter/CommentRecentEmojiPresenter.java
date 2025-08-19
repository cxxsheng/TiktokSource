package com.bytedance.ies.ugc.aweme.book.book.comment.presenter;

import X.AbstractC1359205Dn;
import X.C506230JmU;
import Y.AConsumerS125S0100000_38;
import android.graphics.Rect;
import android.view.View;
import android.widget.EditText;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.book.book.comment.vm.CommentVM;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.service.IEmojiService;
import com.ss.android.ugc.tools.utils.UIUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CommentRecentEmojiPresenter extends BaseCommentPresenter {
    public RecyclerView e;
    public EditText f;
    public AbstractC1359205Dn<Object> g;

    @Override // X.C10FX
    public final void X() {
        a0().e.observe(getFragment(), new C506230JmU(new ALambdaS922S0100000_38(this, 19)));
    }

    @Override // X.C10FX
    public final void W() {
        this.e = (RecyclerView) V(R.id.b2x);
        this.f = (EditText) U(R.id.b2v);
        IEmojiService iEmojiService = EmojiServiceProxy.get();
        RecyclerView recyclerView = this.e;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentContainer");
            recyclerView = null;
        }
        CommentVM commentVMA0 = a0();
        EditText editText = this.f;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
            editText = null;
        }
        this.g = iEmojiService.LJJIJIIJI(5, recyclerView, commentVMA0.Yk1(editText), null, -1, false, false);
        RecyclerView.ItemDecoration itemDecoration = new RecyclerView.ItemDecoration() { // from class: X.08kH
            public final boolean a = false;
            public final int b = (int) UIUtils.dip2Px(16.0f);
            public final int c = (int) UIUtils.dip2Px(32.0f);
            public final int d = (int) UIUtils.dip2Px(12.0f);

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                int itemCount;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                int screenWidth = ((UIUtils.getScreenWidth(parent.getContext()) - (this.b * 2)) - (this.c * 8)) / 7;
                RecyclerView.Adapter adapter = parent.getAdapter();
                int i = 0;
                if (adapter != null) {
                    itemCount = adapter.getItemCount();
                } else {
                    itemCount = 0;
                }
                if (childAdapterPosition == itemCount - 1) {
                    screenWidth = this.b;
                } else if (this.a) {
                    screenWidth = this.d;
                }
                outRect.right = screenWidth;
                if (childAdapterPosition == 0) {
                    i = this.b;
                }
                outRect.left = i;
            }
        };
        RecyclerView recyclerView3 = this.e;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentContainer");
            recyclerView3 = null;
        }
        recyclerView3.setAdapter(this.g);
        RecyclerView recyclerView4 = this.e;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentContainer");
            recyclerView4 = null;
        }
        recyclerView4.setLayoutManager(new LinearLayoutManager(getQContext().context(), 0, false));
        RecyclerView recyclerView5 = this.e;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentContainer");
        } else {
            recyclerView2 = recyclerView5;
        }
        recyclerView2.addItemDecoration(itemDecoration);
        Disposable disposableSubscribe = Observable.create(new ObservableOnSubscribe() { // from class: X.0GoJ
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<List<String>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                CommentService.LIZ.getClass();
                it.onNext(CommentServiceImpl.LLLL().LLJLILLLLZIIL());
                it.onComplete();
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 17), 8), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 18), 8));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        T(disposableSubscribe);
    }

    public final void b0(List<String> list) {
        AbstractC1359205Dn<Object> abstractC1359205Dn;
        List<BaseEmoji> listLIZIZ = EmojiServiceProxy.get().getSmallService().LIZIZ(null, list, 8);
        if (listLIZIZ != null && (abstractC1359205Dn = this.g) != null) {
            abstractC1359205Dn.setData(listLIZIZ);
        }
    }
}
