package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge;
import kotlin.jvm.JvmStatic;

/* loaded from: classes51.dex */
public final class CPositionModeUtil {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new CPositionModeUtil();
    }

    @JvmStatic
    public static final boolean isCPositionUser(IAnchorLinkUserBridge iAnchorLinkUserBridge) {
        IListUserContentBridge content;
        IListUserLinkMicAudienceContentBridge linkMicAudienceContent;
        if (iAnchorLinkUserBridge == null || (content = iAnchorLinkUserBridge.getContent()) == null || (linkMicAudienceContent = content.getLinkMicAudienceContent()) == null || !linkMicAudienceContent.isEnlarged()) {
            return false;
        }
        return true;
    }
}
