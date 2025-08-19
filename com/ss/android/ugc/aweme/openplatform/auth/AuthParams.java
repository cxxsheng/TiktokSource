package com.ss.android.ugc.aweme.openplatform.auth;

import X.C1299300jo5;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.model.AuthorizationRequest;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ttm.player.MediaPlayer;
import com.vivo.push.BuildConfig;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class AuthParams {
    public final AuthJsbType LIZ;
    public final int LIZIZ;
    public final Bundle LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public final Lazy LJJ;
    public final Lazy LJJI;
    public final Lazy LJJIFFI;
    public final Lazy LJJII;
    public final Lazy LJJIII;
    public final Lazy LJJIIJ;
    public final Lazy LJJIIJZLJL;
    public final Lazy LJJIIZ;
    public final Lazy LJJIIZI;
    public final Lazy LJJIJ;
    public final Lazy LJJIJIIJI;
    public final Lazy LJJIJIIJIL;
    public String LJJIJIL;
    public HashMap<String, Integer> LJJIJL;
    public final Lazy LJJIJLIJ;
    public final Lazy LJJIL;
    public final Lazy LJJIZ;

    public final String LIZIZ() {
        return (String) this.LJJII.getValue();
    }

    public final String LIZJ() {
        return (String) this.LJIIJJI.getValue();
    }

    public final String LIZLLL() {
        return (String) this.LJIIL.getValue();
    }

    public final String LJ() {
        return (String) this.LJII.getValue();
    }

    public final Bundle LJFF() {
        return (Bundle) this.LJI.getValue();
    }

    public final String LJII() {
        return (String) this.LIZLLL.getValue();
    }

    public final boolean LJIIIIZZ() {
        return ((Boolean) this.LJFF.getValue()).booleanValue();
    }

    public final String LJIIIZ() {
        return (String) this.LJIJJLI.getValue();
    }

    public final AuthorizationRequest LJIIJ() {
        return (AuthorizationRequest) this.LJIIJ.getValue();
    }

    public final String LJIIJJI() {
        Object value = this.LJIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final long LJIILIIL() {
        return ((Number) this.LJ.getValue()).longValue();
    }

    public final AuthLevelViewModel.AUTHFROM LJIILJJIL() {
        return (AuthLevelViewModel.AUTHFROM) this.LJIIIZ.getValue();
    }

    public final boolean LJIILL() {
        return ((Boolean) this.LJJIL.getValue()).booleanValue();
    }

    public final boolean LJIILLIIL() {
        return ((Boolean) this.LJIILIIL.getValue()).booleanValue();
    }

    public final String LJIIL() {
        String str = this.LJJIJIL;
        if (str != null) {
            return str;
        }
        String string = this.LIZJ.getString(Scene.SCENE_SERVICE, null);
        this.LJJIJIL = string;
        return string;
    }

    public final String LIZ() {
        if (this.LIZ == AuthJsbType.AUTH_TEMPLATE) {
            return "template";
        }
        int i = C1299300jo5.LIZ[LJIILJJIL().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4 && i != 5) {
                        return "sdk";
                    }
                    return "schema";
                }
                if (((Boolean) this.LJJIIZI.getValue()).booleanValue()) {
                    return "native_landscape";
                }
                return "native";
            }
            return "jsb";
        }
        return "scan";
    }

    public final HashMap<String, Integer> LJI() {
        HashMap<String, Integer> map = this.LJJIJL;
        if (map != null) {
            return map;
        }
        String string = this.LIZJ.getString("local_scopes");
        if (!TextUtils.isEmpty(string)) {
            try {
                this.LJJIJL = (HashMap) GsonUtil.fromJson(string, (Class) new HashMap().getClass());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.aut.AuthParams", "getLocalScopes", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        HashMap<String, Integer> map2 = this.LJJIJL;
        boolean z = false;
        if (map2 != null && map2.size() == 0) {
            z = true;
        }
        if (z) {
            this.LJJIJL = null;
        }
        return this.LJJIJL;
    }

    public final String toString() {
        return super.toString() + "mCommonSdkVersion=" + LJII() + " sdkLaunchTime=" + LJIILIIL() + " needBindPhone=" + LJIIIIZZ() + " enterMethod=" + LJ() + " authFrom=" + ((String) this.LJIIIIZZ.getValue()) + " authMode=" + this.LIZIZ + " source=" + LJIILJJIL() + " clientKey=" + LIZJ() + " customEnterFrom=" + LIZLLL() + " isNotSkipConfirm=" + LJIILLIIL() + " sourceFrom=" + ((String) this.LJIJI.getValue()) + " commentId=" + ((String) this.LJIJJ.getValue()) + " openExtra=" + LJIIIZ() + " qrCodeToken=" + LJIIJJI() + " canLynxAuth=" + ((Boolean) this.LJJIFFI.getValue()).booleanValue() + " authSource=" + LIZIZ() + " extraBundle=" + LJFF() + "\nisQrcodeDowngradeSdk=" + ((Boolean) this.LJJIJ.getValue()).booleanValue() + "\nintentExtras=" + this.LIZJ + "\nuseAnnieXCard=" + ((Boolean) this.LJJIJIIJI.getValue()).booleanValue() + "\ncanSSRAuth=" + ((Boolean) this.LJJIJIIJIL.getValue()).booleanValue() + " \nisForceNativeAuth=" + LJIILL();
    }

    public AuthParams(AuthJsbType authJsbType, int i, Bundle intentExtras) {
        Intrinsics.checkNotNullParameter(authJsbType, "authJsbType");
        Intrinsics.checkNotNullParameter(intentExtras, "intentExtras");
        this.LIZ = authJsbType;
        this.LIZIZ = i;
        this.LIZJ = intentExtras;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 502));
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 512));
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 503));
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 494));
        this.LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 493));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 485));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 506));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 488));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 491));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS873S0100000_42(this, 418));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 484));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 507));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 508));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 509));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 515));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 489));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 505));
        this.LJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 490));
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 492));
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS873S0100000_42(this, 417));
        this.LJJII = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 486));
        this.LJJIII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 496));
        this.LJJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, LivePhotoEditExperiments.DEFAULT));
        this.LJJIIJZLJL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, BuildConfig.VERSION_CODE));
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 499));
        this.LJJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 501));
        this.LJJIJIIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 516));
        this.LJJIJIIJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 487));
        this.LJJIJLIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 497));
        this.LJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 498));
        this.LJJIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 495));
    }
}
