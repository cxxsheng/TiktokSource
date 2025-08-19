package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0O4K;
import X.C565630M0g;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFGuideComponent;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MPFGuideComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection c;
    public AbstractC21647719h2 a;
    public DialogShowingManager b;

    static {
        ArrayList arrayList = new ArrayList(1);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFGuideComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity = getActivity();
            c565630M0g.getClass();
            this.a = C565630M0g.LIZ(activity);
            this.b = DialogShowingManager.Companion.getInstance(getActivity());
            DialogShowingManager dialogShowingManager = this.b;
            Intrinsics.checkNotNull(dialogShowingManager);
            dialogShowingManager.addOnSwipeUpGuideShowingListener(new DialogShowingManager.OnGuideShowingListener() { // from class: X.03oP
                @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
                public final void onGuideHide() {
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        bottomTabAbility.gb(1.0f, "MPFGuideComponent");
                    }
                    AbstractC21647719h2 abstractC21647719h2 = this.a.a;
                    if (abstractC21647719h2 != null) {
                        abstractC21647719h2.Ol1("MPFGuideComponent#swipeUpAnimationHide", !ComplianceServiceProvider.businessService().isGuestMode());
                    }
                }

                @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
                public final void onGuideShow() {
                    MPFGuideComponent mPFGuideComponent = this.a;
                    AbstractC21647719h2 abstractC21647719h2 = mPFGuideComponent.a;
                    boolean z2 = false;
                    if (abstractC21647719h2 != null && mPFGuideComponent.b != null) {
                        Intrinsics.checkNotNull(abstractC21647719h2);
                        Fragment fragmentYk1 = abstractC21647719h2.Yk1();
                        DialogShowingManager dialogShowingManager2 = mPFGuideComponent.b;
                        Intrinsics.checkNotNull(dialogShowingManager2);
                        if (dialogShowingManager2.isSwipeUpGuideShowing(true) && (fragmentYk1 instanceof InterfaceC2209291BSa)) {
                            C788130Up6 c788130Up6 = C788130Up6.LIZ;
                            FragmentActivity activity2 = mPFGuideComponent.getActivity();
                            c788130Up6.getClass();
                            InterfaceC997503oQ interfaceC997503oQ = (InterfaceC997503oQ) C788130Up6.LJFF(InterfaceC997503oQ.class, activity2);
                            if (interfaceC997503oQ != null && interfaceC997503oQ.q3()) {
                                z2 = true;
                                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                                if (bottomTabAbility != null) {
                                    bottomTabAbility.gb(0.5f, "MPFGuideComponent");
                                }
                            }
                        }
                    }
                    AbstractC21647719h2 abstractC21647719h22 = this.a.a;
                    if (abstractC21647719h22 != null) {
                        abstractC21647719h22.Ol1("MPFGuideComponent#swipeUpAnimationShow", !z2);
                    }
                }
            });
        }
    }
}
