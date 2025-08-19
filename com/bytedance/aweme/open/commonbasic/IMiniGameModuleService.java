package com.bytedance.aweme.open.commonbasic;

import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.List;

/* loaded from: classes4.dex */
public interface IMiniGameModuleService extends IBdpService {
    List<AppBaseModule> getExpandAppBaseModuleList();
}
