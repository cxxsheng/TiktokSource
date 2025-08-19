package com.ss.ugc.aweme.large_font_mode_impl.service;

import X.C1318870kJe;
import X.C1322820kQ1;
import X.C20643915jW;
import X.C2386181IMj;
import android.app.Activity;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.live.ILiveHostOuterService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.IElderModeService;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.cache.FontUserSetting;
import com.ss.ugc.aweme.large_font_mode_impl.cache.callback.ElderModeChangeManager;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ElderModeServiceImpl implements IElderModeService, ILiveHostOuterService.ILiveJsbProvider {
    public static volatile ElderModeServiceImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(693));

    public static ElderModeServiceImpl LJI() {
        if (LIZIZ == null) {
            synchronized (ElderModeServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ElderModeServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IElderModeService
    public final int LIZLLL() {
        Keva keva = FontUserSetting.LIZ;
        return FontUserSetting.LJ;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveHostOuterService.ILiveJsbProvider
    public final List<Class<? extends XBridgeMethod>> LJIJI() {
        return registerXBridge();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IElderModeService
    public final boolean isElderModeEnable() {
        Keva keva = FontUserSetting.LIZ;
        return FontUserSetting.LJFF;
    }

    public static IElderModeService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IElderModeService.class, false);
        if (serviceFromMap != null) {
            return (IElderModeService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IElderModeService
    public final List<Class<? extends XBridgeMethod>> registerXBridge() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C1322820kQ1.class, C2386181IMj.class});
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IElderModeService
    public final void LIZ(C1318870kJe listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Keva keva = FontUserSetting.LIZ;
        ElderModeChangeManager elderModeChangeManager = (ElderModeChangeManager) FontUserSetting.LIZIZ.getValue();
        elderModeChangeManager.getClass();
        ((List) elderModeChangeManager.LIZ.getValue()).remove(listener);
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IElderModeService
    public final boolean LIZIZ(boolean z) {
        Keva keva = FontUserSetting.LIZ;
        if (FontUserSetting.LJFF != z) {
            int i = 2;
            if (!z || FontUserSetting.LJ != 2) {
                if (!z) {
                    if (FontUserSetting.LJ != 1) {
                        i = 1;
                    } else {
                        return false;
                    }
                }
                FontUserSetting.LJ = i;
                FontUserSetting.LIZ.storeInt("elder_mode_delay", i);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IElderModeService
    public final void LJ(C1318870kJe listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Keva keva = FontUserSetting.LIZ;
        ElderModeChangeManager elderModeChangeManager = (ElderModeChangeManager) FontUserSetting.LIZIZ.getValue();
        elderModeChangeManager.getClass();
        if (!((List) elderModeChangeManager.LIZ.getValue()).contains(listener)) {
            ((List) elderModeChangeManager.LIZ.getValue()).add(listener);
        }
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IElderModeService
    public final void LIZJ(final boolean z, final String enterFrom, final Activity activity, final Function1<? super Boolean, Unit> function1) {
        int i;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (z) {
            i = R.string.__res_0x7f114ff3;
        } else {
            i = R.string.__res_0x7f114fee;
        }
        final DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
        duxAlertDialogBuilder.title(i);
        duxAlertDialogBuilder.message(R.string.__res_0x7f115015);
        duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f114fe7, new ALambdaS939S0100000_2(function1, (Function1<? super Boolean, Unit>) 89));
        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f114fe9, new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.ugc.aweme.large_font_mode_impl.service.ElderModeServiceImpl$setElderModeImmediately$builder$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                DialogInterface dialog = dialogInterface;
                num.intValue();
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                int i2 = C20643915jW.LIZ;
                String str = enterFrom;
                Keva keva = FontUserSetting.LIZ;
                boolean z2 = FontUserSetting.LJFF;
                C20643915jW.LIZJ(z2 ? 1 : 0, !z2 ? 1 : 0, "elder_mode_launch_confirmed", str, "v2");
                FontUserSetting.LIZLLL(z);
                if (FontUserSetting.LJFF) {
                    ILargeFontModeService iLargeFontModeService = (ILargeFontModeService) this.LIZ.getValue();
                    if (iLargeFontModeService != null) {
                        iLargeFontModeService.updateUserSettingFontConfig(FontUserSetting.LIZ(FontMode.LargeFont130V2));
                    }
                } else {
                    ILargeFontModeService iLargeFontModeService2 = (ILargeFontModeService) this.LIZ.getValue();
                    if (iLargeFontModeService2 != null) {
                        iLargeFontModeService2.updateUserSettingFontConfig(FontUserSetting.LIZ(FontUserSetting.LJII));
                    }
                }
                final ElderModeServiceImpl elderModeServiceImpl = this;
                final Activity activity2 = activity;
                ThreadUtils.LIZJ(300L, new Runnable() { // from class: X.159x
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ILargeFontModeService iLargeFontModeService3 = (ILargeFontModeService) elderModeServiceImpl.LIZ.getValue();
                        if (iLargeFontModeService3 != null) {
                            iLargeFontModeService3.restartApp(activity2);
                        }
                    }
                });
                dialog.dismiss();
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.TRUE);
                }
                return Unit.INSTANCE;
            }
        });
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0FVt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
            }
        });
    }
}
