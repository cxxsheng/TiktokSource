package com.bytedance.timon.network.hook.api;

import java.io.IOException;

/* loaded from: classes3.dex */
public final class TimonNetworkDropException extends IOException {
    public TimonNetworkDropException() {
        super("Timon Dropped Request");
    }
}
