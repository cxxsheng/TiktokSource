package com.ss.android.ugc.aweme.comment.ui.viewmodels;

import X.C1037980d0b;
import X.C1042830d8Q;
import X.C1043750d9u;
import X.C1043940dAD;
import X.C1045540dCn;
import X.C1045850dDI;
import X.C1047100dFJ;
import X.C1052020dNF;
import X.InterfaceC1045610dCu;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.ss.android.ugc.aweme.comment.model.SurveyInfo;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* loaded from: classes18.dex */
public final class SurveyViewModel {
    public final Fragment LIZ;
    public final FragmentActivity LIZIZ;
    public final InterfaceC1045610dCu LIZJ;
    public final LifecycleOwner LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final C1043750d9u LJII;
    public boolean LJIIIIZZ;
    public Job LJIIIZ;

    public final boolean LIZ(CommentRoot<?> commentRoot) {
        SurveyInfo surveyInfoLIZIZ = this.LIZJ.LIZIZ();
        if (surveyInfoLIZIZ == null || commentRoot == null || !C1052020dNF.LJIILJJIL(commentRoot) || !LIZIZ(commentRoot) || surveyInfoLIZIZ.getSurveyType() != 2) {
            return false;
        }
        return true;
    }

    public final boolean LIZIZ(CommentRoot<?> commentRoot) {
        C1045850dDI c1045850dDILIZIZ;
        if (((CommentOrientationViewModel) this.LJI.getValue()).dl1() || (((c1045850dDILIZIZ = C1042830d8Q.LIZIZ(this.LIZIZ)) != null && c1045850dDILIZIZ.f) || C1047100dFJ.LJII(commentRoot) || ((Boolean) this.LJFF.getValue()).booleanValue())) {
            return false;
        }
        return true;
    }

    public final void LIZJ(CommentRoot<?> commentRoot, long j) {
        this.LJIIIZ = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.LJII), Dispatchers.getMain(), null, new SurveyViewModel$showSurveyDelay$1(j, this, commentRoot, null), 2, null);
    }

    public final void onCommentDialogEvent(CommentRoot<?> commentRoot, C1043940dAD event) {
        Job job;
        long jLongValue;
        Intrinsics.checkNotNullParameter(event, "event");
        SurveyInfo surveyInfoLIZIZ = this.LIZJ.LIZIZ();
        if (surveyInfoLIZIZ == null || !this.LJIIIIZZ) {
            return;
        }
        if (event.LIZ != 1 || ((job = this.LJIIIZ) != null && job.isActive())) {
            Job job2 = this.LJIIIZ;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                return;
            }
            return;
        }
        Long stayDuration = surveyInfoLIZIZ.getStayDuration();
        if (stayDuration != null) {
            jLongValue = stayDuration.longValue();
        } else {
            jLongValue = 0;
        }
        LIZJ(commentRoot, jLongValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SurveyViewModel(Fragment fragment, FragmentActivity activity, C1045540dCn surveyInfoAccessor) {
        Fragment fragment2;
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(surveyInfoAccessor, "surveyInfoAccessor");
        this.LIZ = fragment;
        this.LIZIZ = activity;
        this.LIZJ = surveyInfoAccessor;
        if (fragment != null) {
            fragment2 = fragment;
        } else {
            fragment2 = activity;
        }
        this.LIZLLL = fragment2;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 385));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS322S0000000_24.get$arr$(211));
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 386));
        if (fragment != null) {
            Intrinsics.checkNotNull(fragment);
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.LJII = c1043750d9uLIZIZ;
    }
}
