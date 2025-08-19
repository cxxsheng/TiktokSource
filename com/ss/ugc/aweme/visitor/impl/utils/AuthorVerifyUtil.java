package com.ss.ugc.aweme.visitor.impl.utils;

import android.content.Context;
import android.content.res.Resources;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountVerifyInfo;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.utils.UserVerify;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AuthorVerifyUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, DuxImageView duxImageView, UserVerify userVerify) {
        UserCertInfo userCertInfo;
        AccountVerifyInfo accountVerifyInfoFromCertInfo;
        Integer numValueOf;
        if (duxImageView != null && (userCertInfo = userVerify.getUserCertInfo()) != null && (accountVerifyInfoFromCertInfo = AccountProxyService.accountPrivilegesService().getAccountVerifyInfoFromCertInfo(userCertInfo, AFLambdaS391S0000000_33.get$arr$(251))) != null && (numValueOf = Integer.valueOf(accountVerifyInfoFromCertInfo.getIcon())) != null) {
            int iIntValue = numValueOf.intValue();
            if (iIntValue == 0) {
                ViewUtils.LJIILIIL(duxImageView, 8);
                return;
            }
            try {
                Intrinsics.checkNotNull(context);
                duxImageView.setImageDrawable(ContextCompat.getDrawable(context, iIntValue));
                ViewUtils.LJIILIIL(duxImageView, 0);
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.u.aw.vis5.im.ut.aut46", "chandsver", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
