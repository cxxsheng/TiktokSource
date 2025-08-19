package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre;

import X.C0IIG;
import X.C1068910doU;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.mix.service.CompilationDialogService;
import com.ss.android.ugc.aweme.mix.service.ICompilationDialogService;
import com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_impl.experiment.LargeScreenCommonExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.ShopMemberMSExperiment;
import com.ss.android.ugc.aweme.pad_impl.fold.utils.FoldUtils;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.SplitSupportMultiApps;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.CommentContainerSplitExperiment;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.FixCommentSplitHorizontalTouchEventExperiment;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.MultiScreenContainerPreLoadExperimentV2;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.PadBottomControlCleanOptExperiment;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.PadBottomTabOptExperiment;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.compilation_inner.PadMixVideoMultiScreenExperiment;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.experiment.PadProfileMultiScreenExperiment;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.experiment.ProfileSplitButtonFix;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PadMultiScreenExperimentServiceImpl implements IPadMultiScreenExperimentService {
    public static volatile PadMultiScreenExperimentServiceImpl LIZ;

    public static PadMultiScreenExperimentServiceImpl LJJIII() {
        if (LIZ == null) {
            synchronized (PadMultiScreenExperimentServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadMultiScreenExperimentServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJIILLIIL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJIJJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LIZ() {
        return PadProfileMultiScreenExperiment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJIIIZ() {
        return CommentContainerSplitExperiment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJIIL() {
        return SplitSupportMultiApps.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJJ() {
        return C0IIG.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LIZLLL() {
        if (!C0IIG.LIZ() && !FoldUtils.LJI()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJ() {
        if (LargeScreenCommonExperiment.LIZ().LJIILLIIL() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJI() {
        if (PadMixVideoMultiScreenExperiment.LIZ() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJIIIIZZ() {
        if (PadMixVideoMultiScreenExperiment.LIZ() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJIIJ() {
        return ((Boolean) MultiScreenContainerPreLoadExperimentV2.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJIILJJIL() {
        return LargeScreenCommonExperiment.LIZ().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJIILL() {
        if (LargeScreenCommonExperiment.LIZ().LJIIZILJ() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJIIZILJ() {
        if (PadMixVideoMultiScreenExperiment.LIZ() == 1 || PadMixVideoMultiScreenExperiment.LIZ() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJIJ() {
        if (!C0IIG.LIZ() && !FoldUtils.LJI()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJIJI() {
        if (!C0IIG.LIZ() && !FoldUtils.LJI()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final int LJIJJLI() {
        return ((Number) PadBottomTabOptExperiment.LIZ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJIL() {
        if (!C0IIG.LIZ() && !FoldUtils.LJI()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJJIFFI() {
        if (LargeScreenCommonExperiment.LIZ().LJIIIIZZ() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJJII() {
        Lazy lazy = ProfileSplitButtonFix.LIZ;
        return ((Boolean) ProfileSplitButtonFix.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LIZJ() {
        if (((Number) ShopMemberMSExperiment.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJII() {
        if (((Number) FixCommentSplitHorizontalTouchEventExperiment.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJIILIIL() {
        if (((Number) PadBottomControlCleanOptExperiment.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final int LJFF() {
        if (!C0IIG.LIZ() && !FoldUtils.LJI()) {
            if (CommentContainerSplitExperiment.LIZ() && !((Boolean) MultiScreenContainerPreLoadExperimentV2.LIZ.getValue()).booleanValue()) {
                return 2;
            }
            return 0;
        }
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LIZIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C1068910doU.LIZIZ.LIZJ(activity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJIIJJI(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!LJIILJJIL() && LIZIZ(activity) && IPadMultiScreenDelegate.INSTANCE.LJIIJ(activity)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.experiment.IPadMultiScreenExperimentService
    public final boolean LJJI(FragmentActivity activity) {
        ICompilationDialogService iCompilationDialogServiceLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!C1068910doU.LIZIZ.LIZJ(activity)) {
            if (!LJIIIIZZ()) {
                return false;
            }
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICompilationDialogService.class, false);
            if (serviceFromMap != null) {
                iCompilationDialogServiceLIZIZ = (ICompilationDialogService) serviceFromMap;
            } else {
                iCompilationDialogServiceLIZIZ = CompilationDialogService.LIZIZ();
            }
            Intrinsics.checkNotNullExpressionValue(iCompilationDialogServiceLIZIZ, "getService(...)");
            if (!iCompilationDialogServiceLIZIZ.LIZ(activity)) {
                return false;
            }
        }
        return true;
    }
}
