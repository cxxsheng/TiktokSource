package com.ss.android.ugc.aweme.profile.cardentry;

import X.C19408410pj;
import X.InterfaceC19407610pb;
import X.InterfaceC19408910po;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.ExpandCardInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.CollectBubblePosition;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

/* loaded from: classes33.dex */
public final class MoreCardEntryService implements InterfaceC19407610pb {
    public static final Lazy<MoreCardEntryService> a = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(509));

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        if (iProfileCardEntryView != null) {
            iProfileCardEntryView.LIZJ(c19408410pj);
        }
        return new InterfaceC19408910po() { // from class: X.10Rj
            @Override // X.InterfaceC19408910po
            public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj2, CardReportEvent cardReportEvent) {
                return null;
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJ(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJI(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
            }

            @Override // X.InterfaceC19408910po
            public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                iProfileCardEntryView2.LIZJ(c19408410pj2);
            }

            @Override // X.InterfaceC19408910po
            public final void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2) {
                int iLIZIZ = C19274310Ly.LIZIZ();
                if (2 <= iLIZIZ && iLIZIZ < 4) {
                    C10PI c10pi = C10PI.LIZ;
                    CollectBubblePosition collectBubblePosition = CollectBubblePosition.PROFILE_MORE;
                    c10pi.getClass();
                    C10PI.LIZJ(z2, iProfileCardEntryView2, collectBubblePosition);
                }
            }

            @Override // X.InterfaceC19408910po
            public final boolean LJFF(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, FragmentActivity fragmentActivity2) {
                ExpandCardInfo expandCardInfo;
                User user;
                if (fragmentActivity2 == null) {
                    return false;
                }
                if (c19408410pj2 != null && (user = c19408410pj2.LIZJ) != null) {
                    expandCardInfo = user.cardEntriesInfoV3;
                } else {
                    expandCardInfo = null;
                }
                if (expandCardInfo != null) {
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity2, "//profile_extension_area");
                    smartRouteBuildRoute.withParam("enter_method", "more_function");
                    smartRouteBuildRoute.withParam("entrance_type", "homepage");
                    smartRouteBuildRoute.withParam("entrance_sub_type", "more_function");
                    smartRouteBuildRoute.open();
                    return true;
                }
                if (HomeSideBarServiceProxy.INSTANCE.isHomeProfileSideBarExpOpen()) {
                    InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
                    if (homeSideBarAbility != null) {
                        homeSideBarAbility.setEnterMethod("homepage_function", false);
                    }
                } else {
                    C19270310Kk.LIZIZ.LJJIJ("homepage_function");
                }
                AbstractC21647719h2.w.getClass();
                C565630M0g.LIZ(fragmentActivity2).Gl1("page_setting", new TabRouteConfig("more_card_entry", "homepage_function", "MoreCardEntryService_onCardClick", 0));
                return true;
            }
        };
    }
}
