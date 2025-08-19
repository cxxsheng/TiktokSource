package com.ss.android.ugc.aweme.closefriends.moment.utils;

import X.C1402430mUQ;
import X.C1404970mYW;
import X.C194945118q;
import X.C2331891G9o;
import X.C408480FtD;
import X.InterfaceC1400690mRc;
import X.InterfaceC1404360mXX;
import Y.AConsumerS106S0100000_19;
import Y.AFunctionS452S0100000_19;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.experiment.CloseFriendsSettings;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentV2Settings;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS11S0202000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS57S0201000_2;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes24.dex */
public final class MomentUtilsInnerKt {
    public static long LIZ;
    public static final SimpleDateFormat LIZIZ;
    public static final SimpleDateFormat LIZJ;

    static {
        Locale locale = Locale.getDefault();
        LIZIZ = new SimpleDateFormat("yyyy-MM-dd", locale);
        LIZJ = new SimpleDateFormat("MM-dd", locale);
    }

    public static final boolean LJIIIIZZ() {
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        InterfaceC1404360mXX momentComponentService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull == null || (iCloseFriendsExternalServiceCloseFriendsExternalService = orNull.closeFriendsExternalService()) == null || (momentComponentService = iCloseFriendsExternalServiceCloseFriendsExternalService.getMomentComponentService()) == null || momentComponentService.LIZJ()) {
            return false;
        }
        return true;
    }

    public static final float LIZLLL() {
        if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJJ()) {
            return 0.0f;
        }
        return DeviceUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()) * LJI() * 0.15f;
    }

    public static final float LJ() {
        if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJJ()) {
            return 0.0f;
        }
        return RangesKt___RangesKt.coerceAtMost(DeviceUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()) * 0.09f, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static final float LJI() {
        Float fLIZIZ;
        if (!MomentV2Settings.LIZ()) {
            C408480FtD c408480FtD = (C408480FtD) MomentV2Settings.LIZIZ.getValue();
            if (c408480FtD != null && (fLIZIZ = c408480FtD.LIZIZ()) != null) {
                return fLIZIZ.floatValue();
            }
            return 0.4f;
        }
        return 0.32f;
    }

    public static final float LJII() {
        if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJJ()) {
            return 0.0f;
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static final void LJIILIIL() {
        Activity topActivity;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        try {
            if (System.currentTimeMillis() - LIZ <= 550.0f) {
                return;
            }
            LIZ = System.currentTimeMillis();
            if (CloseFriendsSettings.LIZ().getMomentVibratorEnable() && (topActivity = ActivityStack.getTopActivity()) != null && !topActivity.isFinishing() && !topActivity.isDestroyed()) {
                Window window = topActivity.getWindow();
                if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.setHapticFeedbackEnabled(true);
                }
                Window window2 = topActivity.getWindow();
                if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.performHapticFeedback(3);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.mom.ut.mom27", "trivib1", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
        }
    }

    public static final int LIZIZ(Activity activity) {
        Display defaultDisplay;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Rect rect = new Rect();
        Window window = activity.getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, rect);
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 30) {
            Display display = activity.getDisplay();
            if (display != null) {
                display.getRealMetrics(displayMetrics);
            }
        } else {
            WindowManager windowManager = activity.getWindowManager();
            if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                defaultDisplay.getRealMetrics(displayMetrics);
            }
        }
        return displayMetrics.heightPixels - (rect.top + rect.height());
    }

    public static final Observable<Integer> LJIIJ(InterfaceC1400690mRc interfaceC1400690mRc, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Observable<Integer> observableObserveOn = Observable.just(bitmap).subscribeOn(Schedulers.computation()).map(new AFunctionS452S0100000_19((Function1) new ALambdaS502S0200000_29(interfaceC1400690mRc, bitmap, 13), 11)).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static final int LIZ(Bitmap bitmap, boolean z) {
        float fMax;
        float[] fArr = new float[3];
        Color.colorToHSV(C2331891G9o.LIZ.LIZIZ(bitmap, true), fArr);
        if (fArr[2] > 0.8d || fArr[1] <= 0.0f) {
            float f = fArr[1];
            if (f == 0.0f) {
                fArr[2] = 0.5f;
            } else if (f > 0.0f) {
                fArr[1] = f + 0.3f;
                fArr[2] = 0.8f;
            }
        }
        fArr[1] = Math.min(fArr[1], 0.6f);
        if (z) {
            fMax = fArr[2] + 0.05f;
        } else {
            fMax = Math.max(0.15f, Math.min(fArr[2], 0.4f));
        }
        fArr[2] = fMax;
        return Color.HSVToColor(fArr);
    }

    public static final C194945118q LJIIIZ(int i, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C194945118q c194945118q = new C194945118q(activity);
        c194945118q.LJIJI = ScreenUtils.getScreenWidth(activity);
        c194945118q.LJIJJ = (int) UIUtils.dip2Px(activity, 48.0f);
        if (!C1404970mYW.LIZJ(activity)) {
            i = ((int) UIUtils.dip2Px(activity, 72.0f)) + LIZIZ(activity);
        }
        c194945118q.LJIILLIIL = i;
        c194945118q.LIZ(R.drawable.__res_0x7f081d9b);
        AFLambdaS371S0000000_16 attrs = AFLambdaS371S0000000_16.get$arr$(77);
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        c194945118q.LJFF = attrs;
        AFLambdaS371S0000000_16 attrs2 = AFLambdaS371S0000000_16.get$arr$(78);
        Intrinsics.checkNotNullParameter(attrs2, "attrs");
        c194945118q.LJIIIZ = attrs2;
        AFLambdaS353S0000000_1 attrs3 = AFLambdaS353S0000000_1.get$arr$(92);
        Intrinsics.checkNotNullParameter(attrs3, "attrs");
        c194945118q.LIZJ = attrs3;
        return c194945118q;
    }

    public static final String LJFF(long j, Context context) {
        String str;
        if (j != 0 && context != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j);
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            if (jCurrentTimeMillis < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                String string = context.getString(R.string.__res_0x7f112d5f);
                Intrinsics.checkNotNull(string);
                return string;
            }
            if (jCurrentTimeMillis < 3600000) {
                String string2 = context.getString(R.string.__res_0x7f112d64, Long.valueOf(jCurrentTimeMillis / 60000));
                Intrinsics.checkNotNull(string2);
                return string2;
            }
            if (jCurrentTimeMillis < 86400000) {
                String string3 = context.getString(R.string.__res_0x7f112d5d, Long.valueOf(jCurrentTimeMillis / 3600000));
                Intrinsics.checkNotNull(string3);
                return string3;
            }
            if (jCurrentTimeMillis < 2592000000L) {
                String string4 = context.getString(R.string.__res_0x7f112d4b, Long.valueOf(jCurrentTimeMillis / 86400000));
                Intrinsics.checkNotNull(string4);
                return string4;
            }
            if (calendar.get(1) != Calendar.getInstance().get(1)) {
                str = LIZIZ.format(calendar.getTime());
            } else {
                str = LIZJ.format(calendar.getTime());
            }
            Intrinsics.checkNotNull(str);
            return str;
        }
        return "";
    }

    public static Bitmap LJIIL(Drawable drawable, int i, int i2) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
        String str;
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (i == bitmapDrawable.getBitmap().getWidth() && i2 == bitmapDrawable.getBitmap().getHeight()) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = bitmapDrawable.getBitmap();
                str = "getBitmap(...)";
            } else {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapDrawable.getBitmap(), i, i2, true);
                str = "createScaledBitmap(...)";
            }
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, str);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
        }
        Rect rect = new Rect(drawable.getBounds());
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        drawable.setBounds(0, 0, i, i2);
        drawable.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        drawable.setBounds(rect);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static final String LIZJ(Context context, long j, boolean z, boolean z2, long j2) {
        if (context == null) {
            return "";
        }
        if (j2 > 0 && !z2 && z) {
            long jMax = (j2 * 1000) - Math.max(System.currentTimeMillis() - j, 0L);
            if (jMax <= 0) {
                String string = context.getString(R.string.__res_0x7f116ca0);
                Intrinsics.checkNotNull(string);
                return string;
            }
            if (jMax < 3600000) {
                Object[] objArr = new Object[1];
                long j3 = jMax / 60000;
                if (jMax % 60000 > 0) {
                    j3++;
                }
                objArr[0] = Long.valueOf(j3);
                String string2 = context.getString(R.string.__res_0x7f112d7c, objArr);
                Intrinsics.checkNotNull(string2);
                return string2;
            }
            Object[] objArr2 = new Object[1];
            long j4 = jMax / 3600000;
            if (jMax % 3600000 > 0) {
                j4++;
            }
            objArr2[0] = Long.valueOf(j4);
            String string3 = context.getString(R.string.__res_0x7f112d7b, objArr2);
            Intrinsics.checkNotNull(string3);
            return string3;
        }
        return LJFF(j, context);
    }

    public static final void LJIIJJI(int i, C1402430mUQ c1402430mUQ, Drawable drawable, ImageInfo imageInfo, Function2<? super Integer, ? super Integer, Unit> function2) {
        int width;
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        int height = 0;
        if (imageInfo != null) {
            width = imageInfo.getWidth();
            height = imageInfo.getHeight();
        } else {
            width = 0;
        }
        Observable.just(imageInfo).map(new AFunctionS452S0100000_19((Function1) new ALambdaS11S0202000_29(imageInfo, drawable, width, height, 0), 11)).subscribeOn(AndroidSchedulers.mainThread()).map(new AFunctionS452S0100000_19((Function1) new ALambdaS913S0100000_29(c1402430mUQ, 129), 11)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS57S0201000_2(c1402430mUQ, (C1402430mUQ) function2, (Function2<? super Integer, ? super Integer, Unit>) i, 0), 117), new AConsumerS106S0100000_19((Function1) new ALambdaS913S0100000_29(c1402430mUQ, 130), 117));
    }
}
