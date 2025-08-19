package com.bytedance.ies.web.jsbridge2;

import X.InterfaceC1429410nBw;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public abstract class BaseStatefulMethod<P, R> extends BaseMethod<P, R> {
    public CallContext callContext;
    public Callback callback;
    public boolean isValid = true;
    public InterfaceC1429410nBw<R> proxy;

    public interface Callback {
        void onFailed(Throwable th);

        void onRawResult(JSONObject jSONObject);

        void onSucceed(Object obj);
    }

    public interface Provider {
        BaseStatefulMethod provideMethod();
    }

    public abstract void invoke(P p, CallContext callContext);

    public abstract void onTerminate();

    public void terminateActualProxy() {
        terminateActual();
    }

    private boolean checkInvalid() {
        if (!this.isValid) {
            return false;
        }
        return true;
    }

    public final void finishWithFailure() {
        finishWithFailure(null);
    }

    public final void finishWithSuccess() {
        finishWithResult(null);
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseMethod
    public /* bridge */ /* synthetic */ String getName() {
        return super.getName();
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseMethod
    public /* bridge */ /* synthetic */ PermissionGroup getPermission() {
        return super.getPermission();
    }

    public void terminateActual() {
        onTerminate();
        onDestroy();
    }

    public final CallContext getCallContext() {
        InterfaceC1429410nBw<R> interfaceC1429410nBw = this.proxy;
        if (interfaceC1429410nBw != null) {
            return interfaceC1429410nBw.LIZ();
        }
        return this.callContext;
    }

    public void onDestroy() {
        this.isValid = false;
        this.callContext = null;
        this.proxy = null;
    }

    public void setProxy(InterfaceC1429410nBw<R> interfaceC1429410nBw) {
        this.proxy = interfaceC1429410nBw;
    }

    public final void finishWithFailure(Throwable th) {
        if (checkInvalid()) {
            InterfaceC1429410nBw<R> interfaceC1429410nBw = this.proxy;
            if (interfaceC1429410nBw != null) {
                interfaceC1429410nBw.getCallBack().LIZ(th);
            } else {
                this.callback.onFailed(th);
            }
            onDestroy();
        }
    }

    public final void finishWithRawResult(JSONObject jSONObject) {
        if (checkInvalid()) {
            InterfaceC1429410nBw<R> interfaceC1429410nBw = this.proxy;
            if (interfaceC1429410nBw != null) {
                interfaceC1429410nBw.getCallBack().LIZIZ(jSONObject);
            } else {
                this.callback.onRawResult(jSONObject);
            }
            onDestroy();
        }
    }

    public final void finishWithResult(R r) {
        if (checkInvalid()) {
            InterfaceC1429410nBw<R> interfaceC1429410nBw = this.proxy;
            if (interfaceC1429410nBw != null) {
                interfaceC1429410nBw.getCallBack().LIZJ(r);
            } else {
                this.callback.onSucceed(r);
            }
            onDestroy();
        }
    }

    public void invokeProxy(P p, CallContext callContext) {
        invoke(p, this.proxy.LIZ());
    }

    public void invokeActual(P p, CallContext callContext, Callback callback) {
        this.callContext = callContext;
        this.callback = callback;
        invoke(p, callContext);
    }
}
