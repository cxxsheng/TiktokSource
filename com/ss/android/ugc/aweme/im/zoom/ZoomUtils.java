package com.ss.android.ugc.aweme.im.zoom;

import X.AbstractC1846960y3P;
import X.C1740710vI2;
import X.C1846730y32;
import X.C1865690yXc;
import X.C1866710yZG;
import Y.ACallableS421S0100000_34;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ZoomUtils {
    public static final List<Integer> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.layout.__res_0x7f0d1953), Integer.valueOf(R.layout.__res_0x7f0d1954), Integer.valueOf(R.layout.__res_0x7f0d1c98), Integer.valueOf(R.layout.__res_0x7f0d1c99)});
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(740));

    @JvmStatic
    public static final Activity LJII(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return PlatformAbility.LIZIZ.getFont().LJIILJJIL(activity);
    }

    @JvmStatic
    public static final Context LJIIIIZZ(Context context) {
        return PlatformAbility.LIZIZ.getFont().LIZIZ(context);
    }

    @JvmStatic
    public static final boolean LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return PlatformAbility.LIZIZ.getFont().LJFF(context);
    }

    public static void LJIIL(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        ImTask.callInBackground("BottomBarRoom_reportIMMessageLargeFont", new ACallableS421S0100000_34(fragmentActivity, 50));
    }

    public static void LJIILIIL(boolean z) {
        C1866710yZG.LJFF("im_large_font_context_replace", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", String.valueOf(z))));
    }

    public static void LIZJ(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        C1846730y32 fontMode = PlatformAbility.LIZIZ.getFont().getFontMode();
        AhaUtil.Companion.getClass();
        textView.setTextSize(0, C1865690yXc.LIZ(18.0f * fontMode.LIZ));
    }

    @JvmStatic
    public static final int LIZLLL(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJIIIZ(context)) {
            Context contextLIZJ = C1740710vI2.LIZJ();
            Intrinsics.checkNotNullExpressionValue(contextLIZJ, "app(...)");
            return LJI(context, LJIIJJI(contextLIZJ, i));
        }
        return i;
    }

    @JvmStatic
    public static final int LJ(Context context, double d) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((d * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @JvmStatic
    public static final int LJFF(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @JvmStatic
    public static final int LJI(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @JvmStatic
    public static final int LJIIJJI(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((i / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static FragmentActivity LJIILJJIL(FragmentActivity activity, AbstractC1846960y3P scene) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return PlatformAbility.LIZIZ.getFont().LJIIL(activity, scene, true);
    }

    @JvmStatic
    public static final boolean LJIIJ(int i, Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZ.contains(Integer.valueOf(i))) {
            return true;
        }
        if (IMLargeFontModeOptSwitcher.LIZ().getBlockEntry().isEmpty()) {
            return false;
        }
        return IMLargeFontModeOptSwitcher.LIZ().getBlockEntry().contains(context.getResources().getResourceEntryName(i));
    }

    @JvmStatic
    public static final Context LJIILL(Context context, AbstractC1846960y3P scene, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return PlatformAbility.LIZIZ.getFont().LJIIIIZZ(context, scene, z);
    }

    public static void LIZ(float f, float f2, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1846730y32 fontMode = PlatformAbility.LIZIZ.getFont().getFontMode();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        AhaUtil.Companion.getClass();
        layoutParams.width = C1865690yXc.LIZ(f * fontMode.LIZ);
        view.getLayoutParams().height = C1865690yXc.LIZ(f2 * fontMode.LIZ);
    }
}
