package com.bytedance.aweme.open.commonbasic;

import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.List;

/* loaded from: classes4.dex */
public interface BdpMgModuleService extends IBdpService {
    List<AppBaseModule> getDefaultMgBaseModuleList();

    List<AppBaseModule> getMiniGameExpandModuleList();
}
