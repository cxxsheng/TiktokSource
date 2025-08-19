package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C975920bOV;
import X.C981240bX5;
import X.C981430bXO;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import X.InterfaceC988370bia;
import androidx.lifecycle.Lifecycle;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabFeedLynxHolderReleaseExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabOptExperiment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2MultiTabMemoryOptComponentFactory implements INearbyC2ComponentFactory {
    public static NearbyC2MultiTabMemoryOptComponentFactory LIZJ() {
        return new NearbyC2MultiTabMemoryOptComponentFactory();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final String getId() {
        return "com.ss.android.ugc.aweme.container.c2.c2_impl.components.NearbyC2MultiTabMemoryOptComponent";
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final int priority() {
        return C981240bX5.LIZ();
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final boolean LIZIZ(InterfaceC973680bKt nearbyC2Context) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        NearbyExtensionUtils nearbyExtensionUtils = NearbyExtensionUtils.LIZ;
        NearbyPageType pageType = nearbyC2Context.getPageType();
        nearbyExtensionUtils.getClass();
        if (NearbyExtensionUtils.LJIILJJIL(pageType) && C975920bOV.LIZ(nearbyC2Context.getPageType())) {
            C981430bXO c981430bXO = NearbyC2MultiTabFeedLynxHolderReleaseExp.LIZ;
            if (NearbyC2MultiTabFeedLynxHolderReleaseExp.LIZ(nearbyC2Context.getPageType())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory
    public final InterfaceC988370bia LIZ(final InterfaceC973680bKt nearbyC2Context, final InterfaceC980940bWb pageAbility) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        return new AbstractC981210bX2(nearbyC2Context, pageAbility) { // from class: X.0bXN
            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void onStop() {
                super.onStop();
                if (!this.c.isHidden() && this.c.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED) && this.f) {
                    C981430bXO c981430bXO = NearbyC2MultiTabFeedLynxHolderReleaseExp.LIZ;
                    if (this.a.getPageType() == NearbyPageType.TAB_GROUP_BUY && ((C981430bXO) NearbyC2MultiTabFeedLynxHolderReleaseExp.LIZIZ.getValue()).LIZIZ() == 2 && !AppStatusManager.getInstance().isAppBackground()) {
                        CrashlyticsWrapper.log("NearbyC2MultiTabMemory", "onStop: release when leave");
                        LJIIZILJ("leave_page");
                    }
                }
            }

            public final void LJIIZILJ(String str) {
                List<InterfaceC983900bbN> listHa;
                InterfaceC980900bWX interfaceC980900bWXQy = this.b.Qy();
                if (interfaceC980900bWXQy != null && (listHa = interfaceC980900bWXQy.ha()) != null && !listHa.isEmpty()) {
                    if (NearbyC2MultiTabOptExperiment.LIZLLL()) {
                        listHa.get(0).LIZJ(str);
                        return;
                    }
                    Iterator<T> it = listHa.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC983900bbN) it.next()).LIZJ(str);
                    }
                }
            }

            @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
            public final void handlePauseP(C1690660tzJ c1690660tzJ) {
                int i;
                super.handlePauseP(c1690660tzJ);
                C981430bXO c981430bXO = NearbyC2MultiTabFeedLynxHolderReleaseExp.LIZ;
                if (NearbyC2MultiTabFeedLynxHolderReleaseExp.LIZ(this.a.getPageType()) && c1690660tzJ != null && Integer.valueOf(c1690660tzJ.LIZ) != null && (i = c1690660tzJ.LIZ) != 1 && i != -1) {
                    CrashlyticsWrapper.log("NearbyC2MultiTabMemory", "handlePauseP: release when change tab");
                    LJIIZILJ("change_tab");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(nearbyC2Context, pageAbility);
                Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
                Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
            }
        };
    }
}
