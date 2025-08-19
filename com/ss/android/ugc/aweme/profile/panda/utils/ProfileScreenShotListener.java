package com.ss.android.ugc.aweme.profile.panda.utils;

import X.C0LNW;
import X.C10VC;
import X.C112J;
import X.C112K;
import X.C1490320omB;
import X.InterfaceC1490310omA;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.profile.ProfileScreenShotTrigger;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.xiaomi.mipush.sdk.MiPushClient;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileScreenShotListener implements InterfaceC1490310omA {
    public final C10VC a;
    public Function0<Unit> b;

    public final void LIZLLL() throws Throwable {
        LIZJ(MiPushClient.COMMAND_REGISTER);
        ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(this, 592);
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            aLambdaS869S0100000_38.invoke();
            return;
        }
        Function0<Unit> function0 = this.b;
        if (function0 != null) {
            MainServiceImpl.createIMainServicebyMonsterPlugin(false).removeUserAgreePrivacyCallback(function0);
            this.b = null;
        }
        this.b = new ALambdaS563S0200000_38(this, (ProfileScreenShotListener) aLambdaS869S0100000_38, (Function0<Unit>) 80);
        MainServiceImpl.createIMainServicebyMonsterPlugin(false).addUserAgreePrivacyListener(this.b);
    }

    public ProfileScreenShotListener(C10VC param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
    }

    public final void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("this=");
        sb.append(hashCode());
        sb.append(", ");
        sb.append(str);
        ALog.i("ProfileScreenShotListener", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1490310omA
    public final void LIZIZ(int i, long j, String relativePath) {
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
    }

    @Override // X.InterfaceC1490310omA
    public final void LIZ(int i, long j, String absolutePath, String relativePath) {
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        C1490320omB.LIZ(this, absolutePath, relativePath, j, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShot: timeInterval=");
        sb.append(j);
        sb.append(", responseType=");
        sb.append(i);
        LIZJ(StringBuilderCache.release(sb));
        if (!this.a.LIZJ.invoke().booleanValue()) {
            LIZJ("onShot: not visible to user, return");
            return;
        }
        LifecycleOwner lifecycleOwner = this.a.LIZIZ;
        ProfileScreenShotTrigger profileScreenShotTrigger = ProfileScreenShotTrigger.LIZ;
        profileScreenShotTrigger.getClass();
        PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{C0LNW.LIZ(profileScreenShotTrigger)}, this.a.LIZLLL);
        C112K c112k = C112J.LIZJ;
        C10VC c10vc = this.a;
        PopViewManager.LJIIJJI(C112K.LIZ(c112k, c10vc.LIZ, c10vc.LIZIZ), profileScreenShotTrigger);
    }
}
