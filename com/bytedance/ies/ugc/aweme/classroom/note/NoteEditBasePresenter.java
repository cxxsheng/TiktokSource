package com.bytedance.ies.ugc.aweme.classroom.note;

import X.AbstractC843410Ww4;
import X.C844180WxJ;
import android.app.Dialog;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelLazy;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteEditOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteEditPageViewModel;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteOperationViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes14.dex */
public abstract class NoteEditBasePresenter extends AbstractC843410Ww4 {

    /* renamed from: m, reason: collision with root package name */
    public final ViewModelLazy f7633m;
    public final ViewModelLazy n;
    public final ViewModelLazy o;
    public final Lazy p;
    public final ViewModelLazy q;

    public final NoteEditOperationViewModel w0() {
        return (NoteEditOperationViewModel) this.o.getValue();
    }

    public final NoteEditPageViewModel x0() {
        return (NoteEditPageViewModel) this.n.getValue();
    }

    public final Window v0() {
        Fragment parentFragment;
        DialogFragment dialogFragment;
        Dialog dialog;
        Fragment fragment = QPresenterKt.getFragment(this);
        if (fragment != null) {
            parentFragment = fragment.getParentFragment();
        } else {
            parentFragment = null;
        }
        if (!(parentFragment instanceof DialogFragment) || (dialogFragment = (DialogFragment) parentFragment) == null || (dialog = dialogFragment.getDialog()) == null) {
            return null;
        }
        return dialog.getWindow();
    }

    public NoteEditBasePresenter() {
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(82);
        int i = 0;
        this.f7633m = new ViewModelLazy(Reflection.getOrCreateKotlinClass(NoteOperationViewModel.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), aFLambdaS318S0000000_20, i);
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_202 = AFLambdaS318S0000000_20.get$arr$(85);
        this.n = new ViewModelLazy(Reflection.getOrCreateKotlinClass(NoteEditPageViewModel.class), new ALambdaS851S0100000_20((QPresenter) this, 202), aFLambdaS318S0000000_202, i);
        this.o = new ViewModelLazy(Reflection.getOrCreateKotlinClass(NoteEditOperationViewModel.class), new ALambdaS851S0100000_20((QPresenter) this, 202), aFLambdaS318S0000000_202, i);
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 168));
        this.q = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C844180WxJ.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), aFLambdaS318S0000000_20, i);
    }

    @Override // X.AbstractC843410Ww4
    public void s0(QModel qModel) {
        getQContext().setFragment(getQContext().getUiManager().getFragment());
    }
}
