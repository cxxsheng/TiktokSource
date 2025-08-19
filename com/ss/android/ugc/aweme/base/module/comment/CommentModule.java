package com.ss.android.ugc.aweme.base.module.comment;

import X.C0Y5K;
import X.C864900Xpd;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public final class CommentModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C864900Xpd c864900Xpd = new C864900Xpd();
        LJJ(c864900Xpd);
        return c864900Xpd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentModule(View rootView) {
        super(rootView, 0, null, null, 14);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof SearchCardParams) {
            List<Comment> list = ((SearchCardParams) qModel).n;
            if (list == null || !list.isEmpty()) {
                return 0;
            }
            return 8;
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIL(Aweme data, Map dirtyFields) {
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        Intrinsics.checkNotNullParameter(data, "data");
        Set set = (Set) dirtyFields.get(data);
        if (set != null) {
            boolean zContains = set.contains("comment_list");
            boolean zContains2 = set.contains("cmt_swt");
            if (zContains || zContains2) {
                C0Y5K.LIZIZ(getUiManager(), this, this.b);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d1180);
        ViewGroup.LayoutParams layoutParams = viewLJIIZILJ.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return viewLJIIZILJ;
    }
}
