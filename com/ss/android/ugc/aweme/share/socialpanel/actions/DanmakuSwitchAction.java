package com.ss.android.ugc.aweme.share.socialpanel.actions;

import X.C1084280eDH;
import X.C1092510eQY;
import X.InterfaceC1083860eCb;
import X.InterfaceC549240LZf;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.share.socialpanel.viewmodel.SocialActionsPanelVM;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DanmakuSwitchAction extends C1084280eDH {
    public final List<InterfaceC549240LZf> b;
    public SocialActionsPanelVM c;
    public final String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuSwitchAction(C1092510eQY item) {
        super(item);
        Intrinsics.checkNotNullParameter(item, "item");
        this.b = new ArrayList();
        this.d = (String) PadCommonServiceImpl.LIZJ().LJJIFFI(AFLambdaS322S0000000_24.get$arr$(597), AFLambdaS322S0000000_24.get$arr$(598));
    }

    @Override // X.C1084280eDH, com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        String aid;
        SocialActionsPanelVM socialActionsPanelVM;
        InterfaceC1083860eCb interfaceC1083860eCb;
        SocialActionsPanelVM socialActionsPanelVM2;
        InterfaceC1083860eCb interfaceC1083860eCb2;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        String str = this.d;
        SocialActionsPanelVM socialActionsPanelVM3 = this.c;
        if (socialActionsPanelVM3 != null && (aweme = socialActionsPanelVM3.b) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (iDanmakuServiceLIZ.T(str, aid)) {
            if ((!((ArrayList) this.b).isEmpty()) && (socialActionsPanelVM2 = this.c) != null && (interfaceC1083860eCb2 = socialActionsPanelVM2.o) != null) {
                interfaceC1083860eCb2.removeActions(this.b);
                return;
            }
            return;
        }
        if (!(!((ArrayList) this.b).isEmpty()) || (socialActionsPanelVM = this.c) == null || (interfaceC1083860eCb = socialActionsPanelVM.o) == null) {
            return;
        }
        interfaceC1083860eCb.insertDanSettingActions(this.b);
    }
}
