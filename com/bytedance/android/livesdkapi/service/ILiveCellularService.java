package com.bytedance.android.livesdkapi.service;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.player.LiveCellularService")
/* loaded from: classes16.dex */
public interface ILiveCellularService extends IService {
    void LJIILJJIL(int i);

    void LJIJ();

    void LJJIIJZLJL();

    void LJJJJI(String str);

    void LJLLJ();

    void LLIL(int i);

    void LLZZZIL(long j);

    boolean R0();

    void e1(String str);

    void enterLiveDraw();

    void exitLiveDraw();

    boolean hasCellularPermission();

    boolean showUserCellularEnable();

    void triggerSwitchingToCellular();
}
