package com.ss.android.ugc.aweme.external.ui;

import X.C1DRD;
import X.C2260271DSc;
import X.C690550Qw6;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.ui.popview.FamiliarPopViewTrigger;
import com.ss.android.ugc.aweme.popview.FeedRedPacketOpenTrigger;
import com.ss.android.ugc.aweme.services.external.ui.IRedPacketVideoService;
import com.ss.android.ugc.aweme.share.PublishSuccessPopViewTrigger;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.specact.f2.FestivalF2Impl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class RedPacketVideoServiceImpl implements IRedPacketVideoService {
    public static final Lazy<RedPacketVideoServiceImpl> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(126));

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRedPacketVideoService
    public final String getFlashMobJoinDesc() {
        return C690550Qw6.LIZ().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRedPacketVideoService
    public final String getFlashMobTitle() {
        return C690550Qw6.LIZ().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRedPacketVideoService
    public final boolean isFamiliarRedEnvelopShowing() {
        FragmentActivity fragmentActivity;
        try {
            if (!(!PopViewManager.LJI(FamiliarPopViewTrigger.LIZ).isEmpty()) && !(!PopViewManager.LJI(PublishSuccessPopViewTrigger.LIZ).isEmpty()) && !(!PopViewManager.LJI(FeedRedPacketOpenTrigger.LIZ).isEmpty())) {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (!(currentActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) currentActivity) == null) {
                    return false;
                }
                if (!FestivalF2Impl.LJ().LIZLLL(fragmentActivity)) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ext.ui.red17", "isfamredenv3sho5", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRedPacketVideoService
    public final void showNeutralDialog(Context ctx, String title, String message, String btnText, DialogInterface.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(btnText, "btnText");
        C1DRD c1drd = new C1DRD();
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LIZIZ = title;
        c2260271DSc.LIZ = message;
        c1drd.LIZIZ(btnText, onClickListener);
        c1drd.LIZ.LJIIZILJ = true;
        CreativeStyleDialogFactory.LIZ(ctx, 1815, c1drd).show();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRedPacketVideoService
    public final void showNormalDialog(Context ctx, String title, String message, String negative, String positive, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(negative, "negative");
        Intrinsics.checkNotNullParameter(positive, "positive");
        C1DRD c1drd = new C1DRD();
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LIZIZ = title;
        c2260271DSc.LIZ = message;
        c1drd.LIZ(negative, onClickListener);
        c1drd.LIZIZ(positive, onClickListener2);
        c1drd.LIZ.LJIIZILJ = true;
        CreativeStyleDialogFactory.LIZ(ctx, 1815, c1drd).show();
    }
}
