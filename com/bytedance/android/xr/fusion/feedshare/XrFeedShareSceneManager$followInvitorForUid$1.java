package com.bytedance.android.xr.fusion.feedshare;

import X.C1824700xTV;
import X.C20956082t;
import X.InterfaceC1817040xH9;
import X.InterfaceC1819490xL6;
import X.InterfaceC1837660xoP;
import android.app.Activity;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xrsdk.api.host.IXrtcHostService;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import kotlin.jvm.internal.ALambdaS117S1200000_36;
import kotlin.jvm.internal.ALambdaS212S1100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrFeedShareSceneManager$followInvitorForUid$1 implements InterfaceC1837660xoP<C1824700xTV> {
    public final /* synthetic */ IXrtcHostService LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ InterfaceC1817040xH9 LIZJ;

    @Override // X.InterfaceC1837660xoP
    public final void onError(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        XrRtcLogger.LIZ.LJFF("[xr_feed] XrFeedShareManager", null, throwable);
    }

    @Override // X.InterfaceC1837660xoP
    public final void onResult(C1824700xTV c1824700xTV) {
        C1824700xTV c1824700xTV2 = c1824700xTV;
        if (c1824700xTV2 != null) {
            if (c1824700xTV2.LJIIIIZZ()) {
                XrRtcLogger.LIZ.LJI("[xr_feed] XrFeedShareManager", "isBlocking");
                return;
            }
            if (c1824700xTV2.LJII()) {
                XrRtcLogger.LIZ.LJI("[xr_feed] XrFeedShareManager", "isBlocked");
                XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bbb2, null, null, 12);
            } else if (c1824700xTV2.LJIIJ()) {
                XrRtcLogger.LIZ.LJI("[xr_feed] XrFeedShareManager", "isSecret");
                this.LIZ.LJIILJJIL(c1824700xTV2, new ALambdaS117S1200000_36(this.LIZIZ, c1824700xTV2, this.LIZJ, 1));
            } else {
                XrRtcLogger.LIZ.LJI("[xr_feed] XrFeedShareManager", "Normal status");
                this.LIZ.LJIILJJIL(c1824700xTV2, new ALambdaS117S1200000_36(this.LIZIZ, c1824700xTV2, this.LIZJ, 2));
            }
        }
    }

    public XrFeedShareSceneManager$followInvitorForUid$1(IXrtcHostService iXrtcHostService, String str, InterfaceC1817040xH9 interfaceC1817040xH9) {
        this.LIZ = iXrtcHostService;
        this.LIZIZ = str;
        this.LIZJ = interfaceC1817040xH9;
    }

    public static final void LIZ(C1824700xTV c1824700xTV, String str, InterfaceC1817040xH9 interfaceC1817040xH9, String str2) {
        String strLIZ;
        Activity activityLJ = XQContextImpl.LJIIIIZZ().LJ();
        if (activityLJ == null && (activityLJ = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
            return;
        }
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        AvatarImageView avatarImageView = new AvatarImageView(activityLJ);
        ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
        C20956082t c20956082tLIZ = c1824700xTV.LIZ();
        if (c20956082tLIZ != null) {
            strLIZ = c20956082tLIZ.LIZ();
        } else {
            strLIZ = null;
        }
        imFrescoUtils.bindImage(avatarImageView, strLIZ, "XrFeedShareSceneManager");
        XrHostUtils.LIZLLL().LJIILIIL(activityLJ, avatarImageView, str2, new ALambdaS212S1100000_36(str, interfaceC1817040xH9, 15));
    }
}
