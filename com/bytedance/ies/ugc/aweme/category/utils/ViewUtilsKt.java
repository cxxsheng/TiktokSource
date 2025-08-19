package com.bytedance.ies.ugc.aweme.category.utils;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes18.dex */
public final class ViewUtilsKt {
    public static final float LIZ(float f) {
        return UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), f);
    }

    public static final Pair<Integer, Integer> LIZJ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        return TuplesKt.to(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
    }

    public static final int LIZLLL(int i) {
        Object objCreateFailure;
        try {
            objCreateFailure = Integer.valueOf(AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelSize(i));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cat.ut.ViewUtilsKt", "gpxsi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = 0;
        }
        return ((Number) objCreateFailure).intValue();
    }

    public static final FragmentActivity LJ(Context context) {
        return (FragmentActivity) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.mapNotNull(SequencesKt__SequencesKt.sequenceOf(context, ActivityStack.getValidTopActivity()), AFLambdaS365S0000000_12.get$arr$(84)), AFLambdaS353S0000000_1.get$arr$(27)), AFLambdaS353S0000000_1.get$arr$(28)));
    }

    public static final void LJIIJ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        LJIIJJI(-1, i, view);
    }

    public static final void LJI(int i, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextColor(LIZIZ(i, AppContextManager.INSTANCE.getApplicationContext()));
    }

    public static final void LJIIIZ(TextView textView, Number textSize) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(textSize, "textSize");
        textView.setTextSize(0, textSize.floatValue());
    }

    public static final int LIZIZ(int i, Context context) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cat.ut.ViewUtilsKt", "getColorCompat", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = new StringBuilder("getColorCompat ");
            sb.append(context);
            sb.append(' ');
            String hexString = Integer.toHexString(i);
            Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
            sb.append(hexString);
            String string = sb.toString();
            LogLevel logLevel = LogLevel.VERBOSE;
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "CategoryView: " + string);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = 0;
        }
        return ((Number) objCreateFailure).intValue();
    }

    public static final View LJFF(int i, ViewGroup viewGroup, boolean z) throws Throwable {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), i, viewGroup, z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static final void LJIIJJI(int i, int i2, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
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

    public static final void LJII(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (i >= 0) {
                marginLayoutParams.leftMargin = i;
            }
            if (i2 >= 0) {
                marginLayoutParams.topMargin = i2;
            }
            if (i3 >= 0) {
                marginLayoutParams.rightMargin = i3;
            }
            if (i4 >= 0) {
                marginLayoutParams.bottomMargin = i4;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }
}
