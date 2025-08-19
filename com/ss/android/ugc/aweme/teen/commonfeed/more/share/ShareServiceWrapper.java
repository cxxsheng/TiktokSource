package com.ss.android.ugc.aweme.teen.commonfeed.more.share;

import X.C1308770k3M;
import X.C1311300k7R;
import X.C1311310k7S;
import X.C20728115x6;
import X.InterfaceC1312240k8x;
import X.InterfaceC20710615uH;
import X.InterfaceC568220MAf;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.manager.TimonMediaInternal;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeControl;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareExtServiceImpl;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS147S0400000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class ShareServiceWrapper {
    public static final /* synthetic */ int LJFF = 0;
    public final Activity LIZ;
    public InterfaceC1312240k8x LIZIZ;
    public String LIZJ;
    public final ShareExtService LIZLLL;
    public final C20728115x6 LJ;

    public final void LIZ(Aweme aweme) {
        String aid;
        String strLJJIJIIJI;
        AwemeControl awemeControl;
        String shareUrl;
        ShareInfo shareInfo;
        C1311310k7S c1311310k7SLIZJ = C1311300k7R.LIZJ();
        c1311310k7SLIZJ.LIZLLL = 7;
        c1311310k7SLIZJ.LJFF = 1;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        c1311310k7SLIZJ.LJI = aid;
        ShareExtService shareExtService = this.LIZLLL;
        if (shareExtService != null) {
            if (aweme == null || (shareInfo = aweme.getShareInfo()) == null || (shareUrl = shareInfo.getShareUrl()) == null) {
                shareUrl = "";
            }
            strLJJIJIIJI = shareExtService.LJJIJIIJI(shareUrl, null);
        } else {
            strLJJIJIIJI = null;
        }
        if (strLJJIJIIJI != null && strLJJIJIIJI.length() != 0 && aweme != null && (awemeControl = aweme.getAwemeControl()) != null && awemeControl.canShare()) {
            C1311300k7R.LIZIZ(c1311310k7SLIZJ.LIZ);
            ShareExtService shareExtService2 = this.LIZLLL;
            if (shareExtService2 != null) {
                shareExtService2.LJJIII(this.LIZ, strLJJIJIIJI, null);
            }
            TimonTransmit.android_app_Activity_runOnUiThread(this.LIZ, new Runnable() { // from class: X.0k8w
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DmtToast.makeNeutralToast(this.a.LIZ, UiExtKt.LJIILJJIL(R.string.__res_0x7f11886b)).show();
                }
            });
            AwemeStatistics statistics = aweme.getStatistics();
            if (statistics != null) {
                AwemeStatistics statistics2 = aweme.getStatistics();
                long shareCount = 1;
                if (statistics2 != null) {
                    shareCount = 1 + statistics2.getShareCount();
                }
                statistics.setShareCount(shareCount);
            }
            EventBusWrapper.postSticky(new C1308770k3M(aweme));
            return;
        }
        TimonTransmit.android_app_Activity_runOnUiThread(this.LIZ, new Runnable() { // from class: X.0k8v
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DmtToast.makeNeutralToast(this.a.LIZ, UiExtKt.LJIILJJIL(R.string.__res_0x7f11886a)).show();
            }
        });
        C1311300k7R.LIZ(0, c1311310k7SLIZJ.LIZ, "");
    }

    public ShareServiceWrapper(Activity activity, InterfaceC568220MAf callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = activity;
        this.LIZJ = "";
        this.LIZLLL = ShareExtServiceImpl.LJJIJL();
        this.LJ = new C20728115x6();
    }

    public final void LIZIZ(Aweme aweme, InterfaceC20710615uH downloadCallback, Fragment fragment) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(downloadCallback, "downloadCallback");
        if (!NetworkUtils.isNetworkAvailable(this.LIZ)) {
            DuxToast.showToast(this.LIZ, R.string.__res_0x7f1188ad, 0);
            return;
        }
        TimonMedia.withWritePermission(this.LIZ, new TimonMedia.ExtraInfo("bpea-teen_share_download_video_request_storage", true, true, UiExtKt.LJIILJJIL(R.string.__res_0x7f118805), false), TimonMediaInternal.LIZIZ.getNO_OP_CALLBACK$permission_keeper_storage_release(), new ALambdaS147S0400000_28(this, aweme, downloadCallback, fragment, 2));
    }
}
