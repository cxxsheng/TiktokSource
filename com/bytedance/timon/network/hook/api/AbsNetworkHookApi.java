package com.bytedance.timon.network.hook.api;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes21.dex */
public abstract class AbsNetworkHookApi {
    public final HashMap<String, Object> extraParams = new HashMap<>();
    public Stage stage;

    public abstract String getBody();

    public abstract Map<String, List<String>> getHeaders();

    public abstract String getHost();

    public abstract String getPath();

    public abstract String getSchema();

    public abstract String getUrl();

    public abstract boolean isModify();

    public abstract String name();

    public final Map<String, Object> getExtraParams() {
        return this.extraParams;
    }

    public final Stage stage() {
        return this.stage;
    }

    public enum Stage {
        REQUEST_FUSE,
        REQUEST_GUARD,
        RESPONSE_FUSE,
        RESPONSE_GUARD,
        TRAFFIC_GUARD;

        public final Stage forward$api_release() {
            if (this == REQUEST_FUSE) {
                return REQUEST_GUARD;
            }
            if (this == RESPONSE_FUSE) {
                return RESPONSE_GUARD;
            }
            return this;
        }
    }

    public final void forwardStage() {
        this.stage = this.stage.forward$api_release();
    }

    public final Object getExtra(String str) {
        return this.extraParams.get(str);
    }

    public AbsNetworkHookApi(Stage stage) {
        this.stage = stage;
    }

    public final void putExtra(String str, Object obj) {
        this.extraParams.put(str, obj);
    }
}
