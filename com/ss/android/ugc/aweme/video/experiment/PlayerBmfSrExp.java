package com.ss.android.ugc.aweme.video.experiment;

import X.C2219421Bmz;
import X.C2219431Bn0;
import X.InterfaceC789150Uqk;
import Y.AConsumerS127S0100000_40;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.SimPlayerSharpenConfig;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;

@ABKey("enable_player_bmf_sr")
/* loaded from: classes36.dex */
public final class PlayerBmfSrExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PlayerBmfSrExp$enableBmfSr$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.video.experiment.PlayerBmfSrExp$enableBmfSr$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Boolean boolValueOf;
            boolean zBooleanValue;
            try {
                boolValueOf = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_player_bmf_sr", 31744, true));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.ex.PlayerBmfSrExp$enableBmfSr$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            } else {
                zBooleanValue = false;
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });

    public static boolean LIZ() {
        SimPlayerSharpenConfig sharpenConfig;
        if (((Boolean) LIZ.getValue()).booleanValue() || ((sharpenConfig = PlayerSettingCenter.INSTANCE.getSharpenConfig()) != null && sharpenConfig.enable)) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin;
        if (!LIZ() || (iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false)) == null) {
            return false;
        }
        return iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalledV2("com.ss.android.ugc.aweme.pgo");
    }

    public static boolean LJ() {
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        if (playerSettingCenter.getEnableBmfInApp() <= 0) {
            if (playerSettingCenter.getEnableBmfInApp() == 0 && LIZLLL() && !playerSettingCenter.getDownloadBmfButUseLensSr()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void LIZIZ() {
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin;
        if (!LIZ() || LIZLLL() || (iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false)) == null) {
            return;
        }
        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
        c2219431Bn0.LIZIZ = "com.ss.android.ugc.aweme.pgo";
        c2219431Bn0.LIZJ = true;
        c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: X.0jtF
            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String str, boolean z) {
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onFailed(String str, boolean z, int i) {
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onFailedInMainThread(String str, boolean z, int i) {
                C789140Uqj.LIZ(this, str, z, i);
            }

            @Override // X.InterfaceC789150Uqk
            public final void onSuccess(String str, boolean z) {
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onSuccessInMainThread(String str, boolean z) {
                C789140Uqj.LIZIZ(this, str, z);
            }
        };
        iPluginServiceCreateIPluginServicebyMonsterPlugin.install(new C2219421Bmz(c2219431Bn0));
    }

    public static void LIZJ() {
        if (PlayerSettingCenter.INSTANCE.getEnableBmfInApp() > 0) {
            return;
        }
        Lazy lazy = PlayerBmfSrPluginDelayExp.LIZ;
        if (((Number) lazy.getValue()).longValue() > 0) {
            Observable.just(1).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).delay(((Number) lazy.getValue()).longValue(), TimeUnit.SECONDS).doOnNext(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(128), 78)).subscribe();
        } else {
            LIZIZ();
        }
    }
}
