package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.C0HDD;
import X.C15HG;
import X.C15HU;
import X.C15HV;
import X.C15HW;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C20536515Hk;
import Y.AConsumerS129S0100000_42;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushGuideUnificationSetting;
import com.ss.android.ugc.aweme.im.service.experiment.PushGuideReverseExperiment;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.awemepushapi.PushGuideResponse;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS118S0400000_42;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public abstract class IMPushBannerManager {
    public static boolean LIZ;

    public abstract C20536515Hk LIZ();

    public abstract int LIZIZ();

    public abstract String LIZLLL();

    public abstract Observable<PushGuideResponse> LJFF();

    public abstract void LJII();

    public void LJIIIIZZ(Map<String, String> map) {
    }

    public abstract void LJIIIZ(Runnable runnable);

    public abstract boolean LJIIJ(PushGuideMessage pushGuideMessage);

    public abstract void LJIIJJI(int i);

    public final boolean LIZJ() {
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        String strLIZLLL = LIZLLL();
        pushGuideManager.getClass();
        PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ(strLIZLLL);
        if (pushGuideLJIIJ != null && pushGuideLJIIJ.LIZ(LIZLLL())) {
            return true;
        }
        return false;
    }

    public static boolean LJ(boolean z) {
        boolean z2;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getSecurityCompliance().isTeenModeON() && platformAbility.getAccount().isLogin()) {
            if (z && !DefaultIMOpenPushService.LJIILIIL().LIZLLL()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if ((!C0HDD.LIZJ(C1740710vI2.LIZJ()) || !z2) && !PushGuideReverseExperiment.LIZ()) {
                return true;
            }
        }
        return false;
    }

    public void LJI(C15HU banner, boolean z, C15HW c15hw, C15HV c15hv) {
        User curUser;
        Intrinsics.checkNotNullParameter(banner, "banner");
        if ((!z || LIZJ()) && (curUser = PlatformAbility.LIZIZ.getAccount().getCurUser()) != null && curUser.getFriendCount() > 0) {
            if (!z) {
                banner.showDirect();
                return;
            }
            if (c15hw != null && c15hw.findFirstCompletelyVisibleItemPosition() != 0) {
                if (c15hv != null) {
                    c15hv.setExpanded(false, false);
                }
                banner.tryInflate();
                return;
            }
            banner.show();
            return;
        }
        LJIIJJI(3);
    }

    public final void LJIIL(final C15HU banner, final C15HW c15hw, final C15HV c15hv, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        if (LIZ) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (LIZ() != null) {
            LJI(banner, false, c15hw, c15hv);
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (!LIZJ()) {
            IMLog2.LJIIJ(IMModuleTag.AUTH_GUIDE, "bei ping kong ", null);
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (LIZIZ() != 0 && function0 != null) {
            function0.invoke();
        }
        int iLIZIZ = LIZIZ();
        if (iLIZIZ != 0) {
            if (iLIZIZ != 1) {
                return;
            }
            LJIIIZ(new Runnable() { // from class: X.15HR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJI(banner, true, c15hw, c15hv);
                }
            });
        } else {
            if (ImPushGuideUnificationSetting.LIZ().LIZIZ()) {
                if (C15HG.LIZ()) {
                    LJIIIZ(new Runnable() { // from class: X.15HS
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJI(banner, true, c15hw, c15hv);
                        }
                    });
                }
                IMLog2.LJIIJ(IMModuleTag.AUTH_GUIDE, "banner v2 registerPitayaPushGuide ", null);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("is_enterprise_mode", C1754270vdu.LJI().LJIIIIZZ() ? 1 : 0);
                PlatformAbility.LIZIZ.getAwemePush().LIZLLL(jSONObject, new ALambdaS926S0100000_42(this, 279));
                return;
            }
            LJFF().subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS118S0400000_42(this, banner, c15hw, c15hv, 2), 57)).doAfterNext(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(function0, (Function0<Unit>) 280), 57)).subscribe(new AConsumerS129S0100000_42((Function1) new IMPushBannerManager$showBanner$6(this), 57), new AConsumerS129S0100000_42((Function1) new ALambdaS515S0200000_42((Function0) function0, (Function0<Unit>) this, (IMPushBannerManager) 56), 57));
        }
    }
}
