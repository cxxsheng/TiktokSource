package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment;

import X.AbstractC1035410cwS;
import X.C1035480cwZ;
import X.C1035830cx8;
import X.C1036850cym;
import X.C1037030cz4;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.CommentFeedTopUIModule;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPreviewEdit;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class CommentFeedTopUIModule extends QUIModule {
    public final ViewGroup a;
    public final CommentFeedFragment b;
    public final C1036850cym c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentFeedTopUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CommentFeedTopBackUIModule(this.b));
        arrayList.add(new CommentFeedTopPageNumberUIModule(this.b));
        arrayList.add(new CommentFeedTopDeleteUIModule(this.b));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        String str;
        C1035830cx8 c1035830cx8;
        List<? extends Comment> list;
        C1035830cx8 c1035830cx82;
        C1036850cym c1036850cym = this.c;
        if (c1036850cym != null && (c1035830cx82 = c1036850cym.c) != null) {
            str = c1035830cx82.LIZJ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "preview_image_comment") || ((!CommentFeatureSettingsForPreviewEdit.LIZ() || !C1035480cwZ.LIZJ(this.c)) && (!C1037030cz4.LIZJ() || (c1035830cx8 = this.c.c) == null || (list = c1035830cx8.LIZLLL) == null || list.size() <= 1))) {
            return null;
        }
        final CommentFeedFragment commentFeedFragment = this.b;
        final ViewGroup viewGroup = this.a;
        return new AbstractC1035410cwS(viewGroup, commentFeedFragment) { // from class: X.0cwR
            public final View f;

            @Override // X.AbstractC1035870cxC
            public final boolean Y() {
                return false;
            }

            @Override // X.AbstractC1035870cxC
            public final Class<? extends QUIModule> U() {
                return CommentFeedTopUIModule.class;
            }

            @Override // X.AbstractC1035410cwS, X.AbstractC1035870cxC, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                ConstraintLayout constraintLayout;
                super.onBind(qModel);
                ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                View view = this.a.getView();
                if (view != null) {
                    constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.szj);
                } else {
                    constraintLayout = null;
                }
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                constraintSet.connect(R.id.pr2, 3, R.id.v4__res_0x7f0a90bb, 4, 0);
                constraintSet.applyTo(constraintLayout);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(commentFeedFragment);
                Intrinsics.checkNotNullParameter(commentFeedFragment, "fragment");
                Intrinsics.checkNotNullParameter(viewGroup, "topView");
                this.f = viewGroup;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedTopUIModule(ViewGroup topView, CommentFeedFragment fragment, C1036850cym c1036850cym) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(topView, "topView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = topView;
        this.b = fragment;
        this.c = c1036850cym;
    }
}
