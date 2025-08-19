package com.ss.android.ugc.aweme.ml.video.channel.pad.v1;

import X.C1B52;
import X.C1B53;
import X.C1BN0;
import X.C1DW4;
import X.C2203711B6o;
import X.C2203721B6p;
import X.InterfaceC1234520i7b;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes42.dex */
public final class PadMLVideoChannelMainFragment extends MLVideoChannelFragment {

    /* renamed from: t, reason: collision with root package name */
    public boolean f11343t;
    public String u;
    public String v;
    public final C2203711B6o w = new InterfaceC1234520i7b() { // from class: X.1B6o
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            ITopTabAbility topTabAbility;
            String strCurrentSelectTab;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            if (this.a.v != null && Intrinsics.areEqual(tabId, "homepage_home") && !Intrinsics.areEqual(this.a.v, tabId) && (topTabAbility = EzHomePage.getTopTabAbility()) != null && (strCurrentSelectTab = topTabAbility.currentSelectTab(false)) != null && strCurrentSelectTab.equals("homepage_mediumvideo")) {
                C1DW4.LIZIZ.LIZ(false);
            }
            this.a.v = tabId;
        }
    };
    public final C2203721B6p x = new InterfaceC1234520i7b() { // from class: X.1B6p
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            if (this.a.u != null && Intrinsics.areEqual(tabId, "homepage_mediumvideo") && !Intrinsics.areEqual(this.a.u, tabId)) {
                C1DW4.LIZIZ.LIZ(false);
            }
            this.a.u = tabId;
        }
    };
    public final Lazy y = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C1B53.class), new ALambdaS838S0100000_7((Fragment) this, 1075), null);

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/ml/video/channel/pad/v1/PadMLVideoChannelMainFragment";
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PadMLVideoChannelMainFragment";
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelFragment
    public final C1B52 EV() {
        return (C1B52) this.y.getValue();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C1DW4.LIZIZ.LIZ(this.f11343t);
        this.f11343t = true;
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.zM0(this.x, "homepage_home");
        }
        C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility2 != null) {
            mPFTabChangeAbility2.zM0(this.w, "root");
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.1B6q
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "PadMLVideoChannelMainFragment";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                this.a.nf(false);
            }
        });
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.yV(this.x, "homepage_home");
        }
        C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility2 != null) {
            mPFTabChangeAbility2.yV(this.w, "root");
        }
    }
}
