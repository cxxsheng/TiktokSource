package com.ss.android.ugc.aweme.profile.widgets.popview;

import X.AbstractC19823812aX;
import X.C10TZ;
import X.C10WB;
import X.C112J;
import X.C19287610Rb;
import X.C19290810Sh;
import X.C19512111Fk;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.hotsoon.core.api.account.switcher.HtsAccountSwitchEntranceScene;
import com.ss.android.ugc.aweme.hotsoon.core.api.account.switcher.IHtsAccountSwitchService;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import com.ss.android.ugc.aweme.profile.panda.bubble.HtsAccountSwitchBubbleManager;
import com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameMy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class HtsEasyAccountSwitchBubbleTask extends AbstractC19823812aX<DuxPopover> {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(612));

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IHtsAccountSwitchService iHtsAccountSwitchService = (IHtsAccountSwitchService) this.b.getValue();
        if (iHtsAccountSwitchService != null && iHtsAccountSwitchService.canShowAccountSwitchEntrance(HtsAccountSwitchEntranceScene.POP_VIEW_BUBBLE)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        PandaNickNameMy pandaNickNameMy;
        View view;
        ProfileBubbleManager profileBubbleManager;
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ != null && !fragmentActivityLIZJ.isFinishing() && !fragmentActivityLIZJ.isDestroyed()) {
            if (!C19512111Fk.LIZIZ.isInMainPageProfile(fragmentActivityLIZJ)) {
                ALog.i("HtsEasyAccountSwitchBubbleTask", "showPopView not in main page profile");
                return null;
            }
            C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(C10WB.LIZIZ(context));
            if (c19290810ShLIZIZ != null && (pandaNickNameMy = (PandaNickNameMy) c19290810ShLIZIZ.LIZIZ(PandaNickNameMy.class)) != null && (view = pandaNickNameMy.q) != null && view.getVisibility() == 0) {
                C10TZ c10tz = C10WB.LIZIZ(context).f;
                if (c10tz != null) {
                    c10tz.LJJIJIIJI();
                }
                IHtsAccountSwitchService iHtsAccountSwitchService = (IHtsAccountSwitchService) this.b.getValue();
                if (iHtsAccountSwitchService != null) {
                    iHtsAccountSwitchService.onTriggerEntranceShow(HtsAccountSwitchEntranceScene.POP_VIEW_BUBBLE);
                }
                C10TZ c10tz2 = C10WB.LIZIZ(context).f;
                if (c10tz2 == null || (profileBubbleManager = c10tz2.q) == null) {
                    return null;
                }
                return ((HtsAccountSwitchBubbleManager) profileBubbleManager.LJIILJJIL.getValue()).LIZJ;
            }
            ALog.i("HtsEasyAccountSwitchBubbleTask", "showPopView entranceVisible is false");
            return null;
        }
        ALog.i("HtsEasyAccountSwitchBubbleTask", "showPopView activity is null or finishing or destroyed");
        return null;
    }
}
