package com.ss.android.ugc.aweme.profile.panda.utils;

import X.C0QLV;
import X.C10ZQ;
import X.C19281310Oq;
import X.C19361910iE;
import X.C19398610o9;
import X.C817760Vvn;
import X.InterfaceC1017790cU2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ProfileHolderMethodCostOptExp;
import com.ss.android.ugc.aweme.experiment.ProfilePostHolderXmlPreloadExp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.profile.ui.inflate.ProfileMyViewPreloadExp;
import com.ss.android.ugc.aweme.profile.ui.inflate.ProfileSlideUserViewPreloadExp;
import com.ss.android.ugc.aweme.profile.ui.inflate.ProfileUserActivityViewPreloadExp;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PandaViewUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(477));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(383));
    public static final Map<Integer, Integer> LIZJ;
    public static final Map<Integer, Integer> LIZLLL;
    public static final Map<Integer, Integer> LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static final int LJII;
    public static final Queue<DmtStatusView.Builder> LJIIIIZZ;

    @JvmStatic
    public static final int LIZJ() {
        if (ProfileHolderMethodCostOptExp.LIZ()) {
            return R.layout.__res_0x7f0d2ae3;
        }
        return R.layout.__res_0x7f0d2ae2;
    }

    static {
        boolean z;
        Integer numValueOf = Integer.valueOf(R.layout.__res_0x7f0d2b88);
        Integer numValueOf2 = Integer.valueOf(R.layout.__res_0x7f0d2b94);
        Integer numValueOf3 = Integer.valueOf(R.layout.__res_0x7f0d2b8e);
        Integer numValueOf4 = Integer.valueOf(R.layout.__res_0x7f0d2b8d);
        Integer numValueOf5 = Integer.valueOf(R.layout.__res_0x7f0d2b8b);
        Integer numValueOf6 = Integer.valueOf(R.layout.__res_0x7f0d2b87);
        Integer numValueOf7 = Integer.valueOf(R.layout.__res_0x7f0d2b91);
        Integer numValueOf8 = Integer.valueOf(R.layout.__res_0x7f0d2bd9);
        Integer numValueOf9 = Integer.valueOf(R.layout.__res_0x7f0d2b2f);
        Integer numValueOf10 = Integer.valueOf(R.layout.__res_0x7f0d2a99);
        Integer numValueOf11 = Integer.valueOf(R.layout.__res_0x7f0d2bcb);
        Integer numValueOf12 = Integer.valueOf(R.layout.__res_0x7f0d2b58);
        Map<Integer, Integer> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(numValueOf, 1), TuplesKt.to(numValueOf2, 1), TuplesKt.to(Integer.valueOf(C10ZQ.LIZ()), 1), TuplesKt.to(numValueOf3, 1), TuplesKt.to(numValueOf4, 1), TuplesKt.to(numValueOf5, 1), TuplesKt.to(Integer.valueOf(C10ZQ.LIZ()), 1), TuplesKt.to(numValueOf6, 1), TuplesKt.to(numValueOf7, 1), TuplesKt.to(numValueOf8, 1), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2b90), 1), TuplesKt.to(numValueOf9, 2), TuplesKt.to(numValueOf10, 4), TuplesKt.to(numValueOf11, 1), TuplesKt.to(numValueOf12, 1), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2b4e), 1), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2b92), 1));
        mapMutableMapOf.put(Integer.valueOf(R.layout.__res_0x7f0d2ace), 1);
        Lazy lazy = ProfilePostHolderXmlPreloadExp.LIZ;
        if (((Number) lazy.getValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            mapMutableMapOf.put(Integer.valueOf(LIZJ()), 18);
        } else {
            mapMutableMapOf.put(Integer.valueOf(R.layout.__res_0x7f0d2a37), 1);
            mapMutableMapOf.put(Integer.valueOf(R.layout.__res_0x7f0d2a39), 1);
            mapMutableMapOf.put(Integer.valueOf(R.layout.__res_0x7f0d2a38), 1);
            mapMutableMapOf.put(Integer.valueOf(R.layout.__res_0x7f0d2a3a), 1);
        }
        LIZJ = mapMutableMapOf;
        Map<Integer, Integer> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2ab6), 1), TuplesKt.to(numValueOf, 1), TuplesKt.to(numValueOf2, 1), TuplesKt.to(numValueOf3, 1), TuplesKt.to(numValueOf4, 1), TuplesKt.to(numValueOf5, 1), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2bef), 1), TuplesKt.to(numValueOf6, 1), TuplesKt.to(numValueOf7, 1), TuplesKt.to(numValueOf8, 1), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2b8f), 1), TuplesKt.to(numValueOf10, 4), TuplesKt.to(numValueOf9, 4), TuplesKt.to(numValueOf11, 1), TuplesKt.to(numValueOf12, 1), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2aa3), 1), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2a37), 1), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2a39), 1), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2a38), 1), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2a3a), 1));
        mapMutableMapOf2.put(Integer.valueOf(R.layout.__res_0x7f0d2b55), 5);
        if (((Number) lazy.getValue()).intValue() == 1) {
            mapMutableMapOf2.put(Integer.valueOf(LIZJ()), 12);
        }
        LIZLLL = mapMutableMapOf2;
        LJ = MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2b57), 5), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2b00), 2), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2aed), 2));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(165));
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(166));
        LJII = (int) C817760Vvn.LJ().getDimension(R.dimen.__res_0x7f070971);
        ColorUtils.compositeColors(51779619, -1);
        ColorUtils.compositeColors(135665699, -1);
        LJIIIIZZ = new LinkedList();
    }

    @JvmStatic
    public static final void LJIIIZ(View view) {
        if (view != null) {
            view.setVisibility(4);
        }
    }

    public static Drawable LJIIJ(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    @JvmStatic
    public static final void LIZ(CommonItemView commonItemView) {
        if (commonItemView == null) {
            return;
        }
        ImageView ivwRight = commonItemView.getIvwRight();
        if (ivwRight != null) {
            LayoutParamExtensionsKt.LJII(0, ivwRight);
        }
        ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
        profileLargeFontModeUtil.LIZLLL(20, commonItemView.getIvwLeft());
        TextView tvwLeft = commonItemView.getTvwLeft();
        if (tvwLeft != null) {
            tvwLeft.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
        TextView tvwRight = commonItemView.getTvwRight();
        if (tvwRight != null) {
            tvwRight.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
        profileLargeFontModeUtil.LIZLLL(20, commonItemView.getIvwRight());
    }

    @JvmStatic
    public static final int LJIIL(float f) {
        try {
            return (int) ((f * AppContextManager.INSTANCE.getApplicationContext().getResources().getDisplayMetrics().density) + 0.5f);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.ut.pan34", "px", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return 0;
        }
    }

    @JvmStatic
    public static final void LJIILIIL(View view, int i) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = i;
            }
            view.requestLayout();
        }
    }

    @JvmStatic
    public static final void LJIILL(View view, int i) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i;
            }
            view.requestLayout();
        }
    }

    public static Drawable LJIIJJI(float f, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(LJIIL(f));
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    public static int LIZIZ(FragmentActivity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (z && (activity instanceof IMainActivity)) {
            return ((Number) LIZ.getValue()).intValue() + ((Number) LIZIZ.getValue()).intValue();
        }
        return ((Number) LIZ.getValue()).intValue();
    }

    @JvmStatic
    public static final View LJFF(FragmentActivity fragmentActivity, boolean z) {
        boolean z2;
        Object objCreateFailure;
        int iLIZJ = LIZJ();
        if (!ProfileMyViewPreloadExp.LIZ() && !ProfileSlideUserViewPreloadExp.LIZ() && !ProfileUserActivityViewPreloadExp.LIZ()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            if (fragmentActivity != null) {
                Object obj = null;
                try {
                    Nita nita = Nita.INSTANCE;
                    AbsGlobalNitaView absGlobalNitaView = (AbsGlobalNitaView) nita.getNitaView("ProfileAwemeHolderNitaView");
                    C19398610o9 c19398610o9LIZIZ = C19361910iE.LIZIZ(fragmentActivity, z);
                    if (nita.hasNitaView("ProfileAwemeHolderNitaView") && Nita.LJIIJJI(iLIZJ, null, "ProfileAwemeHolderNitaView")) {
                        c19398610o9LIZIZ.LJI++;
                    }
                    c19398610o9LIZIZ.LJIIIZ++;
                    objCreateFailure = AbsGlobalNitaView.getReuseViewWithActvity$default(absGlobalNitaView, iLIZJ, fragmentActivity, false, 4, null);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.ut.pan34", "inflateAwemeItemView", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                View view = (View) obj;
                if (view != null) {
                    return view;
                }
            }
            return LJI(fragmentActivity, iLIZJ, z);
        }
        return LJI(fragmentActivity, iLIZJ, z);
    }

    public static Drawable LJ(int i, int i2, Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Drawable drawable = ContextCompat.getDrawable(ctx, i);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DrawableCompat.setTint(drawableMutate, i2);
            return drawableMutate;
        }
        return null;
    }

    @JvmStatic
    public static final void LJIILJJIL(View view, int i, int i2) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, i, 0, i2);
        }
    }

    @JvmStatic
    public static final void LJIILLIIL(int i, int i2, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (i < 0 && i2 < 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        if (i >= 0) {
            layoutParams.width = i;
        }
        if (i2 >= 0) {
            layoutParams.height = i2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static View LJI(FragmentActivity fragmentActivity, int i, boolean z) {
        C0QLV c0qlv;
        InterfaceC1017790cU2 inflater;
        if (fragmentActivity != 0) {
            C19398610o9 c19398610o9LIZIZ = C19361910iE.LIZIZ(fragmentActivity, z);
            if ((fragmentActivity instanceof C0QLV) && (c0qlv = (C0QLV) fragmentActivity) != null && (inflater = c0qlv.getInflater()) != null && inflater.hasView(i)) {
                c19398610o9LIZIZ.LJI++;
            }
            c19398610o9LIZIZ.LJIIIZ++;
        }
        View viewLIZ = C19281310Oq.LIZ(i, fragmentActivity);
        if (viewLIZ == null) {
            return LayoutInflater.from(fragmentActivity).inflate(i, (ViewGroup) null);
        }
        return viewLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static View LJIIIIZZ(FragmentActivity fragmentActivity, int i, boolean z) {
        C0QLV c0qlv;
        InterfaceC1017790cU2 inflater;
        if (fragmentActivity != 0 && (fragmentActivity instanceof C0QLV) && (c0qlv = (C0QLV) fragmentActivity) != null && (inflater = c0qlv.getInflater()) != null && inflater.hasView(i)) {
            C19361910iE.LIZIZ(fragmentActivity, z).LIZ(i);
        }
        View viewLIZ = C19281310Oq.LIZ(i, fragmentActivity);
        if (viewLIZ == null) {
            return LayoutInflater.from(fragmentActivity).inflate(i, (ViewGroup) null);
        }
        return viewLIZ;
    }

    @JvmStatic
    public static final View LJII(FragmentActivity fragmentActivity, int i, boolean z) {
        boolean z2;
        Object objCreateFailure;
        AbsGlobalNitaView absGlobalNitaView;
        if (!ProfileMyViewPreloadExp.LIZ() && !ProfileSlideUserViewPreloadExp.LIZ() && !ProfileUserActivityViewPreloadExp.LIZ()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            if (fragmentActivity != null) {
                Object obj = null;
                try {
                    if (z) {
                        absGlobalNitaView = (AbsGlobalNitaView) Nita.INSTANCE.getNitaView("ProfileMyPageNitaView");
                    } else {
                        absGlobalNitaView = (AbsGlobalNitaView) Nita.INSTANCE.getNitaView("ProfileUserPageNitaView");
                    }
                    if (z) {
                        if (Nita.INSTANCE.hasNitaView("ProfileMyPageNitaView") && Nita.LJIIJJI(i, null, "ProfileMyPageNitaView")) {
                            C19361910iE.LIZIZ(fragmentActivity, true).LIZ(i);
                        }
                    } else if (Nita.INSTANCE.hasNitaView("ProfileUserPageNitaView") && Nita.LJIIJJI(i, null, "ProfileUserPageNitaView")) {
                        C19361910iE.LIZIZ(fragmentActivity, false).LIZ(i);
                    }
                    objCreateFailure = AbsGlobalNitaView.getReuseViewWithActvity$default(absGlobalNitaView, i, fragmentActivity, false, 4, null);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.ut.pan34", "inflay", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                View view = (View) obj;
                if (view != null) {
                    return view;
                }
            }
            return LJIIIIZZ(fragmentActivity, i, z);
        }
        return LJIIIIZZ(fragmentActivity, i, z);
    }

    @JvmStatic
    public static final Drawable LIZLLL(Context context, int i, int i2, int i3, int i4) {
        Drawable drawable;
        if (context == null || (drawable = ContextCompat.getDrawable(context, i)) == null) {
            return null;
        }
        drawable.setBounds(0, 0, i4, i3);
        DrawableCompat.wrap(drawable);
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        DrawableCompat.setTint(drawableMutate, i2);
        return drawableMutate;
    }
}
