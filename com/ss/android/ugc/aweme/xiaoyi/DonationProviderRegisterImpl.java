package com.ss.android.ugc.aweme.xiaoyi;

import com.ss.android.ugc.aweme.experiment.XiaoyiLiveDonationExperiment;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.xiaoyi.LiveDonationProvider;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.xiaoyi.experiment.RegisterTimeFixExperiment;

/* loaded from: classes36.dex */
public final class DonationProviderRegisterImpl implements DonationProviderRegister {
    public static volatile DonationProviderRegisterImpl LIZ;

    public static DonationProviderRegisterImpl LIZ() {
        if (LIZ == null) {
            synchronized (DonationProviderRegisterImpl.class) {
                if (LIZ == null) {
                    LIZ = new DonationProviderRegisterImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.xiaoyi.DonationProviderRegister
    public final void register() {
        LiveOuterService.LLLLLLIL().LLIILII();
        LiveDonationProvider liveDonationProvider = LiveDonationProvider.LIZ;
        if (((Boolean) XiaoyiLiveDonationExperiment.LIZ.getValue()).booleanValue()) {
            DonationCenterImpl donationCenterImpl = DonationCenterImpl.a;
            DonationCenterImpl.LJFF(liveDonationProvider);
        }
        if (((Boolean) RegisterTimeFixExperiment.LIZ.getValue()).booleanValue()) {
            ICommonFeedService iCommonFeedServiceLJJJ = CommonFeedServiceImpl.LJJJ();
            iCommonFeedServiceLJJJ.LJIILLIIL();
            iCommonFeedServiceLJJJ.LJJII();
        }
    }
}
