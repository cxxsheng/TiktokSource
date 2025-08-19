package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload;

import X.C21442518p2;
import X.C21443418pB;
import X.C21443518pC;
import X.C21443618pD;
import X.C21445418pV;
import Y.AConsumerS131S0100000_44;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.ImBDUploadConfigSetting;
import com.ss.android.ugc.aweme.im.abtest.ImUploadSpeedTestIntervalSetting;
import com.ss.android.ugc.aweme.im.abtest.ImVideoUploadOptExperiment;
import com.ss.android.ugc.aweme.utils.BoeUtils;
import com.ss.bduploader.BDNetworkSpeedTest;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;

/* loaded from: classes40.dex */
public final class BDUploaderSpeedProbe {
    public static C21443518pC LIZ;

    static {
        if (((C21443418pB) ImVideoUploadOptExperiment.LIZIZ.getValue()).LIZ()) {
            PlatformAbility.LIZIZ.getAvTools().initBDUploadSDKConfigDir();
        }
    }

    public static void LIZIZ() {
        if (!((C21443418pB) ImVideoUploadOptExperiment.LIZIZ.getValue()).LIZ()) {
            return;
        }
        C21443518pC c21443518pC = LIZ;
        if (c21443518pC != null && c21443518pC.LIZ && System.currentTimeMillis() - c21443518pC.LJFF < ((Number) ImUploadSpeedTestIntervalSetting.LIZ.getValue()).intValue()) {
            return;
        }
        C21443618pD.LIZ(6, 3, false).subscribe(new AConsumerS131S0100000_44((Function1) AFLambdaS403S0000000_44.get$arr$(165), 52), new AConsumerS131S0100000_44((Function1) AFLambdaS356S0000000_4.get$arr$(354), 52));
    }

    public static BDNetworkSpeedTest LIZ(UploadConfigV2 uploadConfigV2) {
        if (uploadConfigV2 == null) {
            return null;
        }
        BDNetworkSpeedTest bDNetworkSpeedTest = new BDNetworkSpeedTest();
        bDNetworkSpeedTest.setProcessActionType(1);
        bDNetworkSpeedTest.setTopAccessKey(uploadConfigV2.accessKey);
        bDNetworkSpeedTest.setTopSecretKey(uploadConfigV2.secretKey);
        bDNetworkSpeedTest.setTopSessionToken(uploadConfigV2.sessionToken);
        bDNetworkSpeedTest.setSpaceName(uploadConfigV2.spaceName);
        C21442518p2 c21442518p2LIZJ = ImBDUploadConfigSetting.LIZ().LIZJ();
        if (c21442518p2LIZJ == null) {
            return null;
        }
        String strLIZ = c21442518p2LIZJ.LIZ();
        int iLJII = c21442518p2LIZJ.LJII();
        int iLJIIIIZZ = c21442518p2LIZJ.LJIIIIZZ();
        int iLJIIJJI = c21442518p2LIZJ.LJIIJJI();
        int iLJIILIIL = c21442518p2LIZJ.LJIILIIL();
        int iLIZIZ = c21442518p2LIZJ.LIZIZ();
        int iLIZJ = c21442518p2LIZJ.LIZJ();
        int iLIZLLL = c21442518p2LIZJ.LIZLLL();
        int iLJ = c21442518p2LIZJ.LJ();
        bDNetworkSpeedTest.setUploadDomain(strLIZ);
        bDNetworkSpeedTest.setFileRetryCount(iLJII);
        bDNetworkSpeedTest.setRWTimeout(iLJIIIIZZ);
        bDNetworkSpeedTest.setMaxFailTime(iLJIIJJI);
        bDNetworkSpeedTest.setTranTimeOutUnit(iLJIILIIL);
        bDNetworkSpeedTest.setTcpOpenTimeOutMilliSec(iLIZIZ);
        bDNetworkSpeedTest.setEnableHttps(iLIZJ);
        bDNetworkSpeedTest.setNetworkType(403, iLIZLLL);
        bDNetworkSpeedTest.setNetworkType(404, iLJ);
        bDNetworkSpeedTest.setServerParameter(C21445418pV.LIZIZ());
        if (BoeUtils.inst().isEnableBoe()) {
            bDNetworkSpeedTest.setEnableHttps(0);
            bDNetworkSpeedTest.setUploadDomain("vas-lf-x.snssdk.com.boe-gateway.byted.org");
        }
        return bDNetworkSpeedTest;
    }
}
