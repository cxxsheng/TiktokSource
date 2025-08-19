package com.ss.android.ugc.aweme.message.widget.popview;

import X.C112J;
import X.C1754270vdu;
import X.C1FRC;
import X.C2339031GaQ;
import X.C2354571GzU;
import X.C2401251Isa;
import X.C555440Ljf;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.im.service.openpush.IIMOpenPushService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.ALambdaS522S0200000_50;

/* loaded from: classes38.dex */
public final class NoticePushGuideFullScreenRegistryDSKt {
    public static final void LIZIZ(SimpleDraweeView simpleDraweeView, String str, boolean z) {
        Bitmap.Config config;
        C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView);
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LIZLLL = str;
        if (z) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.RGB_565;
        }
        frescoLoadParams.setConfig(config);
        c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
        frescoLoadParams2.LJIJJ = true;
        ImFrescoHelper.loadFresco(frescoLoadParams2);
    }

    public static final void LIZ(C112J c112j, FrameLayout frameLayout, String str) {
        C2354571GzU c2354571GzU;
        if (frameLayout == null) {
            return;
        }
        C2339031GaQ c2339031GaQ = new C2339031GaQ();
        c2339031GaQ.LIZ = c112j.LIZ;
        c2339031GaQ.LIZIZ = c112j.LIZIZ;
        try {
            c2354571GzU = new C2354571GzU(c2339031GaQ, new C2401251Isa(c112j.LIZ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mes.w.pop1.NoticePushGuideFullScreenRegistryDSKt", "loani4", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.MAYA_NOTICE_PUSH_SETTING, "error when using CustomPlayerImpl", e);
            c2354571GzU = new C2354571GzU(c2339031GaQ, new C1FRC());
        }
        IMLog2.LJIIJ(IMModuleTag.MAYA_NOTICE_PUSH_SETTING, "playerController created", null);
        IIMOpenPushService iIMOpenPushServiceLJIILIIL = DefaultIMOpenPushService.LJIILIIL();
        new ALambdaS522S0200000_50(frameLayout, c2354571GzU, 35);
        iIMOpenPushServiceLJIILIIL.LJFF(str);
    }
}
