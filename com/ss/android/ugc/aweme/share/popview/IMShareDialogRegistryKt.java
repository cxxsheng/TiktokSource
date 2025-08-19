package com.ss.android.ugc.aweme.share.popview;

import X.C0JZS;
import X.C1094700eU5;
import X.C112J;
import X.C16EX;
import X.C856600XcF;
import android.os.Bundle;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.share.qrcode.service.UgPublishShareServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import kotlin.jvm.internal.ALambdaS922S0100000_38;

/* loaded from: classes33.dex */
public final class IMShareDialogRegistryKt {
    public static final void LIZ(C112J c112j, C856600XcF c856600XcF) {
        boolean z;
        boolean z2;
        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
        Aweme awemeLIZJ = PublishSuccessPopViewUtils.LIZJ(c16exLIZLLL);
        AbsActivity absActivityLIZIZ = PublishSuccessPopViewUtils.LIZIZ(c112j);
        if (c16exLIZLLL != null && awemeLIZJ != null && absActivityLIZIZ != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("ShowAvatarPendant", PublishSuccessPopViewUtils.LJFF().canShowAvatarPendant(c16exLIZLLL));
            CreateBaseAwemeResponse createBaseAwemeResponse = c16exLIZLLL.LJI;
            if (createBaseAwemeResponse != null && createBaseAwemeResponse.getBanPublishShareToast()) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("BanPublishShareToast", z);
            PublishSuccessPopViewUtils.LJFF().setLastPublishRecord(awemeLIZJ.getAid(), c16exLIZLLL.LJII);
            if (!PublishSuccessPopViewUtils.LJFF().isPhotoTextNotNeedShowDialog(c16exLIZLLL)) {
                PublishSuccessPopViewUtils.LJFF().showShareDialogAfterPublish(1, awemeLIZJ, bundle, new ALambdaS922S0100000_38(c856600XcF, 857));
            } else {
                c856600XcF.LIZJ();
            }
            if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().showPublishSuccessToast(absActivityLIZIZ, awemeLIZJ)) {
                UgPublishShareServiceImpl.LJFF().LIZIZ();
                boolean zCanShowAvatarPendant = PublishSuccessPopViewUtils.LJFF().canShowAvatarPendant(c16exLIZLLL);
                CreateBaseAwemeResponse createBaseAwemeResponse2 = c16exLIZLLL.LJI;
                if (createBaseAwemeResponse2 != null && createBaseAwemeResponse2.getBanPublishShareToast()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                C1094700eU5.LIZIZ(absActivityLIZIZ, awemeLIZJ, zCanShowAvatarPendant, z2, new C0JZS(absActivityLIZIZ), 32);
                return;
            }
            return;
        }
        c856600XcF.LIZJ();
    }
}
