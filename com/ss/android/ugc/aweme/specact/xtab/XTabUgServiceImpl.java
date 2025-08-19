package com.ss.android.ugc.aweme.specact.xtab;

import X.InterfaceC2209291BSa;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.ug.xtab.IXTabUgService;
import com.ss.android.ugc.campaign.log.CampaignLogger;

/* loaded from: classes12.dex */
public final class XTabUgServiceImpl implements IXTabUgService {
    public static volatile XTabUgServiceImpl LIZIZ;
    public final String LIZ = "";

    public static XTabUgServiceImpl LIZJ() {
        if (LIZIZ == null) {
            synchronized (XTabUgServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new XTabUgServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.ug.xtab.IXTabUgService
    public final void LIZIZ() {
        Fragment curFragment;
        IMFPageAbility iMFPageAbility;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (MainActivityTabServiceImpl.LJI().LIZLLL(currentActivity)) {
            IMainActivity iMainActivity = (IMainActivity) currentActivity;
            if (iMainActivity != null) {
                curFragment = iMainActivity.getCurFragment();
            } else {
                curFragment = null;
            }
            if ((curFragment instanceof InterfaceC2209291BSa) && (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) != null) {
                iMFPageAbility.Pc1();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ug.xtab.IXTabUgService
    public final void LIZ() {
        Keva repo = Keva.getRepo("xTabCampaignOOMProtection");
        if (repo != null) {
            if (repo.getInt(this.LIZ, 0) != 0) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("actID = ");
                sb.append((String) null);
                sb.append(" clearOOMTimeRecord");
                campaignLogger.d("XTabUgServiceImpl_OOM", StringBuilderCache.release(sb));
                repo.storeInt(this.LIZ, 0);
                return;
            }
            return;
        }
        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("actID = ");
        sb2.append((String) null);
        sb2.append(" no keva repository");
        campaignLogger2.e("XTabUgServiceImpl_OOM", StringBuilderCache.release(sb2));
    }
}
