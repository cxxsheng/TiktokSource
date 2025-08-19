package com.bytedance.caijing.sdk.infra.base.api.trip.sidebar;

import java.util.Map;

/* loaded from: classes5.dex */
public interface IHostSidebarComponent extends IHostSidebarLifecycle {

    public static final class DefaultImpls {
        public static Map<String, String> getAppendQueryParams(IHostSidebarComponent iHostSidebarComponent) {
            return null;
        }
    }

    Map<String, String> getAppendQueryParams();

    void init(HostSideBarContext hostSideBarContext, IHostSideBarAbility iHostSideBarAbility);
}
