package com.ss.android.ugc.aweme.social.camera.service;

import X.C2075507xu;
import X.C421890GZk;
import X.C543280LCh;
import X.InterfaceC421950GZq;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraNotesModeExp;
import com.ss.android.ugc.aweme.social.camera.exp.SocialTextBackgroundSetting;
import com.ss.android.ugc.aweme.utils.SocialLog;
import java.util.List;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SocialCameraTextService implements InterfaceC421950GZq {
    public static final SocialCameraTextService LIZ = new SocialCameraTextService();

    @Override // X.InterfaceC421950GZq
    public final String LIZIZ() {
        return C543280LCh.LIZJ();
    }

    @Override // X.InterfaceC421950GZq
    public final String LJ() {
        return SocialTextBackgroundSetting.LIZ();
    }

    @Override // X.InterfaceC421950GZq
    public final List<String> LIZ() {
        return ((C2075507xu) SocialTextBackgroundSetting.LIZIZ.getValue()).LIZ();
    }

    @Override // X.InterfaceC421950GZq
    public final boolean enable() {
        return ((Boolean) SocialCameraNotesModeExp.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC421950GZq
    public final int LIZLLL() {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Keva keva = C543280LCh.LIZ;
        Integer numValueOf = Integer.valueOf(keva.getInt(C543280LCh.LIZIZ(), -1));
        if (numValueOf.intValue() != -1) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = numValueOf.intValue();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(SocialTextBackgroundSetting.LIZ());
        }
        keva.storeInt(C543280LCh.LIZ(), iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
    }

    @Override // X.InterfaceC421950GZq
    public final int LJFF() {
        Keva keva = C543280LCh.LIZ;
        Integer numValueOf = Integer.valueOf(keva.getInt(C543280LCh.LIZ(), -1));
        if (numValueOf.intValue() == -1 && 0 == 0) {
            Integer numValueOf2 = Integer.valueOf(keva.getInt(C543280LCh.LIZIZ(), -1));
            if (numValueOf2.intValue() != -1) {
                return numValueOf2.intValue();
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(SocialTextBackgroundSetting.LIZ());
        }
        return numValueOf.intValue();
    }

    @Override // X.InterfaceC421950GZq
    public final void LIZJ(int i) {
        C543280LCh.LIZ.storeInt(C543280LCh.LIZIZ(), i);
    }

    @Override // X.InterfaceC421950GZq
    public final void LJII(String str) {
        Keva keva = C543280LCh.LIZ;
        if (str != null) {
            SocialLog socialLog = SocialLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveTransparentFilePath path = ");
            sb.append(str);
            socialLog.LIZLLL("SocialTextFileKeva", StringBuilderCache.release(sb));
            C543280LCh.LIZ.storeString("key_transparent_file", str);
        }
    }

    @Override // X.InterfaceC421950GZq
    public final void LJI(Activity activity, C421890GZk c421890GZk) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS485S0200000_12(activity, c421890GZk, 298));
    }
}
