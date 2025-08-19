package com.ss.android.ugc.aweme.favorites.folder.step;

import X.C10GD;
import X.C10GE;
import X.C10GH;
import X.C10IC;
import X.C19252910Ds;
import X.C19253310Dw;
import Y.AConsumerS125S0100000_38;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesApiWrapper;
import com.ss.android.ugc.aweme.favorites.folder.step.StepChooseFavorites;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialog;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialogV2;
import com.ss.android.ugc.aweme.feed.experiment.ProfileCollectSureExp;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.AFLambdaS492S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class StepChooseFavorites extends C10GH {
    public static final StepChooseFavorites LJFF = new StepChooseFavorites();
    public static C10GH LJI = C10GD.LJFF;
    public static C10GH LJII;
    public static C10GH LJIIIIZZ;
    public static Function0<Unit> LJIIIZ;
    public static Runnable LJIIJ;

    @Override // X.C10GH
    public final C10GH LIZIZ() {
        return LJI;
    }

    @Override // X.C10GH
    public final C10GH LIZJ() {
        return LJIIIIZZ;
    }

    @Override // X.C10GH
    public final C10GH LIZLLL() {
        return LJII;
    }

    static {
        C10IC c10ic = C10IC.LJFF;
        LJII = c10ic;
        LJIIIIZZ = c10ic;
    }

    public static boolean LJIIIIZZ() {
        if (ProfileCollectSureExp.LJ && !Intrinsics.areEqual(C19252910Ds.LIZ().LJIJI, "more_folder") && !Intrinsics.areEqual(C19252910Ds.LIZ().LJIJI, "batch_management")) {
            return true;
        }
        return false;
    }

    public static void LJIIIZ() {
        if (LJIIIIZZ()) {
            Activity activityLIZ = C10GH.LIZ();
            if ((activityLIZ instanceof FragmentActivity) && activityLIZ != null) {
                LJFF.getClass();
                Activity activityLIZ2 = C10GH.LIZ();
                if (activityLIZ2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChooseFavoritesFolderDialogV2(activityLIZ2, AFLambdaS492S0000000_38.get$arr$(1)));
                    return;
                }
                return;
            }
            return;
        }
        Activity activityLIZ3 = C10GH.LIZ();
        if (activityLIZ3 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChooseFavoritesFolderDialog(activityLIZ3, AFLambdaS492S0000000_38.get$arr$(0)));
    }

    @Override // X.C10GH
    public final void LJ() {
        C10GE c10ge = C19253310Dw.LIZ;
        List<FavoritesFolderInfo> list = C19253310Dw.LIZIZ;
        if (list != null && !list.isEmpty()) {
            LJIIIZ();
            return;
        }
        LJIIJ = new Runnable() { // from class: X.10GM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StepChooseFavorites.LJFF.getClass();
                StepChooseFavorites.LJIIIZ();
            }
        };
        FavoritesApiWrapper.LIZIZ(0, 8).subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(175), 46), new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(176), 46));
        CrashlyticsWrapper.log("FStepChooseFavorites", "globalFolders is null");
    }

    @Override // X.C10GH
    public final void LJFF(C10GH c10gh) {
        Intrinsics.checkNotNullParameter(c10gh, "<set-?>");
        LJI = c10gh;
    }

    @Override // X.C10GH
    public final void LJI(C10GH c10gh) {
        Intrinsics.checkNotNullParameter(c10gh, "<set-?>");
        LJIIIIZZ = c10gh;
    }

    @Override // X.C10GH
    public final void LJII(C10GH c10gh) {
        Intrinsics.checkNotNullParameter(c10gh, "<set-?>");
        LJII = c10gh;
    }
}
