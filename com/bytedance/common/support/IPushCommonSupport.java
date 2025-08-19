package com.bytedance.common.support;

import X.C0HN3;
import com.bytedance.common.push.interfaze.IPushCommonConfiguration;
import com.bytedance.common.support.service.IPushCommonParamService;
import com.bytedance.common.support.service.IPushConfigurationService;
import com.bytedance.common.support.service.ISecurityService;

/* loaded from: classes3.dex */
public interface IPushCommonSupport {
    C0HN3 getICommonPushSdkMonitorService();

    IPushCommonConfiguration getIPushCommonConfiguration();

    IPushCommonParamService getPushCommonParamService();

    IPushConfigurationService getPushConfigurationService();

    ISecurityService getSecurityService();
}
