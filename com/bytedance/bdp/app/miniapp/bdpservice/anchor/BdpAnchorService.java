package com.bytedance.bdp.app.miniapp.bdpservice.anchor;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes4.dex */
public interface BdpAnchorService extends IBdpService {
    IBdpAnchorView getBdpAnchorView(ConstraintLayout constraintLayout, BdpAppContext bdpAppContext);

    boolean isSupportVideoAnchorMount(BdpAppContext bdpAppContext);
}
