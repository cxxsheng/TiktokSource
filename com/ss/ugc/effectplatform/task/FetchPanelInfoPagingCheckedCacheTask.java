package com.ss.ugc.effectplatform.task;

import X.C2315491FdY;
import X.C2317171FgG;
import X.C2317341FgX;
import X.C2318031Fhe;
import X.InterfaceC2315181Fd3;
import bytekn.foundation.io.file.FileManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.PanelInfoPagingCheckedResponse;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class FetchPanelInfoPagingCheckedCacheTask extends BaseTask {
    public final EffectConfig LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;
    public final String LJIILLIIL;
    public final boolean LJIIZILJ;

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
        LJIIIIZZ(new ALambdaS881S0100000_50(this, 487));
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LIZLLL() {
        C2315491FdY c2315491FdYQueryToStream;
        FileManager fileManager;
        PanelInfoPagingCheckedResponse panelInfoPagingCheckedResponse;
        String strLJII;
        IJsonConverter iJsonConverter;
        InterfaceC2315181Fd3 interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIIIZ.LJJIII);
        if (interfaceC2315181Fd3 == null) {
            c2315491FdYQueryToStream = null;
        } else {
            c2315491FdYQueryToStream = interfaceC2315181Fd3.queryToStream(C2317171FgG.LJII(this.LJIIIZ.LJFF, this.LJIIJ, this.LJIILJJIL, this.LJIILIIL, this.LJIILL, this.LJIIL, this.LJIILLIIL, this.LJIIZILJ));
        }
        if (c2315491FdYQueryToStream == null) {
            ExceptionResult exceptionResult = new ExceptionResult(10004);
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            String strStringPlus = Intrinsics.stringPlus("Failed: ", exceptionResult);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZIZ("FetchPanelInfoPagingCheckedCacheTask", strStringPlus, null);
            LJIIIIZZ(new ALambdaS575S0200000_50(this, exceptionResult, 119));
            return;
        }
        try {
            fileManager = FileManager.LIZ;
            strLJII = FileManager.LJII(fileManager, c2315491FdYQueryToStream);
            iJsonConverter = this.LJIIIZ.LJIJJLI;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.u.eff1.ta.FetchPanelInfoPagingCheckedCacheTask", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                String strStringPlus2 = Intrinsics.stringPlus("Json Parse Exception: ", th);
                c2318031Fhe2.getClass();
                C2318031Fhe.LIZIZ("FetchPanelInfoPagingCheckedCacheTask", strStringPlus2, null);
                fileManager = FileManager.LIZ;
            } catch (Throwable th2) {
                FileManager.LIZ.getClass();
                FileManager.LIZIZ(c2315491FdYQueryToStream);
                throw th2;
            }
        }
        if (iJsonConverter != null) {
            panelInfoPagingCheckedResponse = (PanelInfoPagingCheckedResponse) iJsonConverter.LIZ.convertJsonToObj(strLJII, PanelInfoPagingCheckedResponse.class);
        } else {
            panelInfoPagingCheckedResponse = null;
        }
        fileManager.getClass();
        FileManager.LIZIZ(c2315491FdYQueryToStream);
        if (panelInfoPagingCheckedResponse == null || !panelInfoPagingCheckedResponse.checkValue() || (this.LJIIIZ.LJJJIL && !panelInfoPagingCheckedResponse.verifySign())) {
            ExceptionResult exceptionResult2 = new ExceptionResult(10004);
            C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
            String strStringPlus3 = Intrinsics.stringPlus("Failed: ", exceptionResult2);
            c2318031Fhe3.getClass();
            C2318031Fhe.LIZIZ("FetchPanelInfoPagingCheckedCacheTask", strStringPlus3, null);
            LJIIIIZZ(new ALambdaS575S0200000_50(this, exceptionResult2, 119));
            return;
        }
        PanelInfoModel responseData = panelInfoPagingCheckedResponse.getResponseData();
        if (responseData == null) {
            return;
        }
        LJIIIIZZ(new ALambdaS575S0200000_50(this, responseData, 120));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchPanelInfoPagingCheckedCacheTask(EffectConfig effectConfig, String panel, String taskFlag, String str, int i, int i2, int i3, String str2) {
        super(taskFlag, null);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        this.LJIIIZ = effectConfig;
        this.LJIIJ = panel;
        this.LJIIJJI = taskFlag;
        this.LJIIL = str;
        this.LJIILIIL = i;
        this.LJIILJJIL = i2;
        this.LJIILL = i3;
        this.LJIILLIIL = str2;
        this.LJIIZILJ = true;
    }
}
