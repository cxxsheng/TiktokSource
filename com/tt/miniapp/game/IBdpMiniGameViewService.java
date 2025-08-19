package com.tt.miniapp.game;

import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.tt.SafeBundle;

/* loaded from: classes4.dex */
public interface IBdpMiniGameViewService extends IBdpService {
    void initMiniGameSdk();

    void openMiniGameView(SchemaInfo schemaInfo, SafeBundle safeBundle, BdpStartUpParam bdpStartUpParam, BdpAppStatusListener bdpAppStatusListener);
}
