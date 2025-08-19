package com.ss.android.ugc.aweme.ttuploader;

import X.C0URN;
import X.C21441918ow;
import X.InterfaceC21441818ov;
import Y.AConsumerS131S0100000_44;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ttuploader.model.UploadAuthInfoV2;
import com.ss.android.ugc.aweme.ttuploader.model.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.ttuploader.model.UploadImageConfig;
import com.ss.android.ugc.aweme.utils.BoeUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.bduploader.BDImageUploader;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS27S1201000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class BDUploaderManager {
    public static final BDUploaderManager LIZIZ = C21441918ow.LIZ;
    public int LIZ;

    public final BDImageUploader LIZ(UploadImageConfig uploadImageConfig) {
        String accessKeyId;
        String secretAccessKey;
        String sessionToken;
        String spaceName;
        try {
            this.LIZ = 0;
            BDImageUploader bDImageUploader = new BDImageUploader();
            bDImageUploader.setUploadDomain(uploadImageConfig.LJJLIIJ());
            bDImageUploader.setFileRetryCount(uploadImageConfig.LJJLIIIJLLLLLLLZ());
            UploadAuthInfoV2 uploadAuthInfoV2LJJLIIIJLJLI = uploadImageConfig.LJJLIIIJLJLI();
            if (uploadAuthInfoV2LJJLIIIJLJLI != null) {
                accessKeyId = uploadAuthInfoV2LJJLIIIJLJLI.getAccessKeyId();
            } else {
                accessKeyId = null;
            }
            bDImageUploader.setTopAccessKey(accessKeyId);
            UploadAuthInfoV2 uploadAuthInfoV2LJJLIIIJLJLI2 = uploadImageConfig.LJJLIIIJLJLI();
            if (uploadAuthInfoV2LJJLIIIJLJLI2 != null) {
                secretAccessKey = uploadAuthInfoV2LJJLIIIJLJLI2.getSecretAccessKey();
            } else {
                secretAccessKey = null;
            }
            bDImageUploader.setTopSecretKey(secretAccessKey);
            UploadAuthInfoV2 uploadAuthInfoV2LJJLIIIJLJLI3 = uploadImageConfig.LJJLIIIJLJLI();
            if (uploadAuthInfoV2LJJLIIIJLJLI3 != null) {
                sessionToken = uploadAuthInfoV2LJJLIIIJLJLI3.getSessionToken();
            } else {
                sessionToken = null;
            }
            bDImageUploader.setTopSessionToken(sessionToken);
            UploadAuthInfoV2 uploadAuthInfoV2LJJLIIIJLJLI4 = uploadImageConfig.LJJLIIIJLJLI();
            if (uploadAuthInfoV2LJJLIIIJLJLI4 != null) {
                spaceName = uploadAuthInfoV2LJJLIIIJLJLI4.getSpaceName();
            } else {
                spaceName = null;
            }
            bDImageUploader.setSpaceName(spaceName);
            bDImageUploader.setSliceSize(uploadImageConfig.LJJLJLI());
            bDImageUploader.setSliceRetryCount(uploadImageConfig.LJJLJ());
            bDImageUploader.setRWTimeout(uploadImageConfig.LJJLL());
            if (BoeUtils.inst().isEnableBoe()) {
                bDImageUploader.setOpenBoe(true);
                bDImageUploader.setEnableHttps(0);
                return bDImageUploader;
            }
            return bDImageUploader;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ttu1.bdu2", "gbdimupl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final void LIZIZ(String str, int i, boolean z, InterfaceC21441818ov interfaceC21441818ov) {
        Observable<UploadAuthKeyConfig> observableError;
        UploadAuthKeyConfigService uploadAuthKeyConfigService = new UploadAuthKeyConfigService(new C0URN(i));
        try {
            if (z) {
                observableError = uploadAuthKeyConfigService.LIZ();
            } else {
                String string = Keva.getRepo("upload_authkey_config").getString(uploadAuthKeyConfigService.LIZIZ, "");
                if (!TextUtils.isEmpty(string)) {
                    observableError = Observable.just((UploadAuthKeyConfig) GsonUtil.fromJson(string, UploadAuthKeyConfig.class));
                    Intrinsics.checkNotNull(observableError);
                } else {
                    observableError = uploadAuthKeyConfigService.LIZ();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ttu1.upl24", "gupaut1kcon", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            observableError = Observable.error(e);
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        observableError.subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS27S1201000_44(this, str, i, interfaceC21441818ov, 2), 73), new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(interfaceC21441818ov, 203), 73));
    }
}
