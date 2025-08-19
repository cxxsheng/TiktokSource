package com.ss.android.ugc.payment;

import X.C715230Ruo;
import X.C767730TxI;
import X.InterfaceC1400080mQd;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nleeditor.NLE;
import com.ss.android.ugc.aweme.shortvideo.payment.NLEPlayerService;
import com.ss.android.ugc.aweme.shortvideo.payment.NLEPreviewData;

/* loaded from: classes11.dex */
public final class NLEPlayerServiceImpl implements NLEPlayerService {
    public static volatile NLEPlayerServiceImpl LIZIZ;

    public static NLEPlayerServiceImpl LIZJ() {
        if (LIZIZ == null) {
            synchronized (NLEPlayerServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new NLEPlayerServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.payment.NLEPlayerService
    public final void LIZIZ() {
        NLE.LIZ.LIZIZ(false);
        NLE.LIZLLL(LogLevel.LEVEL_DEBUG);
        NLE.LJFF(C715230Ruo.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("NLEEditorJni");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.payment.NLEPlayerService
    public final InterfaceC1400080mQd LIZ(NLEPreviewData nLEPreviewData) {
        return new C767730TxI(nLEPreviewData);
    }
}
