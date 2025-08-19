package com.ss.android.ugc.aweme.shortvideo.ui;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListPanelFilter;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class VenusPanelFilter implements AnchorListPanelFilter {
    public static VenusPanelFilter LIZIZ() {
        return new VenusPanelFilter();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.AnchorListPanelFilter
    public final boolean LIZ(AnchorPublishStruct anchorPublishStruct, ExtensionMisc extensionMisc) {
        Intrinsics.checkNotNullParameter(anchorPublishStruct, "anchorPublishStruct");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        if (anchorPublishStruct.getType() != AnchorBusinessType.VENUS.getTYPE() || AccountProxyService.userService().getCurUser().getVxeTag() > 0) {
            return true;
        }
        return false;
    }
}
