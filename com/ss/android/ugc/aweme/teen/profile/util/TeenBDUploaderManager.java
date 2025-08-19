package com.ss.android.ugc.aweme.teen.profile.util;

import X.C0L08;
import X.C0URM;
import X.C21441518os;
import Y.AConsumerS99S0100000_12;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.teen.profile.bduploader.STSAuthConfig;
import com.ss.android.ugc.aweme.teen.profile.bduploader.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.teen.profile.bduploader.UploadAuthKeyConfigService;
import com.ss.android.ugc.aweme.teen.profile.bduploader.UploadImageConfig;
import com.ss.android.ugc.aweme.utils.BoeUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.bduploader.BDImageUploader;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS17S1201000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class TeenBDUploaderManager {
    public static final TeenBDUploaderManager LIZIZ = C21441518os.LIZ;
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
            bDImageUploader.setSliceSize(uploadImageConfig.LJJLJLI());
            bDImageUploader.setSliceRetryCount(uploadImageConfig.LJJLJ());
            bDImageUploader.setRWTimeout(uploadImageConfig.LJJLL());
            STSAuthConfig sTSAuthConfigLJJLIIIJLJLI = uploadImageConfig.LJJLIIIJLJLI();
            if (sTSAuthConfigLJJLIIIJLJLI != null) {
                accessKeyId = sTSAuthConfigLJJLIIIJLJLI.getAccessKeyId();
            } else {
                accessKeyId = null;
            }
            bDImageUploader.setTopAccessKey(accessKeyId);
            STSAuthConfig sTSAuthConfigLJJLIIIJLJLI2 = uploadImageConfig.LJJLIIIJLJLI();
            if (sTSAuthConfigLJJLIIIJLJLI2 != null) {
                secretAccessKey = sTSAuthConfigLJJLIIIJLJLI2.getSecretAccessKey();
            } else {
                secretAccessKey = null;
            }
            bDImageUploader.setTopSecretKey(secretAccessKey);
            STSAuthConfig sTSAuthConfigLJJLIIIJLJLI3 = uploadImageConfig.LJJLIIIJLJLI();
            if (sTSAuthConfigLJJLIIIJLJLI3 != null) {
                sessionToken = sTSAuthConfigLJJLIIIJLJLI3.getSessionToken();
            } else {
                sessionToken = null;
            }
            bDImageUploader.setTopSessionToken(sessionToken);
            STSAuthConfig sTSAuthConfigLJJLIIIJLJLI4 = uploadImageConfig.LJJLIIIJLJLI();
            if (sTSAuthConfigLJJLIIIJLJLI4 != null) {
                spaceName = sTSAuthConfigLJJLIIIJLJLI4.getSpaceName();
            } else {
                spaceName = null;
            }
            bDImageUploader.setSpaceName(spaceName);
            if (BoeUtils.inst().isEnableBoe()) {
                bDImageUploader.setOpenBoe(true);
                bDImageUploader.setEnableHttps(0);
                return bDImageUploader;
            }
            return bDImageUploader;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.uti.tee11", "gbdimupl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final void LIZIZ(String str, int i, boolean z, C0L08 c0l08) {
        Observable<UploadAuthKeyConfig> observableError;
        UploadAuthKeyConfigService uploadAuthKeyConfigService = new UploadAuthKeyConfigService(new C0URM(i));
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.bdu.upl24", "gupaut1kcon", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            observableError = Observable.error(e);
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        observableError.subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS17S1201000_12(this, str, i, c0l08, 7), 102), new AConsumerS99S0100000_12((Function1) TeenBDUploaderManager$uploadImage$2.INSTANCE, 102));
    }
}
