package com.ss.android.ugc.aweme.miniapp_impl.mount.anchor;

import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListPanelFilter;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.shortvideo.edit.OpenPlatformMicroAppExtraInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MicroAppPanelFilter implements AnchorListPanelFilter {
    public static MicroAppPanelFilter LIZIZ() {
        return new MicroAppPanelFilter();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.AnchorListPanelFilter
    public final boolean LIZ(AnchorPublishStruct anchorPublishStruct, ExtensionMisc extensionMisc) {
        OpenPlatformMicroAppExtraInfo microAppExtraInfo;
        Intrinsics.checkNotNullParameter(anchorPublishStruct, "anchorPublishStruct");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        if (anchorPublishStruct.getType() != AnchorBusinessType.MICRO_APP.getTYPE() || (microAppExtraInfo = extensionMisc.getMicroAppExtraInfo()) == null || !microAppExtraInfo.getHideMicroAppAnchorEntrance(extensionMisc.getFromDraft())) {
            return true;
        }
        return false;
    }
}
