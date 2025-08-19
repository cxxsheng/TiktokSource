package com.ss.android.ugc.campaign.popup;

import X.C1108910er0;
import X.InterfaceC1109000er9;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.campaign.api.popup.ICampaignPopup;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CampaignPopup implements ICampaignPopup {
    public static volatile CampaignPopup LIZIZ;
    public final HashMap<LifecycleOwner, InterfaceC1109000er9> LIZ = new HashMap<>();

    public static CampaignPopup LIZIZ() {
        if (LIZIZ == null) {
            synchronized (CampaignPopup.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CampaignPopup();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.campaign.api.popup.ICampaignPopup
    public final synchronized InterfaceC1109000er9 LIZ(FragmentActivity lifecycleOwner) {
        InterfaceC1109000er9 c1108910er0;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        c1108910er0 = this.LIZ.get(lifecycleOwner);
        if (c1108910er0 == null) {
            c1108910er0 = new C1108910er0(lifecycleOwner);
            this.LIZ.put(lifecycleOwner, c1108910er0);
        }
        return c1108910er0;
    }
}
