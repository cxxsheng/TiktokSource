package com.ss.android.ugc.closefriends.camera.utils;

import X.C1773040w8B;
import X.C1777830wFu;
import X.C1795780wir;
import X.C2260251DSa;
import X.C706770RhA;
import Y.ACListenerS557S0100000_35;
import Y.ACallableS3S1010000_25;
import Y.AConsumerS122S0100000_35;
import android.content.Context;
import android.os.Build;
import android.util.TypedValue;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.RoundedFrameLayout;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImSwitchAlbumOptExperiment;
import com.ss.android.ugc.tools.CukaieManifest;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes30.dex */
public final class CloseUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C1795780wir.LIZ().LJII().LJIIJ(context);
    }

    public static boolean LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C1795780wir.LIZ().LJII().LJIJJ(context);
    }

    public static String LIZIZ(String stuff) {
        Intrinsics.checkNotNullParameter(stuff, "stuff");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HHmmssSSS", Locale.US);
        Date time = Calendar.getInstance(TimeZone.getTimeZone("GMT+8")).getTime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(simpleDateFormat.format(time));
        sb.append(stuff);
        return StringBuilderCache.release(sb);
    }

    public static void LJIIIIZZ(RoundedFrameLayout roundedFrameLayout) {
        int iMin = Math.min(C706770RhA.LJIIIZ(CukaieManifest.LIZ()), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 480, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        if (roundedFrameLayout != null) {
            roundedFrameLayout.setRadius(iMin * 0.09f);
        }
    }

    public static void LJIIIZ(FragmentActivity fragmentActivity) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(C1795780wir.LIZ().getUiService().LIZ(new C2260251DSa(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f112e60), fragmentActivity.getString(R.string.__res_0x7f112e5a), fragmentActivity.getString(R.string.__res_0x7f112e5f), new ACListenerS557S0100000_35(fragmentActivity, 2), C1777830wFu.LIZ)));
    }

    public static boolean LIZ(FragmentActivity activity) {
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing() || activity.isDestroyed()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 34 && activity.getApplicationInfo().targetSdkVersion >= 34) {
            z = true;
        } else {
            z = false;
        }
        String str = "android.permission.READ_MEDIA_IMAGES";
        if (z && ((Boolean) ImSwitchAlbumOptExperiment.LIZ.getValue()).booleanValue()) {
            if (activity.isFinishing() || activity.isDestroyed()) {
                return false;
            }
            if (!C1773040w8B.LIZ(activity)) {
                str = "android.permission.READ_EXTERNAL_STORAGE";
            }
            boolean zLJI = C1795780wir.LIZ().LJII().LJI(activity, str);
            boolean zLJI2 = C1795780wir.LIZ().LJII().LJI(activity, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
            if (!zLJI && !zLJI2) {
                return false;
            }
            return true;
        }
        if (!C1773040w8B.LIZ(activity)) {
            str = "android.permission.READ_EXTERNAL_STORAGE";
        }
        return C1795780wir.LIZ().LJII().LJI(activity, str);
    }

    public static void LJFF(FragmentActivity activity, Function0 task) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(task, "task");
        if (Build.VERSION.SDK_INT >= 34 && activity.getApplicationInfo().targetSdkVersion >= 34 && ((Boolean) ImSwitchAlbumOptExperiment.LIZ.getValue()).booleanValue()) {
            C1795780wir.LIZ().LJII().LJII(activity, task, new ALambdaS866S0100000_35(activity, 383));
            return;
        }
        if (C1773040w8B.LIZ(activity)) {
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            LJ(new ALambdaS888S0100000_4(task, (Function0<Unit>) 795), activity, "android.permission.READ_MEDIA_IMAGES", new ALambdaS866S0100000_35(activity, 380));
            return;
        }
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        LJ(new ALambdaS888S0100000_4(task, (Function0<Unit>) 796), activity, "android.permission.READ_EXTERNAL_STORAGE", new ALambdaS866S0100000_35(activity, 381));
    }

    public static void LJ(final Function1 callback, final FragmentActivity activity, final String permission, final Function0 showSettingGuide) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(showSettingGuide, "showSettingGuide");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (C1795780wir.LIZ().LJII().LJI(activity, permission)) {
            callback.invoke(Boolean.TRUE);
        } else {
            C1795780wir.LIZ().LJII().LJIIL(activity, permission, new Function3<Boolean, List<? extends String>, List<? extends String>, Unit>() { // from class: com.ss.android.ugc.closefriends.camera.utils.CloseUtils$requestPermission$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, List<? extends String> list, List<? extends String> list2) {
                    boolean zBooleanValue = bool.booleanValue();
                    Intrinsics.checkNotNullParameter(list, "<unused var>");
                    Intrinsics.checkNotNullParameter(list2, "<unused var>");
                    if (zBooleanValue) {
                        callback.invoke(Boolean.TRUE);
                    } else {
                        if (!C1795780wir.LIZ().LJII().LIZ(activity, permission)) {
                            showSettingGuide.invoke();
                        }
                        callback.invoke(Boolean.FALSE);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static void LJI(FragmentActivity fragmentActivity, String str, boolean z, Function1 function1) {
        Observable.fromCallable(new ACallableS3S1010000_25(z, str, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS475S0200000_2(function1, (Function1<? super Boolean, Unit>) fragmentActivity, (Context) 66), 32), new AConsumerS122S0100000_35(new ALambdaS475S0200000_2(function1, (Function1<? super Boolean, Unit>) fragmentActivity, (Context) 67), 32));
    }

    public static void LJII(Context context, final String localFile, final boolean z, final Function1 function1) {
        final FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(localFile, "localFile");
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && !fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed()) {
            if (C1773040w8B.LIZ(context)) {
                LJI(fragmentActivity, localFile, z, function1);
                return;
            }
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.closefriends.camera.utils.CloseUtils$saveLocalMomentToAlbumAsync$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    FragmentActivity fragmentActivity2 = fragmentActivity;
                    String str = localFile;
                    boolean z2 = z;
                    final Function1<Boolean, Unit> function12 = function1;
                    CloseUtils.LJI(fragmentActivity2, str, z2, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.closefriends.camera.utils.CloseUtils$saveLocalMomentToAlbumAsync$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                            boolean zBooleanValue = bool.booleanValue();
                            Function1<Boolean, Unit> function13 = function12;
                            if (function13 != null) {
                                function13.invoke(Boolean.valueOf(zBooleanValue));
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    return Unit.INSTANCE;
                }
            };
            if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
                return;
            }
            LJ(new ALambdaS888S0100000_4(function0, (Function0<Unit>) 797), fragmentActivity, "android.permission.WRITE_EXTERNAL_STORAGE", new ALambdaS866S0100000_35(fragmentActivity, 382));
        }
    }
}
