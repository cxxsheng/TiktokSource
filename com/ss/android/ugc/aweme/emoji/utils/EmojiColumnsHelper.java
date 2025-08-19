package com.ss.android.ugc.aweme.emoji.utils;

import X.C1740710vI2;
import X.InterfaceC1750510vXq;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EmojiColumnsHelper {
    public static final EmojiColumnsHelper LIZ = new EmojiColumnsHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(84));
    public static Integer LIZJ;
    public static Integer LIZLLL;
    public static Integer LJ;
    public static DisplayMetrics LJFF;

    @JvmStatic
    public static final int LIZJ() {
        return LIZLLL(0, 0);
    }

    public final Pair<Integer, Integer> LIZ() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Context applicationContext = platformAbility.getApplication().getApplicationContext();
        int iLJFF = LJFF(0, 0, applicationContext);
        int iLIZLLL = LIZLLL(0, 0);
        int iDip2Px = (int) UIUtils.dip2Px(platformAbility.getApplication().getApplicationContext(), 68.0f);
        float f = iLJFF * 1.0f;
        float f2 = 2;
        int iDip2Px2 = (int) (((f - (iDip2Px * iLIZLLL)) - (UIUtils.dip2Px(applicationContext, 16.0f) * f2)) / (iLIZLLL - 1));
        int iDip2Px3 = (int) UIUtils.dip2Px(applicationContext, 12.0f);
        if (iDip2Px2 > iDip2Px3) {
            return new Pair<>(Integer.valueOf(iDip2Px), Integer.valueOf(iDip2Px2));
        }
        return new Pair<>(Integer.valueOf((int) (((f - (r1 * iDip2Px3)) - (UIUtils.dip2Px(applicationContext, 16.0f) * f2)) / iLIZLLL)), Integer.valueOf(iDip2Px3));
    }

    public static int LJII(int i, int i2) {
        int iLIZIZ = LIZIZ(30.0f, 18.0f, i, i2, false);
        if (iLIZIZ == -1) {
            PlatformAbility.LIZIZ.getLogger().log(4, "EmojiColumnsHelper-getSysSmallColumnNumInPortrait", "columnsCount is  -1 ,fallback 7");
            return 7;
        }
        return iLIZIZ;
    }

    public static int LJ(int i, int i2) {
        Integer numValueOf;
        Resources resources;
        Configuration configuration;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Activity currentActivity = platformAbility.getApplication().getCurrentActivity();
        if (currentActivity != null && (resources = currentActivity.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
            numValueOf = Integer.valueOf(configuration.orientation);
        } else {
            numValueOf = null;
        }
        InterfaceC1750510vXq logger = platformAbility.getLogger();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        logger.log(4, "EmojiColumnsHelper-getInteractiveGifColumnNum", StringBuilderCache.release(sb));
        return Math.min(LIZIZ(68.0f, 12.0f, i, i2, false), 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZLLL(int r11, int r12) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper.LIZLLL(int, int):int");
    }

    public static int LJI(int i, int i2, boolean z) {
        InterfaceC1750510vXq logger = PlatformAbility.LIZIZ.getLogger();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(z);
        sb.append(", injectPhoneWidth=");
        sb.append(i);
        sb.append(", rvWidth=");
        sb.append(i2);
        logger.log(4, "EmojiColumnsHelper-getSysSmallColumnNum", StringBuilderCache.release(sb));
        if (z) {
            return 12;
        }
        return LJII(i, i2);
    }

    public static int LJFF(int i, int i2, Context context) {
        Integer numValueOf;
        Resources resources;
        Configuration configuration;
        Intrinsics.checkNotNullParameter(context, "context");
        if (i2 > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPhoneWidth: viewWidth = ");
            sb.append(i2);
            IMLog.i(StringBuilderCache.release(sb));
            return i2;
        }
        if (i != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getPhoneWidth: injectPhoneWidth = ");
            sb2.append(i);
            IMLog.i(StringBuilderCache.release(sb2));
            return i;
        }
        Integer numValueOf2 = null;
        if (Build.VERSION.SDK_INT >= 24) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            Activity currentActivity = platformAbility.getApplication().getCurrentActivity();
            if (currentActivity != null && currentActivity.isInMultiWindowMode()) {
                Activity currentActivity2 = platformAbility.getApplication().getCurrentActivity();
                if (currentActivity2 != null && (resources = currentActivity2.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
                    numValueOf = Integer.valueOf(configuration.screenWidthDp);
                } else {
                    numValueOf = null;
                }
                InterfaceC1750510vXq logger = platformAbility.getLogger();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("isInMultiWindowMode==true screenWidthDp=");
                sb3.append(numValueOf);
                logger.log(4, "EmojiColumnsHelper", StringBuilderCache.release(sb3));
                if (numValueOf != null && numValueOf.intValue() > 0) {
                    return (int) UIUtils.dip2Px(context, numValueOf.intValue());
                }
            }
        }
        Object systemService = context.getSystemService("window");
        if (systemService instanceof WindowManager) {
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            LJFF = displayMetrics;
            defaultDisplay.getRealMetrics(displayMetrics);
        }
        InterfaceC1750510vXq logger2 = PlatformAbility.LIZIZ.getLogger();
        StringBuilder sb4 = StringBuilderCache.get();
        DisplayMetrics displayMetrics2 = LJFF;
        if (displayMetrics2 != null) {
            numValueOf2 = Integer.valueOf(displayMetrics2.widthPixels);
        }
        sb4.append(numValueOf2);
        sb4.append(", ");
        sb4.append(UIUtils.getScreenWidth(context));
        logger2.log(4, "EmojiColumnsHelper getPhone width", StringBuilderCache.release(sb4));
        DisplayMetrics displayMetrics3 = LJFF;
        if (displayMetrics3 != null) {
            return displayMetrics3.widthPixels;
        }
        return UIUtils.getScreenWidth(context);
    }

    public static int LIZIZ(float f, float f2, int i, int i2, boolean z) {
        boolean z2;
        Context contextLIZJ = C1740710vI2.LIZJ();
        float fDip2Px = UIUtils.dip2Px(contextLIZJ, f);
        float fDip2Px2 = UIUtils.dip2Px(contextLIZJ, f2);
        float fDip2Px3 = UIUtils.dip2Px(contextLIZJ, 16.0f);
        int iLJFF = LJFF(i, i2, contextLIZJ);
        if (z) {
            LJ = Integer.valueOf(iLJFF);
        }
        float f3 = fDip2Px + fDip2Px2;
        if (f3 == 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            InterfaceC1750510vXq logger = PlatformAbility.LIZIZ.getLogger();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("minWidth is 0, screenWidth = ");
            sb.append(iLJFF);
            sb.append(" marginLeftOrRightPx = ");
            sb.append(fDip2Px3);
            sb.append("  minSpacePx = ");
            sb.append(fDip2Px2);
            sb.append(" itemWidthPx = ");
            sb.append(fDip2Px);
            sb.append(" minWidth = ");
            sb.append(f3);
            sb.append(' ');
            logger.log(6, "EmojiColumnsHelper", StringBuilderCache.release(sb));
            fDip2Px = DuxUnitExtensionKt.LJFF(f);
            fDip2Px2 = DuxUnitExtensionKt.LJFF(f2);
            fDip2Px3 = DuxUnitExtensionKt.LJFF(16.0f);
            f3 = fDip2Px + fDip2Px2;
        }
        InterfaceC1750510vXq logger2 = PlatformAbility.LIZIZ.getLogger();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("screenWidth = ");
        sb2.append(iLJFF);
        sb2.append(" marginLeftOrRightPx = ");
        sb2.append(fDip2Px3);
        sb2.append("  minSpacePx = ");
        sb2.append(fDip2Px2);
        sb2.append(" itemWidthPx = ");
        sb2.append(fDip2Px);
        sb2.append(" minWidth = ");
        sb2.append(f3);
        sb2.append(' ');
        logger2.log(4, "EmojiColumnsHelper", StringBuilderCache.release(sb2));
        if (f3 > 0.0f) {
            return (int) Math.floor(((iLJFF - (fDip2Px3 * 2.0d)) + fDip2Px2) / f3);
        }
        return -1;
    }
}
