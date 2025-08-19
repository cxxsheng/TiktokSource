package com.bytedance.ies.ugc.aweme.book.book.comment;

import X.C10EA;
import X.C19254110Ee;
import X.C19254410Eh;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.ies.ugc.aweme.book.book.comment.presenter.BaseCommentPresenter;
import com.bytedance.ies.ugc.aweme.book.book.comment.presenter.CommentClosePresenter;
import com.bytedance.ies.ugc.aweme.book.book.comment.uimodule.CommentBottomPanelModule;
import com.bytedance.ies.ugc.aweme.book.book.comment.uimodule.CommentInputUiModule;
import com.bytedance.ies.ugc.aweme.book.book.comment.uimodule.CommentStarUiModule;
import com.bytedance.ies.ugc.aweme.book.book.comment.uimodule.CommentTitleUiModule;
import com.bytedance.ies.ugc.aweme.book.book.comment.vm.CommentVM;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.bytedance.ies.ugc.aweme.knowledge.base.BaseDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CommentDialogFragment extends BaseDialogFragment {
    public static final C19254410Eh Companion = new C19254410Eh();
    public LearningBookDetailViewModel bookDetailViewModel;
    public C10EA commentConfig;
    public final Lazy viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 10));

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseDialogFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d2153;
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/book/book/comment/CommentDialogFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CommentDialogFragment";
    }

    public final LearningBookDetailViewModel getBookDetailViewModel() {
        return this.bookDetailViewModel;
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.commentConfig = null;
    }

    public final CommentVM getViewModel() {
        return (CommentVM) this.viewModel$delegate.getValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseDialogFragment
    public QModel qModel() {
        BottomSheetDialog bottomSheetDialog;
        Dialog dialog = getDialog();
        if (dialog instanceof BottomSheetDialog) {
            bottomSheetDialog = (BottomSheetDialog) dialog;
        } else {
            bottomSheetDialog = null;
        }
        return new C19254110Ee(bottomSheetDialog, this.commentConfig);
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseDialogFragment
    public List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.mutableListOf(new CommentTitleUiModule(), new CommentStarUiModule(), new CommentInputUiModule(), new CommentBottomPanelModule());
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseDialogFragment
    public List<Pair<Integer, QPresenter>> subPresenters() {
        return CollectionsKt__CollectionsKt.mutableListOf(TuplesKt.to(0, new BaseCommentPresenter() { // from class: X.10Ei
            @Override // X.C10FX
            public final void W() {
                BottomSheetDialog bottomSheetDialog;
                Window window;
                BottomSheetDialog bottomSheetDialog2;
                BottomSheetBehavior<FrameLayout> behavior;
                BottomSheetDialog bottomSheetDialog3;
                FrameLayout bottomSheet;
                C19254110Ee c19254110Ee = this.d;
                if (c19254110Ee != null && (bottomSheetDialog3 = c19254110Ee.a) != null && (bottomSheet = bottomSheetDialog3.getBottomSheet()) != null) {
                    bottomSheet.setMinimumHeight(0);
                    bottomSheet.getLayoutParams().height = -1;
                    bottomSheet.setBackgroundColor(0);
                }
                C19254110Ee c19254110Ee2 = this.d;
                if (c19254110Ee2 != null && (bottomSheetDialog2 = c19254110Ee2.a) != null && (behavior = bottomSheetDialog2.getBehavior()) != null) {
                    behavior.setState(3);
                    behavior.f7510m = false;
                }
                C19254110Ee c19254110Ee3 = this.d;
                if (c19254110Ee3 != null && (bottomSheetDialog = c19254110Ee3.a) != null && (window = bottomSheetDialog.getWindow()) != null) {
                    window.setSoftInputMode(52);
                }
            }
        }), TuplesKt.to(Integer.valueOf(R.id.b2t), new CommentClosePresenter()));
    }

    public final void setConfig(C10EA c10ea) {
        this.commentConfig = c10ea;
    }

    public final void setDetailViewModel(LearningBookDetailViewModel learningBookDetailViewModel) {
        this.bookDetailViewModel = learningBookDetailViewModel;
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        getViewModel().g = System.currentTimeMillis();
    }
}
