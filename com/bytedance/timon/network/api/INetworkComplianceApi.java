package com.bytedance.timon.network.api;

import X.C1242280iK7;
import X.C1243010iLI;
import kotlin.Deprecated;

@Deprecated(message = "V2 版本已废弃（不会调用），新System请通过SPI形式初始化，Pipeline逻辑转移至TimonNetworkFrame")
/* loaded from: classes21.dex */
public interface INetworkComplianceApi {

    public enum Type {
        REQUEST_FUSE,
        RESPONSE_FUSE,
        REQUEST_GUARD,
        RESPONSE_GUARD,
        TRAFFIC_GUARD
    }

    Type LIZ();

    C1243010iLI LIZIZ(C1242280iK7 c1242280iK7);

    String name();

    Priority priority();

    public enum Priority {
        HIGH(-1),
        MIDDLE(0),
        LOW(1);

        public final int priority;

        public final int getPriority() {
            return this.priority;
        }

        Priority(int i) {
            this.priority = i;
        }
    }
}
