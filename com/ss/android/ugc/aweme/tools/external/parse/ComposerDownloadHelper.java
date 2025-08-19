package com.ss.android.ugc.aweme.tools.external.parse;

import X.C0MDN;
import android.app.Activity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IMainComposerService;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes22.dex */
public final class ComposerDownloadHelper {
    public DoubleBallLoadingDialog LIZ;
    public Activity LIZIZ;
    public IMainComposerService.IMainComposerDownloadCallback LIZJ;
    public String LIZLLL;
    public String LJ;

    public final Activity LIZJ() {
        Activity activity = this.LIZIZ;
        if (activity != null) {
            return activity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activity");
        return null;
    }

    public final IMainComposerService.IMainComposerDownloadCallback LIZLLL() {
        IMainComposerService.IMainComposerDownloadCallback iMainComposerDownloadCallback = this.LIZJ;
        if (iMainComposerDownloadCallback != null) {
            return iMainComposerDownloadCallback;
        }
        Intrinsics.throwUninitializedPropertyAccessException("callback");
        return null;
    }

    public final void LIZ() {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            DmtToast.makeNeutralToast(LIZJ(), R.string.__res_0x7f1188ca).show();
            LIZJ().finish();
            return;
        }
        String str = this.LIZLLL;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videourl");
            str = null;
        }
        String strHexDigest = Md5Utils.hexDigest(str);
        Intrinsics.checkNotNullExpressionValue(strHexDigest, "hexDigest(...)");
        this.LJ = strHexDigest;
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(LIZJ());
        asyncServiceAsyncSpi.execute(new ALambdaS912S0100000_28(this, 603));
    }

    public final void LIZIZ(Activity activity, String videourl, IMainComposerService.IMainComposerDownloadCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videourl, "videourl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ = activity;
        this.LIZJ = callback;
        this.LIZLLL = videourl;
        if (AccountProxyService.userService().isLogin() || !AvOutsideServiceImpl.LIZ().abTestService().needLoginBeforeRecord()) {
            LIZ();
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0MDN.LIZ, null, new ComposerDownloadHelper$handleUnLoginInMain$1(this, null), 2, null);
        }
    }
}
