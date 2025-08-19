package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.helper;

import X.C1668970tQK;
import X.C1669160tQd;
import X.C1671290tU4;
import X.C2272281Dq3;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlayOptConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PIPEnablePhotoExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PadPIPExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PhonePIPExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.helper.PadPIPHelper;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.keva.PadPIPKeva;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS168S0110000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PadPIPHelper {
    public static final PadPIPHelper LIZ = new PadPIPHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(377));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(378));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(379));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(380));
    public static Boolean LJFF;
    public static boolean LJI;
    public static String LJII;
    public static boolean LJIIIIZZ;
    public static boolean LJIIIZ;
    public static String LJIIJ;
    public static String LJIIJJI;
    public static int LJIIL;
    public static final List<Integer> LJIILIIL;
    public static final MutableLiveData<Boolean> LJIILJJIL;
    public static final MutableLiveData<String> LJIILL;
    public static final MutableLiveData<Integer> LJIILLIIL;

    public static boolean LIZJ() {
        Boolean value = LJIILJJIL.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    public static void LJFF() {
        Context mainActivity = ActivityStack.getMainActivity();
        if (!(mainActivity instanceof Context) || mainActivity == null) {
            mainActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(mainActivity);
        builder.setMessage("请前往设置页授予抖音悬浮窗权限");
        builder.setPositiveButton(R.string.__res_0x7f111e60, new DialogInterface.OnClickListener() { // from class: X.0tQS
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.create().showDefaultDialog();
    }

    public static boolean LIZ() {
        boolean z;
        int iIntValue = ((Number) PadPIPExperiment.LIZ.getValue()).intValue();
        if (iIntValue != 0 && (iIntValue == 1 || iIntValue == 2)) {
            Lazy lazy = PadPIPKeva.LIZ;
            if (Intrinsics.areEqual("pad_pip_enable_key", "pad_pip_enable_key") && BgPIPPlayOptConfig.LIZ()) {
                if (PadPIPKeva.LIZJ().getBoolean("first_from_old_key", true)) {
                    if (PadPIPKeva.LIZIZ().getBoolean("pad_pip_enable_key", false)) {
                        PadPIPKeva.LIZJ().storeBoolean("pip_key_switch", true);
                        PadPIPKeva.LIZJ().storeBoolean("first_from_old_key", false);
                    } else {
                        PadPIPKeva.LIZJ().storeBoolean("first_from_old_key", false);
                    }
                }
                z = PadPIPKeva.LIZJ().getBoolean("pip_key_switch", false);
            } else {
                z = PadPIPKeva.LIZIZ().getBoolean("pad_pip_enable_key", true);
            }
            if (z && C1669160tQd.LIZIZ()) {
                return true;
            }
        }
        return false;
    }

    static {
        new MutableLiveData(null);
        LJIIIIZZ = true;
        List<Integer> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(0, 4, 100, 107, 51, 52, 53, 55, 61, 66, 67, 119, 117, 109, 110, 63);
        if (PIPEnablePhotoExperiment.LIZ()) {
            listMutableListOf.add(68);
        }
        LJIILIIL = listMutableListOf;
        LJIILJJIL = new MutableLiveData<>();
        LJIILL = new MutableLiveData<>();
        LJIILLIIL = new MutableLiveData<>(0);
    }

    public static boolean LJ(boolean z) {
        Boolean bool = LJFF;
        if (bool != null && !z) {
            return bool.booleanValue();
        }
        LJFF = Boolean.FALSE;
        return false;
    }

    public static void LIZIZ(boolean z) {
        if (BgPlayOptConfig.LIZ()) {
            LJIILJJIL.postValue(Boolean.valueOf(z));
        } else if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LJIILJJIL.setValue(Boolean.valueOf(z));
        } else {
            LJIILJJIL.postValue(Boolean.valueOf(z));
        }
    }

    public static boolean LIZLLL(Aweme aweme) {
        if (BgPIPPlayOptConfig.LIZ()) {
            return C1671290tU4.LJIIL(aweme);
        }
        if (aweme == null || C2272281Dq3.LIZIZ.LIZJ(aweme)) {
            return false;
        }
        return LJIILIIL.contains(Integer.valueOf(aweme.getAwemeType()));
    }

    public static void LJI(String from, String str, Map map) {
        Intrinsics.checkNotNullParameter(from, "from");
        LJIIJ = str;
        LJIIJJI = from;
        if (!C1669160tQd.LIZIZ()) {
            if (PhonePIPExperiment.LIZ()) {
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    if (BgPIPPlayOptConfig.LIZ()) {
                        C1668970tQK.LJ("switch_on_fail", LJIIJ, LJIIJJI);
                    }
                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "跳转失败");
                } else {
                    final boolean zLIZ = BgPIPPlayOptConfig.LIZ();
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(topActivity);
                    if (zLIZ) {
                        duxAlertDialogBuilder.title("权限设置");
                        duxAlertDialogBuilder.message("后台小窗播放功能需要\n在应用管理中开启悬浮窗权限");
                    } else {
                        duxAlertDialogBuilder.message("小窗播放功能需要\n在应用管理中开启悬浮窗权限");
                    }
                    duxAlertDialogBuilder.negativeButton("下次再说", new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.helper.PadPIPHelper$showPermissionGuideDialog$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                            DialogInterface dialog = dialogInterface;
                            num.intValue();
                            Intrinsics.checkNotNullParameter(dialog, "dialog");
                            dialog.dismiss();
                            if (zLIZ) {
                                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "后台小窗播放开启失败");
                                C1668970tQK.LJFF("close");
                                PadPIPHelper.LIZ.getClass();
                                C1668970tQK.LJ("switch_on_fail", PadPIPHelper.LJIIJ, PadPIPHelper.LJIIJJI);
                            } else {
                                C1668970tQK.LIZJ("close");
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    duxAlertDialogBuilder.positiveButton("去开启", new ALambdaS168S0110000_33(topActivity, zLIZ, 5));
                    DialogInterface.OnShowListener onShowListener = new DialogInterface.OnShowListener() { // from class: X.0tQN
                        @Override // android.content.DialogInterface.OnShowListener
                        public final void onShow(DialogInterface dialogInterface) {
                            if (zLIZ) {
                                PadPIPHelper.LIZ.getClass();
                                String str2 = PadPIPHelper.LJIIJJI;
                                if (str2 != null) {
                                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                                    eventMapBuilder.appendParam("small_window_enter_method", str2);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_open_guide_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "mobSettingGuideShow", "(Ljava/lang/String;)V", "0");
                                    return;
                                }
                                return;
                            }
                            TrackerAttributionWrapper.LIZLLL("floating_setting_guide_show", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.mob.PadPIPMobHelper", "floatSettingGuideShow", "()V", "0");
                        }
                    };
                    duxAlertDialogBuilder.getClass();
                    duxAlertDialogBuilder.LIZIZ = onShowListener;
                    duxAlertDialogBuilder.show();
                }
            } else {
                Context mainActivity = ActivityStack.getMainActivity();
                if (!(mainActivity instanceof Context) || mainActivity == null) {
                    mainActivity = AppContextManager.INSTANCE.getApplicationContext();
                }
                if (!C1669160tQd.LIZ(mainActivity)) {
                    LJFF();
                }
            }
            PadPIPKeva.LIZIZ().storeString("pad_last_jump_to_setting_from", from);
            PadPIPKeva.LIZIZ().storeInt("pad_pip_permissions_status", 0);
            PadPIPKeva.LJ("pad_pip_enable_key", true);
            return;
        }
        boolean z = !LIZ();
        PadPIPKeva.LJ("pad_pip_enable_key", z);
        if (z) {
            PadPIPKeva.LIZLLL();
        }
        C1668970tQK.LJIIL(from, str, map, z);
        if (z) {
            if ((!Intrinsics.areEqual(from, "long_press") && !Intrinsics.areEqual(from, "bg_play_settings")) || !PhonePIPExperiment.LIZ()) {
                return;
            }
            if (BgPIPPlayOptConfig.LIZ()) {
                C1668970tQK.LJ("switch_on_success", LJIIJ, LJIIJJI);
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "后台小窗播放已开启");
                return;
            } else {
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "已开启，退出抖音时小窗播放");
                return;
            }
        }
        if ((!Intrinsics.areEqual(from, "long_press") && !Intrinsics.areEqual(from, "bg_play_settings")) || !PhonePIPExperiment.LIZ() || !BgPIPPlayOptConfig.LIZ()) {
            return;
        }
        C1668970tQK.LJ("switch_off", LJIIJ, LJIIJJI);
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "后台小窗播放已关闭");
    }
}
