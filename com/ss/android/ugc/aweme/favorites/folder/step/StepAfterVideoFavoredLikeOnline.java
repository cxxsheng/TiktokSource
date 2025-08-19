package com.ss.android.ugc.aweme.favorites.folder.step;

import X.C1068910doU;
import X.C10GH;
import X.C10H8;
import X.C19252910Ds;
import X.C19266510Iy;
import X.C19267210Jf;
import X.InterfaceC2285111EPq;
import android.app.Activity;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.favorites.folder.step.StepAfterVideoFavoredLikeOnline;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class StepAfterVideoFavoredLikeOnline extends C10GH {
    public static final StepAfterVideoFavoredLikeOnline LJFF = new StepAfterVideoFavoredLikeOnline();
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(250));
    public static C10GH LJII = C19266510Iy.LJFF;

    @Override // X.C10GH
    public final C10GH LIZIZ() {
        return LJII;
    }

    @Override // X.C10GH
    public final void LJ() {
        FragmentActivity fragmentActivity;
        Object parent;
        Activity activityLIZ = C10GH.LIZ();
        View view = null;
        if (activityLIZ == null) {
            CrashlyticsWrapper.log(6, "FStepAfterVideoFavored", "create popView failed because the context is null");
        } else {
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activityLIZ, C19267210Jf.LIZIZ);
            builder.setLeftTitle("收藏成功");
            builder.setLeftIcon(R.drawable.__res_0x7f082b89);
            builder.setRightTitle("去看看");
            builder.setRightIconAttrs(AFLambdaS353S0000000_1.get$arr$(BalanceExecutionNormalLow.ID));
            if (C19252910Ds.LIZ().LJIIZILJ.getBoolean("no_extra_height", false)) {
                builder.setUseDefaultAnchorView(false);
                builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            builder.setPopViewClickAction(AFLambdaS396S0000000_38.get$arr$(174));
            builder.setCallback(new InterfaceC2285111EPq() { // from class: X.10Ix
                @Override // X.InterfaceC2285111EPq
                public final void LIZLLL(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZJ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    StepAfterVideoFavoredLikeOnline.LJFF.LIZLLL.LJ();
                }
            });
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null && IPadMultiScreenDelegate.INSTANCE.isMultiSplitScreenOpen(fragmentActivity)) {
                View viewLJIILL = C1068910doU.LIZIZ.LJIILL(fragmentActivity);
                if (viewLJIILL != null) {
                    parent = viewLJIILL.getParent();
                } else {
                    parent = null;
                }
                if (parent instanceof ViewGroup) {
                    view = (View) parent;
                }
                builder.setAnchorView(view);
            }
            builder.setOutsideTouchable(true);
            DuxPopupNotice duxPopupNoticeBuild = builder.build();
            if (duxPopupNoticeBuild != null) {
                duxPopupNoticeBuild.show();
            }
        }
        C10H8.LJIIJ((String) LJI.getValue(), C19252910Ds.LIZ().LJIJJ);
    }

    @Override // X.C10GH
    public final void LJFF(C10GH c10gh) {
        Intrinsics.checkNotNullParameter(c10gh, "<set-?>");
        LJII = c10gh;
    }
}
