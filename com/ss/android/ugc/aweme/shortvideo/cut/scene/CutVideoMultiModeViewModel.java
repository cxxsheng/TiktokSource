package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import X.C1900810zSG;
import X.C1AL4;
import X.C1ALJ;
import X.C1AO0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS49S0010000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CutVideoMultiModeViewModel extends BaseJediViewModel<CutVideoMultiModeState> {
    public int a;
    public C1AL4 b;

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new CutVideoMultiModeState(null, null, null);
    }

    public CutVideoMultiModeViewModel() {
        String str = C1900810zSG.LIZ;
        this.a = 1;
    }

    public final void cl1(FragmentActivity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1AL4 c1al4 = this.b;
        C1AL4 c1al42 = null;
        if (c1al4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerPointController");
            c1al4 = null;
        }
        c1al4.LJI();
        JediViewModel jediViewModelLIZ = C1AO0.LIZ(activity).LIZ(CutVideoEditViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        jediViewModelLIZ.getClass();
        jediViewModelLIZ.setState(new ALambdaS49S0010000_46(true, 13));
        if (z) {
            jediViewModelLIZ.setState(AFLambdaS405S0000000_46.get$arr$(266));
        }
        JediViewModel jediViewModelLIZ2 = C1AO0.LIZ(activity).LIZ(CutVideoListViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ2, "get(...)");
        ((LiveData) ((CutVideoListViewModel) jediViewModelLIZ2).c.getValue()).setValue(Boolean.FALSE);
        C1AL4 c1al43 = this.b;
        if (c1al43 != null) {
            c1al42 = c1al43;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("stickerPointController");
        }
        C1ALJ c1aljLJFF = c1al42.LJFF();
        if (c1aljLJFF != null) {
            c1aljLJFF.LIZIZ(true);
        }
    }
}
