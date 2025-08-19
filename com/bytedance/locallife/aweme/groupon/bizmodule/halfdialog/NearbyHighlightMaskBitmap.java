package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import X.C1016540cS1;
import X.C840900Ws1;
import X.C972830bJW;
import X.RunnableC548601yD;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfDialogMobHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.experiment.NearbyUnderTakeRefineOpt;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class NearbyHighlightMaskBitmap {
    public static final /* synthetic */ int LJII = 0;
    public final Context LIZ;
    public float LIZIZ;
    public float LIZJ;
    public final int LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public final Paint LIZIZ() {
        return (Paint) this.LJ.getValue();
    }

    public NearbyHighlightMaskBitmap(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZLLL = R.color.__res_0x7f060183;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(81));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(82));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 68));
    }

    public static int LIZ(Context context) {
        Activity activity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (Build.VERSION.SDK_INT <= 29) {
            return C840900Ws1.LIZ(context);
        }
        int height = 0;
        if (context == null) {
            return 0;
        }
        String str = Build.MODEL;
        if (TextUtils.equals("DUK-AL20", str) && DeviceUtils.isHuawei()) {
            return C840900Ws1.LIZIZ();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (TextUtils.equals("MI 8", str)) {
            String MANUFACTURER = Build.MANUFACTURER;
            Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = MANUFACTURER.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "xiaomi", false, 2, (Object) null)) {
                return C840900Ws1.LIZIZ();
            }
        }
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, android.R.id.content);
        }
        int[] iArr = new int[2];
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
        }
        int i = iArr[1];
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
        }
        return i + height;
    }

    public final Bitmap LIZJ(int i, int i2, int i3, int i4, int i5, int i6) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        ((RectF) this.LJFF.getValue()).set(i, i2, i3, i4);
        this.LIZIZ = i5;
        this.LIZJ = i6;
        int iLIZJ = C840900Ws1.LIZJ();
        int iLIZ = LIZ(this.LIZ);
        if (iLIZJ > 0 && iLIZ > 0) {
            Lazy lazy = NearbyUnderTakeRefineOpt.LIZIZ;
            Boolean boolLIZIZ = ((C1016540cS1) lazy.getValue()).LIZIZ();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolLIZIZ, bool) && Intrinsics.areEqual(((C1016540cS1) lazy.getValue()).LIZJ(), bool)) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iLIZJ, iLIZ, Bitmap.Config.ALPHA_8);
            } else {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iLIZJ, iLIZ, Bitmap.Config.ARGB_8888);
            }
            Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            LIZIZ().setXfermode(null);
            LIZIZ().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getResources(), this.LIZLLL));
            canvas.drawRect((RectF) this.LJI.getValue(), LIZIZ());
            LIZIZ().setColor(-1);
            LIZIZ().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            canvas.drawRoundRect((RectF) this.LJFF.getValue(), this.LIZIZ, this.LIZJ, LIZIZ());
            LIZIZ().setXfermode(null);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
        HashMap map = new HashMap();
        map.put("width", String.valueOf(iLIZJ));
        map.put("height", String.valueOf(iLIZ));
        Schedulers.io().scheduleDirect(new RunnableC548601yD("bitmap_err_param", map));
        return null;
    }
}
