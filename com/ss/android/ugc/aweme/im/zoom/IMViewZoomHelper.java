package com.ss.android.ugc.aweme.im.zoom;

import X.AbstractC1846960y3P;
import X.C1846730y32;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.device.SystemPropertiesUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.utils.MediaViewSizeHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class IMViewZoomHelper {
    public static final List<MediaViewSizeHelper> LIZ = CollectionsKt__CollectionsJVMKt.listOf(MediaViewSizeHelper.LIZ);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(739));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((IMViewZoomHelper$stableDensity$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.im.zoom.IMViewZoomHelper$stableDensity$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i;
            if (Build.VERSION.SDK_INT < 24 || (i = DisplayMetrics.DENSITY_DEVICE_STABLE) == 160) {
                try {
                    String systemProperty = SystemPropertiesUtils.getSystemProperty("ro.sf.lcd_density");
                    Intrinsics.checkNotNullExpressionValue(systemProperty, "getSystemProperty(...)");
                    i = Integer.parseInt(systemProperty);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.zo.IMViewZoomHelper$stableDensity$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    i = 0;
                }
            }
            return Integer.valueOf(i);
        }
    });

    public static float LIZ() {
        return ((Number) LIZIZ.getValue()).floatValue();
    }

    public static boolean LIZJ() {
        return PlatformAbility.LIZIZ.getFont().LJII();
    }

    public static void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator<T> it = LIZ.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            MediaViewSizeHelper.LIZIZ = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070693);
            MediaViewSizeHelper.LIZJ = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070695);
            MediaViewSizeHelper.LIZLLL = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070694);
            context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070691);
            context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070692);
            MediaViewSizeHelper mediaViewSizeHelper = MediaViewSizeHelper.LIZ;
            context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070696);
            MediaViewSizeHelper.LJ = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07065d);
            context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070690);
            MediaViewSizeHelper.LJFF = ZoomUtils.LJI(context, 168);
            MediaViewSizeHelper.LJI = ZoomUtils.LJI(context, CameraPositionSearchWaitTime.DEFAULT);
            MediaViewSizeHelper.LJII = ZoomUtils.LJI(context, 80);
            MediaViewSizeHelper.LJIIIIZZ = ZoomUtils.LJI(context, 364);
            MediaViewSizeHelper.LJIIIZ = ZoomUtils.LJI(context, 150);
            MediaViewSizeHelper.LJIIJ = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0706b2);
            MediaViewSizeHelper.LJIIJJI = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0706b1);
        }
    }

    public static C1846730y32 LIZLLL(Resources resources, AbstractC1846960y3P scene) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1846730y32 c1846730y32LIZ = scene.LIZ(PlatformAbility.LIZIZ.getFont().LJI());
        try {
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            Configuration configuration = resources.getConfiguration();
            Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
            if (displayMetrics.densityDpi / ((Number) LIZJ.getValue()).intValue() > 1.05f) {
                c1846730y32LIZ.LIZIZ = 1.0f;
            }
            IMLog.LIZ("yyyyyyyyyyy metrics.density " + displayMetrics.density + " fontMode.viewZoom " + c1846730y32LIZ.LIZIZ + " metrics.densityDpi " + displayMetrics.densityDpi);
            float f = displayMetrics.density;
            float f2 = c1846730y32LIZ.LIZIZ;
            float f3 = f * f2;
            int i = (int) (((float) displayMetrics.densityDpi) * f2);
            configuration.screenHeightDp = (int) (((float) configuration.screenHeightDp) / f2);
            configuration.screenWidthDp = (int) (((float) configuration.screenWidthDp) / f2);
            configuration.fontScale = c1846730y32LIZ.LIZ;
            configuration.densityDpi = i;
            IMLog.LIZ("yyyyyyyyyyy targetDensity " + f3 + " targetDensityDpi " + i);
            displayMetrics.density = f3;
            displayMetrics.densityDpi = i;
            displayMetrics.scaledDensity = f3 * c1846730y32LIZ.LIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(resources, configuration, displayMetrics);
            return c1846730y32LIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.zo.imv1", "uden", "java/lang/Throwable", ProfileManager.VERSION);
            return c1846730y32LIZ;
        }
    }
}
