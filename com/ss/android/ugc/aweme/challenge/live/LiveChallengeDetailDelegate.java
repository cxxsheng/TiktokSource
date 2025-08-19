package com.ss.android.ugc.aweme.challenge.live;

import X.AbstractC1331620keD;
import X.C0B3H;
import X.C1417520msl;
import X.C1445430nbm;
import X.C883730Yeu;
import X.C926430a6g;
import X.C926440a6h;
import X.C926650a72;
import X.InterfaceC1332680kfv;
import X.InterfaceC1477705jg;
import X.InterfaceC926670a74;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveOuterService;

/* loaded from: classes16.dex */
public class LiveChallengeDetailDelegate implements InterfaceC926670a74 {
    @Override // X.InterfaceC926670a74
    public boolean enableLiveChallenge() {
        C0B3H c0b3h = new C0B3H();
        c0b3h.LIZ = false;
        return ((C0B3H) LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("live_enable_open_topic", c0b3h)).LIZ;
    }

    @Override // X.InterfaceC926670a74
    public void updateBroadcastRoomHashTag(C926650a72 c926650a72, InterfaceC1332680kfv interfaceC1332680kfv) {
        ILive live = LiveOuterService.LLLLLLIL().getLive();
        if (live == null) {
            return;
        }
        live.updateBroadcastRoomHashTag(new C1445430nbm(c926650a72.LIZ, c926650a72.LIZIZ, c926650a72.LIZJ, c926650a72.LIZLLL), new C1417520msl(interfaceC1332680kfv));
    }

    @Override // X.InterfaceC926670a74
    public AbstractC1331620keD createLiveChallengeDetailViewHolder(ViewGroup viewGroup, String str, InterfaceC1477705jg interfaceC1477705jg, C883730Yeu c883730Yeu) {
        if (ABManager.getInstance().getIntValue(true, "live_challenge_cell_detail_optimize", 31744, 2) != 1 && ABManager.getInstance().getIntValue(true, "live_challenge_cell_detail_optimize", 31744, 2) != 2) {
            return new C926440a6h(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0648, viewGroup, false), str, interfaceC1477705jg);
        }
        return new C926430a6g(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0649, viewGroup, false), str, interfaceC1477705jg, c883730Yeu);
    }
}
