package com.bytedance.caijing.sdk.infra.base.api.plugin.event;

import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import java.util.Map;

/* loaded from: classes26.dex */
public interface ICJReporter extends ICJService {
    void reportBizEvent(String str, Map<String, ? extends Object> map, long j, boolean z);

    void reportCJBizModuleStart(String str, Map<String, Object> map);

    void reportMonitorEvent(String str, Map<String, ? extends Object> map, long j, boolean z);

    public static final class DefaultImpls {
        public static /* synthetic */ void reportBizEvent$default(ICJReporter iCJReporter, String str, Map map, long j, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    j = -1;
                }
                if ((i & 8) != 0) {
                    z = false;
                }
                iCJReporter.reportBizEvent(str, map, j, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportBizEvent");
        }
    }
}
