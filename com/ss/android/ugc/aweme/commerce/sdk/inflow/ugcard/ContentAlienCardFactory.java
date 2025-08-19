package com.ss.android.ugc.aweme.commerce.sdk.inflow.ugcard;

import X.AbstractC1674240tYp;
import X.C8311036k;
import X.InterfaceC8312036l;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.ec.innerflow.di.IECInnerFlowService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.ss.android.ugc.aweme.commerce.sdk.inflow.ugcard.ContentAlienCardFactory;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory;

/* loaded from: classes12.dex */
public final class ContentAlienCardFactory extends AbsAlienCardFactory {
    public InterfaceC8312036l LIZ;
    public final C8311036k LIZIZ = new AbstractC1674240tYp() { // from class: X.036k
        @Override // X.AbstractC1674240tYp
        public final void LJIJ(boolean z) {
            if (!z) {
                InterfaceC8312036l interfaceC8312036l = this.l.LIZ;
                if (interfaceC8312036l != null) {
                    interfaceC8312036l.destroy();
                }
                this.l.LIZ = null;
            }
        }

        @Override // X.AbstractC1674240tYp
        public final void LJIJI(boolean z) {
            InterfaceC1659530tB6 interfaceC1659530tB6;
            Fragment fragmentP;
            FragmentManager fragmentManager;
            if (z || (interfaceC1659530tB6 = this.b) == null || (fragmentP = interfaceC1659530tB6.getFragmentP()) == null || (fragmentManager = fragmentP.getFragmentManager()) == null) {
                return;
            }
            InterfaceC8312036l interfaceC8312036l = this.l.LIZ;
            if (interfaceC8312036l != null) {
                interfaceC8312036l.destroy();
            }
            ContentAlienCardFactory contentAlienCardFactory = this.l;
            InterfaceC8312036l interfaceC8312036lLIZ = null;
            contentAlienCardFactory.LIZ = null;
            IECInnerFlowService iECInnerFlowService = (IECInnerFlowService) ECSdk.INSTANCE.getService(IECInnerFlowService.class);
            if (iECInnerFlowService != null) {
                interfaceC8312036lLIZ = iECInnerFlowService.LIZ(fragmentP, fragmentManager);
            }
            contentAlienCardFactory.LIZ = interfaceC8312036lLIZ;
            InterfaceC8312036l interfaceC8312036l2 = this.l.LIZ;
            if (interfaceC8312036l2 != null) {
                interfaceC8312036l2.start();
            }
        }
    };

    public static ContentAlienCardFactory LJJ() {
        return new ContentAlienCardFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final AbstractC1674240tYp LJIILLIIL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1677240tdf
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.EC_LOST_USER;
    }
}
