package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.C039G;
import X.C0O4K;
import X.C1100704Cc;
import X.C1BS2;
import X.C788130Up6;
import X.InterfaceC1676750tcs;
import X.InterfaceC997503oQ;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFGuideComponent;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.ViewBaseComponent;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MFGuideComponent extends ViewBaseComponent<ViewModel> implements InterfaceC997503oQ {
    public static final /* synthetic */ Collection f;
    public FlippableViewPager d;
    public DialogShowingManager e;

    static {
        ArrayList arrayList = new ArrayList(3);
        f = arrayList;
        arrayList.add(new C0O4K(201, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(203, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return C1100704Cc.LIZ(super.getComponentMessages(), f);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFGuideComponent";
    }

    @Override // X.InterfaceC997503oQ
    public final boolean q3() {
        DialogShowingManager dialogShowingManager = this.e;
        if (dialogShowingManager == null) {
            return false;
        }
        Intrinsics.checkNotNull(dialogShowingManager);
        if (!dialogShowingManager.isSwipeUpGuideShowing(true)) {
            return false;
        }
        IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
        FragmentActivity activity = getActivity();
        companion.getClass();
        if (!(IMFPageAbility.Companion.LIZ(activity) instanceof InterfaceC1676750tcs)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 201) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC997503oQ.class, this, activity);
            return;
        }
        if (i == 202) {
            C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
            Intrinsics.checkNotNull(iMFViewPagerAbility);
            this.d = iMFViewPagerAbility.getViewPager();
            this.e = DialogShowingManager.Companion.getInstance(getActivity());
            DialogShowingManager dialogShowingManager = this.e;
            Intrinsics.checkNotNull(dialogShowingManager);
            dialogShowingManager.addOnSwipeUpGuideShowingListener(new DialogShowingManager.OnGuideShowingListener() { // from class: X.0tUh
                @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
                public final void onGuideHide() {
                    EzHomePage ezHomePage = EzHomePage.INSTANCE;
                    C1BS2 iMFViewPagerAbility2 = ezHomePage.getIMFViewPagerAbility();
                    if (iMFViewPagerAbility2 != null) {
                        iMFViewPagerAbility2.Z1();
                    }
                    InterfaceC1676930tdA mFBarContainerAbility = ezHomePage.getMFBarContainerAbility(this.a.getFragment());
                    if (mFBarContainerAbility != null) {
                        mFBarContainerAbility.pl0(1.0f, "MFGuideComponent_onGuideHide");
                    }
                }

                @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
                public final void onGuideShow() {
                    InterfaceC1676930tdA mFBarContainerAbility;
                    String strD10;
                    boolean z2;
                    boolean zQ3 = this.a.q3();
                    MFGuideComponent mFGuideComponent = this.a;
                    FlippableViewPager flippableViewPager = mFGuideComponent.d;
                    if (flippableViewPager != null) {
                        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
                        if (iMFPageAbility == null || (strD10 = iMFPageAbility.D10()) == null) {
                            strD10 = "";
                        }
                        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
                        IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(mFGuideComponent.getActivity(), strD10);
                        if (!zQ3 && !ComplianceServiceProvider.businessService().isGuestMode() && !feedPinchService.isPinchStableView(mFGuideComponent.getActivity(), strD10) && (pinchViewModel == null || !pinchViewModel.XA0())) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        flippableViewPager.LJJJJI(z2);
                    }
                    if (zQ3 && (mFBarContainerAbility = EzHomePage.INSTANCE.getMFBarContainerAbility(this.a.getFragment())) != null) {
                        mFBarContainerAbility.pl0(0.5f, "MFGuideComponent_onGuideShow");
                    }
                }
            });
            return;
        }
        if (i == 203) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(InterfaceC997503oQ.class, this);
        }
    }
}
