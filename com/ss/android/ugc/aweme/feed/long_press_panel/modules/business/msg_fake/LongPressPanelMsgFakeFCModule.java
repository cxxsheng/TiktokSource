package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.msg_fake;

import X.C1090580eNR;
import X.C1090680eNb;
import X.C2272281Dq3;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPCreateGroupShareModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPIMEditModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPIMMessageIndexToPositionModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPIMSharedAlbumModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPSaveVideoModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPScanQrCodeModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeControl;
import com.ss.android.ugc.aweme.feed.model.AwemeExtension;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressPanelMsgFakeFCModule extends LongPressPanelAbsModule {
    public final View g;
    public final LPPPanelSpace h;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPressPanelMsgFakeFCModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final List<QUIModule> LJJIJLIJ() {
        Aweme aweme;
        AwemeControl awemeControl;
        Aweme aweme2;
        ArrayList arrayList = new ArrayList();
        if (!C2272281Dq3.LIZIZ.LIZLLL(LJIL().getAweme())) {
            arrayList.add(new LPPSaveVideoModule());
        }
        Aweme aweme3 = LJIL().getAweme();
        if (aweme3 != null && aweme3.getAid() != null) {
            arrayList.add(new LPPScanQrCodeModule());
        }
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getGroupService().LJIILJJIL();
        if (!AccountProxyService.get().userService().getCurUser().getOnlyCreateServiceGroup() && (aweme = getAweme()) != null && (awemeControl = aweme.getAwemeControl()) != null && awemeControl.canShare() && (((aweme2 = getAweme()) == null || !AwemeExtension.LIZLLL(aweme2)) && !LJIL().L && !LJIL().K)) {
            arrayList.add(new LPPCreateGroupShareModule());
        }
        if (AwemeExtension.LJII(getAweme())) {
            arrayList.add(new LPPIMEditModule());
        }
        if (AwemeExtension.LJIIIIZZ(getAweme())) {
            arrayList.add(new LPPIMMessageIndexToPositionModule());
        }
        arrayList.add(new LPPIMSharedAlbumModule());
        String token = LPPPanelSpace.PRIORITY_FEEDBACK_CONTROL.getToken();
        LJIL().getAweme();
        return C1090580eNR.LIZJ(arrayList, this, token);
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    public LongPressPanelMsgFakeFCModule(View root, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = root;
        this.d = params;
        this.b = pUIManager;
        this.h = LPPPanelSpace.PRIORITY_MSG_FAKE_FC;
    }
}
