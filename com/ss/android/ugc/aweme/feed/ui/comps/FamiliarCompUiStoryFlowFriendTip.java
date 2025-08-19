package com.ss.android.ugc.aweme.feed.ui.comps;

import X.C03ER;
import X.C1025260cg5;
import X.C1025290cg8;
import X.C1025330cgC;
import X.C118D;
import X.C119U;
import X.C119Z;
import X.C19362310iI;
import X.C1BN0;
import X.C1D5F;
import X.C971603kF;
import X.C986103ma;
import X.InterfaceC1234520i7b;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.familiar.friends_story.ui.widget.NewFriendNoticeView;
import com.ss.android.ugc.aweme.familiar.notice.exp.FamiliarNoticeNewStoryConfigSettings;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public final class FamiliarCompUiStoryFlowFriendTip extends FamiliarAbsComp {
    public C1025290cg8 o;
    public int p;
    public boolean q;
    public int r;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarCompUiStoryFlowFriendTip";
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    public final C1025290cg8 LJLJJLL() {
        ViewStub viewStub;
        View view;
        if (this.o == null) {
            Fragment fragment = getFragment();
            if (fragment != null && (view = fragment.getView()) != null) {
                viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y95);
            } else {
                viewStub = null;
            }
            this.o = new C1025290cg8(viewStub);
        }
        return this.o;
    }

    public final void LJLJL() {
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            Fragment fragment = getFragment();
            if (fragment != null) {
                C119Z.LIZIZ.observe(fragment, new C03ER(new ALambdaS907S0100000_23(this, 400)));
            }
            if (FamiliarTabService.INSTANCE.baseService().LLJ()) {
                C1025290cg8 c1025290cg8LJLJJLL = LJLJJLL();
                if (c1025290cg8LJLJJLL != null) {
                    c1025290cg8LJLJJLL.LJII(null);
                }
                C986103ma.LIZ("NewFriendNoticeView", "onViewCreated");
                C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
                if (mPFTabChangeAbility != null) {
                    mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.0cgB
                        @Override // X.InterfaceC1234520i7b
                        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                            Boolean boolValueOf;
                            C1025290cg8 c1025290cg8LJLJJLL2;
                            Intrinsics.checkNotNullParameter(tabId, "tabId");
                            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                            C1025290cg8 c1025290cg8LJLJJLL3 = this.a.LJLJJLL();
                            if (c1025290cg8LJLJJLL3 != null) {
                                boolValueOf = Boolean.valueOf(c1025290cg8LJLJJLL3.LIZIZ);
                            } else {
                                boolValueOf = null;
                            }
                            boolean zLIZLLL = C0G0D.LIZLLL(boolValueOf);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("tabId=");
                            sb.append(tabId);
                            sb.append(", isTipShowing=");
                            sb.append(zLIZLLL);
                            C986103ma.LIZ("NewFriendNoticeView", StringBuilderCache.release(sb));
                            if (Intrinsics.areEqual(tabId, "homepage_familiar") && zLIZLLL && (c1025290cg8LJLJJLL2 = this.a.LJLJJLL()) != null) {
                                C119Z c119z = C119Z.LIZ;
                                int iLJII = C119Z.LJII();
                                if (c1025290cg8LJLJJLL2.LIZLLL != null) {
                                    NewFriendNoticeView.LIZIZ(iLJII, "show");
                                }
                            }
                        }
                    }, "homepage_home");
                }
                C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
                if (mPFTabChangeAbility2 != null) {
                    mPFTabChangeAbility2.yV(new InterfaceC1234520i7b() { // from class: X.0cgA
                        @Override // X.InterfaceC1234520i7b
                        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                            String strCurrentShowTab;
                            C1025290cg8 c1025290cg8LJLJJLL2;
                            Intrinsics.checkNotNullParameter(tabId, "tabId");
                            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                            Boolean boolValueOf = null;
                            if (topTabAbility != null) {
                                strCurrentShowTab = topTabAbility.currentShowTab(true);
                            } else {
                                strCurrentShowTab = null;
                            }
                            C1025290cg8 c1025290cg8LJLJJLL3 = this.a.LJLJJLL();
                            if (c1025290cg8LJLJJLL3 != null) {
                                boolValueOf = Boolean.valueOf(c1025290cg8LJLJJLL3.LIZIZ);
                            }
                            boolean zLIZLLL = C0G0D.LIZLLL(boolValueOf);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("tabId=");
                            sb.append(tabId);
                            sb.append(",currentShowTop=");
                            sb.append(strCurrentShowTab);
                            sb.append(", isTipShowing=");
                            sb.append(zLIZLLL);
                            C986103ma.LIZ("NewFriendNoticeView", StringBuilderCache.release(sb));
                            if (Intrinsics.areEqual(tabId, "homepage_home") && Intrinsics.areEqual(strCurrentShowTab, "homepage_familiar") && zLIZLLL && (c1025290cg8LJLJJLL2 = this.a.LJLJJLL()) != null) {
                                C119Z c119z = C119Z.LIZ;
                                int iLJII = C119Z.LJII();
                                if (c1025290cg8LJLJJLL2.LIZLLL != null) {
                                    NewFriendNoticeView.LIZIZ(iLJII, "show");
                                }
                            }
                        }
                    }, "root");
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarCompUiStoryFlowFriendTip(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        boolean z = true;
        if (this.r != 1 || i != 2) {
            z = false;
        }
        this.q = z;
        this.r = i;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMateHotSwitchEvent(C971603kF event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            LJLJL();
            return;
        }
        C1025290cg8 c1025290cg8LJLJJLL = LJLJJLL();
        if (c1025290cg8LJLJJLL == null) {
            return;
        }
        C1025260cg5.LIZLLL(c1025290cg8LJLJJLL);
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        int iLJ;
        C1025290cg8 c1025290cg8LJLJJLL;
        C119U c119u;
        int iLIZ = 1;
        if (i == this.j + 1 && this.q) {
            this.p++;
        }
        super.onPageSelected(i);
        FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
        if (familiarTabService.baseService().LLILZIL()) {
            int i2 = this.p;
            C1025330cgC c1025330cgCLIZIZ = ((C1D5F) FamiliarNoticeNewStoryConfigSettings.LIZIZ.getValue()).LIZIZ();
            if (c1025330cgCLIZIZ != null) {
                iLIZ = c1025330cgCLIZIZ.LIZ();
            }
            if (i2 >= iLIZ) {
                C1025290cg8 c1025290cg8LJLJJLL2 = LJLJJLL();
                if (c1025290cg8LJLJJLL2 != null) {
                    C1025260cg5.LIZLLL(c1025290cg8LJLJJLL2);
                    return;
                }
                return;
            }
        }
        if (!familiarTabService.baseService().LLJ()) {
            return;
        }
        int i3 = this.p;
        C1025330cgC c1025330cgCLIZIZ2 = ((C1D5F) FamiliarNoticeNewStoryConfigSettings.LIZIZ.getValue()).LIZIZ();
        if (c1025330cgCLIZIZ2 != null) {
            iLJ = c1025330cgCLIZIZ2.LJ();
        } else {
            iLJ = UserPublishActiveness.INVALID_VALUE;
        }
        if (i3 < iLJ || (c1025290cg8LJLJJLL = LJLJJLL()) == null || (c119u = c1025290cg8LJLJJLL.LIZLLL) == null) {
            return;
        }
        c119u.LJI(new C118D(false, familiarTabService.baseService().LLILZIL()));
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        LJLJL();
        EventBusWrapper.register(this);
    }
}
