package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.RollRecoveryEntry;

/* loaded from: classes30.dex */
public final class OnGyroscopeChangeApiInvokerParamBuilder {
    public SandboxJsonObject params = new SandboxJsonObject();

    public final BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public final OnGyroscopeChangeApiInvokerParamBuilder create() {
        return new OnGyroscopeChangeApiInvokerParamBuilder();
    }

    public final OnGyroscopeChangeApiInvokerParamBuilder pitch(double d) {
        this.params.put("pitch", Double.valueOf(d));
        return this;
    }

    public final OnGyroscopeChangeApiInvokerParamBuilder result(int i) {
        this.params.put("result", Integer.valueOf(i));
        return this;
    }

    public final OnGyroscopeChangeApiInvokerParamBuilder roll(double d) {
        this.params.put(RollRecoveryEntry.TYPE, Double.valueOf(d));
        return this;
    }

    public final OnGyroscopeChangeApiInvokerParamBuilder time(double d) {
        this.params.put("time", Double.valueOf(d));
        return this;
    }

    public final OnGyroscopeChangeApiInvokerParamBuilder x(double d) {
        this.params.put("x", Double.valueOf(d));
        return this;
    }

    public final OnGyroscopeChangeApiInvokerParamBuilder y(double d) {
        this.params.put("y", Double.valueOf(d));
        return this;
    }

    public final OnGyroscopeChangeApiInvokerParamBuilder yaw(double d) {
        this.params.put("yaw", Double.valueOf(d));
        return this;
    }

    public final OnGyroscopeChangeApiInvokerParamBuilder z(double d) {
        this.params.put("z", Double.valueOf(d));
        return this;
    }
}
