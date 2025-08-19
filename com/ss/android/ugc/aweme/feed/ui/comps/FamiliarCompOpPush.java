package com.ss.android.ugc.aweme.feed.ui.comps;

import X.C0UTO;
import X.C1024690cfA;
import X.C1024700cfB;
import X.C1024710cfC;
import X.C1024730cfE;
import X.C1025020cfh;
import X.C1025110cfq;
import X.C1655810t56;
import X.C1690660tzJ;
import X.InterfaceC1024630cf4;
import X.InterfaceC1024680cf9;
import X.InterfaceC1025030cfi;
import X.InterfaceC1659530tB6;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.FollowPublishPushLandingManager;
import com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.LandingState;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes17.dex */
public final class FamiliarCompOpPush extends FamiliarAbsComp implements InterfaceC1024680cf9 {
    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp
    public final boolean LJLJI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarCompOpPush";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarCompOpPush(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        C0UTO c0uto = (C0UTO) EventBus.getDefault().removeStickyEvent(C0UTO.class);
        if (c0uto != null) {
            onFollowPublishVideoEvent(c0uto.LIZ);
        }
    }

    @Subscribe
    public final void onReceiveIMPushVideoEvent(C1024730cfE c1024730cfE) {
        if (c1024730cfE != null && Intrinsics.areEqual(c1024730cfE.LIZJ, "FAMILIAR")) {
            Fragment fragment = getFragment();
            if ((fragment != null && !fragment.isVisible()) || c1024730cfE.LIZ == null) {
                return;
            }
            C1024700cfB.LIZ(this, c1024730cfE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onFollowPublishVideoEvent(C1024710cfC c1024710cfC) {
        Fragment fragment;
        String aid;
        String str;
        QLiveData<C1024690cfA> qLiveData;
        QArchLiveData<Boolean> qArchLiveData;
        if (c1024710cfC != null && (fragment = getFragment()) != null && fragment.isVisible() && c1024710cfC.LIZ != null) {
            InterfaceC1025030cfi interfaceC1025030cfiLIZIZ = C1025110cfq.LIZIZ();
            if (interfaceC1025030cfiLIZIZ != null && interfaceC1025030cfiLIZIZ.Pf0()) {
                EventBus.getDefault().removeStickyEvent(C1024710cfC.class);
            }
            InterfaceC1024630cf4 interfaceC1024630cf4LIZLLL = C1025110cfq.LIZLLL();
            if (interfaceC1024630cf4LIZLLL != null) {
                interfaceC1024630cf4LIZLLL.DG();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("event.awemeId = ");
            sb.append(c1024710cfC.LIZ);
            sb.append(" mFragmentPanel.currentAweme?.aid = ");
            Aweme currentAweme = getCurrentAweme();
            String aid2 = null;
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            CrashlyticsWrapper.log(4, "FeedFamiliarFragment", StringBuilderCache.release(sb));
            String str2 = FollowPublishPushLandingManager.LIZ;
            String str3 = c1024710cfC.LIZ;
            if (str3 == null) {
                str = "";
            } else {
                str = str3;
            }
            FollowPublishPushLandingManager.LIZIZ = LandingState.DEFAULT;
            FollowPublishPushLandingManager.LIZ = "";
            FollowPublishPushLandingManager.LIZIZ = LandingState.FAST_REPLY;
            FollowPublishPushLandingManager.LIZ = str;
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null) {
                aid2 = currentAweme2.getAid();
            }
            if (!Intrinsics.areEqual(str3, aid2)) {
                FamiliarFeedModelUtils familiarFeedModelUtils = FamiliarFeedModelUtils.INSTANCE;
                String str4 = c1024710cfC.LIZ;
                familiarFeedModelUtils.getClass();
                FamiliarFeedModelUtils.LJIILL(str4, "push comp");
                C1025020cfh c1025020cfhLJL = LJL();
                if (c1025020cfhLJL != null && (qArchLiveData = c1025020cfhLJL.e) != null) {
                    qArchLiveData.setValue(Boolean.valueOf(c1024710cfC.LIZIZ));
                }
                InterfaceC1025030cfi interfaceC1025030cfiLIZIZ2 = C1025110cfq.LIZIZ();
                if (interfaceC1025030cfiLIZIZ2 != null) {
                    interfaceC1025030cfiLIZIZ2.QS();
                    return;
                }
                return;
            }
            C1655810t56 c1655810t56LJJZ = LJJZ();
            if (c1655810t56LJJZ == null || (qLiveData = c1655810t56LJJZ.n) == 0) {
                return;
            }
            qLiveData.setValue(new Object() { // from class: X.0cfA
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00d2  */
    @Override // X.InterfaceC1024680cf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJIZL(com.ss.android.ugc.aweme.feed.model.Aweme r11) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompOpPush.LJJJJIZL(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r7, android.os.Bundle r8) {
        /*
            r6 = this;
            super.onViewCreated(r7, r8)
            androidx.fragment.app.FragmentActivity r0 = r6.LJJLIIJ()
            X.19dg r0 = X.C0M4G.LIZ(r0)
            X.0cag r1 = r0.b
            boolean r0 = r1.LIZIZ()
            r3 = 0
            if (r0 == 0) goto L3a
            java.lang.String r5 = r1.LIZ
            r1.LIZ = r3
            java.lang.String r4 = r1.LJ
            r1.LJ = r3
            java.lang.String r2 = r1.LIZLLL
            r1.LIZLLL = r3
            X.0cfh r0 = r6.LJL()
            if (r0 == 0) goto L2f
            com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData<java.lang.Boolean> r1 = r0.e
            if (r1 == 0) goto L2f
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
        L2f:
            r3 = r5
        L30:
            X.0cfi r0 = X.C1025110cfq.LIZIZ()
            if (r0 == 0) goto L39
            r0.MK(r3, r4, r2)
        L39:
            return
        L3a:
            org.greenrobot.eventbus.EventBus r1 = org.greenrobot.eventbus.EventBus.getDefault()
            java.lang.Class<X.0cfC> r0 = X.C1024710cfC.class
            java.lang.Object r0 = r1.getStickyEvent(r0)
            X.0cfC r0 = (X.C1024710cfC) r0
            if (r0 == 0) goto L95
            java.lang.String r1 = r0.LJ
            java.lang.String r0 = "FAMILIAR"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L95
            org.greenrobot.eventbus.EventBus r1 = org.greenrobot.eventbus.EventBus.getDefault()
            java.lang.Class<X.0cfC> r0 = X.C1024710cfC.class
            java.lang.Object r2 = r1.removeStickyEvent(r0)
            X.0cfC r2 = (X.C1024710cfC) r2
            if (r2 == 0) goto L92
            java.lang.String r5 = r2.LIZ
            java.lang.String r4 = r2.LIZJ
        L64:
            X.0cfh r0 = r6.LJL()
            if (r0 == 0) goto L79
            com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData<java.lang.Boolean> r1 = r0.e
            if (r1 == 0) goto L79
            if (r2 == 0) goto L90
            boolean r0 = r2.LIZIZ
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L76:
            r1.setValue(r0)
        L79:
            java.lang.String r0 = com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.FollowPublishPushLandingManager.LIZ
            java.lang.String r2 = r2.LIZ
            java.lang.String r1 = ""
            if (r2 != 0) goto L82
            r2 = r1
        L82:
            com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.LandingState r0 = com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.LandingState.DEFAULT
            com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.FollowPublishPushLandingManager.LIZIZ = r0
            com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.FollowPublishPushLandingManager.LIZ = r1
            com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.LandingState r0 = com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.LandingState.FAST_REPLY
            com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.FollowPublishPushLandingManager.LIZIZ = r0
            com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils.FollowPublishPushLandingManager.LIZ = r2
            r2 = r3
            goto L2f
        L90:
            r0 = r3
            goto L76
        L92:
            r5 = r3
            r4 = r3
            goto L64
        L95:
            r4 = r3
            r2 = r3
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompOpPush.onViewCreated(android.view.View, android.os.Bundle):void");
    }
}
