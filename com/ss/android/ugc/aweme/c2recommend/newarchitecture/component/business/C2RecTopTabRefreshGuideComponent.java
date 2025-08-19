package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C1022110cb0;
import X.C1B8J;
import X.C1BBR;
import X.C1BID;
import X.C1BN0;
import X.C1D5G;
import X.InterfaceC1005100c9Z;
import X.InterfaceC1234520i7b;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.c2feed.helper.EnterMethod;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedRefreshTopGuideConfigExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedSwitchPreviewEntry;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecReturnFeedBottomGuideConfig;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecTopTabRefreshGuideConfig;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2ReturnFeedBottomGuideConfigExp;
import com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.C2RecTopTabRefreshGuideComponent;
import com.ss.android.ugc.aweme.experiment.HpDisableTopTabSingleClickListExp;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2RecTopTabRefreshGuideComponent extends C1B8J {
    public boolean c;
    public boolean d;
    public final String b = "C2TopTabRefreshGuide";
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 291));
    public final C1BID f = new InterfaceC1234520i7b() { // from class: X.1BID
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            if (Intrinsics.areEqual(tabId, "homepage_hot") && Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_square")) {
                this.a.c = false;
                if (((C2RecTopTabRefreshGuideConfig) C2FeedRefreshTopGuideConfigExp.LIZIZ.getValue()).getEnable() && this.a.LJJIIJZLJL()) {
                    this.a.getClass();
                    C2RecTopTabRefreshGuideComponent.LJJIIZI();
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(tabId, "homepage_square") || !Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_hot")) {
                return;
            }
            C2RecTopTabRefreshGuideComponent c2RecTopTabRefreshGuideComponent = this.a;
            c2RecTopTabRefreshGuideComponent.c = true;
            c2RecTopTabRefreshGuideComponent.d = false;
        }
    };

    public final boolean LJJIIJZLJL() {
        if (!Intrinsics.areEqual(C1BBR.LJII(this).LIZJ().LIZIZ, EnterMethod.REPEAT_CLICK_BOTTOM_TAB.getMethod()) && !Intrinsics.areEqual(C1BBR.LJII(this).LIZJ().LIZIZ, EnterMethod.CLICK_BOTTOM_HOMEPAGE_TAB.getMethod())) {
            return false;
        }
        return true;
    }

    public static void LJJIIZI() {
        Lazy lazy = C2FeedRefreshTopGuideConfigExp.LIZIZ;
        if (!((C2RecTopTabRefreshGuideConfig) lazy.getValue()).getEnable()) {
            return;
        }
        C2RecommendPreRenderAb.LIZ.getClass();
        if (C2RecommendPreRenderAb.LJI() || HpDisableTopTabSingleClickListExp.LIZ()) {
            return;
        }
        String guideText = ((C2RecTopTabRefreshGuideConfig) lazy.getValue()).getGuideText();
        String guideBubbleId = ((C2RecTopTabRefreshGuideConfig) lazy.getValue()).getGuideBubbleId();
        if (guideBubbleId == null) {
            guideBubbleId = "";
        }
        if (guideText != null && guideText.length() > 0) {
            C1022110cb0 c1022110cb0 = new C1022110cb0("homepage_hot", 5, (UrlStruct) null, Integer.valueOf(R.drawable.__res_0x7f082ac8), guideText, 12);
            c1022110cb0.LIZIZ = guideBubbleId;
            c1022110cb0.LIZLLL = false;
            C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
            if (mPFHomeTabBubbleAbility != null) {
                mPFHomeTabBubbleAbility.Cb0(c1022110cb0, new InterfaceC1005100c9Z() { // from class: X.1BII
                    @Override // X.InterfaceC1005100c9Z
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC1005100c9Z
                    public final void onDismiss() {
                    }

                    @Override // X.InterfaceC1005100c9Z
                    public final void onFail(String failMessage) {
                        Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                    }

                    @Override // X.InterfaceC1005100c9Z
                    public final void onShow() {
                    }
                });
            }
        }
    }

    @Override // X.C1B8J
    public final void LJJIIJ(boolean z) {
        boolean z2 = this.c;
        if (((C2RecReturnFeedBottomGuideConfig) C2ReturnFeedBottomGuideConfigExp.LIZIZ.getValue()).getEnable()) {
            long guideShowAfterTime = ((C2RecReturnFeedBottomGuideConfig) r1.getValue()).getGuideShowAfterTime() * 1000;
            if (LJJIIJZLJL() && z && z2) {
                GoldBoosterKtxKt.getMainThreadHandler().postDelayed(new Runnable() { // from class: X.1BIC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.d) {
                            return;
                        }
                        Lazy lazy = C2ReturnFeedBottomGuideConfigExp.LIZIZ;
                        String guideText = ((C2RecReturnFeedBottomGuideConfig) lazy.getValue()).getGuideText();
                        String guideBubbleId = ((C2RecReturnFeedBottomGuideConfig) lazy.getValue()).getGuideBubbleId();
                        if (guideBubbleId == null) {
                            guideBubbleId = "";
                        }
                        if (guideText != null && guideText.length() > 0) {
                            C1022180cb7 c1022180cb7 = new C1022180cb7("homepage_home", guideText, 5);
                            c1022180cb7.LIZIZ = guideBubbleId;
                            c1022180cb7.LIZLLL = false;
                            c1022180cb7.LIZJ = 5;
                            c1022180cb7.LJI = Integer.valueOf(R.color.__res_0x7f060617);
                            c1022180cb7.LJII = Integer.valueOf(R.color.__res_0x7f060619);
                            C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                            if (mPFHomeTabBubbleAbility != null) {
                                mPFHomeTabBubbleAbility.Cb0(c1022180cb7, new InterfaceC1005100c9Z() { // from class: X.1BIH
                                    @Override // X.InterfaceC1005100c9Z
                                    public final void LIZ() {
                                    }

                                    @Override // X.InterfaceC1005100c9Z
                                    public final void onDismiss() {
                                    }

                                    @Override // X.InterfaceC1005100c9Z
                                    public final void onFail(String failMessage) {
                                        Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                                    }

                                    @Override // X.InterfaceC1005100c9Z
                                    public final void onShow() {
                                    }
                                });
                            }
                        }
                    }
                }, guideShowAfterTime);
            }
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Fragment fragment;
        LifecycleCoroutineScope lifecycleScope;
        Intrinsics.checkNotNullParameter(view, "view");
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.yV(this.f, "homepage_hot_container");
        }
        C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility2 != null) {
            mPFTabChangeAbility2.kf1(new InterfaceC1234520i7b() { // from class: X.1BIF
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("observerAllTabChange tabId: ");
                    sb.append(tabId);
                    sb.append(", otherTabChangeInfo: ");
                    sb.append(otherTabChangeInfo.LIZJ);
                    sb.append("， isTabChanged = ");
                    sb.append(!Intrinsics.areEqual(tabId, "homepage_square"));
                    StringBuilderCache.release(sb);
                    if (!Intrinsics.areEqual(tabId, "homepage_square")) {
                        this.a.d = true;
                    }
                }
            });
        }
        if (C2FeedSwitchPreviewEntry.LIZ() && (fragment = LJIILIIL().getFragment()) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) != null) {
            lifecycleScope.launchWhenCreated(new C2RecTopTabRefreshGuideComponent$observePreview$1(this, null));
        }
    }
}
