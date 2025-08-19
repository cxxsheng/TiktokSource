package com.minigame.merge.miniapp.business.route;

import X.InterfaceC2230761CCp;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class AbsSidebarRevisitService extends ContextService<BdpAppContext> {
    public abstract void destroySidebarRevisitView(AdType adType);

    public abstract void hideSidebarRevisitView(AdType adType, boolean z, boolean z2);

    public abstract void showSidebarRevisitView(AdType adType, InterfaceC2230761CCp interfaceC2230761CCp);

    public enum AdType {
        BANNER("banner_ad"),
        INTERSTITIAL("interstitial_ad"),
        INSPIRE_VIDEO("mp_video_ad");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        AdType(String str) {
            this.value = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsSidebarRevisitService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void hideSidebarRevisitView$default(AbsSidebarRevisitService absSidebarRevisitService, AdType adType, boolean z, boolean z2, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                z2 = false;
            }
            absSidebarRevisitService.hideSidebarRevisitView(adType, z, z2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hideSidebarRevisitView");
    }
}
