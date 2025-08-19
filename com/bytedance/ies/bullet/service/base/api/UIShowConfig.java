package com.bytedance.ies.bullet.service.base.api;

import X.AbstractC1535220pwb;
import X.C543870LEo;
import android.os.Bundle;
import com.bytedance.ies.bullet.service.schema.ISchemaInterceptor;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class UIShowConfig {
    public AbstractC1535220pwb absAnnieXLifecycle;
    public Bundle animationBundle;
    public Integer flags;
    public Map<String, ? extends Object> globalProps;
    public List<? extends ISchemaInterceptor> interceptors;
    public Integer requestCode;
    public String sessionId = "";
    public String callId = "";
    public Bundle bundle = new Bundle();
    public IBulletUILifecycleListener lifecycleListener = new C543870LEo();

    public final AbstractC1535220pwb getAbsAnnieXLifecycle() {
        return this.absAnnieXLifecycle;
    }

    public final Bundle getAnimationBundle() {
        return this.animationBundle;
    }

    public final Bundle getBundle() {
        return this.bundle;
    }

    public final String getCallId() {
        return this.callId;
    }

    public final Integer getFlags() {
        return this.flags;
    }

    public final Map<String, Object> getGlobalProps() {
        return this.globalProps;
    }

    public final List<ISchemaInterceptor> getInterceptors() {
        return this.interceptors;
    }

    public final IBulletUILifecycleListener getLifecycleListener() {
        return this.lifecycleListener;
    }

    public final Integer getRequestCode() {
        return this.requestCode;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final void setAbsAnnieXLifecycle(AbstractC1535220pwb abstractC1535220pwb) {
        this.absAnnieXLifecycle = abstractC1535220pwb;
    }

    public final void setAnimationBundle(Bundle bundle) {
        this.animationBundle = bundle;
    }

    public final void setFlags(Integer num) {
        this.flags = num;
    }

    public final void setGlobalProps(Map<String, ? extends Object> map) {
        this.globalProps = map;
    }

    public final void setInterceptors(List<? extends ISchemaInterceptor> list) {
        this.interceptors = list;
    }

    public final void setRequestCode(Integer num) {
        this.requestCode = num;
    }

    public final void setBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<set-?>");
        this.bundle = bundle;
    }

    public final void setCallId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.callId = str;
    }

    public final void setLifecycleListener(IBulletUILifecycleListener iBulletUILifecycleListener) {
        Intrinsics.checkNotNullParameter(iBulletUILifecycleListener, "<set-?>");
        this.lifecycleListener = iBulletUILifecycleListener;
    }

    public final void setSessionId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sessionId = str;
    }
}
