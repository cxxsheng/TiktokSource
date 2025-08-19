package com.bytedance.timon.pipeline;

/* loaded from: classes21.dex */
public interface TimonSystem {

    public enum InvokeType {
        PRE_INVOKE,
        POST_INVOKE,
        ALL
    }

    String name();

    boolean postInvoke(TimonEntity timonEntity);

    boolean preInvoke(TimonEntity timonEntity);
}
